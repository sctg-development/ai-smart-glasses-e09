package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.xt5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class NormalizationOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public NormalizationOptions get(int i) {
            return get(new NormalizationOptions(), i);
        }

        public NormalizationOptions get(NormalizationOptions normalizationOptions, int i) {
            return normalizationOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addMean(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addStd(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createMeanVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createNormalizationOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addStd(vr5Var, i2);
        addMean(vr5Var, i);
        return endNormalizationOptions(vr5Var);
    }

    public static int createStdVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endNormalizationOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static NormalizationOptions getRootAsNormalizationOptions(ByteBuffer byteBuffer) {
        return getRootAsNormalizationOptions(byteBuffer, new NormalizationOptions());
    }

    public static int pack(vr5 vr5Var, NormalizationOptionsT normalizationOptionsT) {
        if (normalizationOptionsT == null) {
            return 0;
        }
        return createNormalizationOptions(vr5Var, normalizationOptionsT.getMean() != null ? createMeanVector(vr5Var, normalizationOptionsT.getMean()) : 0, normalizationOptionsT.getStd() != null ? createStdVector(vr5Var, normalizationOptionsT.getStd()) : 0);
    }

    public static void startMeanVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startNormalizationOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public static void startStdVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public NormalizationOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float mean(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer meanAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer meanInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int meanLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 meanVector() {
        return meanVector(new xt5());
    }

    public float std(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer stdAsByteBuffer() {
        return __vector_as_bytebuffer(6, 4);
    }

    public ByteBuffer stdInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 4);
    }

    public int stdLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 stdVector() {
        return stdVector(new xt5());
    }

    public NormalizationOptionsT unpack() {
        NormalizationOptionsT normalizationOptionsT = new NormalizationOptionsT();
        unpackTo(normalizationOptionsT);
        return normalizationOptionsT;
    }

    public void unpackTo(NormalizationOptionsT normalizationOptionsT) {
        float[] fArr = new float[meanLength()];
        for (int i = 0; i < meanLength(); i++) {
            fArr[i] = mean(i);
        }
        normalizationOptionsT.setMean(fArr);
        float[] fArr2 = new float[stdLength()];
        for (int i2 = 0; i2 < stdLength(); i2++) {
            fArr2[i2] = std(i2);
        }
        normalizationOptionsT.setStd(fArr2);
    }

    public static NormalizationOptions getRootAsNormalizationOptions(ByteBuffer byteBuffer, NormalizationOptions normalizationOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return normalizationOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public xt5 meanVector(xt5 xt5Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public xt5 stdVector(xt5 xt5Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
