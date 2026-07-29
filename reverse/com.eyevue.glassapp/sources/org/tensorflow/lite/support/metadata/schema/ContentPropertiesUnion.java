package org.tensorflow.lite.support.metadata.schema;

import defpackage.vr5;

/* JADX INFO: loaded from: classes7.dex */
public class ContentPropertiesUnion {
    private byte type = 0;
    private Object value = null;

    public static int pack(vr5 vr5Var, ContentPropertiesUnion contentPropertiesUnion) {
        byte b = contentPropertiesUnion.type;
        if (b == 1) {
            return FeatureProperties.pack(vr5Var, contentPropertiesUnion.asFeatureProperties());
        }
        if (b == 2) {
            return ImageProperties.pack(vr5Var, contentPropertiesUnion.asImageProperties());
        }
        if (b == 3) {
            return BoundingBoxProperties.pack(vr5Var, contentPropertiesUnion.asBoundingBoxProperties());
        }
        if (b != 4) {
            return 0;
        }
        return AudioProperties.pack(vr5Var, contentPropertiesUnion.asAudioProperties());
    }

    public AudioPropertiesT asAudioProperties() {
        return (AudioPropertiesT) this.value;
    }

    public BoundingBoxPropertiesT asBoundingBoxProperties() {
        return (BoundingBoxPropertiesT) this.value;
    }

    public FeaturePropertiesT asFeatureProperties() {
        return (FeaturePropertiesT) this.value;
    }

    public ImagePropertiesT asImageProperties() {
        return (ImagePropertiesT) this.value;
    }

    public byte getType() {
        return this.type;
    }

    public Object getValue() {
        return this.value;
    }

    public void setType(byte b) {
        this.type = b;
    }

    public void setValue(Object obj) {
        this.value = obj;
    }
}
