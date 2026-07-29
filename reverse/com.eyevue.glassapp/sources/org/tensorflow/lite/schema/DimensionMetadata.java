package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DimensionMetadata extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DimensionMetadata get(int i) {
            return get(new DimensionMetadata(), i);
        }

        public DimensionMetadata get(DimensionMetadata dimensionMetadata, int i) {
            return dimensionMetadata.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addArrayIndices(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static void addArrayIndicesType(vr5 vr5Var, byte b) {
        vr5Var.addByte(4, b, 0);
    }

    public static void addArraySegments(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addArraySegmentsType(vr5 vr5Var, byte b) {
        vr5Var.addByte(2, b, 0);
    }

    public static void addDenseSize(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addFormat(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createDimensionMetadata(vr5 vr5Var, byte b, int i, byte b2, int i2, byte b3, int i3) {
        vr5Var.startTable(6);
        addArrayIndices(vr5Var, i3);
        addArraySegments(vr5Var, i2);
        addDenseSize(vr5Var, i);
        addArrayIndicesType(vr5Var, b3);
        addArraySegmentsType(vr5Var, b2);
        addFormat(vr5Var, b);
        return endDimensionMetadata(vr5Var);
    }

    public static int endDimensionMetadata(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DimensionMetadata getRootAsDimensionMetadata(ByteBuffer byteBuffer) {
        return getRootAsDimensionMetadata(byteBuffer, new DimensionMetadata());
    }

    public static int pack(vr5 vr5Var, DimensionMetadataT dimensionMetadataT) {
        if (dimensionMetadataT == null) {
            return 0;
        }
        return createDimensionMetadata(vr5Var, dimensionMetadataT.getFormat(), dimensionMetadataT.getDenseSize(), dimensionMetadataT.getArraySegments() == null ? (byte) 0 : dimensionMetadataT.getArraySegments().getType(), dimensionMetadataT.getArraySegments() == null ? 0 : SparseIndexVectorUnion.pack(vr5Var, dimensionMetadataT.getArraySegments()), dimensionMetadataT.getArrayIndices() == null ? (byte) 0 : dimensionMetadataT.getArrayIndices().getType(), dimensionMetadataT.getArrayIndices() != null ? SparseIndexVectorUnion.pack(vr5Var, dimensionMetadataT.getArrayIndices()) : 0);
    }

    public static void startDimensionMetadata(vr5 vr5Var) {
        vr5Var.startTable(6);
    }

    public DimensionMetadata __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public jvf arrayIndices(jvf jvfVar) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __union(jvfVar, i__offset + this.bb_pos);
        }
        return null;
    }

    public byte arrayIndicesType() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public jvf arraySegments(jvf jvfVar) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __union(jvfVar, i__offset + this.bb_pos);
        }
        return null;
    }

    public byte arraySegmentsType() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public int denseSize() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public byte format() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public DimensionMetadataT unpack() {
        DimensionMetadataT dimensionMetadataT = new DimensionMetadataT();
        unpackTo(dimensionMetadataT);
        return dimensionMetadataT;
    }

    public void unpackTo(DimensionMetadataT dimensionMetadataT) {
        dimensionMetadataT.setFormat(format());
        dimensionMetadataT.setDenseSize(denseSize());
        SparseIndexVectorUnion sparseIndexVectorUnion = new SparseIndexVectorUnion();
        byte bArraySegmentsType = arraySegmentsType();
        sparseIndexVectorUnion.setType(bArraySegmentsType);
        if (bArraySegmentsType == 1) {
            jvf jvfVarArraySegments = arraySegments(new Int32Vector());
            sparseIndexVectorUnion.setValue(jvfVarArraySegments != null ? ((Int32Vector) jvfVarArraySegments).unpack() : null);
        } else if (bArraySegmentsType == 2) {
            jvf jvfVarArraySegments2 = arraySegments(new Uint16Vector());
            sparseIndexVectorUnion.setValue(jvfVarArraySegments2 != null ? ((Uint16Vector) jvfVarArraySegments2).unpack() : null);
        } else if (bArraySegmentsType == 3) {
            jvf jvfVarArraySegments3 = arraySegments(new Uint8Vector());
            sparseIndexVectorUnion.setValue(jvfVarArraySegments3 != null ? ((Uint8Vector) jvfVarArraySegments3).unpack() : null);
        }
        dimensionMetadataT.setArraySegments(sparseIndexVectorUnion);
        SparseIndexVectorUnion sparseIndexVectorUnion2 = new SparseIndexVectorUnion();
        byte bArrayIndicesType = arrayIndicesType();
        sparseIndexVectorUnion2.setType(bArrayIndicesType);
        if (bArrayIndicesType == 1) {
            jvf jvfVarArrayIndices = arrayIndices(new Int32Vector());
            sparseIndexVectorUnion2.setValue(jvfVarArrayIndices != null ? ((Int32Vector) jvfVarArrayIndices).unpack() : null);
        } else if (bArrayIndicesType == 2) {
            jvf jvfVarArrayIndices2 = arrayIndices(new Uint16Vector());
            sparseIndexVectorUnion2.setValue(jvfVarArrayIndices2 != null ? ((Uint16Vector) jvfVarArrayIndices2).unpack() : null);
        } else if (bArrayIndicesType == 3) {
            jvf jvfVarArrayIndices3 = arrayIndices(new Uint8Vector());
            sparseIndexVectorUnion2.setValue(jvfVarArrayIndices3 != null ? ((Uint8Vector) jvfVarArrayIndices3).unpack() : null);
        }
        dimensionMetadataT.setArrayIndices(sparseIndexVectorUnion2);
    }

    public static DimensionMetadata getRootAsDimensionMetadata(ByteBuffer byteBuffer, DimensionMetadata dimensionMetadata) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return dimensionMetadata.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
