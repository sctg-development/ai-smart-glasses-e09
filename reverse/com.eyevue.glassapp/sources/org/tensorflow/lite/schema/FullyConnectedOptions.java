package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class FullyConnectedOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public FullyConnectedOptions get(int i) {
            return get(new FullyConnectedOptions(), i);
        }

        public FullyConnectedOptions get(FullyConnectedOptions fullyConnectedOptions, int i) {
            return fullyConnectedOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(3, z, false);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addKeepNumDims(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addWeightsFormat(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static int createFullyConnectedOptions(vr5 vr5Var, byte b, byte b2, boolean z, boolean z2) {
        vr5Var.startTable(4);
        addAsymmetricQuantizeInputs(vr5Var, z2);
        addKeepNumDims(vr5Var, z);
        addWeightsFormat(vr5Var, b2);
        addFusedActivationFunction(vr5Var, b);
        return endFullyConnectedOptions(vr5Var);
    }

    public static int endFullyConnectedOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static FullyConnectedOptions getRootAsFullyConnectedOptions(ByteBuffer byteBuffer) {
        return getRootAsFullyConnectedOptions(byteBuffer, new FullyConnectedOptions());
    }

    public static int pack(vr5 vr5Var, FullyConnectedOptionsT fullyConnectedOptionsT) {
        if (fullyConnectedOptionsT == null) {
            return 0;
        }
        return createFullyConnectedOptions(vr5Var, fullyConnectedOptionsT.getFusedActivationFunction(), fullyConnectedOptionsT.getWeightsFormat(), fullyConnectedOptionsT.getKeepNumDims(), fullyConnectedOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startFullyConnectedOptions(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public FullyConnectedOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public boolean keepNumDims() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public FullyConnectedOptionsT unpack() {
        FullyConnectedOptionsT fullyConnectedOptionsT = new FullyConnectedOptionsT();
        unpackTo(fullyConnectedOptionsT);
        return fullyConnectedOptionsT;
    }

    public void unpackTo(FullyConnectedOptionsT fullyConnectedOptionsT) {
        fullyConnectedOptionsT.setFusedActivationFunction(fusedActivationFunction());
        fullyConnectedOptionsT.setWeightsFormat(weightsFormat());
        fullyConnectedOptionsT.setKeepNumDims(keepNumDims());
        fullyConnectedOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public byte weightsFormat() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public static FullyConnectedOptions getRootAsFullyConnectedOptions(ByteBuffer byteBuffer, FullyConnectedOptions fullyConnectedOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return fullyConnectedOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
