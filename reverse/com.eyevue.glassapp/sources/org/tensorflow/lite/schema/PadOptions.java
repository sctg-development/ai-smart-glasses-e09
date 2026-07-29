package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class PadOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public PadOptions get(int i) {
            return get(new PadOptions(), i);
        }

        public PadOptions get(PadOptions padOptions, int i) {
            return padOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endPadOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static PadOptions getRootAsPadOptions(ByteBuffer byteBuffer) {
        return getRootAsPadOptions(byteBuffer, new PadOptions());
    }

    public static int pack(vr5 vr5Var, PadOptionsT padOptionsT) {
        if (padOptionsT == null) {
            return 0;
        }
        startPadOptions(vr5Var);
        return endPadOptions(vr5Var);
    }

    public static void startPadOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public PadOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public PadOptionsT unpack() {
        PadOptionsT padOptionsT = new PadOptionsT();
        unpackTo(padOptionsT);
        return padOptionsT;
    }

    public void unpackTo(PadOptionsT padOptionsT) {
    }

    public static PadOptions getRootAsPadOptions(ByteBuffer byteBuffer, PadOptions padOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return padOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
