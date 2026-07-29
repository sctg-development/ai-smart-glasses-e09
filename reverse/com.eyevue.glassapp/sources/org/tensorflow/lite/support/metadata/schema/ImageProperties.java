package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ImageProperties extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ImageProperties get(int i) {
            return get(new ImageProperties(), i);
        }

        public ImageProperties get(ImageProperties imageProperties, int i) {
            return imageProperties.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addColorSpace(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addDefaultSize(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createImageProperties(vr5 vr5Var, byte b, int i) {
        vr5Var.startTable(2);
        addDefaultSize(vr5Var, i);
        addColorSpace(vr5Var, b);
        return endImageProperties(vr5Var);
    }

    public static int endImageProperties(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ImageProperties getRootAsImageProperties(ByteBuffer byteBuffer) {
        return getRootAsImageProperties(byteBuffer, new ImageProperties());
    }

    public static int pack(vr5 vr5Var, ImagePropertiesT imagePropertiesT) {
        if (imagePropertiesT == null) {
            return 0;
        }
        return createImageProperties(vr5Var, imagePropertiesT.getColorSpace(), imagePropertiesT.getDefaultSize() != null ? ImageSize.pack(vr5Var, imagePropertiesT.getDefaultSize()) : 0);
    }

    public static void startImageProperties(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ImageProperties __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte colorSpace() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ImageSize defaultSize() {
        return defaultSize(new ImageSize());
    }

    public ImagePropertiesT unpack() {
        ImagePropertiesT imagePropertiesT = new ImagePropertiesT();
        unpackTo(imagePropertiesT);
        return imagePropertiesT;
    }

    public void unpackTo(ImagePropertiesT imagePropertiesT) {
        imagePropertiesT.setColorSpace(colorSpace());
        if (defaultSize() != null) {
            imagePropertiesT.setDefaultSize(defaultSize().unpack());
        } else {
            imagePropertiesT.setDefaultSize(null);
        }
    }

    public static ImageProperties getRootAsImageProperties(ByteBuffer byteBuffer, ImageProperties imageProperties) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return imageProperties.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ImageSize defaultSize(ImageSize imageSize) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return imageSize.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }
}
