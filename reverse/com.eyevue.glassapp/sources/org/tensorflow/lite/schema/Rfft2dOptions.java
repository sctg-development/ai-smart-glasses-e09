package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Rfft2dOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Rfft2dOptions get(int i) {
            return get(new Rfft2dOptions(), i);
        }

        public Rfft2dOptions get(Rfft2dOptions rfft2dOptions, int i) {
            return rfft2dOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endRfft2dOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Rfft2dOptions getRootAsRfft2dOptions(ByteBuffer byteBuffer) {
        return getRootAsRfft2dOptions(byteBuffer, new Rfft2dOptions());
    }

    public static int pack(vr5 vr5Var, Rfft2dOptionsT rfft2dOptionsT) {
        if (rfft2dOptionsT == null) {
            return 0;
        }
        startRfft2dOptions(vr5Var);
        return endRfft2dOptions(vr5Var);
    }

    public static void startRfft2dOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public Rfft2dOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public Rfft2dOptionsT unpack() {
        Rfft2dOptionsT rfft2dOptionsT = new Rfft2dOptionsT();
        unpackTo(rfft2dOptionsT);
        return rfft2dOptionsT;
    }

    public void unpackTo(Rfft2dOptionsT rfft2dOptionsT) {
    }

    public static Rfft2dOptions getRootAsRfft2dOptions(ByteBuffer byteBuffer, Rfft2dOptions rfft2dOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return rfft2dOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
