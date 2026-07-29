package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.zi1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CustomMetadata extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CustomMetadata get(int i) {
            return get(new CustomMetadata(), i);
        }

        public CustomMetadata get(CustomMetadata customMetadata, int i) {
            return customMetadata.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addData(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createCustomMetadata(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addData(vr5Var, i2);
        addName(vr5Var, i);
        return endCustomMetadata(vr5Var);
    }

    public static int createDataVector(vr5 vr5Var, byte[] bArr) {
        return vr5Var.createByteVector(bArr);
    }

    public static int endCustomMetadata(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CustomMetadata getRootAsCustomMetadata(ByteBuffer byteBuffer) {
        return getRootAsCustomMetadata(byteBuffer, new CustomMetadata());
    }

    public static int pack(vr5 vr5Var, CustomMetadataT customMetadataT) {
        int iCreateDataVector = 0;
        if (customMetadataT == null) {
            return 0;
        }
        int iCreateString = customMetadataT.getName() == null ? 0 : vr5Var.createString(customMetadataT.getName());
        if (customMetadataT.getData() != null) {
            byte[] bArr = new byte[customMetadataT.getData().length];
            int[] data = customMetadataT.getData();
            int length = data.length;
            int i = 0;
            while (iCreateDataVector < length) {
                bArr[i] = (byte) data[iCreateDataVector];
                i++;
                iCreateDataVector++;
            }
            iCreateDataVector = createDataVector(vr5Var, bArr);
        }
        return createCustomMetadata(vr5Var, iCreateString, iCreateDataVector);
    }

    public static void startCustomMetadata(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public static void startDataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(1, i, 1);
    }

    public CustomMetadata __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int data(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + i) & 255;
        }
        return 0;
    }

    public ByteBuffer dataAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer dataInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public int dataLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public zi1 dataVector() {
        return dataVector(new zi1());
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public CustomMetadataT unpack() {
        CustomMetadataT customMetadataT = new CustomMetadataT();
        unpackTo(customMetadataT);
        return customMetadataT;
    }

    public void unpackTo(CustomMetadataT customMetadataT) {
        customMetadataT.setName(name());
        int[] iArr = new int[dataLength()];
        for (int i = 0; i < dataLength(); i++) {
            iArr[i] = data(i);
        }
        customMetadataT.setData(iArr);
    }

    public static int createDataVector(vr5 vr5Var, ByteBuffer byteBuffer) {
        return vr5Var.createByteVector(byteBuffer);
    }

    public static CustomMetadata getRootAsCustomMetadata(ByteBuffer byteBuffer, CustomMetadata customMetadata) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return customMetadata.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public zi1 dataVector(zi1 zi1Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return zi1Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
