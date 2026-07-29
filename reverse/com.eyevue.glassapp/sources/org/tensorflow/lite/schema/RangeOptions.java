package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class RangeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public RangeOptions get(int i) {
            return get(new RangeOptions(), i);
        }

        public RangeOptions get(RangeOptions rangeOptions, int i) {
            return rangeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endRangeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static RangeOptions getRootAsRangeOptions(ByteBuffer byteBuffer) {
        return getRootAsRangeOptions(byteBuffer, new RangeOptions());
    }

    public static int pack(vr5 vr5Var, RangeOptionsT rangeOptionsT) {
        if (rangeOptionsT == null) {
            return 0;
        }
        startRangeOptions(vr5Var);
        return endRangeOptions(vr5Var);
    }

    public static void startRangeOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public RangeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public RangeOptionsT unpack() {
        RangeOptionsT rangeOptionsT = new RangeOptionsT();
        unpackTo(rangeOptionsT);
        return rangeOptionsT;
    }

    public void unpackTo(RangeOptionsT rangeOptionsT) {
    }

    public static RangeOptions getRootAsRangeOptions(ByteBuffer byteBuffer, RangeOptions rangeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return rangeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
