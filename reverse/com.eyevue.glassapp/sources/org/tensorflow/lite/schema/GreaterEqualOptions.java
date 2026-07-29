package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class GreaterEqualOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public GreaterEqualOptions get(int i) {
            return get(new GreaterEqualOptions(), i);
        }

        public GreaterEqualOptions get(GreaterEqualOptions greaterEqualOptions, int i) {
            return greaterEqualOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endGreaterEqualOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static GreaterEqualOptions getRootAsGreaterEqualOptions(ByteBuffer byteBuffer) {
        return getRootAsGreaterEqualOptions(byteBuffer, new GreaterEqualOptions());
    }

    public static int pack(vr5 vr5Var, GreaterEqualOptionsT greaterEqualOptionsT) {
        if (greaterEqualOptionsT == null) {
            return 0;
        }
        startGreaterEqualOptions(vr5Var);
        return endGreaterEqualOptions(vr5Var);
    }

    public static void startGreaterEqualOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public GreaterEqualOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public GreaterEqualOptionsT unpack() {
        GreaterEqualOptionsT greaterEqualOptionsT = new GreaterEqualOptionsT();
        unpackTo(greaterEqualOptionsT);
        return greaterEqualOptionsT;
    }

    public void unpackTo(GreaterEqualOptionsT greaterEqualOptionsT) {
    }

    public static GreaterEqualOptions getRootAsGreaterEqualOptions(ByteBuffer byteBuffer, GreaterEqualOptions greaterEqualOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return greaterEqualOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
