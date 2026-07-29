package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class NotEqualOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public NotEqualOptions get(int i) {
            return get(new NotEqualOptions(), i);
        }

        public NotEqualOptions get(NotEqualOptions notEqualOptions, int i) {
            return notEqualOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endNotEqualOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static NotEqualOptions getRootAsNotEqualOptions(ByteBuffer byteBuffer) {
        return getRootAsNotEqualOptions(byteBuffer, new NotEqualOptions());
    }

    public static int pack(vr5 vr5Var, NotEqualOptionsT notEqualOptionsT) {
        if (notEqualOptionsT == null) {
            return 0;
        }
        startNotEqualOptions(vr5Var);
        return endNotEqualOptions(vr5Var);
    }

    public static void startNotEqualOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public NotEqualOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public NotEqualOptionsT unpack() {
        NotEqualOptionsT notEqualOptionsT = new NotEqualOptionsT();
        unpackTo(notEqualOptionsT);
        return notEqualOptionsT;
    }

    public void unpackTo(NotEqualOptionsT notEqualOptionsT) {
    }

    public static NotEqualOptions getRootAsNotEqualOptions(ByteBuffer byteBuffer, NotEqualOptions notEqualOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return notEqualOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
