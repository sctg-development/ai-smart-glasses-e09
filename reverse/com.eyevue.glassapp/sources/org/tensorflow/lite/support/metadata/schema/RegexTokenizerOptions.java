package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class RegexTokenizerOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public RegexTokenizerOptions get(int i) {
            return get(new RegexTokenizerOptions(), i);
        }

        public RegexTokenizerOptions get(RegexTokenizerOptions regexTokenizerOptions, int i) {
            return regexTokenizerOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDelimRegexPattern(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addVocabFile(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createRegexTokenizerOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addVocabFile(vr5Var, i2);
        addDelimRegexPattern(vr5Var, i);
        return endRegexTokenizerOptions(vr5Var);
    }

    public static int createVocabFileVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endRegexTokenizerOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static RegexTokenizerOptions getRootAsRegexTokenizerOptions(ByteBuffer byteBuffer) {
        return getRootAsRegexTokenizerOptions(byteBuffer, new RegexTokenizerOptions());
    }

    public static int pack(vr5 vr5Var, RegexTokenizerOptionsT regexTokenizerOptionsT) {
        int iCreateVocabFileVector = 0;
        if (regexTokenizerOptionsT == null) {
            return 0;
        }
        int iCreateString = regexTokenizerOptionsT.getDelimRegexPattern() == null ? 0 : vr5Var.createString(regexTokenizerOptionsT.getDelimRegexPattern());
        if (regexTokenizerOptionsT.getVocabFile() != null) {
            int[] iArr = new int[regexTokenizerOptionsT.getVocabFile().length];
            AssociatedFileT[] vocabFile = regexTokenizerOptionsT.getVocabFile();
            int length = vocabFile.length;
            int i = 0;
            while (iCreateVocabFileVector < length) {
                iArr[i] = AssociatedFile.pack(vr5Var, vocabFile[iCreateVocabFileVector]);
                i++;
                iCreateVocabFileVector++;
            }
            iCreateVocabFileVector = createVocabFileVector(vr5Var, iArr);
        }
        return createRegexTokenizerOptions(vr5Var, iCreateString, iCreateVocabFileVector);
    }

    public static void startRegexTokenizerOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public static void startVocabFileVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public RegexTokenizerOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public String delimRegexPattern() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer delimRegexPatternAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer delimRegexPatternInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public RegexTokenizerOptionsT unpack() {
        RegexTokenizerOptionsT regexTokenizerOptionsT = new RegexTokenizerOptionsT();
        unpackTo(regexTokenizerOptionsT);
        return regexTokenizerOptionsT;
    }

    public void unpackTo(RegexTokenizerOptionsT regexTokenizerOptionsT) {
        regexTokenizerOptionsT.setDelimRegexPattern(delimRegexPattern());
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[vocabFileLength()];
        for (int i = 0; i < vocabFileLength(); i++) {
            associatedFileTArr[i] = vocabFile(i) != null ? vocabFile(i).unpack() : null;
        }
        regexTokenizerOptionsT.setVocabFile(associatedFileTArr);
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

    public static RegexTokenizerOptions getRootAsRegexTokenizerOptions(ByteBuffer byteBuffer, RegexTokenizerOptions regexTokenizerOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return regexTokenizerOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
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
