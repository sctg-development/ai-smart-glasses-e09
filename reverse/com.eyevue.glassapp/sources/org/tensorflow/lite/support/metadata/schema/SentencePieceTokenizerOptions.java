package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SentencePieceTokenizerOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SentencePieceTokenizerOptions get(int i) {
            return get(new SentencePieceTokenizerOptions(), i);
        }

        public SentencePieceTokenizerOptions get(SentencePieceTokenizerOptions sentencePieceTokenizerOptions, int i) {
            return sentencePieceTokenizerOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addSentencePieceModel(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addVocabFile(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createSentencePieceModelVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSentencePieceTokenizerOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addVocabFile(vr5Var, i2);
        addSentencePieceModel(vr5Var, i);
        return endSentencePieceTokenizerOptions(vr5Var);
    }

    public static int createVocabFileVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endSentencePieceTokenizerOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SentencePieceTokenizerOptions getRootAsSentencePieceTokenizerOptions(ByteBuffer byteBuffer) {
        return getRootAsSentencePieceTokenizerOptions(byteBuffer, new SentencePieceTokenizerOptions());
    }

    public static int pack(vr5 vr5Var, SentencePieceTokenizerOptionsT sentencePieceTokenizerOptionsT) {
        int iCreateSentencePieceModelVector;
        int iCreateVocabFileVector = 0;
        if (sentencePieceTokenizerOptionsT == null) {
            return 0;
        }
        if (sentencePieceTokenizerOptionsT.getSentencePieceModel() != null) {
            int[] iArr = new int[sentencePieceTokenizerOptionsT.getSentencePieceModel().length];
            int i = 0;
            for (AssociatedFileT associatedFileT : sentencePieceTokenizerOptionsT.getSentencePieceModel()) {
                iArr[i] = AssociatedFile.pack(vr5Var, associatedFileT);
                i++;
            }
            iCreateSentencePieceModelVector = createSentencePieceModelVector(vr5Var, iArr);
        } else {
            iCreateSentencePieceModelVector = 0;
        }
        if (sentencePieceTokenizerOptionsT.getVocabFile() != null) {
            int[] iArr2 = new int[sentencePieceTokenizerOptionsT.getVocabFile().length];
            AssociatedFileT[] vocabFile = sentencePieceTokenizerOptionsT.getVocabFile();
            int length = vocabFile.length;
            int i2 = 0;
            while (iCreateVocabFileVector < length) {
                iArr2[i2] = AssociatedFile.pack(vr5Var, vocabFile[iCreateVocabFileVector]);
                i2++;
                iCreateVocabFileVector++;
            }
            iCreateVocabFileVector = createVocabFileVector(vr5Var, iArr2);
        }
        return createSentencePieceTokenizerOptions(vr5Var, iCreateSentencePieceModelVector, iCreateVocabFileVector);
    }

    public static void startSentencePieceModelVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSentencePieceTokenizerOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public static void startVocabFileVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public SentencePieceTokenizerOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public AssociatedFile sentencePieceModel(int i) {
        return sentencePieceModel(new AssociatedFile(), i);
    }

    public int sentencePieceModelLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssociatedFile.Vector sentencePieceModelVector() {
        return sentencePieceModelVector(new AssociatedFile.Vector());
    }

    public SentencePieceTokenizerOptionsT unpack() {
        SentencePieceTokenizerOptionsT sentencePieceTokenizerOptionsT = new SentencePieceTokenizerOptionsT();
        unpackTo(sentencePieceTokenizerOptionsT);
        return sentencePieceTokenizerOptionsT;
    }

    public void unpackTo(SentencePieceTokenizerOptionsT sentencePieceTokenizerOptionsT) {
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[sentencePieceModelLength()];
        int i = 0;
        while (true) {
            AssociatedFileT associatedFileTUnpack = null;
            if (i >= sentencePieceModelLength()) {
                break;
            }
            if (sentencePieceModel(i) != null) {
                associatedFileTUnpack = sentencePieceModel(i).unpack();
            }
            associatedFileTArr[i] = associatedFileTUnpack;
            i++;
        }
        sentencePieceTokenizerOptionsT.setSentencePieceModel(associatedFileTArr);
        AssociatedFileT[] associatedFileTArr2 = new AssociatedFileT[vocabFileLength()];
        for (int i2 = 0; i2 < vocabFileLength(); i2++) {
            associatedFileTArr2[i2] = vocabFile(i2) != null ? vocabFile(i2).unpack() : null;
        }
        sentencePieceTokenizerOptionsT.setVocabFile(associatedFileTArr2);
    }

    public AssociatedFile vocabFile(int i) {
        return vocabFile(new AssociatedFile(), i);
    }

    public int vocabFileLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssociatedFile.Vector vocabFileVector() {
        return vocabFileVector(new AssociatedFile.Vector());
    }

    public static SentencePieceTokenizerOptions getRootAsSentencePieceTokenizerOptions(ByteBuffer byteBuffer, SentencePieceTokenizerOptions sentencePieceTokenizerOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return sentencePieceTokenizerOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public AssociatedFile sentencePieceModel(AssociatedFile associatedFile, int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return associatedFile.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public AssociatedFile.Vector sentencePieceModelVector(AssociatedFile.Vector vector) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public AssociatedFile vocabFile(AssociatedFile associatedFile, int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return associatedFile.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public AssociatedFile.Vector vocabFileVector(AssociatedFile.Vector vector) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
