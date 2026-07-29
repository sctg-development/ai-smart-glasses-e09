package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ArgMaxOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ArgMaxOptions get(int i) {
            return get(new ArgMaxOptions(), i);
        }

        public ArgMaxOptions get(ArgMaxOptions argMaxOptions, int i) {
            return argMaxOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addOutputType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createArgMaxOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addOutputType(vr5Var, b);
        return endArgMaxOptions(vr5Var);
    }

    public static int endArgMaxOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ArgMaxOptions getRootAsArgMaxOptions(ByteBuffer byteBuffer) {
        return getRootAsArgMaxOptions(byteBuffer, new ArgMaxOptions());
    }

    public static int pack(vr5 vr5Var, ArgMaxOptionsT argMaxOptionsT) {
        if (argMaxOptionsT == null) {
            return 0;
        }
        return createArgMaxOptions(vr5Var, argMaxOptionsT.getOutputType());
    }

    public static void startArgMaxOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public ArgMaxOptions __assign(int i, ByteBuffer byteBuffer) {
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

    public ArgMaxOptionsT unpack() {
        ArgMaxOptionsT argMaxOptionsT = new ArgMaxOptionsT();
        unpackTo(argMaxOptionsT);
        return argMaxOptionsT;
    }

    public void unpackTo(ArgMaxOptionsT argMaxOptionsT) {
        argMaxOptionsT.setOutputType(outputType());
    }

    public static ArgMaxOptions getRootAsArgMaxOptions(ByteBuffer byteBuffer, ArgMaxOptions argMaxOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return argMaxOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
