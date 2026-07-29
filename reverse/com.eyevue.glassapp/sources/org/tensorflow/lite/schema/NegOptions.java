package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class NegOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public NegOptions get(int i) {
            return get(new NegOptions(), i);
        }

        public NegOptions get(NegOptions negOptions, int i) {
            return negOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endNegOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static NegOptions getRootAsNegOptions(ByteBuffer byteBuffer) {
        return getRootAsNegOptions(byteBuffer, new NegOptions());
    }

    public static int pack(vr5 vr5Var, NegOptionsT negOptionsT) {
        if (negOptionsT == null) {
            return 0;
        }
        startNegOptions(vr5Var);
        return endNegOptions(vr5Var);
    }

    public static void startNegOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public NegOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public NegOptionsT unpack() {
        NegOptionsT negOptionsT = new NegOptionsT();
        unpackTo(negOptionsT);
        return negOptionsT;
    }

    public void unpackTo(NegOptionsT negOptionsT) {
    }

    public static NegOptions getRootAsNegOptions(ByteBuffer byteBuffer, NegOptions negOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return negOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
