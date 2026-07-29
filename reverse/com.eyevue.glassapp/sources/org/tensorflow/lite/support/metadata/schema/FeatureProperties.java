package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class FeatureProperties extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public FeatureProperties get(int i) {
            return get(new FeatureProperties(), i);
        }

        public FeatureProperties get(FeatureProperties featureProperties, int i) {
            return featureProperties.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endFeatureProperties(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static FeatureProperties getRootAsFeatureProperties(ByteBuffer byteBuffer) {
        return getRootAsFeatureProperties(byteBuffer, new FeatureProperties());
    }

    public static int pack(vr5 vr5Var, FeaturePropertiesT featurePropertiesT) {
        if (featurePropertiesT == null) {
            return 0;
        }
        startFeatureProperties(vr5Var);
        return endFeatureProperties(vr5Var);
    }

    public static void startFeatureProperties(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public FeatureProperties __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public FeaturePropertiesT unpack() {
        FeaturePropertiesT featurePropertiesT = new FeaturePropertiesT();
        unpackTo(featurePropertiesT);
        return featurePropertiesT;
    }

    public void unpackTo(FeaturePropertiesT featurePropertiesT) {
    }

    public static FeatureProperties getRootAsFeatureProperties(ByteBuffer byteBuffer, FeatureProperties featureProperties) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return featureProperties.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
