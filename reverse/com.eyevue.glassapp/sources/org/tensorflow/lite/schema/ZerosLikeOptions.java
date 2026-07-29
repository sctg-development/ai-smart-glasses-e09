package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ZerosLikeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ZerosLikeOptions get(int i) {
            return get(new ZerosLikeOptions(), i);
        }

        public ZerosLikeOptions get(ZerosLikeOptions zerosLikeOptions, int i) {
            return zerosLikeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endZerosLikeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ZerosLikeOptions getRootAsZerosLikeOptions(ByteBuffer byteBuffer) {
        return getRootAsZerosLikeOptions(byteBuffer, new ZerosLikeOptions());
    }

    public static int pack(vr5 vr5Var, ZerosLikeOptionsT zerosLikeOptionsT) {
        if (zerosLikeOptionsT == null) {
            return 0;
        }
        startZerosLikeOptions(vr5Var);
        return endZerosLikeOptions(vr5Var);
    }

    public static void startZerosLikeOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ZerosLikeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ZerosLikeOptionsT unpack() {
        ZerosLikeOptionsT zerosLikeOptionsT = new ZerosLikeOptionsT();
        unpackTo(zerosLikeOptionsT);
        return zerosLikeOptionsT;
    }

    public void unpackTo(ZerosLikeOptionsT zerosLikeOptionsT) {
    }

    public static ZerosLikeOptions getRootAsZerosLikeOptions(ByteBuffer byteBuffer, ZerosLikeOptions zerosLikeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return zerosLikeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
