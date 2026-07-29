package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ConcatEmbeddingsOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ConcatEmbeddingsOptions get(int i) {
            return get(new ConcatEmbeddingsOptions(), i);
        }

        public ConcatEmbeddingsOptions get(ConcatEmbeddingsOptions concatEmbeddingsOptions, int i) {
            return concatEmbeddingsOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addEmbeddingDimPerChannel(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addNumChannels(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static void addNumColumnsPerChannel(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createConcatEmbeddingsOptions(vr5 vr5Var, int i, int i2, int i3) {
        vr5Var.startTable(3);
        addEmbeddingDimPerChannel(vr5Var, i3);
        addNumColumnsPerChannel(vr5Var, i2);
        addNumChannels(vr5Var, i);
        return endConcatEmbeddingsOptions(vr5Var);
    }

    public static int createEmbeddingDimPerChannelVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createNumColumnsPerChannelVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endConcatEmbeddingsOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ConcatEmbeddingsOptions getRootAsConcatEmbeddingsOptions(ByteBuffer byteBuffer) {
        return getRootAsConcatEmbeddingsOptions(byteBuffer, new ConcatEmbeddingsOptions());
    }

    public static int pack(vr5 vr5Var, ConcatEmbeddingsOptionsT concatEmbeddingsOptionsT) {
        if (concatEmbeddingsOptionsT == null) {
            return 0;
        }
        return createConcatEmbeddingsOptions(vr5Var, concatEmbeddingsOptionsT.getNumChannels(), concatEmbeddingsOptionsT.getNumColumnsPerChannel() != null ? createNumColumnsPerChannelVector(vr5Var, concatEmbeddingsOptionsT.getNumColumnsPerChannel()) : 0, concatEmbeddingsOptionsT.getEmbeddingDimPerChannel() != null ? createEmbeddingDimPerChannelVector(vr5Var, concatEmbeddingsOptionsT.getEmbeddingDimPerChannel()) : 0);
    }

    public static void startConcatEmbeddingsOptions(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public static void startEmbeddingDimPerChannelVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startNumColumnsPerChannelVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public ConcatEmbeddingsOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int embeddingDimPerChannel(int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer embeddingDimPerChannelAsByteBuffer() {
        return __vector_as_bytebuffer(8, 4);
    }

    public ByteBuffer embeddingDimPerChannelInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 4);
    }

    public int embeddingDimPerChannelLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 embeddingDimPerChannelVector() {
        return embeddingDimPerChannelVector(new ev7());
    }

    public int numChannels() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int numColumnsPerChannel(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer numColumnsPerChannelAsByteBuffer() {
        return __vector_as_bytebuffer(6, 4);
    }

    public ByteBuffer numColumnsPerChannelInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 4);
    }

    public int numColumnsPerChannelLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 numColumnsPerChannelVector() {
        return numColumnsPerChannelVector(new ev7());
    }

    public ConcatEmbeddingsOptionsT unpack() {
        ConcatEmbeddingsOptionsT concatEmbeddingsOptionsT = new ConcatEmbeddingsOptionsT();
        unpackTo(concatEmbeddingsOptionsT);
        return concatEmbeddingsOptionsT;
    }

    public void unpackTo(ConcatEmbeddingsOptionsT concatEmbeddingsOptionsT) {
        concatEmbeddingsOptionsT.setNumChannels(numChannels());
        int[] iArr = new int[numColumnsPerChannelLength()];
        for (int i = 0; i < numColumnsPerChannelLength(); i++) {
            iArr[i] = numColumnsPerChannel(i);
        }
        concatEmbeddingsOptionsT.setNumColumnsPerChannel(iArr);
        int[] iArr2 = new int[embeddingDimPerChannelLength()];
        for (int i2 = 0; i2 < embeddingDimPerChannelLength(); i2++) {
            iArr2[i2] = embeddingDimPerChannel(i2);
        }
        concatEmbeddingsOptionsT.setEmbeddingDimPerChannel(iArr2);
    }

    public static ConcatEmbeddingsOptions getRootAsConcatEmbeddingsOptions(ByteBuffer byteBuffer, ConcatEmbeddingsOptions concatEmbeddingsOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return concatEmbeddingsOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 embeddingDimPerChannelVector(ev7 ev7Var) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public ev7 numColumnsPerChannelVector(ev7 ev7Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
