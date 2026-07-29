package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SegmentSumOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SegmentSumOptions get(int i) {
            return get(new SegmentSumOptions(), i);
        }

        public SegmentSumOptions get(SegmentSumOptions segmentSumOptions, int i) {
            return segmentSumOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSegmentSumOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SegmentSumOptions getRootAsSegmentSumOptions(ByteBuffer byteBuffer) {
        return getRootAsSegmentSumOptions(byteBuffer, new SegmentSumOptions());
    }

    public static int pack(vr5 vr5Var, SegmentSumOptionsT segmentSumOptionsT) {
        if (segmentSumOptionsT == null) {
            return 0;
        }
        startSegmentSumOptions(vr5Var);
        return endSegmentSumOptions(vr5Var);
    }

    public static void startSegmentSumOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SegmentSumOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SegmentSumOptionsT unpack() {
        SegmentSumOptionsT segmentSumOptionsT = new SegmentSumOptionsT();
        unpackTo(segmentSumOptionsT);
        return segmentSumOptionsT;
    }

    public void unpackTo(SegmentSumOptionsT segmentSumOptionsT) {
    }

    public static SegmentSumOptions getRootAsSegmentSumOptions(ByteBuffer byteBuffer, SegmentSumOptions segmentSumOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return segmentSumOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
