package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CosOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CosOptions get(int i) {
            return get(new CosOptions(), i);
        }

        public CosOptions get(CosOptions cosOptions, int i) {
            return cosOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endCosOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CosOptions getRootAsCosOptions(ByteBuffer byteBuffer) {
        return getRootAsCosOptions(byteBuffer, new CosOptions());
    }

    public static int pack(vr5 vr5Var, CosOptionsT cosOptionsT) {
        if (cosOptionsT == null) {
            return 0;
        }
        startCosOptions(vr5Var);
        return endCosOptions(vr5Var);
    }

    public static void startCosOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public CosOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public CosOptionsT unpack() {
        CosOptionsT cosOptionsT = new CosOptionsT();
        unpackTo(cosOptionsT);
        return cosOptionsT;
    }

    public void unpackTo(CosOptionsT cosOptionsT) {
    }

    public static CosOptions getRootAsCosOptions(ByteBuffer byteBuffer, CosOptions cosOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return cosOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
