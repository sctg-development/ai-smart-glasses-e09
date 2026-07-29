package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class MulOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public MulOptions get(int i) {
            return get(new MulOptions(), i);
        }

        public MulOptions get(MulOptions mulOptions, int i) {
            return mulOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createMulOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addFusedActivationFunction(vr5Var, b);
        return endMulOptions(vr5Var);
    }

    public static int endMulOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static MulOptions getRootAsMulOptions(ByteBuffer byteBuffer) {
        return getRootAsMulOptions(byteBuffer, new MulOptions());
    }

    public static int pack(vr5 vr5Var, MulOptionsT mulOptionsT) {
        if (mulOptionsT == null) {
            return 0;
        }
        return createMulOptions(vr5Var, mulOptionsT.getFusedActivationFunction());
    }

    public static void startMulOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public MulOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public MulOptionsT unpack() {
        MulOptionsT mulOptionsT = new MulOptionsT();
        unpackTo(mulOptionsT);
        return mulOptionsT;
    }

    public void unpackTo(MulOptionsT mulOptionsT) {
        mulOptionsT.setFusedActivationFunction(fusedActivationFunction());
    }

    public static MulOptions getRootAsMulOptions(ByteBuffer byteBuffer, MulOptions mulOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return mulOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
