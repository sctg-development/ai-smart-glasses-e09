package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ProcessUnit extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ProcessUnit get(int i) {
            return get(new ProcessUnit(), i);
        }

        public ProcessUnit get(ProcessUnit processUnit, int i) {
            return processUnit.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addOptions(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addOptionsType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createProcessUnit(vr5 vr5Var, byte b, int i) {
        vr5Var.startTable(2);
        addOptions(vr5Var, i);
        addOptionsType(vr5Var, b);
        return endProcessUnit(vr5Var);
    }

    public static int endProcessUnit(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ProcessUnit getRootAsProcessUnit(ByteBuffer byteBuffer) {
        return getRootAsProcessUnit(byteBuffer, new ProcessUnit());
    }

    public static int pack(vr5 vr5Var, ProcessUnitT processUnitT) {
        if (processUnitT == null) {
            return 0;
        }
        return createProcessUnit(vr5Var, processUnitT.getOptions() == null ? (byte) 0 : processUnitT.getOptions().getType(), processUnitT.getOptions() != null ? ProcessUnitOptionsUnion.pack(vr5Var, processUnitT.getOptions()) : 0);
    }

    public static void startProcessUnit(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ProcessUnit __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public jvf options(jvf jvfVar) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __union(jvfVar, i__offset + this.bb_pos);
        }
        return null;
    }

    public byte optionsType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ProcessUnitT unpack() {
        ProcessUnitT processUnitT = new ProcessUnitT();
        unpackTo(processUnitT);
        return processUnitT;
    }

    public void unpackTo(ProcessUnitT processUnitT) {
        ProcessUnitOptionsUnion processUnitOptionsUnion = new ProcessUnitOptionsUnion();
        byte bOptionsType = optionsType();
        processUnitOptionsUnion.setType(bOptionsType);
        switch (bOptionsType) {
            case 1:
                jvf jvfVarOptions = options(new NormalizationOptions());
                processUnitOptionsUnion.setValue(jvfVarOptions != null ? ((NormalizationOptions) jvfVarOptions).unpack() : null);
                break;
            case 2:
                jvf jvfVarOptions2 = options(new ScoreCalibrationOptions());
                processUnitOptionsUnion.setValue(jvfVarOptions2 != null ? ((ScoreCalibrationOptions) jvfVarOptions2).unpack() : null);
                break;
            case 3:
                jvf jvfVarOptions3 = options(new ScoreThresholdingOptions());
                processUnitOptionsUnion.setValue(jvfVarOptions3 != null ? ((ScoreThresholdingOptions) jvfVarOptions3).unpack() : null);
                break;
            case 4:
                jvf jvfVarOptions4 = options(new BertTokenizerOptions());
                processUnitOptionsUnion.setValue(jvfVarOptions4 != null ? ((BertTokenizerOptions) jvfVarOptions4).unpack() : null);
                break;
            case 5:
                jvf jvfVarOptions5 = options(new SentencePieceTokenizerOptions());
                processUnitOptionsUnion.setValue(jvfVarOptions5 != null ? ((SentencePieceTokenizerOptions) jvfVarOptions5).unpack() : null);
                break;
            case 6:
                jvf jvfVarOptions6 = options(new RegexTokenizerOptions());
                processUnitOptionsUnion.setValue(jvfVarOptions6 != null ? ((RegexTokenizerOptions) jvfVarOptions6).unpack() : null);
                break;
        }
        processUnitT.setOptions(processUnitOptionsUnion);
    }

    public static ProcessUnit getRootAsProcessUnit(ByteBuffer byteBuffer, ProcessUnit processUnit) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return processUnit.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
