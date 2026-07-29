package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.zi1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CustomQuantization extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CustomQuantization get(int i) {
            return get(new CustomQuantization(), i);
        }

        public CustomQuantization get(CustomQuantization customQuantization, int i) {
            return customQuantization.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addCustom(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createCustomQuantization(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addCustom(vr5Var, i);
        return endCustomQuantization(vr5Var);
    }

    public static int createCustomVector(vr5 vr5Var, byte[] bArr) {
        return vr5Var.createByteVector(bArr);
    }

    public static int endCustomQuantization(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CustomQuantization getRootAsCustomQuantization(ByteBuffer byteBuffer) {
        return getRootAsCustomQuantization(byteBuffer, new CustomQuantization());
    }

    public static int pack(vr5 vr5Var, CustomQuantizationT customQuantizationT) {
        int iCreateCustomVector = 0;
        if (customQuantizationT == null) {
            return 0;
        }
        if (customQuantizationT.getCustom() != null) {
            byte[] bArr = new byte[customQuantizationT.getCustom().length];
            int[] custom = customQuantizationT.getCustom();
            int length = custom.length;
            int i = 0;
            while (iCreateCustomVector < length) {
                bArr[i] = (byte) custom[iCreateCustomVector];
                i++;
                iCreateCustomVector++;
            }
            iCreateCustomVector = createCustomVector(vr5Var, bArr);
        }
        return createCustomQuantization(vr5Var, iCreateCustomVector);
    }

    public static void startCustomQuantization(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public static void startCustomVector(vr5 vr5Var, int i) {
        vr5Var.startVector(1, i, 1);
    }

    public CustomQuantization __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int custom(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + i) & 255;
        }
        return 0;
    }

    public ByteBuffer customAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer customInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public int customLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public zi1 customVector() {
        return customVector(new zi1());
    }

    public CustomQuantizationT unpack() {
        CustomQuantizationT customQuantizationT = new CustomQuantizationT();
        unpackTo(customQuantizationT);
        return customQuantizationT;
    }

    public void unpackTo(CustomQuantizationT customQuantizationT) {
        int[] iArr = new int[customLength()];
        for (int i = 0; i < customLength(); i++) {
            iArr[i] = custom(i);
        }
        customQuantizationT.setCustom(iArr);
    }

    public static int createCustomVector(vr5 vr5Var, ByteBuffer byteBuffer) {
        return vr5Var.createByteVector(byteBuffer);
    }

    public static CustomQuantization getRootAsCustomQuantization(ByteBuffer byteBuffer, CustomQuantization customQuantization) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return customQuantization.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public zi1 customVector(zi1 zi1Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return zi1Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
