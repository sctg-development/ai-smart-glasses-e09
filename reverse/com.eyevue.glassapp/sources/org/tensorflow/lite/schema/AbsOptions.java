package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class AbsOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AbsOptions get(int i) {
            return get(new AbsOptions(), i);
        }

        public AbsOptions get(AbsOptions absOptions, int i) {
            return absOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endAbsOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static AbsOptions getRootAsAbsOptions(ByteBuffer byteBuffer) {
        return getRootAsAbsOptions(byteBuffer, new AbsOptions());
    }

    public static int pack(vr5 vr5Var, AbsOptionsT absOptionsT) {
        if (absOptionsT == null) {
            return 0;
        }
        startAbsOptions(vr5Var);
        return endAbsOptions(vr5Var);
    }

    public static void startAbsOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public AbsOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public AbsOptionsT unpack() {
        AbsOptionsT absOptionsT = new AbsOptionsT();
        unpackTo(absOptionsT);
        return absOptionsT;
    }

    public void unpackTo(AbsOptionsT absOptionsT) {
    }

    public static AbsOptions getRootAsAbsOptions(ByteBuffer byteBuffer, AbsOptions absOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return absOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
