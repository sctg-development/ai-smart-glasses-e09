package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class QuantizeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public QuantizeOptions get(int i) {
            return get(new QuantizeOptions(), i);
        }

        public QuantizeOptions get(QuantizeOptions quantizeOptions, int i) {
            return quantizeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endQuantizeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static QuantizeOptions getRootAsQuantizeOptions(ByteBuffer byteBuffer) {
        return getRootAsQuantizeOptions(byteBuffer, new QuantizeOptions());
    }

    public static int pack(vr5 vr5Var, QuantizeOptionsT quantizeOptionsT) {
        if (quantizeOptionsT == null) {
            return 0;
        }
        startQuantizeOptions(vr5Var);
        return endQuantizeOptions(vr5Var);
    }

    public static void startQuantizeOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public QuantizeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public QuantizeOptionsT unpack() {
        QuantizeOptionsT quantizeOptionsT = new QuantizeOptionsT();
        unpackTo(quantizeOptionsT);
        return quantizeOptionsT;
    }

    public void unpackTo(QuantizeOptionsT quantizeOptionsT) {
    }

    public static QuantizeOptions getRootAsQuantizeOptions(ByteBuffer byteBuffer, QuantizeOptions quantizeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return quantizeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
