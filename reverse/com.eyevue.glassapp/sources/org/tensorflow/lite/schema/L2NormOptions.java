package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class L2NormOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public L2NormOptions get(int i) {
            return get(new L2NormOptions(), i);
        }

        public L2NormOptions get(L2NormOptions l2NormOptions, int i) {
            return l2NormOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createL2NormOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addFusedActivationFunction(vr5Var, b);
        return endL2NormOptions(vr5Var);
    }

    public static int endL2NormOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static L2NormOptions getRootAsL2NormOptions(ByteBuffer byteBuffer) {
        return getRootAsL2NormOptions(byteBuffer, new L2NormOptions());
    }

    public static int pack(vr5 vr5Var, L2NormOptionsT l2NormOptionsT) {
        if (l2NormOptionsT == null) {
            return 0;
        }
        return createL2NormOptions(vr5Var, l2NormOptionsT.getFusedActivationFunction());
    }

    public static void startL2NormOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public L2NormOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public L2NormOptionsT unpack() {
        L2NormOptionsT l2NormOptionsT = new L2NormOptionsT();
        unpackTo(l2NormOptionsT);
        return l2NormOptionsT;
    }

    public void unpackTo(L2NormOptionsT l2NormOptionsT) {
        l2NormOptionsT.setFusedActivationFunction(fusedActivationFunction());
    }

    public static L2NormOptions getRootAsL2NormOptions(ByteBuffer byteBuffer, L2NormOptions l2NormOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return l2NormOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
