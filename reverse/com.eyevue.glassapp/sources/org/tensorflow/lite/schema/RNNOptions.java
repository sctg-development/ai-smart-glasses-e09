package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class RNNOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public RNNOptions get(int i) {
            return get(new RNNOptions(), i);
        }

        public RNNOptions get(RNNOptions rNNOptions, int i) {
            return rNNOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(1, z, false);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createRNNOptions(vr5 vr5Var, byte b, boolean z) {
        vr5Var.startTable(2);
        addAsymmetricQuantizeInputs(vr5Var, z);
        addFusedActivationFunction(vr5Var, b);
        return endRNNOptions(vr5Var);
    }

    public static int endRNNOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static RNNOptions getRootAsRNNOptions(ByteBuffer byteBuffer) {
        return getRootAsRNNOptions(byteBuffer, new RNNOptions());
    }

    public static int pack(vr5 vr5Var, RNNOptionsT rNNOptionsT) {
        if (rNNOptionsT == null) {
            return 0;
        }
        return createRNNOptions(vr5Var, rNNOptionsT.getFusedActivationFunction(), rNNOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startRNNOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public RNNOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(6);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public RNNOptionsT unpack() {
        RNNOptionsT rNNOptionsT = new RNNOptionsT();
        unpackTo(rNNOptionsT);
        return rNNOptionsT;
    }

    public void unpackTo(RNNOptionsT rNNOptionsT) {
        rNNOptionsT.setFusedActivationFunction(fusedActivationFunction());
        rNNOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static RNNOptions getRootAsRNNOptions(ByteBuffer byteBuffer, RNNOptions rNNOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return rNNOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
