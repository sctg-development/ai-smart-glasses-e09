package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class PowOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public PowOptions get(int i) {
            return get(new PowOptions(), i);
        }

        public PowOptions get(PowOptions powOptions, int i) {
            return powOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endPowOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static PowOptions getRootAsPowOptions(ByteBuffer byteBuffer) {
        return getRootAsPowOptions(byteBuffer, new PowOptions());
    }

    public static int pack(vr5 vr5Var, PowOptionsT powOptionsT) {
        if (powOptionsT == null) {
            return 0;
        }
        startPowOptions(vr5Var);
        return endPowOptions(vr5Var);
    }

    public static void startPowOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public PowOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public PowOptionsT unpack() {
        PowOptionsT powOptionsT = new PowOptionsT();
        unpackTo(powOptionsT);
        return powOptionsT;
    }

    public void unpackTo(PowOptionsT powOptionsT) {
    }

    public static PowOptions getRootAsPowOptions(ByteBuffer byteBuffer, PowOptions powOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return powOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
