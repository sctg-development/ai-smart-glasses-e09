package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BidirectionalSequenceLSTMOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BidirectionalSequenceLSTMOptions get(int i) {
            return get(new BidirectionalSequenceLSTMOptions(), i);
        }

        public BidirectionalSequenceLSTMOptions get(BidirectionalSequenceLSTMOptions bidirectionalSequenceLSTMOptions, int i) {
            return bidirectionalSequenceLSTMOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(5, z, false);
    }

    public static void addCellClip(vr5 vr5Var, float f) {
        vr5Var.addFloat(1, f, 0.0d);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addMergeOutputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(3, z, false);
    }

    public static void addProjClip(vr5 vr5Var, float f) {
        vr5Var.addFloat(2, f, 0.0d);
    }

    public static void addTimeMajor(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(4, z, true);
    }

    public static int createBidirectionalSequenceLSTMOptions(vr5 vr5Var, byte b, float f, float f2, boolean z, boolean z2, boolean z3) {
        vr5Var.startTable(6);
        addProjClip(vr5Var, f2);
        addCellClip(vr5Var, f);
        addAsymmetricQuantizeInputs(vr5Var, z3);
        addTimeMajor(vr5Var, z2);
        addMergeOutputs(vr5Var, z);
        addFusedActivationFunction(vr5Var, b);
        return endBidirectionalSequenceLSTMOptions(vr5Var);
    }

    public static int endBidirectionalSequenceLSTMOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BidirectionalSequenceLSTMOptions getRootAsBidirectionalSequenceLSTMOptions(ByteBuffer byteBuffer) {
        return getRootAsBidirectionalSequenceLSTMOptions(byteBuffer, new BidirectionalSequenceLSTMOptions());
    }

    public static int pack(vr5 vr5Var, BidirectionalSequenceLSTMOptionsT bidirectionalSequenceLSTMOptionsT) {
        if (bidirectionalSequenceLSTMOptionsT == null) {
            return 0;
        }
        return createBidirectionalSequenceLSTMOptions(vr5Var, bidirectionalSequenceLSTMOptionsT.getFusedActivationFunction(), bidirectionalSequenceLSTMOptionsT.getCellClip(), bidirectionalSequenceLSTMOptionsT.getProjClip(), bidirectionalSequenceLSTMOptionsT.getMergeOutputs(), bidirectionalSequenceLSTMOptionsT.getTimeMajor(), bidirectionalSequenceLSTMOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startBidirectionalSequenceLSTMOptions(vr5 vr5Var) {
        vr5Var.startTable(6);
    }

    public BidirectionalSequenceLSTMOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(14);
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

    public boolean mergeOutputs() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public float projClip() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public boolean timeMajor() {
        int i__offset = __offset(12);
        return i__offset == 0 || this.bb.get(i__offset + this.bb_pos) != 0;
    }

    public BidirectionalSequenceLSTMOptionsT unpack() {
        BidirectionalSequenceLSTMOptionsT bidirectionalSequenceLSTMOptionsT = new BidirectionalSequenceLSTMOptionsT();
        unpackTo(bidirectionalSequenceLSTMOptionsT);
        return bidirectionalSequenceLSTMOptionsT;
    }

    public void unpackTo(BidirectionalSequenceLSTMOptionsT bidirectionalSequenceLSTMOptionsT) {
        bidirectionalSequenceLSTMOptionsT.setFusedActivationFunction(fusedActivationFunction());
        bidirectionalSequenceLSTMOptionsT.setCellClip(cellClip());
        bidirectionalSequenceLSTMOptionsT.setProjClip(projClip());
        bidirectionalSequenceLSTMOptionsT.setMergeOutputs(mergeOutputs());
        bidirectionalSequenceLSTMOptionsT.setTimeMajor(timeMajor());
        bidirectionalSequenceLSTMOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static BidirectionalSequenceLSTMOptions getRootAsBidirectionalSequenceLSTMOptions(ByteBuffer byteBuffer, BidirectionalSequenceLSTMOptions bidirectionalSequenceLSTMOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bidirectionalSequenceLSTMOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
