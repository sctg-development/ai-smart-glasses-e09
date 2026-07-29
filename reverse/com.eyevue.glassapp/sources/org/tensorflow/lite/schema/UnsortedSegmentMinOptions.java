package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UnsortedSegmentMinOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnsortedSegmentMinOptions get(int i) {
            return get(new UnsortedSegmentMinOptions(), i);
        }

        public UnsortedSegmentMinOptions get(UnsortedSegmentMinOptions unsortedSegmentMinOptions, int i) {
            return unsortedSegmentMinOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endUnsortedSegmentMinOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UnsortedSegmentMinOptions getRootAsUnsortedSegmentMinOptions(ByteBuffer byteBuffer) {
        return getRootAsUnsortedSegmentMinOptions(byteBuffer, new UnsortedSegmentMinOptions());
    }

    public static int pack(vr5 vr5Var, UnsortedSegmentMinOptionsT unsortedSegmentMinOptionsT) {
        if (unsortedSegmentMinOptionsT == null) {
            return 0;
        }
        startUnsortedSegmentMinOptions(vr5Var);
        return endUnsortedSegmentMinOptions(vr5Var);
    }

    public static void startUnsortedSegmentMinOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public UnsortedSegmentMinOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public UnsortedSegmentMinOptionsT unpack() {
        UnsortedSegmentMinOptionsT unsortedSegmentMinOptionsT = new UnsortedSegmentMinOptionsT();
        unpackTo(unsortedSegmentMinOptionsT);
        return unsortedSegmentMinOptionsT;
    }

    public void unpackTo(UnsortedSegmentMinOptionsT unsortedSegmentMinOptionsT) {
    }

    public static UnsortedSegmentMinOptions getRootAsUnsortedSegmentMinOptions(ByteBuffer byteBuffer, UnsortedSegmentMinOptions unsortedSegmentMinOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unsortedSegmentMinOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
