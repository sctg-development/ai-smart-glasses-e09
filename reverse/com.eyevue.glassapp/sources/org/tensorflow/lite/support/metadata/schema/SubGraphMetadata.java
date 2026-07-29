package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SubGraphMetadata extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SubGraphMetadata get(int i) {
            return get(new SubGraphMetadata(), i);
        }

        public SubGraphMetadata get(SubGraphMetadata subGraphMetadata, int i) {
            return subGraphMetadata.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAssociatedFiles(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addCustomMetadata(vr5 vr5Var, int i) {
        vr5Var.addOffset(9, i, 0);
    }

    public static void addDescription(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addInputProcessUnits(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static void addInputTensorGroups(vr5 vr5Var, int i) {
        vr5Var.addOffset(7, i, 0);
    }

    public static void addInputTensorMetadata(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addOutputProcessUnits(vr5 vr5Var, int i) {
        vr5Var.addOffset(6, i, 0);
    }

    public static void addOutputTensorGroups(vr5 vr5Var, int i) {
        vr5Var.addOffset(8, i, 0);
    }

    public static void addOutputTensorMetadata(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static int createAssociatedFilesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createCustomMetadataVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createInputProcessUnitsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createInputTensorGroupsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createInputTensorMetadataVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOutputProcessUnitsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOutputTensorGroupsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOutputTensorMetadataVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSubGraphMetadata(vr5 vr5Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        vr5Var.startTable(10);
        addCustomMetadata(vr5Var, i10);
        addOutputTensorGroups(vr5Var, i9);
        addInputTensorGroups(vr5Var, i8);
        addOutputProcessUnits(vr5Var, i7);
        addInputProcessUnits(vr5Var, i6);
        addAssociatedFiles(vr5Var, i5);
        addOutputTensorMetadata(vr5Var, i4);
        addInputTensorMetadata(vr5Var, i3);
        addDescription(vr5Var, i2);
        addName(vr5Var, i);
        return endSubGraphMetadata(vr5Var);
    }

    public static int endSubGraphMetadata(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SubGraphMetadata getRootAsSubGraphMetadata(ByteBuffer byteBuffer) {
        return getRootAsSubGraphMetadata(byteBuffer, new SubGraphMetadata());
    }

    public static int pack(vr5 vr5Var, SubGraphMetadataT subGraphMetadataT) {
        int iCreateInputTensorMetadataVector;
        int iCreateOutputTensorMetadataVector;
        int iCreateAssociatedFilesVector;
        int iCreateInputProcessUnitsVector;
        int iCreateOutputProcessUnitsVector;
        int iCreateInputTensorGroupsVector;
        int iCreateOutputTensorGroupsVector;
        int iCreateCustomMetadataVector = 0;
        if (subGraphMetadataT == null) {
            return 0;
        }
        int iCreateString = subGraphMetadataT.getName() == null ? 0 : vr5Var.createString(subGraphMetadataT.getName());
        int iCreateString2 = subGraphMetadataT.getDescription() == null ? 0 : vr5Var.createString(subGraphMetadataT.getDescription());
        if (subGraphMetadataT.getInputTensorMetadata() != null) {
            int[] iArr = new int[subGraphMetadataT.getInputTensorMetadata().length];
            int i = 0;
            for (TensorMetadataT tensorMetadataT : subGraphMetadataT.getInputTensorMetadata()) {
                iArr[i] = TensorMetadata.pack(vr5Var, tensorMetadataT);
                i++;
            }
            iCreateInputTensorMetadataVector = createInputTensorMetadataVector(vr5Var, iArr);
        } else {
            iCreateInputTensorMetadataVector = 0;
        }
        if (subGraphMetadataT.getOutputTensorMetadata() != null) {
            int[] iArr2 = new int[subGraphMetadataT.getOutputTensorMetadata().length];
            int i2 = 0;
            for (TensorMetadataT tensorMetadataT2 : subGraphMetadataT.getOutputTensorMetadata()) {
                iArr2[i2] = TensorMetadata.pack(vr5Var, tensorMetadataT2);
                i2++;
            }
            iCreateOutputTensorMetadataVector = createOutputTensorMetadataVector(vr5Var, iArr2);
        } else {
            iCreateOutputTensorMetadataVector = 0;
        }
        if (subGraphMetadataT.getAssociatedFiles() != null) {
            int[] iArr3 = new int[subGraphMetadataT.getAssociatedFiles().length];
            int i3 = 0;
            for (AssociatedFileT associatedFileT : subGraphMetadataT.getAssociatedFiles()) {
                iArr3[i3] = AssociatedFile.pack(vr5Var, associatedFileT);
                i3++;
            }
            iCreateAssociatedFilesVector = createAssociatedFilesVector(vr5Var, iArr3);
        } else {
            iCreateAssociatedFilesVector = 0;
        }
        if (subGraphMetadataT.getInputProcessUnits() != null) {
            int[] iArr4 = new int[subGraphMetadataT.getInputProcessUnits().length];
            int i4 = 0;
            for (ProcessUnitT processUnitT : subGraphMetadataT.getInputProcessUnits()) {
                iArr4[i4] = ProcessUnit.pack(vr5Var, processUnitT);
                i4++;
            }
            iCreateInputProcessUnitsVector = createInputProcessUnitsVector(vr5Var, iArr4);
        } else {
            iCreateInputProcessUnitsVector = 0;
        }
        if (subGraphMetadataT.getOutputProcessUnits() != null) {
            int[] iArr5 = new int[subGraphMetadataT.getOutputProcessUnits().length];
            int i5 = 0;
            for (ProcessUnitT processUnitT2 : subGraphMetadataT.getOutputProcessUnits()) {
                iArr5[i5] = ProcessUnit.pack(vr5Var, processUnitT2);
                i5++;
            }
            iCreateOutputProcessUnitsVector = createOutputProcessUnitsVector(vr5Var, iArr5);
        } else {
            iCreateOutputProcessUnitsVector = 0;
        }
        if (subGraphMetadataT.getInputTensorGroups() != null) {
            int[] iArr6 = new int[subGraphMetadataT.getInputTensorGroups().length];
            int i6 = 0;
            for (TensorGroupT tensorGroupT : subGraphMetadataT.getInputTensorGroups()) {
                iArr6[i6] = TensorGroup.pack(vr5Var, tensorGroupT);
                i6++;
            }
            iCreateInputTensorGroupsVector = createInputTensorGroupsVector(vr5Var, iArr6);
        } else {
            iCreateInputTensorGroupsVector = 0;
        }
        if (subGraphMetadataT.getOutputTensorGroups() != null) {
            int[] iArr7 = new int[subGraphMetadataT.getOutputTensorGroups().length];
            int i7 = 0;
            for (TensorGroupT tensorGroupT2 : subGraphMetadataT.getOutputTensorGroups()) {
                iArr7[i7] = TensorGroup.pack(vr5Var, tensorGroupT2);
                i7++;
            }
            iCreateOutputTensorGroupsVector = createOutputTensorGroupsVector(vr5Var, iArr7);
        } else {
            iCreateOutputTensorGroupsVector = 0;
        }
        if (subGraphMetadataT.getCustomMetadata() != null) {
            int[] iArr8 = new int[subGraphMetadataT.getCustomMetadata().length];
            CustomMetadataT[] customMetadata = subGraphMetadataT.getCustomMetadata();
            int length = customMetadata.length;
            int i8 = 0;
            while (iCreateCustomMetadataVector < length) {
                iArr8[i8] = CustomMetadata.pack(vr5Var, customMetadata[iCreateCustomMetadataVector]);
                i8++;
                iCreateCustomMetadataVector++;
            }
            iCreateCustomMetadataVector = createCustomMetadataVector(vr5Var, iArr8);
        }
        return createSubGraphMetadata(vr5Var, iCreateString, iCreateString2, iCreateInputTensorMetadataVector, iCreateOutputTensorMetadataVector, iCreateAssociatedFilesVector, iCreateInputProcessUnitsVector, iCreateOutputProcessUnitsVector, iCreateInputTensorGroupsVector, iCreateOutputTensorGroupsVector, iCreateCustomMetadataVector);
    }

    public static void startAssociatedFilesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startCustomMetadataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startInputProcessUnitsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startInputTensorGroupsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startInputTensorMetadataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startOutputProcessUnitsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startOutputTensorGroupsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startOutputTensorMetadataVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSubGraphMetadata(vr5 vr5Var) {
        vr5Var.startTable(10);
    }

    public SubGraphMetadata __assign(int i, ByteBuffer byteBuffer) {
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
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssociatedFile.Vector associatedFilesVector() {
        return associatedFilesVector(new AssociatedFile.Vector());
    }

    public CustomMetadata customMetadata(int i) {
        return customMetadata(new CustomMetadata(), i);
    }

    public int customMetadataLength() {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public CustomMetadata.Vector customMetadataVector() {
        return customMetadataVector(new CustomMetadata.Vector());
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

    public ProcessUnit inputProcessUnits(int i) {
        return inputProcessUnits(new ProcessUnit(), i);
    }

    public int inputProcessUnitsLength() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ProcessUnit.Vector inputProcessUnitsVector() {
        return inputProcessUnitsVector(new ProcessUnit.Vector());
    }

    public TensorGroup inputTensorGroups(int i) {
        return inputTensorGroups(new TensorGroup(), i);
    }

    public int inputTensorGroupsLength() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public TensorGroup.Vector inputTensorGroupsVector() {
        return inputTensorGroupsVector(new TensorGroup.Vector());
    }

    public TensorMetadata inputTensorMetadata(int i) {
        return inputTensorMetadata(new TensorMetadata(), i);
    }

    public int inputTensorMetadataLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public TensorMetadata.Vector inputTensorMetadataVector() {
        return inputTensorMetadataVector(new TensorMetadata.Vector());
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

    public ProcessUnit outputProcessUnits(int i) {
        return outputProcessUnits(new ProcessUnit(), i);
    }

    public int outputProcessUnitsLength() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ProcessUnit.Vector outputProcessUnitsVector() {
        return outputProcessUnitsVector(new ProcessUnit.Vector());
    }

    public TensorGroup outputTensorGroups(int i) {
        return outputTensorGroups(new TensorGroup(), i);
    }

    public int outputTensorGroupsLength() {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public TensorGroup.Vector outputTensorGroupsVector() {
        return outputTensorGroupsVector(new TensorGroup.Vector());
    }

    public TensorMetadata outputTensorMetadata(int i) {
        return outputTensorMetadata(new TensorMetadata(), i);
    }

    public int outputTensorMetadataLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public TensorMetadata.Vector outputTensorMetadataVector() {
        return outputTensorMetadataVector(new TensorMetadata.Vector());
    }

    public SubGraphMetadataT unpack() {
        SubGraphMetadataT subGraphMetadataT = new SubGraphMetadataT();
        unpackTo(subGraphMetadataT);
        return subGraphMetadataT;
    }

    public void unpackTo(SubGraphMetadataT subGraphMetadataT) {
        subGraphMetadataT.setName(name());
        subGraphMetadataT.setDescription(description());
        TensorMetadataT[] tensorMetadataTArr = new TensorMetadataT[inputTensorMetadataLength()];
        int i = 0;
        while (true) {
            TensorMetadataT tensorMetadataTUnpack = null;
            if (i >= inputTensorMetadataLength()) {
                break;
            }
            if (inputTensorMetadata(i) != null) {
                tensorMetadataTUnpack = inputTensorMetadata(i).unpack();
            }
            tensorMetadataTArr[i] = tensorMetadataTUnpack;
            i++;
        }
        subGraphMetadataT.setInputTensorMetadata(tensorMetadataTArr);
        TensorMetadataT[] tensorMetadataTArr2 = new TensorMetadataT[outputTensorMetadataLength()];
        for (int i2 = 0; i2 < outputTensorMetadataLength(); i2++) {
            tensorMetadataTArr2[i2] = outputTensorMetadata(i2) != null ? outputTensorMetadata(i2).unpack() : null;
        }
        subGraphMetadataT.setOutputTensorMetadata(tensorMetadataTArr2);
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[associatedFilesLength()];
        for (int i3 = 0; i3 < associatedFilesLength(); i3++) {
            associatedFileTArr[i3] = associatedFiles(i3) != null ? associatedFiles(i3).unpack() : null;
        }
        subGraphMetadataT.setAssociatedFiles(associatedFileTArr);
        ProcessUnitT[] processUnitTArr = new ProcessUnitT[inputProcessUnitsLength()];
        for (int i4 = 0; i4 < inputProcessUnitsLength(); i4++) {
            processUnitTArr[i4] = inputProcessUnits(i4) != null ? inputProcessUnits(i4).unpack() : null;
        }
        subGraphMetadataT.setInputProcessUnits(processUnitTArr);
        ProcessUnitT[] processUnitTArr2 = new ProcessUnitT[outputProcessUnitsLength()];
        for (int i5 = 0; i5 < outputProcessUnitsLength(); i5++) {
            processUnitTArr2[i5] = outputProcessUnits(i5) != null ? outputProcessUnits(i5).unpack() : null;
        }
        subGraphMetadataT.setOutputProcessUnits(processUnitTArr2);
        TensorGroupT[] tensorGroupTArr = new TensorGroupT[inputTensorGroupsLength()];
        for (int i6 = 0; i6 < inputTensorGroupsLength(); i6++) {
            tensorGroupTArr[i6] = inputTensorGroups(i6) != null ? inputTensorGroups(i6).unpack() : null;
        }
        subGraphMetadataT.setInputTensorGroups(tensorGroupTArr);
        TensorGroupT[] tensorGroupTArr2 = new TensorGroupT[outputTensorGroupsLength()];
        for (int i7 = 0; i7 < outputTensorGroupsLength(); i7++) {
            tensorGroupTArr2[i7] = outputTensorGroups(i7) != null ? outputTensorGroups(i7).unpack() : null;
        }
        subGraphMetadataT.setOutputTensorGroups(tensorGroupTArr2);
        CustomMetadataT[] customMetadataTArr = new CustomMetadataT[customMetadataLength()];
        for (int i8 = 0; i8 < customMetadataLength(); i8++) {
            customMetadataTArr[i8] = customMetadata(i8) != null ? customMetadata(i8).unpack() : null;
        }
        subGraphMetadataT.setCustomMetadata(customMetadataTArr);
    }

    public static SubGraphMetadata getRootAsSubGraphMetadata(ByteBuffer byteBuffer, SubGraphMetadata subGraphMetadata) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return subGraphMetadata.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public AssociatedFile associatedFiles(AssociatedFile associatedFile, int i) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return associatedFile.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public AssociatedFile.Vector associatedFilesVector(AssociatedFile.Vector vector) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public CustomMetadata customMetadata(CustomMetadata customMetadata, int i) {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return customMetadata.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public CustomMetadata.Vector customMetadataVector(CustomMetadata.Vector vector) {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public ProcessUnit inputProcessUnits(ProcessUnit processUnit, int i) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return processUnit.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public ProcessUnit.Vector inputProcessUnitsVector(ProcessUnit.Vector vector) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public TensorGroup inputTensorGroups(TensorGroup tensorGroup, int i) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return tensorGroup.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public TensorGroup.Vector inputTensorGroupsVector(TensorGroup.Vector vector) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public TensorMetadata inputTensorMetadata(TensorMetadata tensorMetadata, int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return tensorMetadata.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public TensorMetadata.Vector inputTensorMetadataVector(TensorMetadata.Vector vector) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public ProcessUnit outputProcessUnits(ProcessUnit processUnit, int i) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return processUnit.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public ProcessUnit.Vector outputProcessUnitsVector(ProcessUnit.Vector vector) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public TensorGroup outputTensorGroups(TensorGroup tensorGroup, int i) {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return tensorGroup.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public TensorGroup.Vector outputTensorGroupsVector(TensorGroup.Vector vector) {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public TensorMetadata outputTensorMetadata(TensorMetadata tensorMetadata, int i) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return tensorMetadata.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public TensorMetadata.Vector outputTensorMetadataVector(TensorMetadata.Vector vector) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
