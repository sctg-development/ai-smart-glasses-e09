package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Model extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Model get(int i) {
            return get(new Model(), i);
        }

        public Model get(Model model, int i) {
            return model.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static boolean ModelBufferHasIdentifier(ByteBuffer byteBuffer) {
        return jvf.__has_identifier(byteBuffer, "TFL3");
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBuffers(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addDescription(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addMetadata(vr5 vr5Var, int i) {
        vr5Var.addOffset(6, i, 0);
    }

    public static void addMetadataBuffer(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static void addOperatorCodes(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addSignatureDefs(vr5 vr5Var, int i) {
        vr5Var.addOffset(7, i, 0);
    }

    public static void addSubgraphs(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addVersion(vr5 vr5Var, long j) {
        vr5Var.addInt(0, (int) j, 0);
    }

    public static int createBuffersVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createMetadataBufferVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createMetadataVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createModel(vr5 vr5Var, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        vr5Var.startTable(8);
        addSignatureDefs(vr5Var, i7);
        addMetadata(vr5Var, i6);
        addMetadataBuffer(vr5Var, i5);
        addBuffers(vr5Var, i4);
        addDescription(vr5Var, i3);
        addSubgraphs(vr5Var, i2);
        addOperatorCodes(vr5Var, i);
        addVersion(vr5Var, j);
        return endModel(vr5Var);
    }

    public static int createOperatorCodesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSignatureDefsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSubgraphsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endModel(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static void finishModelBuffer(vr5 vr5Var, int i) {
        vr5Var.finish(i, "TFL3");
    }

    public static void finishSizePrefixedModelBuffer(vr5 vr5Var, int i) {
        vr5Var.finishSizePrefixed(i, "TFL3");
    }

    public static Model getRootAsModel(ByteBuffer byteBuffer) {
        return getRootAsModel(byteBuffer, new Model());
    }

    public static int pack(vr5 vr5Var, ModelT modelT) {
        int iCreateOperatorCodesVector;
        int iCreateSubgraphsVector;
        int iCreateBuffersVector;
        int iCreateMetadataVector;
        int iCreateSignatureDefsVector = 0;
        if (modelT == null) {
            return 0;
        }
        if (modelT.getOperatorCodes() != null) {
            int[] iArr = new int[modelT.getOperatorCodes().length];
            int i = 0;
            for (OperatorCodeT operatorCodeT : modelT.getOperatorCodes()) {
                iArr[i] = OperatorCode.pack(vr5Var, operatorCodeT);
                i++;
            }
            iCreateOperatorCodesVector = createOperatorCodesVector(vr5Var, iArr);
        } else {
            iCreateOperatorCodesVector = 0;
        }
        if (modelT.getSubgraphs() != null) {
            int[] iArr2 = new int[modelT.getSubgraphs().length];
            int i2 = 0;
            for (SubGraphT subGraphT : modelT.getSubgraphs()) {
                iArr2[i2] = SubGraph.pack(vr5Var, subGraphT);
                i2++;
            }
            iCreateSubgraphsVector = createSubgraphsVector(vr5Var, iArr2);
        } else {
            iCreateSubgraphsVector = 0;
        }
        int iCreateString = modelT.getDescription() == null ? 0 : vr5Var.createString(modelT.getDescription());
        if (modelT.getBuffers() != null) {
            int[] iArr3 = new int[modelT.getBuffers().length];
            int i3 = 0;
            for (BufferT bufferT : modelT.getBuffers()) {
                iArr3[i3] = Buffer.pack(vr5Var, bufferT);
                i3++;
            }
            iCreateBuffersVector = createBuffersVector(vr5Var, iArr3);
        } else {
            iCreateBuffersVector = 0;
        }
        int iCreateMetadataBufferVector = modelT.getMetadataBuffer() != null ? createMetadataBufferVector(vr5Var, modelT.getMetadataBuffer()) : 0;
        if (modelT.getMetadata() != null) {
            int[] iArr4 = new int[modelT.getMetadata().length];
            int i4 = 0;
            for (MetadataT metadataT : modelT.getMetadata()) {
                iArr4[i4] = Metadata.pack(vr5Var, metadataT);
                i4++;
            }
            iCreateMetadataVector = createMetadataVector(vr5Var, iArr4);
        } else {
            iCreateMetadataVector = 0;
        }
        if (modelT.getSignatureDefs() != null) {
            int[] iArr5 = new int[modelT.getSignatureDefs().length];
            SignatureDefT[] signatureDefs = modelT.getSignatureDefs();
            int length = signatureDefs.length;
            int i5 = 0;
            while (iCreateSignatureDefsVector < length) {
                iArr5[i5] = SignatureDef.pack(vr5Var, signatureDefs[iCreateSignatureDefsVector]);
                i5++;
                iCreateSignatureDefsVector++;
            }
            iCreateSignatureDefsVector = createSignatureDefsVector(vr5Var, iArr5);
        }
        return createModel(vr5Var, modelT.getVersion(), iCreateOperatorCodesVector, iCreateSubgraphsVector, iCreateString, iCreateBuffersVector, iCreateMetadataBufferVector, iCreateMetadataVector, iCreateSignatureDefsVector);
    }

    public static void startBuffersVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startMetadataBufferVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startMetadataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startModel(vr5 vr5Var) {
        vr5Var.startTable(8);
    }

    public static void startOperatorCodesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSignatureDefsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSubgraphsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public Model __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public Buffer buffers(int i) {
        return buffers(new Buffer(), i);
    }

    public int buffersLength() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public Buffer.Vector buffersVector() {
        return buffersVector(new Buffer.Vector());
    }

    public String description() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer descriptionAsByteBuffer() {
        return __vector_as_bytebuffer(10, 1);
    }

    public ByteBuffer descriptionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 10, 1);
    }

    public Metadata metadata(int i) {
        return metadata(new Metadata(), i);
    }

    public int metadataBuffer(int i) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer metadataBufferAsByteBuffer() {
        return __vector_as_bytebuffer(14, 4);
    }

    public ByteBuffer metadataBufferInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 14, 4);
    }

    public int metadataBufferLength() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 metadataBufferVector() {
        return metadataBufferVector(new ev7());
    }

    public int metadataLength() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public Metadata.Vector metadataVector() {
        return metadataVector(new Metadata.Vector());
    }

    public OperatorCode operatorCodes(int i) {
        return operatorCodes(new OperatorCode(), i);
    }

    public int operatorCodesLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public OperatorCode.Vector operatorCodesVector() {
        return operatorCodesVector(new OperatorCode.Vector());
    }

    public SignatureDef signatureDefs(int i) {
        return signatureDefs(new SignatureDef(), i);
    }

    public int signatureDefsLength() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public SignatureDef.Vector signatureDefsVector() {
        return signatureDefsVector(new SignatureDef.Vector());
    }

    public SubGraph subgraphs(int i) {
        return subgraphs(new SubGraph(), i);
    }

    public int subgraphsLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public SubGraph.Vector subgraphsVector() {
        return subgraphsVector(new SubGraph.Vector());
    }

    public ModelT unpack() {
        ModelT modelT = new ModelT();
        unpackTo(modelT);
        return modelT;
    }

    public void unpackTo(ModelT modelT) {
        modelT.setVersion(version());
        OperatorCodeT[] operatorCodeTArr = new OperatorCodeT[operatorCodesLength()];
        int i = 0;
        while (true) {
            OperatorCodeT operatorCodeTUnpack = null;
            if (i >= operatorCodesLength()) {
                break;
            }
            if (operatorCodes(i) != null) {
                operatorCodeTUnpack = operatorCodes(i).unpack();
            }
            operatorCodeTArr[i] = operatorCodeTUnpack;
            i++;
        }
        modelT.setOperatorCodes(operatorCodeTArr);
        SubGraphT[] subGraphTArr = new SubGraphT[subgraphsLength()];
        for (int i2 = 0; i2 < subgraphsLength(); i2++) {
            subGraphTArr[i2] = subgraphs(i2) != null ? subgraphs(i2).unpack() : null;
        }
        modelT.setSubgraphs(subGraphTArr);
        modelT.setDescription(description());
        BufferT[] bufferTArr = new BufferT[buffersLength()];
        for (int i3 = 0; i3 < buffersLength(); i3++) {
            bufferTArr[i3] = buffers(i3) != null ? buffers(i3).unpack() : null;
        }
        modelT.setBuffers(bufferTArr);
        int[] iArr = new int[metadataBufferLength()];
        for (int i4 = 0; i4 < metadataBufferLength(); i4++) {
            iArr[i4] = metadataBuffer(i4);
        }
        modelT.setMetadataBuffer(iArr);
        MetadataT[] metadataTArr = new MetadataT[metadataLength()];
        for (int i5 = 0; i5 < metadataLength(); i5++) {
            metadataTArr[i5] = metadata(i5) != null ? metadata(i5).unpack() : null;
        }
        modelT.setMetadata(metadataTArr);
        SignatureDefT[] signatureDefTArr = new SignatureDefT[signatureDefsLength()];
        for (int i6 = 0; i6 < signatureDefsLength(); i6++) {
            signatureDefTArr[i6] = signatureDefs(i6) != null ? signatureDefs(i6).unpack() : null;
        }
        modelT.setSignatureDefs(signatureDefTArr);
    }

    public long version() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public static Model getRootAsModel(ByteBuffer byteBuffer, Model model) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return model.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public Buffer buffers(Buffer buffer, int i) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return buffer.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public Buffer.Vector buffersVector(Buffer.Vector vector) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public Metadata metadata(Metadata metadata, int i) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return metadata.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public ev7 metadataBufferVector(ev7 ev7Var) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public Metadata.Vector metadataVector(Metadata.Vector vector) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public OperatorCode operatorCodes(OperatorCode operatorCode, int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return operatorCode.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public OperatorCode.Vector operatorCodesVector(OperatorCode.Vector vector) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public SignatureDef signatureDefs(SignatureDef signatureDef, int i) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return signatureDef.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public SignatureDef.Vector signatureDefsVector(SignatureDef.Vector vector) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public SubGraph subgraphs(SubGraph subGraph, int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return subGraph.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public SubGraph.Vector subgraphsVector(SubGraph.Vector vector) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
