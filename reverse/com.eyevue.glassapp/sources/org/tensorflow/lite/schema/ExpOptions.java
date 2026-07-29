package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ExpOptions get(int i) {
            return get(new ExpOptions(), i);
        }

        public ExpOptions get(ExpOptions expOptions, int i) {
            return expOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endExpOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ExpOptions getRootAsExpOptions(ByteBuffer byteBuffer) {
        return getRootAsExpOptions(byteBuffer, new ExpOptions());
    }

    public static int pack(vr5 vr5Var, ExpOptionsT expOptionsT) {
        if (expOptionsT == null) {
            return 0;
        }
        startExpOptions(vr5Var);
        return endExpOptions(vr5Var);
    }

    public static void startExpOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ExpOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ExpOptionsT unpack() {
        ExpOptionsT expOptionsT = new ExpOptionsT();
        unpackTo(expOptionsT);
        return expOptionsT;
    }

    public void unpackTo(ExpOptionsT expOptionsT) {
    }

    public static ExpOptions getRootAsExpOptions(ByteBuffer byteBuffer, ExpOptions expOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return expOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
