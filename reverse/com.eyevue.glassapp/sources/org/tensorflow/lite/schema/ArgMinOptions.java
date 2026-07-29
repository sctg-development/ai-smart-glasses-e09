package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ArgMinOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ArgMinOptions get(int i) {
            return get(new ArgMinOptions(), i);
        }

        public ArgMinOptions get(ArgMinOptions argMinOptions, int i) {
            return argMinOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addOutputType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createArgMinOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addOutputType(vr5Var, b);
        return endArgMinOptions(vr5Var);
    }

    public static int endArgMinOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ArgMinOptions getRootAsArgMinOptions(ByteBuffer byteBuffer) {
        return getRootAsArgMinOptions(byteBuffer, new ArgMinOptions());
    }

    public static int pack(vr5 vr5Var, ArgMinOptionsT argMinOptionsT) {
        if (argMinOptionsT == null) {
            return 0;
        }
        return createArgMinOptions(vr5Var, argMinOptionsT.getOutputType());
    }

    public static void startArgMinOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public ArgMinOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte outputType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ArgMinOptionsT unpack() {
        ArgMinOptionsT argMinOptionsT = new ArgMinOptionsT();
        unpackTo(argMinOptionsT);
        return argMinOptionsT;
    }

    public void unpackTo(ArgMinOptionsT argMinOptionsT) {
        argMinOptionsT.setOutputType(outputType());
    }

    public static ArgMinOptions getRootAsArgMinOptions(ByteBuffer byteBuffer, ArgMinOptions argMinOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return argMinOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
