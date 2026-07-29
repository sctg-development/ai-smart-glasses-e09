package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BatchToSpaceNDOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BatchToSpaceNDOptions get(int i) {
            return get(new BatchToSpaceNDOptions(), i);
        }

        public BatchToSpaceNDOptions get(BatchToSpaceNDOptions batchToSpaceNDOptions, int i) {
            return batchToSpaceNDOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endBatchToSpaceNDOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BatchToSpaceNDOptions getRootAsBatchToSpaceNDOptions(ByteBuffer byteBuffer) {
        return getRootAsBatchToSpaceNDOptions(byteBuffer, new BatchToSpaceNDOptions());
    }

    public static int pack(vr5 vr5Var, BatchToSpaceNDOptionsT batchToSpaceNDOptionsT) {
        if (batchToSpaceNDOptionsT == null) {
            return 0;
        }
        startBatchToSpaceNDOptions(vr5Var);
        return endBatchToSpaceNDOptions(vr5Var);
    }

    public static void startBatchToSpaceNDOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public BatchToSpaceNDOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public BatchToSpaceNDOptionsT unpack() {
        BatchToSpaceNDOptionsT batchToSpaceNDOptionsT = new BatchToSpaceNDOptionsT();
        unpackTo(batchToSpaceNDOptionsT);
        return batchToSpaceNDOptionsT;
    }

    public void unpackTo(BatchToSpaceNDOptionsT batchToSpaceNDOptionsT) {
    }

    public static BatchToSpaceNDOptions getRootAsBatchToSpaceNDOptions(ByteBuffer byteBuffer, BatchToSpaceNDOptions batchToSpaceNDOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return batchToSpaceNDOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
