package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BitcastOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BitcastOptions get(int i) {
            return get(new BitcastOptions(), i);
        }

        public BitcastOptions get(BitcastOptions bitcastOptions, int i) {
            return bitcastOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endBitcastOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BitcastOptions getRootAsBitcastOptions(ByteBuffer byteBuffer) {
        return getRootAsBitcastOptions(byteBuffer, new BitcastOptions());
    }

    public static int pack(vr5 vr5Var, BitcastOptionsT bitcastOptionsT) {
        if (bitcastOptionsT == null) {
            return 0;
        }
        startBitcastOptions(vr5Var);
        return endBitcastOptions(vr5Var);
    }

    public static void startBitcastOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public BitcastOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public BitcastOptionsT unpack() {
        BitcastOptionsT bitcastOptionsT = new BitcastOptionsT();
        unpackTo(bitcastOptionsT);
        return bitcastOptionsT;
    }

    public void unpackTo(BitcastOptionsT bitcastOptionsT) {
    }

    public static BitcastOptions getRootAsBitcastOptions(ByteBuffer byteBuffer, BitcastOptions bitcastOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bitcastOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
