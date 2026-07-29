package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class VariantSubType extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public VariantSubType get(int i) {
            return get(new VariantSubType(), i);
        }

        public VariantSubType get(VariantSubType variantSubType, int i) {
            return variantSubType.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addHasRank(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addShape(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addType(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static int createShapeVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createVariantSubType(vr5 vr5Var, int i, byte b, boolean z) {
        vr5Var.startTable(3);
        addShape(vr5Var, i);
        addHasRank(vr5Var, z);
        addType(vr5Var, b);
        return endVariantSubType(vr5Var);
    }

    public static int endVariantSubType(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static VariantSubType getRootAsVariantSubType(ByteBuffer byteBuffer) {
        return getRootAsVariantSubType(byteBuffer, new VariantSubType());
    }

    public static int pack(vr5 vr5Var, VariantSubTypeT variantSubTypeT) {
        if (variantSubTypeT == null) {
            return 0;
        }
        return createVariantSubType(vr5Var, variantSubTypeT.getShape() != null ? createShapeVector(vr5Var, variantSubTypeT.getShape()) : 0, variantSubTypeT.getType(), variantSubTypeT.getHasRank());
    }

    public static void startShapeVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startVariantSubType(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public VariantSubType __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean hasRank() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public int shape(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer shapeAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer shapeInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int shapeLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 shapeVector() {
        return shapeVector(new ev7());
    }

    public byte type() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public VariantSubTypeT unpack() {
        VariantSubTypeT variantSubTypeT = new VariantSubTypeT();
        unpackTo(variantSubTypeT);
        return variantSubTypeT;
    }

    public void unpackTo(VariantSubTypeT variantSubTypeT) {
        int[] iArr = new int[shapeLength()];
        for (int i = 0; i < shapeLength(); i++) {
            iArr[i] = shape(i);
        }
        variantSubTypeT.setShape(iArr);
        variantSubTypeT.setType(type());
        variantSubTypeT.setHasRank(hasRank());
    }

    public static VariantSubType getRootAsVariantSubType(ByteBuffer byteBuffer, VariantSubType variantSubType) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return variantSubType.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 shapeVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
