package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ModelMetadata extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ModelMetadata get(int i) {
            return get(new ModelMetadata(), i);
        }

        public ModelMetadata get(ModelMetadata modelMetadata, int i) {
            return modelMetadata.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static boolean ModelMetadataBufferHasIdentifier(ByteBuffer byteBuffer) {
        return jvf.__has_identifier(byteBuffer, "M001");
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAssociatedFiles(vr5 vr5Var, int i) {
        vr5Var.addOffset(6, i, 0);
    }

    public static void addAuthor(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addDescription(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addLicense(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static void addMinParserVersion(vr5 vr5Var, int i) {
        vr5Var.addOffset(7, i, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addSubgraphMetadata(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addVersion(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static int createAssociatedFilesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createModelMetadata(vr5 vr5Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        vr5Var.startTable(8);
        addMinParserVersion(vr5Var, i8);
        addAssociatedFiles(vr5Var, i7);
        addLicense(vr5Var, i6);
        addAuthor(vr5Var, i5);
        addSubgraphMetadata(vr5Var, i4);
        addVersion(vr5Var, i3);
        addDescription(vr5Var, i2);
        addName(vr5Var, i);
        return endModelMetadata(vr5Var);
    }

    public static int createSubgraphMetadataVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endModelMetadata(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static void finishModelMetadataBuffer(vr5 vr5Var, int i) {
        vr5Var.finish(i, "M001");
    }

    public static void finishSizePrefixedModelMetadataBuffer(vr5 vr5Var, int i) {
        vr5Var.finishSizePrefixed(i, "M001");
    }

    public static ModelMetadata getRootAsModelMetadata(ByteBuffer byteBuffer) {
        return getRootAsModelMetadata(byteBuffer, new ModelMetadata());
    }

    public static int pack(vr5 vr5Var, ModelMetadataT modelMetadataT) {
        int iCreateSubgraphMetadataVector;
        int iCreateAssociatedFilesVector;
        if (modelMetadataT == null) {
            return 0;
        }
        int iCreateString = modelMetadataT.getName() == null ? 0 : vr5Var.createString(modelMetadataT.getName());
        int iCreateString2 = modelMetadataT.getDescription() == null ? 0 : vr5Var.createString(modelMetadataT.getDescription());
        int iCreateString3 = modelMetadataT.getVersion() == null ? 0 : vr5Var.createString(modelMetadataT.getVersion());
        if (modelMetadataT.getSubgraphMetadata() != null) {
            int[] iArr = new int[modelMetadataT.getSubgraphMetadata().length];
            int i = 0;
            for (SubGraphMetadataT subGraphMetadataT : modelMetadataT.getSubgraphMetadata()) {
                iArr[i] = SubGraphMetadata.pack(vr5Var, subGraphMetadataT);
                i++;
            }
            iCreateSubgraphMetadataVector = createSubgraphMetadataVector(vr5Var, iArr);
        } else {
            iCreateSubgraphMetadataVector = 0;
        }
        int iCreateString4 = modelMetadataT.getAuthor() == null ? 0 : vr5Var.createString(modelMetadataT.getAuthor());
        int iCreateString5 = modelMetadataT.getLicense() == null ? 0 : vr5Var.createString(modelMetadataT.getLicense());
        if (modelMetadataT.getAssociatedFiles() != null) {
            int[] iArr2 = new int[modelMetadataT.getAssociatedFiles().length];
            int i2 = 0;
            for (AssociatedFileT associatedFileT : modelMetadataT.getAssociatedFiles()) {
                iArr2[i2] = AssociatedFile.pack(vr5Var, associatedFileT);
                i2++;
            }
            iCreateAssociatedFilesVector = createAssociatedFilesVector(vr5Var, iArr2);
        } else {
            iCreateAssociatedFilesVector = 0;
        }
        return createModelMetadata(vr5Var, iCreateString, iCreateString2, iCreateString3, iCreateSubgraphMetadataVector, iCreateString4, iCreateString5, iCreateAssociatedFilesVector, modelMetadataT.getMinParserVersion() != null ? vr5Var.createString(modelMetadataT.getMinParserVersion()) : 0);
    }

    public static void startAssociatedFilesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startModelMetadata(vr5 vr5Var) {
        vr5Var.startTable(8);
    }

    public static void startSubgraphMetadataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public ModelMetadata __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public AssociatedFile associatedFiles(int i) {
        return associatedFiles(new AssociatedFile(), i);
    }

    public int associatedFilesLength() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssociatedFile.Vector associatedFilesVector() {
        return associatedFilesVector(new AssociatedFile.Vector());
    }

    public String author() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer authorAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer authorInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 12, 1);
    }

    public String description() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer descriptionAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer descriptionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public String license() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer licenseAsByteBuffer() {
        return __vector_as_bytebuffer(14, 1);
    }

    public ByteBuffer licenseInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 14, 1);
    }

    public String minParserVersion() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer minParserVersionAsByteBuffer() {
        return __vector_as_bytebuffer(18, 1);
    }

    public ByteBuffer minParserVersionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 18, 1);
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

    public SubGraphMetadata subgraphMetadata(int i) {
        return subgraphMetadata(new SubGraphMetadata(), i);
    }

    public int subgraphMetadataLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public SubGraphMetadata.Vector subgraphMetadataVector() {
        return subgraphMetadataVector(new SubGraphMetadata.Vector());
    }

    public ModelMetadataT unpack() {
        ModelMetadataT modelMetadataT = new ModelMetadataT();
        unpackTo(modelMetadataT);
        return modelMetadataT;
    }

    public void unpackTo(ModelMetadataT modelMetadataT) {
        modelMetadataT.setName(name());
        modelMetadataT.setDescription(description());
        modelMetadataT.setVersion(version());
        SubGraphMetadataT[] subGraphMetadataTArr = new SubGraphMetadataT[subgraphMetadataLength()];
        int i = 0;
        while (true) {
            SubGraphMetadataT subGraphMetadataTUnpack = null;
            if (i >= subgraphMetadataLength()) {
                break;
            }
            if (subgraphMetadata(i) != null) {
                subGraphMetadataTUnpack = subgraphMetadata(i).unpack();
            }
            subGraphMetadataTArr[i] = subGraphMetadataTUnpack;
            i++;
        }
        modelMetadataT.setSubgraphMetadata(subGraphMetadataTArr);
        modelMetadataT.setAuthor(author());
        modelMetadataT.setLicense(license());
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[associatedFilesLength()];
        for (int i2 = 0; i2 < associatedFilesLength(); i2++) {
            associatedFileTArr[i2] = associatedFiles(i2) != null ? associatedFiles(i2).unpack() : null;
        }
        modelMetadataT.setAssociatedFiles(associatedFileTArr);
        modelMetadataT.setMinParserVersion(minParserVersion());
    }

    public String version() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer versionAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer versionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public static ModelMetadata getRootAsModelMetadata(ByteBuffer byteBuffer, ModelMetadata modelMetadata) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return modelMetadata.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public AssociatedFile associatedFiles(AssociatedFile associatedFile, int i) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return associatedFile.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public AssociatedFile.Vector associatedFilesVector(AssociatedFile.Vector vector) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public SubGraphMetadata subgraphMetadata(SubGraphMetadata subGraphMetadata, int i) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return subGraphMetadata.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public SubGraphMetadata.Vector subgraphMetadataVector(SubGraphMetadata.Vector vector) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
