package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UnsortedSegmentMaxOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnsortedSegmentMaxOptions get(int i) {
            return get(new UnsortedSegmentMaxOptions(), i);
        }

        public UnsortedSegmentMaxOptions get(UnsortedSegmentMaxOptions unsortedSegmentMaxOptions, int i) {
            return unsortedSegmentMaxOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endUnsortedSegmentMaxOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UnsortedSegmentMaxOptions getRootAsUnsortedSegmentMaxOptions(ByteBuffer byteBuffer) {
        return getRootAsUnsortedSegmentMaxOptions(byteBuffer, new UnsortedSegmentMaxOptions());
    }

    public static int pack(vr5 vr5Var, UnsortedSegmentMaxOptionsT unsortedSegmentMaxOptionsT) {
        if (unsortedSegmentMaxOptionsT == null) {
            return 0;
        }
        startUnsortedSegmentMaxOptions(vr5Var);
        return endUnsortedSegmentMaxOptions(vr5Var);
    }

    public static void startUnsortedSegmentMaxOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public UnsortedSegmentMaxOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public UnsortedSegmentMaxOptionsT unpack() {
        UnsortedSegmentMaxOptionsT unsortedSegmentMaxOptionsT = new UnsortedSegmentMaxOptionsT();
        unpackTo(unsortedSegmentMaxOptionsT);
        return unsortedSegmentMaxOptionsT;
    }

    public void unpackTo(UnsortedSegmentMaxOptionsT unsortedSegmentMaxOptionsT) {
    }

    public static UnsortedSegmentMaxOptions getRootAsUnsortedSegmentMaxOptions(ByteBuffer byteBuffer, UnsortedSegmentMaxOptions unsortedSegmentMaxOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unsortedSegmentMaxOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
