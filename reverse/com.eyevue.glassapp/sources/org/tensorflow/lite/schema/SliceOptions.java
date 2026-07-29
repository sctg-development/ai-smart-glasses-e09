package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SliceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SliceOptions get(int i) {
            return get(new SliceOptions(), i);
        }

        public SliceOptions get(SliceOptions sliceOptions, int i) {
            return sliceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSliceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SliceOptions getRootAsSliceOptions(ByteBuffer byteBuffer) {
        return getRootAsSliceOptions(byteBuffer, new SliceOptions());
    }

    public static int pack(vr5 vr5Var, SliceOptionsT sliceOptionsT) {
        if (sliceOptionsT == null) {
            return 0;
        }
        startSliceOptions(vr5Var);
        return endSliceOptions(vr5Var);
    }

    public static void startSliceOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SliceOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SliceOptionsT unpack() {
        SliceOptionsT sliceOptionsT = new SliceOptionsT();
        unpackTo(sliceOptionsT);
        return sliceOptionsT;
    }

    public void unpackTo(SliceOptionsT sliceOptionsT) {
    }

    public static SliceOptions getRootAsSliceOptions(ByteBuffer byteBuffer, SliceOptions sliceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return sliceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
