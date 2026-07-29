package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class EqualOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public EqualOptions get(int i) {
            return get(new EqualOptions(), i);
        }

        public EqualOptions get(EqualOptions equalOptions, int i) {
            return equalOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endEqualOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static EqualOptions getRootAsEqualOptions(ByteBuffer byteBuffer) {
        return getRootAsEqualOptions(byteBuffer, new EqualOptions());
    }

    public static int pack(vr5 vr5Var, EqualOptionsT equalOptionsT) {
        if (equalOptionsT == null) {
            return 0;
        }
        startEqualOptions(vr5Var);
        return endEqualOptions(vr5Var);
    }

    public static void startEqualOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public EqualOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public EqualOptionsT unpack() {
        EqualOptionsT equalOptionsT = new EqualOptionsT();
        unpackTo(equalOptionsT);
        return equalOptionsT;
    }

    public void unpackTo(EqualOptionsT equalOptionsT) {
    }

    public static EqualOptions getRootAsEqualOptions(ByteBuffer byteBuffer, EqualOptions equalOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return equalOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
