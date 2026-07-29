package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ReverseSequenceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ReverseSequenceOptions get(int i) {
            return get(new ReverseSequenceOptions(), i);
        }

        public ReverseSequenceOptions get(ReverseSequenceOptions reverseSequenceOptions, int i) {
            return reverseSequenceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBatchDim(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addSeqDim(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createReverseSequenceOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addBatchDim(vr5Var, i2);
        addSeqDim(vr5Var, i);
        return endReverseSequenceOptions(vr5Var);
    }

    public static int endReverseSequenceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ReverseSequenceOptions getRootAsReverseSequenceOptions(ByteBuffer byteBuffer) {
        return getRootAsReverseSequenceOptions(byteBuffer, new ReverseSequenceOptions());
    }

    public static int pack(vr5 vr5Var, ReverseSequenceOptionsT reverseSequenceOptionsT) {
        if (reverseSequenceOptionsT == null) {
            return 0;
        }
        return createReverseSequenceOptions(vr5Var, reverseSequenceOptionsT.getSeqDim(), reverseSequenceOptionsT.getBatchDim());
    }

    public static void startReverseSequenceOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ReverseSequenceOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int batchDim() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int seqDim() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public ReverseSequenceOptionsT unpack() {
        ReverseSequenceOptionsT reverseSequenceOptionsT = new ReverseSequenceOptionsT();
        unpackTo(reverseSequenceOptionsT);
        return reverseSequenceOptionsT;
    }

    public void unpackTo(ReverseSequenceOptionsT reverseSequenceOptionsT) {
        reverseSequenceOptionsT.setSeqDim(seqDim());
        reverseSequenceOptionsT.setBatchDim(batchDim());
    }

    public static ReverseSequenceOptions getRootAsReverseSequenceOptions(ByteBuffer byteBuffer, ReverseSequenceOptions reverseSequenceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return reverseSequenceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
