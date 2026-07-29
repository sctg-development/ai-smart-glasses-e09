package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BatchMatMulOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BatchMatMulOptions get(int i) {
            return get(new BatchMatMulOptions(), i);
        }

        public BatchMatMulOptions get(BatchMatMulOptions batchMatMulOptions, int i) {
            return batchMatMulOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAdjX(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static void addAdjY(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(1, z, false);
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static int createBatchMatMulOptions(vr5 vr5Var, boolean z, boolean z2, boolean z3) {
        vr5Var.startTable(3);
        addAsymmetricQuantizeInputs(vr5Var, z3);
        addAdjY(vr5Var, z2);
        addAdjX(vr5Var, z);
        return endBatchMatMulOptions(vr5Var);
    }

    public static int endBatchMatMulOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BatchMatMulOptions getRootAsBatchMatMulOptions(ByteBuffer byteBuffer) {
        return getRootAsBatchMatMulOptions(byteBuffer, new BatchMatMulOptions());
    }

    public static int pack(vr5 vr5Var, BatchMatMulOptionsT batchMatMulOptionsT) {
        if (batchMatMulOptionsT == null) {
            return 0;
        }
        return createBatchMatMulOptions(vr5Var, batchMatMulOptionsT.getAdjX(), batchMatMulOptionsT.getAdjY(), batchMatMulOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startBatchMatMulOptions(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public BatchMatMulOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean adjX() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean adjY() {
        int i__offset = __offset(6);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public BatchMatMulOptionsT unpack() {
        BatchMatMulOptionsT batchMatMulOptionsT = new BatchMatMulOptionsT();
        unpackTo(batchMatMulOptionsT);
        return batchMatMulOptionsT;
    }

    public void unpackTo(BatchMatMulOptionsT batchMatMulOptionsT) {
        batchMatMulOptionsT.setAdjX(adjX());
        batchMatMulOptionsT.setAdjY(adjY());
        batchMatMulOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static BatchMatMulOptions getRootAsBatchMatMulOptions(ByteBuffer byteBuffer, BatchMatMulOptions batchMatMulOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return batchMatMulOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
