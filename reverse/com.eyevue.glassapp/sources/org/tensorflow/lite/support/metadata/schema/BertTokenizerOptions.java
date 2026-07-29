package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BertTokenizerOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BertTokenizerOptions get(int i) {
            return get(new BertTokenizerOptions(), i);
        }

        public BertTokenizerOptions get(BertTokenizerOptions bertTokenizerOptions, int i) {
            return bertTokenizerOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addVocabFile(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createBertTokenizerOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addVocabFile(vr5Var, i);
        return endBertTokenizerOptions(vr5Var);
    }

    public static int createVocabFileVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endBertTokenizerOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BertTokenizerOptions getRootAsBertTokenizerOptions(ByteBuffer byteBuffer) {
        return getRootAsBertTokenizerOptions(byteBuffer, new BertTokenizerOptions());
    }

    public static int pack(vr5 vr5Var, BertTokenizerOptionsT bertTokenizerOptionsT) {
        int iCreateVocabFileVector = 0;
        if (bertTokenizerOptionsT == null) {
            return 0;
        }
        if (bertTokenizerOptionsT.getVocabFile() != null) {
            int[] iArr = new int[bertTokenizerOptionsT.getVocabFile().length];
            AssociatedFileT[] vocabFile = bertTokenizerOptionsT.getVocabFile();
            int length = vocabFile.length;
            int i = 0;
            while (iCreateVocabFileVector < length) {
                iArr[i] = AssociatedFile.pack(vr5Var, vocabFile[iCreateVocabFileVector]);
                i++;
                iCreateVocabFileVector++;
            }
            iCreateVocabFileVector = createVocabFileVector(vr5Var, iArr);
        }
        return createBertTokenizerOptions(vr5Var, iCreateVocabFileVector);
    }

    public static void startBertTokenizerOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public static void startVocabFileVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public BertTokenizerOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public BertTokenizerOptionsT unpack() {
        BertTokenizerOptionsT bertTokenizerOptionsT = new BertTokenizerOptionsT();
        unpackTo(bertTokenizerOptionsT);
        return bertTokenizerOptionsT;
    }

    public void unpackTo(BertTokenizerOptionsT bertTokenizerOptionsT) {
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[vocabFileLength()];
        for (int i = 0; i < vocabFileLength(); i++) {
            associatedFileTArr[i] = vocabFile(i) != null ? vocabFile(i).unpack() : null;
        }
        bertTokenizerOptionsT.setVocabFile(associatedFileTArr);
    }

    public AssociatedFile vocabFile(int i) {
        return vocabFile(new AssociatedFile(), i);
    }

    public int vocabFileLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssociatedFile.Vector vocabFileVector() {
        return vocabFileVector(new AssociatedFile.Vector());
    }

    public static BertTokenizerOptions getRootAsBertTokenizerOptions(ByteBuffer byteBuffer, BertTokenizerOptions bertTokenizerOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bertTokenizerOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public AssociatedFile vocabFile(AssociatedFile associatedFile, int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return associatedFile.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public AssociatedFile.Vector vocabFileVector(AssociatedFile.Vector vector) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
