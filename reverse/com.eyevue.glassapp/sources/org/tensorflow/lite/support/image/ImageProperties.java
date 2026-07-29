package org.tensorflow.lite.support.image;

import com.google.auto.value.AutoValue;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;

/* JADX INFO: loaded from: classes7.dex */
@AutoValue
public abstract class ImageProperties {
    private static final int DEFAULT_HEIGHT = -1;
    private static final int DEFAULT_WIDTH = -1;

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract ImageProperties autoBuild();

        public ImageProperties build() {
            ImageProperties imagePropertiesAutoBuild = autoBuild();
            SupportPreconditions.checkState(imagePropertiesAutoBuild.getHeight() >= 0, "Negative image height is not allowed.");
            SupportPreconditions.checkState(imagePropertiesAutoBuild.getWidth() >= 0, "Negative image width is not allowed.");
            return imagePropertiesAutoBuild;
        }

        public abstract Builder setColorSpaceType(ColorSpaceType colorSpaceType);

        public abstract Builder setHeight(int height);

        public abstract Builder setWidth(int width);
    }

    public static Builder builder() {
        return new AutoValue_ImageProperties.Builder().setHeight(-1).setWidth(-1);
    }

    public abstract ColorSpaceType getColorSpaceType();

    public abstract int getHeight();

    public abstract int getWidth();
}
