package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UnsortedSegmentSumOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnsortedSegmentSumOptions get(int i) {
            return get(new UnsortedSegmentSumOptions(), i);
        }

        public UnsortedSegmentSumOptions get(UnsortedSegmentSumOptions unsortedSegmentSumOptions, int i) {
            return unsortedSegmentSumOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endUnsortedSegmentSumOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UnsortedSegmentSumOptions getRootAsUnsortedSegmentSumOptions(ByteBuffer byteBuffer) {
        return getRootAsUnsortedSegmentSumOptions(byteBuffer, new UnsortedSegmentSumOptions());
    }

    public static int pack(vr5 vr5Var, UnsortedSegmentSumOptionsT unsortedSegmentSumOptionsT) {
        if (unsortedSegmentSumOptionsT == null) {
            return 0;
        }
        startUnsortedSegmentSumOptions(vr5Var);
        return endUnsortedSegmentSumOptions(vr5Var);
    }

    public static void startUnsortedSegmentSumOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public UnsortedSegmentSumOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public UnsortedSegmentSumOptionsT unpack() {
        UnsortedSegmentSumOptionsT unsortedSegmentSumOptionsT = new UnsortedSegmentSumOptionsT();
        unpackTo(unsortedSegmentSumOptionsT);
        return unsortedSegmentSumOptionsT;
    }

    public void unpackTo(UnsortedSegmentSumOptionsT unsortedSegmentSumOptionsT) {
    }

    public static UnsortedSegmentSumOptions getRootAsUnsortedSegmentSumOptions(ByteBuffer byteBuffer, UnsortedSegmentSumOptions unsortedSegmentSumOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unsortedSegmentSumOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
