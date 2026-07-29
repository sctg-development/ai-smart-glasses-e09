package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ConcatenationOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ConcatenationOptions get(int i) {
            return get(new ConcatenationOptions(), i);
        }

        public ConcatenationOptions get(ConcatenationOptions concatenationOptions, int i) {
            return concatenationOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAxis(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static int createConcatenationOptions(vr5 vr5Var, int i, byte b) {
        vr5Var.startTable(2);
        addAxis(vr5Var, i);
        addFusedActivationFunction(vr5Var, b);
        return endConcatenationOptions(vr5Var);
    }

    public static int endConcatenationOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ConcatenationOptions getRootAsConcatenationOptions(ByteBuffer byteBuffer) {
        return getRootAsConcatenationOptions(byteBuffer, new ConcatenationOptions());
    }

    public static int pack(vr5 vr5Var, ConcatenationOptionsT concatenationOptionsT) {
        if (concatenationOptionsT == null) {
            return 0;
        }
        return createConcatenationOptions(vr5Var, concatenationOptionsT.getAxis(), concatenationOptionsT.getFusedActivationFunction());
    }

    public static void startConcatenationOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ConcatenationOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int axis() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ConcatenationOptionsT unpack() {
        ConcatenationOptionsT concatenationOptionsT = new ConcatenationOptionsT();
        unpackTo(concatenationOptionsT);
        return concatenationOptionsT;
    }

    public void unpackTo(ConcatenationOptionsT concatenationOptionsT) {
        concatenationOptionsT.setAxis(axis());
        concatenationOptionsT.setFusedActivationFunction(fusedActivationFunction());
    }

    public static ConcatenationOptions getRootAsConcatenationOptions(ByteBuffer byteBuffer, ConcatenationOptions concatenationOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return concatenationOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
