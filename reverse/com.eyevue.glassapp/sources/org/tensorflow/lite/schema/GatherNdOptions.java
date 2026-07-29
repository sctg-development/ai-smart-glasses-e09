package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class GatherNdOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public GatherNdOptions get(int i) {
            return get(new GatherNdOptions(), i);
        }

        public GatherNdOptions get(GatherNdOptions gatherNdOptions, int i) {
            return gatherNdOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endGatherNdOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static GatherNdOptions getRootAsGatherNdOptions(ByteBuffer byteBuffer) {
        return getRootAsGatherNdOptions(byteBuffer, new GatherNdOptions());
    }

    public static int pack(vr5 vr5Var, GatherNdOptionsT gatherNdOptionsT) {
        if (gatherNdOptionsT == null) {
            return 0;
        }
        startGatherNdOptions(vr5Var);
        return endGatherNdOptions(vr5Var);
    }

    public static void startGatherNdOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public GatherNdOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public GatherNdOptionsT unpack() {
        GatherNdOptionsT gatherNdOptionsT = new GatherNdOptionsT();
        unpackTo(gatherNdOptionsT);
        return gatherNdOptionsT;
    }

    public void unpackTo(GatherNdOptionsT gatherNdOptionsT) {
    }

    public static GatherNdOptions getRootAsGatherNdOptions(ByteBuffer byteBuffer, GatherNdOptions gatherNdOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return gatherNdOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
