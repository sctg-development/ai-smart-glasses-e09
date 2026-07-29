package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class EmbeddingLookupSparseOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public EmbeddingLookupSparseOptions get(int i) {
            return get(new EmbeddingLookupSparseOptions(), i);
        }

        public EmbeddingLookupSparseOptions get(EmbeddingLookupSparseOptions embeddingLookupSparseOptions, int i) {
            return embeddingLookupSparseOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addCombiner(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createEmbeddingLookupSparseOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addCombiner(vr5Var, b);
        return endEmbeddingLookupSparseOptions(vr5Var);
    }

    public static int endEmbeddingLookupSparseOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static EmbeddingLookupSparseOptions getRootAsEmbeddingLookupSparseOptions(ByteBuffer byteBuffer) {
        return getRootAsEmbeddingLookupSparseOptions(byteBuffer, new EmbeddingLookupSparseOptions());
    }

    public static int pack(vr5 vr5Var, EmbeddingLookupSparseOptionsT embeddingLookupSparseOptionsT) {
        if (embeddingLookupSparseOptionsT == null) {
            return 0;
        }
        return createEmbeddingLookupSparseOptions(vr5Var, embeddingLookupSparseOptionsT.getCombiner());
    }

    public static void startEmbeddingLookupSparseOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public EmbeddingLookupSparseOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte combiner() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public EmbeddingLookupSparseOptionsT unpack() {
        EmbeddingLookupSparseOptionsT embeddingLookupSparseOptionsT = new EmbeddingLookupSparseOptionsT();
        unpackTo(embeddingLookupSparseOptionsT);
        return embeddingLookupSparseOptionsT;
    }

    public void unpackTo(EmbeddingLookupSparseOptionsT embeddingLookupSparseOptionsT) {
        embeddingLookupSparseOptionsT.setCombiner(combiner());
    }

    public static EmbeddingLookupSparseOptions getRootAsEmbeddingLookupSparseOptions(ByteBuffer byteBuffer, EmbeddingLookupSparseOptions embeddingLookupSparseOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return embeddingLookupSparseOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
