package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class GatherOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public GatherOptions get(int i) {
            return get(new GatherOptions(), i);
        }

        public GatherOptions get(GatherOptions gatherOptions, int i) {
            return gatherOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAxis(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static void addBatchDims(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static int createGatherOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addBatchDims(vr5Var, i2);
        addAxis(vr5Var, i);
        return endGatherOptions(vr5Var);
    }

    public static int endGatherOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static GatherOptions getRootAsGatherOptions(ByteBuffer byteBuffer) {
        return getRootAsGatherOptions(byteBuffer, new GatherOptions());
    }

    public static int pack(vr5 vr5Var, GatherOptionsT gatherOptionsT) {
        if (gatherOptionsT == null) {
            return 0;
        }
        return createGatherOptions(vr5Var, gatherOptionsT.getAxis(), gatherOptionsT.getBatchDims());
    }

    public static void startGatherOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public GatherOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int axis() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int batchDims() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public GatherOptionsT unpack() {
        GatherOptionsT gatherOptionsT = new GatherOptionsT();
        unpackTo(gatherOptionsT);
        return gatherOptionsT;
    }

    public void unpackTo(GatherOptionsT gatherOptionsT) {
        gatherOptionsT.setAxis(axis());
        gatherOptionsT.setBatchDims(batchDims());
    }

    public static GatherOptions getRootAsGatherOptions(ByteBuffer byteBuffer, GatherOptions gatherOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return gatherOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
