package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UnidirectionalSequenceLSTMOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnidirectionalSequenceLSTMOptions get(int i) {
            return get(new UnidirectionalSequenceLSTMOptions(), i);
        }

        public UnidirectionalSequenceLSTMOptions get(UnidirectionalSequenceLSTMOptions unidirectionalSequenceLSTMOptions, int i) {
            return unidirectionalSequenceLSTMOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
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

    public static void addDiagonalRecurrentTensors(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(5, z, false);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addProjClip(vr5 vr5Var, float f) {
        vr5Var.addFloat(2, f, 0.0d);
    }

    public static void addTimeMajor(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(3, z, false);
    }

    public static int createUnidirectionalSequenceLSTMOptions(vr5 vr5Var, byte b, float f, float f2, boolean z, boolean z2, boolean z3) {
        vr5Var.startTable(6);
        addProjClip(vr5Var, f2);
        addCellClip(vr5Var, f);
        addDiagonalRecurrentTensors(vr5Var, z3);
        addAsymmetricQuantizeInputs(vr5Var, z2);
        addTimeMajor(vr5Var, z);
        addFusedActivationFunction(vr5Var, b);
        return endUnidirectionalSequenceLSTMOptions(vr5Var);
    }

    public static int endUnidirectionalSequenceLSTMOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UnidirectionalSequenceLSTMOptions getRootAsUnidirectionalSequenceLSTMOptions(ByteBuffer byteBuffer) {
        return getRootAsUnidirectionalSequenceLSTMOptions(byteBuffer, new UnidirectionalSequenceLSTMOptions());
    }

    public static int pack(vr5 vr5Var, UnidirectionalSequenceLSTMOptionsT unidirectionalSequenceLSTMOptionsT) {
        if (unidirectionalSequenceLSTMOptionsT == null) {
            return 0;
        }
        return createUnidirectionalSequenceLSTMOptions(vr5Var, unidirectionalSequenceLSTMOptionsT.getFusedActivationFunction(), unidirectionalSequenceLSTMOptionsT.getCellClip(), unidirectionalSequenceLSTMOptionsT.getProjClip(), unidirectionalSequenceLSTMOptionsT.getTimeMajor(), unidirectionalSequenceLSTMOptionsT.getAsymmetricQuantizeInputs(), unidirectionalSequenceLSTMOptionsT.getDiagonalRecurrentTensors());
    }

    public static void startUnidirectionalSequenceLSTMOptions(vr5 vr5Var) {
        vr5Var.startTable(6);
    }

    public UnidirectionalSequenceLSTMOptions __assign(int i, ByteBuffer byteBuffer) {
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

    public boolean diagonalRecurrentTensors() {
        int i__offset = __offset(14);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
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

    public boolean timeMajor() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public UnidirectionalSequenceLSTMOptionsT unpack() {
        UnidirectionalSequenceLSTMOptionsT unidirectionalSequenceLSTMOptionsT = new UnidirectionalSequenceLSTMOptionsT();
        unpackTo(unidirectionalSequenceLSTMOptionsT);
        return unidirectionalSequenceLSTMOptionsT;
    }

    public void unpackTo(UnidirectionalSequenceLSTMOptionsT unidirectionalSequenceLSTMOptionsT) {
        unidirectionalSequenceLSTMOptionsT.setFusedActivationFunction(fusedActivationFunction());
        unidirectionalSequenceLSTMOptionsT.setCellClip(cellClip());
        unidirectionalSequenceLSTMOptionsT.setProjClip(projClip());
        unidirectionalSequenceLSTMOptionsT.setTimeMajor(timeMajor());
        unidirectionalSequenceLSTMOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
        unidirectionalSequenceLSTMOptionsT.setDiagonalRecurrentTensors(diagonalRecurrentTensors());
    }

    public static UnidirectionalSequenceLSTMOptions getRootAsUnidirectionalSequenceLSTMOptions(ByteBuffer byteBuffer, UnidirectionalSequenceLSTMOptions unidirectionalSequenceLSTMOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unidirectionalSequenceLSTMOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
