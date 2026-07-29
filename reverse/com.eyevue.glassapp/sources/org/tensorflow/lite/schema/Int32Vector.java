package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Int32Vector extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Int32Vector get(int i) {
            return get(new Int32Vector(), i);
        }

        public Int32Vector get(Int32Vector int32Vector, int i) {
            return int32Vector.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addValues(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createInt32Vector(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addValues(vr5Var, i);
        return endInt32Vector(vr5Var);
    }

    public static int createValuesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endInt32Vector(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Int32Vector getRootAsInt32Vector(ByteBuffer byteBuffer) {
        return getRootAsInt32Vector(byteBuffer, new Int32Vector());
    }

    public static int pack(vr5 vr5Var, Int32VectorT int32VectorT) {
        if (int32VectorT == null) {
            return 0;
        }
        return createInt32Vector(vr5Var, int32VectorT.getValues() != null ? createValuesVector(vr5Var, int32VectorT.getValues()) : 0);
    }

    public static void startInt32Vector(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public static void startValuesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public Int32Vector __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public Int32VectorT unpack() {
        Int32VectorT int32VectorT = new Int32VectorT();
        unpackTo(int32VectorT);
        return int32VectorT;
    }

    public void unpackTo(Int32VectorT int32VectorT) {
        int[] iArr = new int[valuesLength()];
        for (int i = 0; i < valuesLength(); i++) {
            iArr[i] = values(i);
        }
        int32VectorT.setValues(iArr);
    }

    public int values(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer valuesAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer valuesInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int valuesLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 valuesVector() {
        return valuesVector(new ev7());
    }

    public static Int32Vector getRootAsInt32Vector(ByteBuffer byteBuffer, Int32Vector int32Vector) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return int32Vector.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 valuesVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
