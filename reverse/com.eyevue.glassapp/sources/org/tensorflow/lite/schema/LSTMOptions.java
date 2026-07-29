package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LSTMOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LSTMOptions get(int i) {
            return get(new LSTMOptions(), i);
        }

        public LSTMOptions get(LSTMOptions lSTMOptions, int i) {
            return lSTMOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(4, z, false);
    }

    public static void addCellClip(vr5 vr5Var, float f) {
        vr5Var.addFloat(1, f, 0.0d);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addKernelType(vr5 vr5Var, byte b) {
        vr5Var.addByte(3, b, 0);
    }

    public static void addProjClip(vr5 vr5Var, float f) {
        vr5Var.addFloat(2, f, 0.0d);
    }

    public static int createLSTMOptions(vr5 vr5Var, byte b, float f, float f2, byte b2, boolean z) {
        vr5Var.startTable(5);
        addProjClip(vr5Var, f2);
        addCellClip(vr5Var, f);
        addAsymmetricQuantizeInputs(vr5Var, z);
        addKernelType(vr5Var, b2);
        addFusedActivationFunction(vr5Var, b);
        return endLSTMOptions(vr5Var);
    }

    public static int endLSTMOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LSTMOptions getRootAsLSTMOptions(ByteBuffer byteBuffer) {
        return getRootAsLSTMOptions(byteBuffer, new LSTMOptions());
    }

    public static int pack(vr5 vr5Var, LSTMOptionsT lSTMOptionsT) {
        if (lSTMOptionsT == null) {
            return 0;
        }
        return createLSTMOptions(vr5Var, lSTMOptionsT.getFusedActivationFunction(), lSTMOptionsT.getCellClip(), lSTMOptionsT.getProjClip(), lSTMOptionsT.getKernelType(), lSTMOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startLSTMOptions(vr5 vr5Var) {
        vr5Var.startTable(5);
    }

    public LSTMOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(12);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public float cellClip() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public byte kernelType() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public float projClip() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public LSTMOptionsT unpack() {
        LSTMOptionsT lSTMOptionsT = new LSTMOptionsT();
        unpackTo(lSTMOptionsT);
        return lSTMOptionsT;
    }

    public void unpackTo(LSTMOptionsT lSTMOptionsT) {
        lSTMOptionsT.setFusedActivationFunction(fusedActivationFunction());
        lSTMOptionsT.setCellClip(cellClip());
        lSTMOptionsT.setProjClip(projClip());
        lSTMOptionsT.setKernelType(kernelType());
        lSTMOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static LSTMOptions getRootAsLSTMOptions(ByteBuffer byteBuffer, LSTMOptions lSTMOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return lSTMOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
