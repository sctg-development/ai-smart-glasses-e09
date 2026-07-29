package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TopKV2Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TopKV2Options get(int i) {
            return get(new TopKV2Options(), i);
        }

        public TopKV2Options get(TopKV2Options topKV2Options, int i) {
            return topKV2Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endTopKV2Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TopKV2Options getRootAsTopKV2Options(ByteBuffer byteBuffer) {
        return getRootAsTopKV2Options(byteBuffer, new TopKV2Options());
    }

    public static int pack(vr5 vr5Var, TopKV2OptionsT topKV2OptionsT) {
        if (topKV2OptionsT == null) {
            return 0;
        }
        startTopKV2Options(vr5Var);
        return endTopKV2Options(vr5Var);
    }

    public static void startTopKV2Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public TopKV2Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public TopKV2OptionsT unpack() {
        TopKV2OptionsT topKV2OptionsT = new TopKV2OptionsT();
        unpackTo(topKV2OptionsT);
        return topKV2OptionsT;
    }

    public void unpackTo(TopKV2OptionsT topKV2OptionsT) {
    }

    public static TopKV2Options getRootAsTopKV2Options(ByteBuffer byteBuffer, TopKV2Options topKV2Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return topKV2Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
