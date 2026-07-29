package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BitwiseXorOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BitwiseXorOptions get(int i) {
            return get(new BitwiseXorOptions(), i);
        }

        public BitwiseXorOptions get(BitwiseXorOptions bitwiseXorOptions, int i) {
            return bitwiseXorOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endBitwiseXorOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BitwiseXorOptions getRootAsBitwiseXorOptions(ByteBuffer byteBuffer) {
        return getRootAsBitwiseXorOptions(byteBuffer, new BitwiseXorOptions());
    }

    public static int pack(vr5 vr5Var, BitwiseXorOptionsT bitwiseXorOptionsT) {
        if (bitwiseXorOptionsT == null) {
            return 0;
        }
        startBitwiseXorOptions(vr5Var);
        return endBitwiseXorOptions(vr5Var);
    }

    public static void startBitwiseXorOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public BitwiseXorOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public BitwiseXorOptionsT unpack() {
        BitwiseXorOptionsT bitwiseXorOptionsT = new BitwiseXorOptionsT();
        unpackTo(bitwiseXorOptionsT);
        return bitwiseXorOptionsT;
    }

    public void unpackTo(BitwiseXorOptionsT bitwiseXorOptionsT) {
    }

    public static BitwiseXorOptions getRootAsBitwiseXorOptions(ByteBuffer byteBuffer, BitwiseXorOptions bitwiseXorOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bitwiseXorOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
