package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ReverseV2Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ReverseV2Options get(int i) {
            return get(new ReverseV2Options(), i);
        }

        public ReverseV2Options get(ReverseV2Options reverseV2Options, int i) {
            return reverseV2Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endReverseV2Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ReverseV2Options getRootAsReverseV2Options(ByteBuffer byteBuffer) {
        return getRootAsReverseV2Options(byteBuffer, new ReverseV2Options());
    }

    public static int pack(vr5 vr5Var, ReverseV2OptionsT reverseV2OptionsT) {
        if (reverseV2OptionsT == null) {
            return 0;
        }
        startReverseV2Options(vr5Var);
        return endReverseV2Options(vr5Var);
    }

    public static void startReverseV2Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ReverseV2Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ReverseV2OptionsT unpack() {
        ReverseV2OptionsT reverseV2OptionsT = new ReverseV2OptionsT();
        unpackTo(reverseV2OptionsT);
        return reverseV2OptionsT;
    }

    public void unpackTo(ReverseV2OptionsT reverseV2OptionsT) {
    }

    public static ReverseV2Options getRootAsReverseV2Options(ByteBuffer byteBuffer, ReverseV2Options reverseV2Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return reverseV2Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
