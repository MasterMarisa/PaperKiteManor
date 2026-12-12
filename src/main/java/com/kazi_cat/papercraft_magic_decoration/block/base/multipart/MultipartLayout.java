package com.kazi_cat.papercraft_magic_decoration.block.base.multipart;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class MultipartLayout {
    private static final int MAX_CACHED_FRAMES = 32;

    private final int partCount;
    private final int anchor;
    private final int defaultPart;
    private final List<BlockPos> offsets;
    private final Map<BlockPos, Integer> index;
    private final Map<Integer, Set<Integer>> adjacency;
    private final Map<PartFrame, List<BlockPos>> relativeParts = new ConcurrentHashMap<>();
    private final Map<PartFrame, AABB> anchorBounds = new ConcurrentHashMap<>();

    private MultipartLayout(int partCount, int anchor, int defaultPart, List<BlockPos> offsets) {
        this.partCount = partCount;
        this.anchor = anchor;
        this.defaultPart = defaultPart;
        this.offsets = List.copyOf(offsets);

        Map<BlockPos, Integer> index = new HashMap<>(partCount);
        for (int part = 0; part < partCount; part++) {
            index.put(this.offsets.get(part), part);
        }
        this.index = Collections.unmodifiableMap(index);
        this.adjacency = buildAdjacency(this.offsets);
    }

    public static Builder builder(int partCount) {
        return new Builder(partCount);
    }

    public int partCount() {
        return partCount;
    }

    public int anchor() {
        return anchor;
    }

    public int defaultPart() {
        return defaultPart;
    }

    public List<BlockPos> offsets() {
        return offsets;
    }

    public BlockPos offset(int part) {
        checkPart(part);
        return offsets.get(part);
    }

    public int indexOf(BlockPos offset) {
        Objects.requireNonNull(offset, "offset");
        Integer part = index.get(offset);
        return part == null ? -1 : part;
    }

    public boolean containsOffset(BlockPos offset) {
        Objects.requireNonNull(offset, "offset");
        return index.containsKey(offset);
    }

    public boolean isAnchor(int part) {
        checkPart(part);
        return part == anchor;
    }

    public BlockPos anchorPos(BlockPos anyPos, int part, PartFrame frame) {
        Objects.requireNonNull(anyPos, "anyPos");
        Objects.requireNonNull(frame, "frame");
        BlockPos worldOffset = frame.toWorld(offset(part));
        return anyPos.offset(-worldOffset.getX(), -worldOffset.getY(), -worldOffset.getZ());
    }

    public List<BlockPos> worldParts(BlockPos anyPos, int part, PartFrame frame) {
        Objects.requireNonNull(anyPos, "anyPos");
        Objects.requireNonNull(frame, "frame");
        BlockPos anchorPos = anchorPos(anyPos, part, frame);
        List<BlockPos> relative = relativeParts(frame);
        List<BlockPos> parts = new ArrayList<>(partCount);
        for (BlockPos offset : relative) {
            parts.add(anchorPos.offset(offset));
        }
        return parts;
    }

    public AABB bounds(BlockPos anyPos, int part, PartFrame frame) {
        Objects.requireNonNull(anyPos, "anyPos");
        Objects.requireNonNull(frame, "frame");
        return anchorBounds(frame).move(anchorPos(anyPos, part, frame));
    }

    private List<BlockPos> relativeParts(PartFrame frame) {
        List<BlockPos> cached = relativeParts.get(frame);
        if (cached != null) {
            return cached;
        }
        List<BlockPos> computed = new ArrayList<>(partCount);
        for (BlockPos offset : offsets) {
            computed.add(frame.toWorld(offset));
        }
        List<BlockPos> result = List.copyOf(computed);
        if (relativeParts.size() < MAX_CACHED_FRAMES) {
            relativeParts.put(frame, result);
        }
        return result;
    }

    private AABB anchorBounds(PartFrame frame) {
        AABB cached = anchorBounds.get(frame);
        if (cached != null) {
            return cached;
        }
        AABB computed = computeAnchorBounds(frame);
        if (anchorBounds.size() < MAX_CACHED_FRAMES) {
            anchorBounds.put(frame, computed);
        }
        return computed;
    }

    private AABB computeAnchorBounds(PartFrame frame) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;
        for (BlockPos pos : relativeParts(frame)) {
            minX = Math.min(minX, pos.getX());
            minY = Math.min(minY, pos.getY());
            minZ = Math.min(minZ, pos.getZ());
            maxX = Math.max(maxX, pos.getX());
            maxY = Math.max(maxY, pos.getY());
            maxZ = Math.max(maxZ, pos.getZ());
        }
        return new AABB(minX, minY, minZ, maxX + 1, maxY + 1, maxZ + 1);
    }

    public Map<Integer, Set<Integer>> adjacency() {
        return adjacency;
    }

    public Set<Integer> neighbors(int part) {
        checkPart(part);
        return adjacency.get(part);
    }

    @Override
    public String toString() {
        return "MultipartLayout{parts=" + partCount
                + ", anchor=" + anchor
                + ", defaultPart=" + defaultPart
                + ", offsets=" + offsets + '}';
    }

    private void checkPart(int part) {
        if (part < 0 || part >= partCount) {
            throw new IndexOutOfBoundsException("part " + part + " out of range [0, " + partCount + ')');
        }
    }

    private static Map<Integer, Set<Integer>> buildAdjacency(List<BlockPos> offsets) {
        int partCount = offsets.size();
        Map<Integer, Set<Integer>> adjacency = new HashMap<>(partCount);
        for (int part = 0; part < partCount; part++) {
            Set<Integer> neighbors = new HashSet<>();
            for (int other = 0; other < partCount; other++) {
                if (part != other && manhattan(offsets.get(part), offsets.get(other)) == 1) {
                    neighbors.add(other);
                }
            }
            adjacency.put(part, Set.copyOf(neighbors));
        }
        return Collections.unmodifiableMap(adjacency);
    }

    private static boolean isConnected(List<BlockPos> offsets) {
        int partCount = offsets.size();
        boolean[] visited = new boolean[partCount];
        Deque<Integer> queue = new ArrayDeque<>();
        visited[0] = true;
        queue.addLast(0);
        while (!queue.isEmpty()) {
            int current = queue.removeFirst();
            for (int next = 0; next < partCount; next++) {
                if (!visited[next] && manhattan(offsets.get(current), offsets.get(next)) == 1) {
                    visited[next] = true;
                    queue.addLast(next);
                }
            }
        }
        for (boolean value : visited) {
            if (!value) {
                return false;
            }
        }
        return true;
    }

    private static int manhattan(BlockPos a, BlockPos b) {
        return Math.abs(a.getX() - b.getX())
                + Math.abs(a.getY() - b.getY())
                + Math.abs(a.getZ() - b.getZ());
    }

    public static final class Builder {
        private final int partCount;
        private final BlockPos[] offsets;
        private int anchor = -1;
        private int defaultPart = -1;

        private Builder(int partCount) {
            if (partCount <= 0) {
                throw new IllegalArgumentException("partCount must be positive, got " + partCount);
            }
            this.partCount = partCount;
            this.offsets = new BlockPos[partCount];
        }

        public Builder anchor(int part) {
            checkPart(part);
            this.anchor = part;
            return this;
        }

        public Builder defaultPart(int part) {
            checkPart(part);
            this.defaultPart = part;
            return this;
        }

        public Builder part(int part, int x, int y, int z) {
            return part(part, new BlockPos(x, y, z));
        }

        public Builder part(int part, BlockPos offset) {
            checkPart(part);
            Objects.requireNonNull(offset, "offset");
            if (offsets[part] != null) {
                throw new IllegalStateException("Duplicate part index: " + part);
            }
            offsets[part] = offset;
            return this;
        }

        public MultipartLayout build() {
            int resolvedAnchor = Math.max(anchor, 0);
            int resolvedDefaultPart = defaultPart < 0 ? resolvedAnchor : defaultPart;

            List<BlockPos> list = new ArrayList<>(partCount);
            for (int part = 0; part < partCount; part++) {
                if (offsets[part] == null) {
                    throw new IllegalStateException("Missing part " + part + " of " + partCount);
                }
                list.add(offsets[part]);
            }
            if (!list.get(resolvedAnchor).equals(BlockPos.ZERO)) {
                throw new IllegalStateException(
                        "anchor part must be at (0,0,0), got " + list.get(resolvedAnchor));
            }
            if (Set.copyOf(list).size() != partCount) {
                throw new IllegalStateException("Duplicate part offsets: " + list);
            }
            if (!isConnected(list)) {
                throw new IllegalStateException("Parts must be face-connected: " + list);
            }
            return new MultipartLayout(partCount, resolvedAnchor, resolvedDefaultPart, list);
        }

        private void checkPart(int part) {
            if (part < 0 || part >= partCount) {
                throw new IllegalArgumentException(
                        "part " + part + " out of range [0, " + partCount + ')');
            }
        }
    }
}
