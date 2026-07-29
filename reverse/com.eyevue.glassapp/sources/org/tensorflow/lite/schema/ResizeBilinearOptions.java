package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ResizeBilinearOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ResizeBilinearOptions get(int i) {
            return get(new ResizeBilinearOptions(), i);
        }

        public ResizeBilinearOptions get(ResizeBilinearOptions resizeBilinearOptions, int i) {
            return resizeBilinearOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAlignCorners(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addHalfPixelCenters(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(3, z, false);
    }

    public static int createResizeBilinearOptions(vr5 vr5Var, boolean z, boolean z2) {
        vr5Var.startTable(4);
        addHalfPixelCenters(vr5Var, z2);
        addAlignCorners(vr5Var, z);
        return endResizeBilinearOptions(vr5Var);
    }

    public static int endResizeBilinearOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ResizeBilinearOptions getRootAsResizeBilinearOptions(ByteBuffer byteBuffer) {
        return getRootAsResizeBilinearOptions(byteBuffer, new ResizeBilinearOptions());
    }

    public static int pack(vr5 vr5Var, ResizeBilinearOptionsT resizeBilinearOptionsT) {
        if (resizeBilinearOptionsT == null) {
            return 0;
        }
        return createResizeBilinearOptions(vr5Var, resizeBilinearOptionsT.getAlignCorners(), resizeBilinearOptionsT.getHalfPixelCenters());
    }

    public static void startResizeBilinearOptions(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public ResizeBilinearOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean alignCorners() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean halfPixelCenters() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public ResizeBilinearOptionsT unpack() {
        ResizeBilinearOptionsT resizeBilinearOptionsT = new ResizeBilinearOptionsT();
        unpackTo(resizeBilinearOptionsT);
        return resizeBilinearOptionsT;
    }

    public void unpackTo(ResizeBilinearOptionsT resizeBilinearOptionsT) {
        resizeBilinearOptionsT.setAlignCorners(alignCorners());
        resizeBilinearOptionsT.setHalfPixelCenters(halfPixelCenters());
    }

    public static ResizeBilinearOptions getRootAsResizeBilinearOptions(ByteBuffer byteBuffer, ResizeBilinearOptions resizeBilinearOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return resizeBilinearOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
