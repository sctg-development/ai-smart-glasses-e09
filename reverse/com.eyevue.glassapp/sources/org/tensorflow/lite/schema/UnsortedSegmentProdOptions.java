package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UnsortedSegmentProdOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnsortedSegmentProdOptions get(int i) {
            return get(new UnsortedSegmentProdOptions(), i);
        }

        public UnsortedSegmentProdOptions get(UnsortedSegmentProdOptions unsortedSegmentProdOptions, int i) {
            return unsortedSegmentProdOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endUnsortedSegmentProdOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UnsortedSegmentProdOptions getRootAsUnsortedSegmentProdOptions(ByteBuffer byteBuffer) {
        return getRootAsUnsortedSegmentProdOptions(byteBuffer, new UnsortedSegmentProdOptions());
    }

    public static int pack(vr5 vr5Var, UnsortedSegmentProdOptionsT unsortedSegmentProdOptionsT) {
        if (unsortedSegmentProdOptionsT == null) {
            return 0;
        }
        startUnsortedSegmentProdOptions(vr5Var);
        return endUnsortedSegmentProdOptions(vr5Var);
    }

    public static void startUnsortedSegmentProdOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public UnsortedSegmentProdOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public UnsortedSegmentProdOptionsT unpack() {
        UnsortedSegmentProdOptionsT unsortedSegmentProdOptionsT = new UnsortedSegmentProdOptionsT();
        unpackTo(unsortedSegmentProdOptionsT);
        return unsortedSegmentProdOptionsT;
    }

    public void unpackTo(UnsortedSegmentProdOptionsT unsortedSegmentProdOptionsT) {
    }

    public static UnsortedSegmentProdOptions getRootAsUnsortedSegmentProdOptions(ByteBuffer byteBuffer, UnsortedSegmentProdOptions unsortedSegmentProdOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unsortedSegmentProdOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
