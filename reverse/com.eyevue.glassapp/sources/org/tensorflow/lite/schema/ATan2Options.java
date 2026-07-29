package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ATan2Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ATan2Options get(int i) {
            return get(new ATan2Options(), i);
        }

        public ATan2Options get(ATan2Options aTan2Options, int i) {
            return aTan2Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endATan2Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ATan2Options getRootAsATan2Options(ByteBuffer byteBuffer) {
        return getRootAsATan2Options(byteBuffer, new ATan2Options());
    }

    public static int pack(vr5 vr5Var, ATan2OptionsT aTan2OptionsT) {
        if (aTan2OptionsT == null) {
            return 0;
        }
        startATan2Options(vr5Var);
        return endATan2Options(vr5Var);
    }

    public static void startATan2Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ATan2Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ATan2OptionsT unpack() {
        ATan2OptionsT aTan2OptionsT = new ATan2OptionsT();
        unpackTo(aTan2OptionsT);
        return aTan2OptionsT;
    }

    public void unpackTo(ATan2OptionsT aTan2OptionsT) {
    }

    public static ATan2Options getRootAsATan2Options(ByteBuffer byteBuffer, ATan2Options aTan2Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return aTan2Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
