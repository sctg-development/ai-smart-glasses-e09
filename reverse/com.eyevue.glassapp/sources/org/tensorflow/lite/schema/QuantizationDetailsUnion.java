package org.tensorflow.lite.schema;

import defpackage.vr5;

/* JADX INFO: loaded from: classes7.dex */
public class QuantizationDetailsUnion {
    private byte type = 0;
    private Object value = null;

    public static int pack(vr5 vr5Var, QuantizationDetailsUnion quantizationDetailsUnion) {
        if (quantizationDetailsUnion.type != 1) {
            return 0;
        }
        return CustomQuantization.pack(vr5Var, quantizationDetailsUnion.asCustomQuantization());
    }

    public CustomQuantizationT asCustomQuantization() {
        return (CustomQuantizationT) this.value;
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
