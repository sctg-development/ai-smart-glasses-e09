package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ImageSize extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ImageSize get(int i) {
            return get(new ImageSize(), i);
        }

        public ImageSize get(ImageSize imageSize, int i) {
            return imageSize.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addHeight(vr5 vr5Var, long j) {
        vr5Var.addInt(1, (int) j, 0);
    }

    public static void addWidth(vr5 vr5Var, long j) {
        vr5Var.addInt(0, (int) j, 0);
    }

    public static int createImageSize(vr5 vr5Var, long j, long j2) {
        vr5Var.startTable(2);
        addHeight(vr5Var, j2);
        addWidth(vr5Var, j);
        return endImageSize(vr5Var);
    }

    public static int endImageSize(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ImageSize getRootAsImageSize(ByteBuffer byteBuffer) {
        return getRootAsImageSize(byteBuffer, new ImageSize());
    }

    public static int pack(vr5 vr5Var, ImageSizeT imageSizeT) {
        if (imageSizeT == null) {
            return 0;
        }
        return createImageSize(vr5Var, imageSizeT.getWidth(), imageSizeT.getHeight());
    }

    public static void startImageSize(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ImageSize __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public long height() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public ImageSizeT unpack() {
        ImageSizeT imageSizeT = new ImageSizeT();
        unpackTo(imageSizeT);
        return imageSizeT;
    }

    public void unpackTo(ImageSizeT imageSizeT) {
        imageSizeT.setWidth(width());
        imageSizeT.setHeight(height());
    }

    public long width() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public static ImageSize getRootAsImageSize(ByteBuffer byteBuffer, ImageSize imageSize) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return imageSize.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
