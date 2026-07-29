package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ResizeNearestNeighborOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ResizeNearestNeighborOptions get(int i) {
            return get(new ResizeNearestNeighborOptions(), i);
        }

        public ResizeNearestNeighborOptions get(ResizeNearestNeighborOptions resizeNearestNeighborOptions, int i) {
            return resizeNearestNeighborOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAlignCorners(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static void addHalfPixelCenters(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(1, z, false);
    }

    public static int createResizeNearestNeighborOptions(vr5 vr5Var, boolean z, boolean z2) {
        vr5Var.startTable(2);
        addHalfPixelCenters(vr5Var, z2);
        addAlignCorners(vr5Var, z);
        return endResizeNearestNeighborOptions(vr5Var);
    }

    public static int endResizeNearestNeighborOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ResizeNearestNeighborOptions getRootAsResizeNearestNeighborOptions(ByteBuffer byteBuffer) {
        return getRootAsResizeNearestNeighborOptions(byteBuffer, new ResizeNearestNeighborOptions());
    }

    public static int pack(vr5 vr5Var, ResizeNearestNeighborOptionsT resizeNearestNeighborOptionsT) {
        if (resizeNearestNeighborOptionsT == null) {
            return 0;
        }
        return createResizeNearestNeighborOptions(vr5Var, resizeNearestNeighborOptionsT.getAlignCorners(), resizeNearestNeighborOptionsT.getHalfPixelCenters());
    }

    public static void startResizeNearestNeighborOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ResizeNearestNeighborOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean alignCorners() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean halfPixelCenters() {
        int i__offset = __offset(6);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public ResizeNearestNeighborOptionsT unpack() {
        ResizeNearestNeighborOptionsT resizeNearestNeighborOptionsT = new ResizeNearestNeighborOptionsT();
        unpackTo(resizeNearestNeighborOptionsT);
        return resizeNearestNeighborOptionsT;
    }

    public void unpackTo(ResizeNearestNeighborOptionsT resizeNearestNeighborOptionsT) {
        resizeNearestNeighborOptionsT.setAlignCorners(alignCorners());
        resizeNearestNeighborOptionsT.setHalfPixelCenters(halfPixelCenters());
    }

    public static ResizeNearestNeighborOptions getRootAsResizeNearestNeighborOptions(ByteBuffer byteBuffer, ResizeNearestNeighborOptions resizeNearestNeighborOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return resizeNearestNeighborOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
