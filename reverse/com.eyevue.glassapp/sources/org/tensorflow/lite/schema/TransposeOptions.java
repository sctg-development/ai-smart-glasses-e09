package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TransposeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TransposeOptions get(int i) {
            return get(new TransposeOptions(), i);
        }

        public TransposeOptions get(TransposeOptions transposeOptions, int i) {
            return transposeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endTransposeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TransposeOptions getRootAsTransposeOptions(ByteBuffer byteBuffer) {
        return getRootAsTransposeOptions(byteBuffer, new TransposeOptions());
    }

    public static int pack(vr5 vr5Var, TransposeOptionsT transposeOptionsT) {
        if (transposeOptionsT == null) {
            return 0;
        }
        startTransposeOptions(vr5Var);
        return endTransposeOptions(vr5Var);
    }

    public static void startTransposeOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public TransposeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public TransposeOptionsT unpack() {
        TransposeOptionsT transposeOptionsT = new TransposeOptionsT();
        unpackTo(transposeOptionsT);
        return transposeOptionsT;
    }

    public void unpackTo(TransposeOptionsT transposeOptionsT) {
    }

    public static TransposeOptions getRootAsTransposeOptions(ByteBuffer byteBuffer, TransposeOptions transposeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return transposeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
