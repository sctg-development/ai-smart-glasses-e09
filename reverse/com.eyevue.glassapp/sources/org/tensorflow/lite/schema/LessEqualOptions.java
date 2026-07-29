package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LessEqualOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LessEqualOptions get(int i) {
            return get(new LessEqualOptions(), i);
        }

        public LessEqualOptions get(LessEqualOptions lessEqualOptions, int i) {
            return lessEqualOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endLessEqualOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LessEqualOptions getRootAsLessEqualOptions(ByteBuffer byteBuffer) {
        return getRootAsLessEqualOptions(byteBuffer, new LessEqualOptions());
    }

    public static int pack(vr5 vr5Var, LessEqualOptionsT lessEqualOptionsT) {
        if (lessEqualOptionsT == null) {
            return 0;
        }
        startLessEqualOptions(vr5Var);
        return endLessEqualOptions(vr5Var);
    }

    public static void startLessEqualOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public LessEqualOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public LessEqualOptionsT unpack() {
        LessEqualOptionsT lessEqualOptionsT = new LessEqualOptionsT();
        unpackTo(lessEqualOptionsT);
        return lessEqualOptionsT;
    }

    public void unpackTo(LessEqualOptionsT lessEqualOptionsT) {
    }

    public static LessEqualOptions getRootAsLessEqualOptions(ByteBuffer byteBuffer, LessEqualOptions lessEqualOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return lessEqualOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
