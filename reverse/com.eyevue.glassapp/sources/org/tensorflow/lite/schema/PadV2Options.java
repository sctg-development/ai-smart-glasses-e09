package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class PadV2Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public PadV2Options get(int i) {
            return get(new PadV2Options(), i);
        }

        public PadV2Options get(PadV2Options padV2Options, int i) {
            return padV2Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endPadV2Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static PadV2Options getRootAsPadV2Options(ByteBuffer byteBuffer) {
        return getRootAsPadV2Options(byteBuffer, new PadV2Options());
    }

    public static int pack(vr5 vr5Var, PadV2OptionsT padV2OptionsT) {
        if (padV2OptionsT == null) {
            return 0;
        }
        startPadV2Options(vr5Var);
        return endPadV2Options(vr5Var);
    }

    public static void startPadV2Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public PadV2Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public PadV2OptionsT unpack() {
        PadV2OptionsT padV2OptionsT = new PadV2OptionsT();
        unpackTo(padV2OptionsT);
        return padV2OptionsT;
    }

    public void unpackTo(PadV2OptionsT padV2OptionsT) {
    }

    public static PadV2Options getRootAsPadV2Options(ByteBuffer byteBuffer, PadV2Options padV2Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return padV2Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
