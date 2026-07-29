package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Tensor extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Tensor get(int i) {
            return get(new Tensor(), i);
        }

        public Tensor get(Tensor tensor, int i) {
            return tensor.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBuffer(vr5 vr5Var, long j) {
        vr5Var.addInt(2, (int) j, 0);
    }

    public static void addHasRank(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(8, z, false);
    }

    public static void addIsVariable(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(5, z, false);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addQuantization(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addShape(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addShapeSignature(vr5 vr5Var, int i) {
        vr5Var.addOffset(7, i, 0);
    }

    public static void addSparsity(vr5 vr5Var, int i) {
        vr5Var.addOffset(6, i, 0);
    }

    public static void addType(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static void addVariantTensors(vr5 vr5Var, int i) {
        vr5Var.addOffset(9, i, 0);
    }

    public static int createShapeSignatureVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createShapeVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createTensor(vr5 vr5Var, int i, byte b, long j, int i2, int i3, boolean z, int i4, int i5, boolean z2, int i6) {
        vr5Var.startTable(10);
        addVariantTensors(vr5Var, i6);
        addShapeSignature(vr5Var, i5);
        addSparsity(vr5Var, i4);
        addQuantization(vr5Var, i3);
        addName(vr5Var, i2);
        addBuffer(vr5Var, j);
        addShape(vr5Var, i);
        addHasRank(vr5Var, z2);
        addIsVariable(vr5Var, z);
        addType(vr5Var, b);
        return endTensor(vr5Var);
    }

    public static int createVariantTensorsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endTensor(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Tensor getRootAsTensor(ByteBuffer byteBuffer) {
        return getRootAsTensor(byteBuffer, new Tensor());
    }

    public static int pack(vr5 vr5Var, TensorT tensorT) {
        int iCreateVariantTensorsVector = 0;
        if (tensorT == null) {
            return 0;
        }
        int iCreateShapeVector = tensorT.getShape() != null ? createShapeVector(vr5Var, tensorT.getShape()) : 0;
        int iCreateString = tensorT.getName() == null ? 0 : vr5Var.createString(tensorT.getName());
        int iPack = tensorT.getQuantization() == null ? 0 : QuantizationParameters.pack(vr5Var, tensorT.getQuantization());
        int iPack2 = tensorT.getSparsity() == null ? 0 : SparsityParameters.pack(vr5Var, tensorT.getSparsity());
        int iCreateShapeSignatureVector = tensorT.getShapeSignature() != null ? createShapeSignatureVector(vr5Var, tensorT.getShapeSignature()) : 0;
        if (tensorT.getVariantTensors() != null) {
            int[] iArr = new int[tensorT.getVariantTensors().length];
            VariantSubTypeT[] variantTensors = tensorT.getVariantTensors();
            int length = variantTensors.length;
            int i = 0;
            while (iCreateVariantTensorsVector < length) {
                iArr[i] = VariantSubType.pack(vr5Var, variantTensors[iCreateVariantTensorsVector]);
                i++;
                iCreateVariantTensorsVector++;
            }
            iCreateVariantTensorsVector = createVariantTensorsVector(vr5Var, iArr);
        }
        return createTensor(vr5Var, iCreateShapeVector, tensorT.getType(), tensorT.getBuffer(), iCreateString, iPack, tensorT.getIsVariable(), iPack2, iCreateShapeSignatureVector, tensorT.getHasRank(), iCreateVariantTensorsVector);
    }

    public static void startShapeSignatureVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startShapeVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startTensor(vr5 vr5Var) {
        vr5Var.startTable(10);
    }

    public static void startVariantTensorsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public Tensor __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public long buffer() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public boolean hasRank() {
        int i__offset = __offset(20);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean isVariable() {
        int i__offset = __offset(14);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public String name() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(10, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 10, 1);
    }

    public QuantizationParameters quantization() {
        return quantization(new QuantizationParameters());
    }

    public int shape(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer shapeAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer shapeInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int shapeLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public int shapeSignature(int i) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer shapeSignatureAsByteBuffer() {
        return __vector_as_bytebuffer(18, 4);
    }

    public ByteBuffer shapeSignatureInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 18, 4);
    }

    public int shapeSignatureLength() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 shapeSignatureVector() {
        return shapeSignatureVector(new ev7());
    }

    public ev7 shapeVector() {
        return shapeVector(new ev7());
    }

    public SparsityParameters sparsity() {
        return sparsity(new SparsityParameters());
    }

    public byte type() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public TensorT unpack() {
        TensorT tensorT = new TensorT();
        unpackTo(tensorT);
        return tensorT;
    }

    public void unpackTo(TensorT tensorT) {
        int[] iArr = new int[shapeLength()];
        for (int i = 0; i < shapeLength(); i++) {
            iArr[i] = shape(i);
        }
        tensorT.setShape(iArr);
        tensorT.setType(type());
        tensorT.setBuffer(buffer());
        tensorT.setName(name());
        if (quantization() != null) {
            tensorT.setQuantization(quantization().unpack());
        } else {
            tensorT.setQuantization(null);
        }
        tensorT.setIsVariable(isVariable());
        if (sparsity() != null) {
            tensorT.setSparsity(sparsity().unpack());
        } else {
            tensorT.setSparsity(null);
        }
        int[] iArr2 = new int[shapeSignatureLength()];
        for (int i2 = 0; i2 < shapeSignatureLength(); i2++) {
            iArr2[i2] = shapeSignature(i2);
        }
        tensorT.setShapeSignature(iArr2);
        tensorT.setHasRank(hasRank());
        VariantSubTypeT[] variantSubTypeTArr = new VariantSubTypeT[variantTensorsLength()];
        for (int i3 = 0; i3 < variantTensorsLength(); i3++) {
            variantSubTypeTArr[i3] = variantTensors(i3) != null ? variantTensors(i3).unpack() : null;
        }
        tensorT.setVariantTensors(variantSubTypeTArr);
    }

    public VariantSubType variantTensors(int i) {
        return variantTensors(new VariantSubType(), i);
    }

    public int variantTensorsLength() {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public VariantSubType.Vector variantTensorsVector() {
        return variantTensorsVector(new VariantSubType.Vector());
    }

    public static Tensor getRootAsTensor(ByteBuffer byteBuffer, Tensor tensor) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return tensor.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public QuantizationParameters quantization(QuantizationParameters quantizationParameters) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return quantizationParameters.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public ev7 shapeSignatureVector(ev7 ev7Var) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public ev7 shapeVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public SparsityParameters sparsity(SparsityParameters sparsityParameters) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return sparsityParameters.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public VariantSubType variantTensors(VariantSubType variantSubType, int i) {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return variantSubType.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public VariantSubType.Vector variantTensorsVector(VariantSubType.Vector vector) {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
