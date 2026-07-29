package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.v89;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.xt5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class QuantizationParameters extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public QuantizationParameters get(int i) {
            return get(new QuantizationParameters(), i);
        }

        public QuantizationParameters get(QuantizationParameters quantizationParameters, int i) {
            return quantizationParameters.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDetails(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static void addDetailsType(vr5 vr5Var, byte b) {
        vr5Var.addByte(4, b, 0);
    }

    public static void addMax(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addMin(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addQuantizedDimension(vr5 vr5Var, int i) {
        vr5Var.addInt(6, i, 0);
    }

    public static void addScale(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addZeroPoint(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static int createMaxVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createMinVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createQuantizationParameters(vr5 vr5Var, int i, int i2, int i3, int i4, byte b, int i5, int i6) {
        vr5Var.startTable(7);
        addQuantizedDimension(vr5Var, i6);
        addDetails(vr5Var, i5);
        addZeroPoint(vr5Var, i4);
        addScale(vr5Var, i3);
        addMax(vr5Var, i2);
        addMin(vr5Var, i);
        addDetailsType(vr5Var, b);
        return endQuantizationParameters(vr5Var);
    }

    public static int createScaleVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createZeroPointVector(vr5 vr5Var, long[] jArr) {
        vr5Var.startVector(8, jArr.length, 8);
        for (int length = jArr.length - 1; length >= 0; length--) {
            vr5Var.addLong(jArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endQuantizationParameters(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static QuantizationParameters getRootAsQuantizationParameters(ByteBuffer byteBuffer) {
        return getRootAsQuantizationParameters(byteBuffer, new QuantizationParameters());
    }

    public static int pack(vr5 vr5Var, QuantizationParametersT quantizationParametersT) {
        if (quantizationParametersT == null) {
            return 0;
        }
        return createQuantizationParameters(vr5Var, quantizationParametersT.getMin() != null ? createMinVector(vr5Var, quantizationParametersT.getMin()) : 0, quantizationParametersT.getMax() != null ? createMaxVector(vr5Var, quantizationParametersT.getMax()) : 0, quantizationParametersT.getScale() != null ? createScaleVector(vr5Var, quantizationParametersT.getScale()) : 0, quantizationParametersT.getZeroPoint() != null ? createZeroPointVector(vr5Var, quantizationParametersT.getZeroPoint()) : 0, quantizationParametersT.getDetails() == null ? (byte) 0 : quantizationParametersT.getDetails().getType(), quantizationParametersT.getDetails() != null ? QuantizationDetailsUnion.pack(vr5Var, quantizationParametersT.getDetails()) : 0, quantizationParametersT.getQuantizedDimension());
    }

    public static void startMaxVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startMinVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startQuantizationParameters(vr5 vr5Var) {
        vr5Var.startTable(7);
    }

    public static void startScaleVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startZeroPointVector(vr5 vr5Var, int i) {
        vr5Var.startVector(8, i, 8);
    }

    public QuantizationParameters __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public jvf details(jvf jvfVar) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __union(jvfVar, i__offset + this.bb_pos);
        }
        return null;
    }

    public byte detailsType() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public float max(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer maxAsByteBuffer() {
        return __vector_as_bytebuffer(6, 4);
    }

    public ByteBuffer maxInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 4);
    }

    public int maxLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 maxVector() {
        return maxVector(new xt5());
    }

    public float min(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer minAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer minInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int minLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 minVector() {
        return minVector(new xt5());
    }

    public int quantizedDimension() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public float scale(int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer scaleAsByteBuffer() {
        return __vector_as_bytebuffer(8, 4);
    }

    public ByteBuffer scaleInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 4);
    }

    public int scaleLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 scaleVector() {
        return scaleVector(new xt5());
    }

    public QuantizationParametersT unpack() {
        QuantizationParametersT quantizationParametersT = new QuantizationParametersT();
        unpackTo(quantizationParametersT);
        return quantizationParametersT;
    }

    public void unpackTo(QuantizationParametersT quantizationParametersT) {
        float[] fArr = new float[minLength()];
        for (int i = 0; i < minLength(); i++) {
            fArr[i] = min(i);
        }
        quantizationParametersT.setMin(fArr);
        float[] fArr2 = new float[maxLength()];
        for (int i2 = 0; i2 < maxLength(); i2++) {
            fArr2[i2] = max(i2);
        }
        quantizationParametersT.setMax(fArr2);
        float[] fArr3 = new float[scaleLength()];
        for (int i3 = 0; i3 < scaleLength(); i3++) {
            fArr3[i3] = scale(i3);
        }
        quantizationParametersT.setScale(fArr3);
        long[] jArr = new long[zeroPointLength()];
        for (int i4 = 0; i4 < zeroPointLength(); i4++) {
            jArr[i4] = zeroPoint(i4);
        }
        quantizationParametersT.setZeroPoint(jArr);
        QuantizationDetailsUnion quantizationDetailsUnion = new QuantizationDetailsUnion();
        byte bDetailsType = detailsType();
        quantizationDetailsUnion.setType(bDetailsType);
        if (bDetailsType == 1) {
            jvf jvfVarDetails = details(new CustomQuantization());
            quantizationDetailsUnion.setValue(jvfVarDetails != null ? ((CustomQuantization) jvfVarDetails).unpack() : null);
        }
        quantizationParametersT.setDetails(quantizationDetailsUnion);
        quantizationParametersT.setQuantizedDimension(quantizedDimension());
    }

    public long zeroPoint(int i) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getLong(__vector(i__offset) + (i * 8));
        }
        return 0L;
    }

    public ByteBuffer zeroPointAsByteBuffer() {
        return __vector_as_bytebuffer(10, 8);
    }

    public ByteBuffer zeroPointInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 10, 8);
    }

    public int zeroPointLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public v89 zeroPointVector() {
        return zeroPointVector(new v89());
    }

    public static QuantizationParameters getRootAsQuantizationParameters(ByteBuffer byteBuffer, QuantizationParameters quantizationParameters) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return quantizationParameters.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public xt5 maxVector(xt5 xt5Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public xt5 minVector(xt5 xt5Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public xt5 scaleVector(xt5 xt5Var) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public v89 zeroPointVector(v89 v89Var) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return v89Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
