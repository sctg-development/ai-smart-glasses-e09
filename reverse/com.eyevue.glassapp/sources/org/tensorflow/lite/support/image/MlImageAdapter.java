package org.tensorflow.lite.support.image;

import com.google.auto.value.AutoValue;
import defpackage.dga;
import defpackage.g1a;
import defpackage.o11;
import defpackage.ti7;
import defpackage.vh1;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class MlImageAdapter {

    @AutoValue
    public static abstract class ImageFormatProxy {
        public static ImageFormatProxy createFromImageFormat(int format) {
            switch (format) {
                case 0:
                case 1:
                case 9:
                    throw new IllegalArgumentException("Cannot create ColorSpaceType from MlImage format: " + format);
                case 2:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.RGB, format);
                case 3:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.NV12, format);
                case 4:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.NV21, format);
                case 5:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.YV12, format);
                case 6:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.YV21, format);
                case 7:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.YUV_420_888, format);
                case 8:
                    return new AutoValue_MlImageAdapter_ImageFormatProxy(ColorSpaceType.GRAYSCALE, format);
                default:
                    throw new AssertionError("Illegal @ImageFormat: " + format);
            }
        }

        public abstract ColorSpaceType getColorSpaceType();

        public abstract int getImageFormat();
    }

    private MlImageAdapter() {
    }

    public static ColorSpaceType createColorSpaceTypeFrom(int imageFormat) {
        return ImageFormatProxy.createFromImageFormat(imageFormat).getColorSpaceType();
    }

    public static TensorImage createTensorImageFrom(dga mlImage) {
        ti7 ti7Var = mlImage.getContainedImageProperties().get(0);
        int storageType = ti7Var.getStorageType();
        if (storageType == 1) {
            return TensorImage.fromBitmap(o11.extract(mlImage));
        }
        if (storageType == 2) {
            ByteBuffer byteBufferExtract = vh1.extract(mlImage);
            ImageFormatProxy imageFormatProxyCreateFromImageFormat = ImageFormatProxy.createFromImageFormat(ti7Var.getImageFormat());
            TensorImage tensorImage = new TensorImage();
            tensorImage.load(byteBufferExtract, ImageProperties.builder().setColorSpaceType(imageFormatProxyCreateFromImageFormat.getColorSpaceType()).setHeight(mlImage.getHeight()).setWidth(mlImage.getWidth()).build());
            return tensorImage;
        }
        if (storageType == 3) {
            TensorImage tensorImage2 = new TensorImage();
            tensorImage2.load(g1a.extract(mlImage));
            return tensorImage2;
        }
        throw new IllegalArgumentException("Illegal storage type: " + ti7Var.getStorageType());
    }
}
