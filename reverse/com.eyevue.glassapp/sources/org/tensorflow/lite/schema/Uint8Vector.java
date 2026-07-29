package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.zi1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Uint8Vector extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Uint8Vector get(int i) {
            return get(new Uint8Vector(), i);
        }

        public Uint8Vector get(Uint8Vector uint8Vector, int i) {
            return uint8Vector.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addValues(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createUint8Vector(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addValues(vr5Var, i);
        return endUint8Vector(vr5Var);
    }

    public static int createValuesVector(vr5 vr5Var, byte[] bArr) {
        return vr5Var.createByteVector(bArr);
    }

    public static int endUint8Vector(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Uint8Vector getRootAsUint8Vector(ByteBuffer byteBuffer) {
        return getRootAsUint8Vector(byteBuffer, new Uint8Vector());
    }

    public static int pack(vr5 vr5Var, Uint8VectorT uint8VectorT) {
        int iCreateValuesVector = 0;
        if (uint8VectorT == null) {
            return 0;
        }
        if (uint8VectorT.getValues() != null) {
            byte[] bArr = new byte[uint8VectorT.getValues().length];
            int[] values = uint8VectorT.getValues();
            int length = values.length;
            int i = 0;
            while (iCreateValuesVector < length) {
                bArr[i] = (byte) values[iCreateValuesVector];
                i++;
                iCreateValuesVector++;
            }
            iCreateValuesVector = createValuesVector(vr5Var, bArr);
        }
        return createUint8Vector(vr5Var, iCreateValuesVector);
    }

    public static void startUint8Vector(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public static void startValuesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(1, i, 1);
    }

    public Uint8Vector __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public Uint8VectorT unpack() {
        Uint8VectorT uint8VectorT = new Uint8VectorT();
        unpackTo(uint8VectorT);
        return uint8VectorT;
    }

    public void unpackTo(Uint8VectorT uint8VectorT) {
        int[] iArr = new int[valuesLength()];
        for (int i = 0; i < valuesLength(); i++) {
            iArr[i] = values(i);
        }
        uint8VectorT.setValues(iArr);
    }

    public int values(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + i) & 255;
        }
        return 0;
    }

    public ByteBuffer valuesAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer valuesInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public int valuesLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public zi1 valuesVector() {
        return valuesVector(new zi1());
    }

    public static int createValuesVector(vr5 vr5Var, ByteBuffer byteBuffer) {
        return vr5Var.createByteVector(byteBuffer);
    }

    public static Uint8Vector getRootAsUint8Vector(ByteBuffer byteBuffer, Uint8Vector uint8Vector) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return uint8Vector.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public zi1 valuesVector(zi1 zi1Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return zi1Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
