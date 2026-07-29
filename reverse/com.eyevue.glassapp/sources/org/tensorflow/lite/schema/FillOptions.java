package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class FillOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public FillOptions get(int i) {
            return get(new FillOptions(), i);
        }

        public FillOptions get(FillOptions fillOptions, int i) {
            return fillOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endFillOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static FillOptions getRootAsFillOptions(ByteBuffer byteBuffer) {
        return getRootAsFillOptions(byteBuffer, new FillOptions());
    }

    public static int pack(vr5 vr5Var, FillOptionsT fillOptionsT) {
        if (fillOptionsT == null) {
            return 0;
        }
        startFillOptions(vr5Var);
        return endFillOptions(vr5Var);
    }

    public static void startFillOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public FillOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public FillOptionsT unpack() {
        FillOptionsT fillOptionsT = new FillOptionsT();
        unpackTo(fillOptionsT);
        return fillOptionsT;
    }

    public void unpackTo(FillOptionsT fillOptionsT) {
    }

    public static FillOptions getRootAsFillOptions(ByteBuffer byteBuffer, FillOptions fillOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return fillOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
