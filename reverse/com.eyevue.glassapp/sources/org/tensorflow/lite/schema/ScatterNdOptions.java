package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ScatterNdOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ScatterNdOptions get(int i) {
            return get(new ScatterNdOptions(), i);
        }

        public ScatterNdOptions get(ScatterNdOptions scatterNdOptions, int i) {
            return scatterNdOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endScatterNdOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ScatterNdOptions getRootAsScatterNdOptions(ByteBuffer byteBuffer) {
        return getRootAsScatterNdOptions(byteBuffer, new ScatterNdOptions());
    }

    public static int pack(vr5 vr5Var, ScatterNdOptionsT scatterNdOptionsT) {
        if (scatterNdOptionsT == null) {
            return 0;
        }
        startScatterNdOptions(vr5Var);
        return endScatterNdOptions(vr5Var);
    }

    public static void startScatterNdOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ScatterNdOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ScatterNdOptionsT unpack() {
        ScatterNdOptionsT scatterNdOptionsT = new ScatterNdOptionsT();
        unpackTo(scatterNdOptionsT);
        return scatterNdOptionsT;
    }

    public void unpackTo(ScatterNdOptionsT scatterNdOptionsT) {
    }

    public static ScatterNdOptions getRootAsScatterNdOptions(ByteBuffer byteBuffer, ScatterNdOptions scatterNdOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return scatterNdOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
