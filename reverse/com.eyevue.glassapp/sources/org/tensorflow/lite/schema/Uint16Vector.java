package org.tensorflow.lite.schema;

import defpackage.ase;
import defpackage.czg;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Uint16Vector extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Uint16Vector get(int i) {
            return get(new Uint16Vector(), i);
        }

        public Uint16Vector get(Uint16Vector uint16Vector, int i) {
            return uint16Vector.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addValues(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createUint16Vector(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addValues(vr5Var, i);
        return endUint16Vector(vr5Var);
    }

    public static int createValuesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(2, iArr.length, 2);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addShort((short) iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endUint16Vector(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Uint16Vector getRootAsUint16Vector(ByteBuffer byteBuffer) {
        return getRootAsUint16Vector(byteBuffer, new Uint16Vector());
    }

    public static int pack(vr5 vr5Var, Uint16VectorT uint16VectorT) {
        if (uint16VectorT == null) {
            return 0;
        }
        return createUint16Vector(vr5Var, uint16VectorT.getValues() != null ? createValuesVector(vr5Var, uint16VectorT.getValues()) : 0);
    }

    public static void startUint16Vector(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public static void startValuesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(2, i, 2);
    }

    public Uint16Vector __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public Uint16VectorT unpack() {
        Uint16VectorT uint16VectorT = new Uint16VectorT();
        unpackTo(uint16VectorT);
        return uint16VectorT;
    }

    public void unpackTo(Uint16VectorT uint16VectorT) {
        int[] iArr = new int[valuesLength()];
        for (int i = 0; i < valuesLength(); i++) {
            iArr[i] = values(i);
        }
        uint16VectorT.setValues(iArr);
    }

    public int values(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getShort(__vector(i__offset) + (i * 2)) & czg.d;
        }
        return 0;
    }

    public ByteBuffer valuesAsByteBuffer() {
        return __vector_as_bytebuffer(4, 2);
    }

    public ByteBuffer valuesInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 2);
    }

    public int valuesLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ase valuesVector() {
        return valuesVector(new ase());
    }

    public static Uint16Vector getRootAsUint16Vector(ByteBuffer byteBuffer, Uint16Vector uint16Vector) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return uint16Vector.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ase valuesVector(ase aseVar) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return aseVar.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
