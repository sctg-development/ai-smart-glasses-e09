package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LocalResponseNormalizationOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LocalResponseNormalizationOptions get(int i) {
            return get(new LocalResponseNormalizationOptions(), i);
        }

        public LocalResponseNormalizationOptions get(LocalResponseNormalizationOptions localResponseNormalizationOptions, int i) {
            return localResponseNormalizationOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAlpha(vr5 vr5Var, float f) {
        vr5Var.addFloat(2, f, 0.0d);
    }

    public static void addBeta(vr5 vr5Var, float f) {
        vr5Var.addFloat(3, f, 0.0d);
    }

    public static void addBias(vr5 vr5Var, float f) {
        vr5Var.addFloat(1, f, 0.0d);
    }

    public static void addRadius(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createLocalResponseNormalizationOptions(vr5 vr5Var, int i, float f, float f2, float f3) {
        vr5Var.startTable(4);
        addBeta(vr5Var, f3);
        addAlpha(vr5Var, f2);
        addBias(vr5Var, f);
        addRadius(vr5Var, i);
        return endLocalResponseNormalizationOptions(vr5Var);
    }

    public static int endLocalResponseNormalizationOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LocalResponseNormalizationOptions getRootAsLocalResponseNormalizationOptions(ByteBuffer byteBuffer) {
        return getRootAsLocalResponseNormalizationOptions(byteBuffer, new LocalResponseNormalizationOptions());
    }

    public static int pack(vr5 vr5Var, LocalResponseNormalizationOptionsT localResponseNormalizationOptionsT) {
        if (localResponseNormalizationOptionsT == null) {
            return 0;
        }
        return createLocalResponseNormalizationOptions(vr5Var, localResponseNormalizationOptionsT.getRadius(), localResponseNormalizationOptionsT.getBias(), localResponseNormalizationOptionsT.getAlpha(), localResponseNormalizationOptionsT.getBeta());
    }

    public static void startLocalResponseNormalizationOptions(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public LocalResponseNormalizationOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float alpha() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public float beta() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public float bias() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public int radius() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public LocalResponseNormalizationOptionsT unpack() {
        LocalResponseNormalizationOptionsT localResponseNormalizationOptionsT = new LocalResponseNormalizationOptionsT();
        unpackTo(localResponseNormalizationOptionsT);
        return localResponseNormalizationOptionsT;
    }

    public void unpackTo(LocalResponseNormalizationOptionsT localResponseNormalizationOptionsT) {
        localResponseNormalizationOptionsT.setRadius(radius());
        localResponseNormalizationOptionsT.setBias(bias());
        localResponseNormalizationOptionsT.setAlpha(alpha());
        localResponseNormalizationOptionsT.setBeta(beta());
    }

    public static LocalResponseNormalizationOptions getRootAsLocalResponseNormalizationOptions(ByteBuffer byteBuffer, LocalResponseNormalizationOptions localResponseNormalizationOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return localResponseNormalizationOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
