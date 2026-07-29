package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SequenceRNNOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SequenceRNNOptions get(int i) {
            return get(new SequenceRNNOptions(), i);
        }

        public SequenceRNNOptions get(SequenceRNNOptions sequenceRNNOptions, int i) {
            return sequenceRNNOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static void addTimeMajor(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static int createSequenceRNNOptions(vr5 vr5Var, boolean z, byte b, boolean z2) {
        vr5Var.startTable(3);
        addAsymmetricQuantizeInputs(vr5Var, z2);
        addFusedActivationFunction(vr5Var, b);
        addTimeMajor(vr5Var, z);
        return endSequenceRNNOptions(vr5Var);
    }

    public static int endSequenceRNNOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SequenceRNNOptions getRootAsSequenceRNNOptions(ByteBuffer byteBuffer) {
        return getRootAsSequenceRNNOptions(byteBuffer, new SequenceRNNOptions());
    }

    public static int pack(vr5 vr5Var, SequenceRNNOptionsT sequenceRNNOptionsT) {
        if (sequenceRNNOptionsT == null) {
            return 0;
        }
        return createSequenceRNNOptions(vr5Var, sequenceRNNOptionsT.getTimeMajor(), sequenceRNNOptionsT.getFusedActivationFunction(), sequenceRNNOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startSequenceRNNOptions(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public SequenceRNNOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public boolean timeMajor() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public SequenceRNNOptionsT unpack() {
        SequenceRNNOptionsT sequenceRNNOptionsT = new SequenceRNNOptionsT();
        unpackTo(sequenceRNNOptionsT);
        return sequenceRNNOptionsT;
    }

    public void unpackTo(SequenceRNNOptionsT sequenceRNNOptionsT) {
        sequenceRNNOptionsT.setTimeMajor(timeMajor());
        sequenceRNNOptionsT.setFusedActivationFunction(fusedActivationFunction());
        sequenceRNNOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static SequenceRNNOptions getRootAsSequenceRNNOptions(ByteBuffer byteBuffer, SequenceRNNOptions sequenceRNNOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return sequenceRNNOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
