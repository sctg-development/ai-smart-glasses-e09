package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LessOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LessOptions get(int i) {
            return get(new LessOptions(), i);
        }

        public LessOptions get(LessOptions lessOptions, int i) {
            return lessOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endLessOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LessOptions getRootAsLessOptions(ByteBuffer byteBuffer) {
        return getRootAsLessOptions(byteBuffer, new LessOptions());
    }

    public static int pack(vr5 vr5Var, LessOptionsT lessOptionsT) {
        if (lessOptionsT == null) {
            return 0;
        }
        startLessOptions(vr5Var);
        return endLessOptions(vr5Var);
    }

    public static void startLessOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public LessOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public LessOptionsT unpack() {
        LessOptionsT lessOptionsT = new LessOptionsT();
        unpackTo(lessOptionsT);
        return lessOptionsT;
    }

    public void unpackTo(LessOptionsT lessOptionsT) {
    }

    public static LessOptions getRootAsLessOptions(ByteBuffer byteBuffer, LessOptions lessOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return lessOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
