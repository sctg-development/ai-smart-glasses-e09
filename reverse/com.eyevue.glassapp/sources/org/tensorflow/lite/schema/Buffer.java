package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.zi1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Buffer extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Buffer get(int i) {
            return get(new Buffer(), i);
        }

        public Buffer get(Buffer buffer, int i) {
            return buffer.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addData(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createBuffer(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addData(vr5Var, i);
        return endBuffer(vr5Var);
    }

    public static int createDataVector(vr5 vr5Var, byte[] bArr) {
        return vr5Var.createByteVector(bArr);
    }

    public static int endBuffer(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Buffer getRootAsBuffer(ByteBuffer byteBuffer) {
        return getRootAsBuffer(byteBuffer, new Buffer());
    }

    public static int pack(vr5 vr5Var, BufferT bufferT) {
        int iCreateDataVector = 0;
        if (bufferT == null) {
            return 0;
        }
        if (bufferT.getData() != null) {
            byte[] bArr = new byte[bufferT.getData().length];
            int[] data = bufferT.getData();
            int length = data.length;
            int i = 0;
            while (iCreateDataVector < length) {
                bArr[i] = (byte) data[iCreateDataVector];
                i++;
                iCreateDataVector++;
            }
            iCreateDataVector = createDataVector(vr5Var, bArr);
        }
        return createBuffer(vr5Var, iCreateDataVector);
    }

    public static void startBuffer(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public static void startDataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(1, i, 1);
    }

    public Buffer __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int data(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + i) & 255;
        }
        return 0;
    }

    public ByteBuffer dataAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer dataInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public int dataLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public zi1 dataVector() {
        return dataVector(new zi1());
    }

    public BufferT unpack() {
        BufferT bufferT = new BufferT();
        unpackTo(bufferT);
        return bufferT;
    }

    public void unpackTo(BufferT bufferT) {
        int[] iArr = new int[dataLength()];
        for (int i = 0; i < dataLength(); i++) {
            iArr[i] = data(i);
        }
        bufferT.setData(iArr);
    }

    public static int createDataVector(vr5 vr5Var, ByteBuffer byteBuffer) {
        return vr5Var.createByteVector(byteBuffer);
    }

    public static Buffer getRootAsBuffer(ByteBuffer byteBuffer, Buffer buffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return buffer.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public zi1 dataVector(zi1 zi1Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return zi1Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
