package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SparsityParameters extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SparsityParameters get(int i) {
            return get(new SparsityParameters(), i);
        }

        public SparsityParameters get(SparsityParameters sparsityParameters, int i) {
            return sparsityParameters.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBlockMap(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addDimMetadata(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addTraversalOrder(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createBlockMapVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createDimMetadataVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSparsityParameters(vr5 vr5Var, int i, int i2, int i3) {
        vr5Var.startTable(3);
        addDimMetadata(vr5Var, i3);
        addBlockMap(vr5Var, i2);
        addTraversalOrder(vr5Var, i);
        return endSparsityParameters(vr5Var);
    }

    public static int createTraversalOrderVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endSparsityParameters(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SparsityParameters getRootAsSparsityParameters(ByteBuffer byteBuffer) {
        return getRootAsSparsityParameters(byteBuffer, new SparsityParameters());
    }

    public static int pack(vr5 vr5Var, SparsityParametersT sparsityParametersT) {
        int iCreateDimMetadataVector = 0;
        if (sparsityParametersT == null) {
            return 0;
        }
        int iCreateTraversalOrderVector = sparsityParametersT.getTraversalOrder() != null ? createTraversalOrderVector(vr5Var, sparsityParametersT.getTraversalOrder()) : 0;
        int iCreateBlockMapVector = sparsityParametersT.getBlockMap() != null ? createBlockMapVector(vr5Var, sparsityParametersT.getBlockMap()) : 0;
        if (sparsityParametersT.getDimMetadata() != null) {
            int[] iArr = new int[sparsityParametersT.getDimMetadata().length];
            DimensionMetadataT[] dimMetadata = sparsityParametersT.getDimMetadata();
            int length = dimMetadata.length;
            int i = 0;
            while (iCreateDimMetadataVector < length) {
                iArr[i] = DimensionMetadata.pack(vr5Var, dimMetadata[iCreateDimMetadataVector]);
                i++;
                iCreateDimMetadataVector++;
            }
            iCreateDimMetadataVector = createDimMetadataVector(vr5Var, iArr);
        }
        return createSparsityParameters(vr5Var, iCreateTraversalOrderVector, iCreateBlockMapVector, iCreateDimMetadataVector);
    }

    public static void startBlockMapVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startDimMetadataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSparsityParameters(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public static void startTraversalOrderVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public SparsityParameters __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int blockMap(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer blockMapAsByteBuffer() {
        return __vector_as_bytebuffer(6, 4);
    }

    public ByteBuffer blockMapInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 4);
    }

    public int blockMapLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 blockMapVector() {
        return blockMapVector(new ev7());
    }

    public DimensionMetadata dimMetadata(int i) {
        return dimMetadata(new DimensionMetadata(), i);
    }

    public int dimMetadataLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public DimensionMetadata.Vector dimMetadataVector() {
        return dimMetadataVector(new DimensionMetadata.Vector());
    }

    public int traversalOrder(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer traversalOrderAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer traversalOrderInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int traversalOrderLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 traversalOrderVector() {
        return traversalOrderVector(new ev7());
    }

    public SparsityParametersT unpack() {
        SparsityParametersT sparsityParametersT = new SparsityParametersT();
        unpackTo(sparsityParametersT);
        return sparsityParametersT;
    }

    public void unpackTo(SparsityParametersT sparsityParametersT) {
        int[] iArr = new int[traversalOrderLength()];
        for (int i = 0; i < traversalOrderLength(); i++) {
            iArr[i] = traversalOrder(i);
        }
        sparsityParametersT.setTraversalOrder(iArr);
        int[] iArr2 = new int[blockMapLength()];
        for (int i2 = 0; i2 < blockMapLength(); i2++) {
            iArr2[i2] = blockMap(i2);
        }
        sparsityParametersT.setBlockMap(iArr2);
        DimensionMetadataT[] dimensionMetadataTArr = new DimensionMetadataT[dimMetadataLength()];
        for (int i3 = 0; i3 < dimMetadataLength(); i3++) {
            dimensionMetadataTArr[i3] = dimMetadata(i3) != null ? dimMetadata(i3).unpack() : null;
        }
        sparsityParametersT.setDimMetadata(dimensionMetadataTArr);
    }

    public static SparsityParameters getRootAsSparsityParameters(ByteBuffer byteBuffer, SparsityParameters sparsityParameters) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return sparsityParameters.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 blockMapVector(ev7 ev7Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public DimensionMetadata dimMetadata(DimensionMetadata dimensionMetadata, int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return dimensionMetadata.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public DimensionMetadata.Vector dimMetadataVector(DimensionMetadata.Vector vector) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public ev7 traversalOrderVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
