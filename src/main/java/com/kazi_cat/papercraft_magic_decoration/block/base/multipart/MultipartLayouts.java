package com.kazi_cat.papercraft_magic_decoration.block.base.multipart;


public final class MultipartLayouts {
    private MultipartLayouts() {
    }

    public static final MultipartLayout PAIR_Z = MultipartLayout.builder(2)
            .anchor(0).defaultPart(0)
            .part(0, 0, 0, 0)
            .part(1, 0, 0, 1)
            .build();

    public static final MultipartLayout PAIR_X = MultipartLayout.builder(2)
            .anchor(0).defaultPart(0)
            .part(0, 0, 0, 0)
            .part(1, 1, 0, 0)
            .build();

    public static final MultipartLayout ROW_X_3 = MultipartLayout.builder(3)
            .anchor(1).defaultPart(1)
            .part(0, -1, 0, 0)
            .part(1, 0, 0, 0)
            .part(2, 1, 0, 0)
            .build();

    public static final MultipartLayout GRID_XZ_2x3 = MultipartLayout.builder(6)
            .anchor(1).defaultPart(1)
            .part(0, -1, 0, 0)
            .part(1, 0, 0, 0)
            .part(2, 1, 0, 0)
            .part(3, -1, 0, 1)
            .part(4, 0, 0, 1)
            .part(5, 1, 0, 1)
            .build();

    public static final MultipartLayout STILL_4 = MultipartLayout.builder(4)
            .anchor(0).defaultPart(0)
            .part(0, 0, 0, 0)
            .part(1, 1, 0, 0)
            .part(2, 0, 1, 0)
            .part(3, 1, 1, 0)
            .build();

    public static final MultipartLayout SAUSAGE_4 = MultipartLayout.builder(4)
            .anchor(1).defaultPart(0)
            .part(0, 0, 0, -1)
            .part(1, 0, 0, 0)
            .part(2, 0, 0, 1)
            .part(3, 0, 0, 2)
            .build();

    public static final MultipartLayout TABLE_3x3 = MultipartLayout.builder(9)
            .anchor(4).defaultPart(4)
            .part(0, -1, 0, -1)
            .part(1, 0, 0, -1)
            .part(2, 1, 0, -1)
            .part(3, -1, 0, 0)
            .part(4, 0, 0, 0)
            .part(5, 1, 0, 0)
            .part(6, -1, 0, 1)
            .part(7, 0, 0, 1)
            .part(8, 1, 0, 1)
            .build();

    public static final MultipartLayout CHAISE_11 = MultipartLayout.builder(11)
            .anchor(1).defaultPart(1)
            .part(0, -1, 0, 0)
            .part(1, 0, 0, 0)
            .part(2, 1, 0, 0)
            .part(3, -1, 0, 1)
            .part(4, 0, 0, 1)
            .part(5, 1, 0, 1)
            .part(6, -1, 1, 0)
            .part(7, 0, 1, 0)
            .part(8, -1, 1, 1)
            .part(9, 0, 1, 1)
            .part(10, 1, 1, 1)
            .build();
}
