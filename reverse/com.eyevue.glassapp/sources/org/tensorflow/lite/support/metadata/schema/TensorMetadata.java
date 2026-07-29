package org.tensorflow.lite.support.metadata.schema;

import defpackage.flf;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TensorMetadata extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TensorMetadata get(int i) {
            return get(new TensorMetadata(), i);
        }

        public TensorMetadata get(TensorMetadata tensorMetadata, int i) {
            return tensorMetadata.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAssociatedFiles(vr5 vr5Var, int i) {
        vr5Var.addOffset(6, i, 0);
    }

    public static void addContent(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addDescription(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addDimensionNames(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addProcessUnits(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addStats(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static int createAssociatedFilesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createDimensionNamesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createProcessUnitsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createTensorMetadata(vr5 vr5Var, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        vr5Var.startTable(7);
        addAssociatedFiles(vr5Var, i7);
        addStats(vr5Var, i6);
        addProcessUnits(vr5Var, i5);
        addContent(vr5Var, i4);
        addDimensionNames(vr5Var, i3);
        addDescription(vr5Var, i2);
        addName(vr5Var, i);
        return endTensorMetadata(vr5Var);
    }

    public static int endTensorMetadata(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TensorMetadata getRootAsTensorMetadata(ByteBuffer byteBuffer) {
        return getRootAsTensorMetadata(byteBuffer, new TensorMetadata());
    }

    public static int pack(vr5 vr5Var, TensorMetadataT tensorMetadataT) {
        int iCreateDimensionNamesVector;
        int iCreateProcessUnitsVector;
        int iCreateAssociatedFilesVector = 0;
        if (tensorMetadataT == null) {
            return 0;
        }
        int iCreateString = tensorMetadataT.getName() == null ? 0 : vr5Var.createString(tensorMetadataT.getName());
        int iCreateString2 = tensorMetadataT.getDescription() == null ? 0 : vr5Var.createString(tensorMetadataT.getDescription());
        if (tensorMetadataT.getDimensionNames() != null) {
            int[] iArr = new int[tensorMetadataT.getDimensionNames().length];
            int i = 0;
            for (String str : tensorMetadataT.getDimensionNames()) {
                iArr[i] = vr5Var.createString(str);
                i++;
            }
            iCreateDimensionNamesVector = createDimensionNamesVector(vr5Var, iArr);
        } else {
            iCreateDimensionNamesVector = 0;
        }
        int iPack = tensorMetadataT.getContent() == null ? 0 : Content.pack(vr5Var, tensorMetadataT.getContent());
        if (tensorMetadataT.getProcessUnits() != null) {
            int[] iArr2 = new int[tensorMetadataT.getProcessUnits().length];
            int i2 = 0;
            for (ProcessUnitT processUnitT : tensorMetadataT.getProcessUnits()) {
                iArr2[i2] = ProcessUnit.pack(vr5Var, processUnitT);
                i2++;
            }
            iCreateProcessUnitsVector = createProcessUnitsVector(vr5Var, iArr2);
        } else {
            iCreateProcessUnitsVector = 0;
        }
        int iPack2 = tensorMetadataT.getStats() == null ? 0 : Stats.pack(vr5Var, tensorMetadataT.getStats());
        if (tensorMetadataT.getAssociatedFiles() != null) {
            int[] iArr3 = new int[tensorMetadataT.getAssociatedFiles().length];
            AssociatedFileT[] associatedFiles = tensorMetadataT.getAssociatedFiles();
            int length = associatedFiles.length;
            int i3 = 0;
            while (iCreateAssociatedFilesVector < length) {
                iArr3[i3] = AssociatedFile.pack(vr5Var, associatedFiles[iCreateAssociatedFilesVector]);
                i3++;
                iCreateAssociatedFilesVector++;
            }
            iCreateAssociatedFilesVector = createAssociatedFilesVector(vr5Var, iArr3);
        }
        return createTensorMetadata(vr5Var, iCreateString, iCreateString2, iCreateDimensionNamesVector, iPack, iCreateProcessUnitsVector, iPack2, iCreateAssociatedFilesVector);
    }

    public static void startAssociatedFilesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startDimensionNamesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startProcessUnitsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startTensorMetadata(vr5 vr5Var) {
        vr5Var.startTable(7);
    }

    public TensorMetadata __assign(int i, ByteBuffer byteBuffer) {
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

    public Content content() {
        return content(new Content());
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

    public String dimensionNames(int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(__vector(i__offset) + (i * 4));
        }
        return null;
    }

    public int dimensionNamesLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public flf dimensionNamesVector() {
        return dimensionNamesVector(new flf());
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

    public ProcessUnit processUnits(int i) {
        return processUnits(new ProcessUnit(), i);
    }

    public int processUnitsLength() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ProcessUnit.Vector processUnitsVector() {
        return processUnitsVector(new ProcessUnit.Vector());
    }

    public Stats stats() {
        return stats(new Stats());
    }

    public TensorMetadataT unpack() {
        TensorMetadataT tensorMetadataT = new TensorMetadataT();
        unpackTo(tensorMetadataT);
        return tensorMetadataT;
    }

    public void unpackTo(TensorMetadataT tensorMetadataT) {
        tensorMetadataT.setName(name());
        tensorMetadataT.setDescription(description());
        String[] strArr = new String[dimensionNamesLength()];
        for (int i = 0; i < dimensionNamesLength(); i++) {
            strArr[i] = dimensionNames(i);
        }
        tensorMetadataT.setDimensionNames(strArr);
        if (content() != null) {
            tensorMetadataT.setContent(content().unpack());
        } else {
            tensorMetadataT.setContent(null);
        }
        ProcessUnitT[] processUnitTArr = new ProcessUnitT[processUnitsLength()];
        for (int i2 = 0; i2 < processUnitsLength(); i2++) {
            processUnitTArr[i2] = processUnits(i2) != null ? processUnits(i2).unpack() : null;
        }
        tensorMetadataT.setProcessUnits(processUnitTArr);
        if (stats() != null) {
            tensorMetadataT.setStats(stats().unpack());
        } else {
            tensorMetadataT.setStats(null);
        }
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[associatedFilesLength()];
        for (int i3 = 0; i3 < associatedFilesLength(); i3++) {
            associatedFileTArr[i3] = associatedFiles(i3) != null ? associatedFiles(i3).unpack() : null;
        }
        tensorMetadataT.setAssociatedFiles(associatedFileTArr);
    }

    public static TensorMetadata getRootAsTensorMetadata(ByteBuffer byteBuffer, TensorMetadata tensorMetadata) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return tensorMetadata.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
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

    public Content content(Content content) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return content.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public flf dimensionNamesVector(flf flfVar) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return flfVar.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public ProcessUnit processUnits(ProcessUnit processUnit, int i) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return processUnit.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public ProcessUnit.Vector processUnitsVector(ProcessUnit.Vector vector) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public Stats stats(Stats stats) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return stats.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }
}
