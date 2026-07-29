package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class GreaterOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public GreaterOptions get(int i) {
            return get(new GreaterOptions(), i);
        }

        public GreaterOptions get(GreaterOptions greaterOptions, int i) {
            return greaterOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endGreaterOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static GreaterOptions getRootAsGreaterOptions(ByteBuffer byteBuffer) {
        return getRootAsGreaterOptions(byteBuffer, new GreaterOptions());
    }

    public static int pack(vr5 vr5Var, GreaterOptionsT greaterOptionsT) {
        if (greaterOptionsT == null) {
            return 0;
        }
        startGreaterOptions(vr5Var);
        return endGreaterOptions(vr5Var);
    }

    public static void startGreaterOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public GreaterOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public GreaterOptionsT unpack() {
        GreaterOptionsT greaterOptionsT = new GreaterOptionsT();
        unpackTo(greaterOptionsT);
        return greaterOptionsT;
    }

    public void unpackTo(GreaterOptionsT greaterOptionsT) {
    }

    public static GreaterOptions getRootAsGreaterOptions(ByteBuffer byteBuffer, GreaterOptions greaterOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return greaterOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
