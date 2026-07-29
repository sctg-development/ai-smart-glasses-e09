package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class OneHotOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public OneHotOptions get(int i) {
            return get(new OneHotOptions(), i);
        }

        public OneHotOptions get(OneHotOptions oneHotOptions, int i) {
            return oneHotOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAxis(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createOneHotOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addAxis(vr5Var, i);
        return endOneHotOptions(vr5Var);
    }

    public static int endOneHotOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static OneHotOptions getRootAsOneHotOptions(ByteBuffer byteBuffer) {
        return getRootAsOneHotOptions(byteBuffer, new OneHotOptions());
    }

    public static int pack(vr5 vr5Var, OneHotOptionsT oneHotOptionsT) {
        if (oneHotOptionsT == null) {
            return 0;
        }
        return createOneHotOptions(vr5Var, oneHotOptionsT.getAxis());
    }

    public static void startOneHotOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public OneHotOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int axis() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public OneHotOptionsT unpack() {
        OneHotOptionsT oneHotOptionsT = new OneHotOptionsT();
        unpackTo(oneHotOptionsT);
        return oneHotOptionsT;
    }

    public void unpackTo(OneHotOptionsT oneHotOptionsT) {
        oneHotOptionsT.setAxis(axis());
    }

    public static OneHotOptions getRootAsOneHotOptions(ByteBuffer byteBuffer, OneHotOptions oneHotOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return oneHotOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
