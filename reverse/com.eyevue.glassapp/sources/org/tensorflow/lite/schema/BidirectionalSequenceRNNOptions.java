package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BidirectionalSequenceRNNOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BidirectionalSequenceRNNOptions get(int i) {
            return get(new BidirectionalSequenceRNNOptions(), i);
        }

        public BidirectionalSequenceRNNOptions get(BidirectionalSequenceRNNOptions bidirectionalSequenceRNNOptions, int i) {
            return bidirectionalSequenceRNNOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(3, z, false);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static void addMergeOutputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addTimeMajor(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static int createBidirectionalSequenceRNNOptions(vr5 vr5Var, boolean z, byte b, boolean z2, boolean z3) {
        vr5Var.startTable(4);
        addAsymmetricQuantizeInputs(vr5Var, z3);
        addMergeOutputs(vr5Var, z2);
        addFusedActivationFunction(vr5Var, b);
        addTimeMajor(vr5Var, z);
        return endBidirectionalSequenceRNNOptions(vr5Var);
    }

    public static int endBidirectionalSequenceRNNOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BidirectionalSequenceRNNOptions getRootAsBidirectionalSequenceRNNOptions(ByteBuffer byteBuffer) {
        return getRootAsBidirectionalSequenceRNNOptions(byteBuffer, new BidirectionalSequenceRNNOptions());
    }

    public static int pack(vr5 vr5Var, BidirectionalSequenceRNNOptionsT bidirectionalSequenceRNNOptionsT) {
        if (bidirectionalSequenceRNNOptionsT == null) {
            return 0;
        }
        return createBidirectionalSequenceRNNOptions(vr5Var, bidirectionalSequenceRNNOptionsT.getTimeMajor(), bidirectionalSequenceRNNOptionsT.getFusedActivationFunction(), bidirectionalSequenceRNNOptionsT.getMergeOutputs(), bidirectionalSequenceRNNOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startBidirectionalSequenceRNNOptions(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public BidirectionalSequenceRNNOptions __assign(int i, ByteBuffer byteBuffer) {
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
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public boolean mergeOutputs() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean timeMajor() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public BidirectionalSequenceRNNOptionsT unpack() {
        BidirectionalSequenceRNNOptionsT bidirectionalSequenceRNNOptionsT = new BidirectionalSequenceRNNOptionsT();
        unpackTo(bidirectionalSequenceRNNOptionsT);
        return bidirectionalSequenceRNNOptionsT;
    }

    public void unpackTo(BidirectionalSequenceRNNOptionsT bidirectionalSequenceRNNOptionsT) {
        bidirectionalSequenceRNNOptionsT.setTimeMajor(timeMajor());
        bidirectionalSequenceRNNOptionsT.setFusedActivationFunction(fusedActivationFunction());
        bidirectionalSequenceRNNOptionsT.setMergeOutputs(mergeOutputs());
        bidirectionalSequenceRNNOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static BidirectionalSequenceRNNOptions getRootAsBidirectionalSequenceRNNOptions(ByteBuffer byteBuffer, BidirectionalSequenceRNNOptions bidirectionalSequenceRNNOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bidirectionalSequenceRNNOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
