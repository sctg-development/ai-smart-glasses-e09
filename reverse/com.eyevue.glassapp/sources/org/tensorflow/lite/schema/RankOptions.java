package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class RankOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public RankOptions get(int i) {
            return get(new RankOptions(), i);
        }

        public RankOptions get(RankOptions rankOptions, int i) {
            return rankOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endRankOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static RankOptions getRootAsRankOptions(ByteBuffer byteBuffer) {
        return getRootAsRankOptions(byteBuffer, new RankOptions());
    }

    public static int pack(vr5 vr5Var, RankOptionsT rankOptionsT) {
        if (rankOptionsT == null) {
            return 0;
        }
        startRankOptions(vr5Var);
        return endRankOptions(vr5Var);
    }

    public static void startRankOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public RankOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public RankOptionsT unpack() {
        RankOptionsT rankOptionsT = new RankOptionsT();
        unpackTo(rankOptionsT);
        return rankOptionsT;
    }

    public void unpackTo(RankOptionsT rankOptionsT) {
    }

    public static RankOptions getRootAsRankOptions(ByteBuffer byteBuffer, RankOptions rankOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return rankOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
