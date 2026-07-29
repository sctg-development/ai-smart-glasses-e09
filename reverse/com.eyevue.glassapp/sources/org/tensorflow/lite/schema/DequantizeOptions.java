package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DequantizeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DequantizeOptions get(int i) {
            return get(new DequantizeOptions(), i);
        }

        public DequantizeOptions get(DequantizeOptions dequantizeOptions, int i) {
            return dequantizeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endDequantizeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DequantizeOptions getRootAsDequantizeOptions(ByteBuffer byteBuffer) {
        return getRootAsDequantizeOptions(byteBuffer, new DequantizeOptions());
    }

    public static int pack(vr5 vr5Var, DequantizeOptionsT dequantizeOptionsT) {
        if (dequantizeOptionsT == null) {
            return 0;
        }
        startDequantizeOptions(vr5Var);
        return endDequantizeOptions(vr5Var);
    }

    public static void startDequantizeOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public DequantizeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public DequantizeOptionsT unpack() {
        DequantizeOptionsT dequantizeOptionsT = new DequantizeOptionsT();
        unpackTo(dequantizeOptionsT);
        return dequantizeOptionsT;
    }

    public void unpackTo(DequantizeOptionsT dequantizeOptionsT) {
    }

    public static DequantizeOptions getRootAsDequantizeOptions(ByteBuffer byteBuffer, DequantizeOptions dequantizeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return dequantizeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
