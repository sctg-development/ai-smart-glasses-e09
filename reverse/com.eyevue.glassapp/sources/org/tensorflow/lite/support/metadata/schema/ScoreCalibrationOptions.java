package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ScoreCalibrationOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ScoreCalibrationOptions get(int i) {
            return get(new ScoreCalibrationOptions(), i);
        }

        public ScoreCalibrationOptions get(ScoreCalibrationOptions scoreCalibrationOptions, int i) {
            return scoreCalibrationOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDefaultScore(vr5 vr5Var, float f) {
        vr5Var.addFloat(1, f, 0.0d);
    }

    public static void addScoreTransformation(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createScoreCalibrationOptions(vr5 vr5Var, byte b, float f) {
        vr5Var.startTable(2);
        addDefaultScore(vr5Var, f);
        addScoreTransformation(vr5Var, b);
        return endScoreCalibrationOptions(vr5Var);
    }

    public static int endScoreCalibrationOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ScoreCalibrationOptions getRootAsScoreCalibrationOptions(ByteBuffer byteBuffer) {
        return getRootAsScoreCalibrationOptions(byteBuffer, new ScoreCalibrationOptions());
    }

    public static int pack(vr5 vr5Var, ScoreCalibrationOptionsT scoreCalibrationOptionsT) {
        if (scoreCalibrationOptionsT == null) {
            return 0;
        }
        return createScoreCalibrationOptions(vr5Var, scoreCalibrationOptionsT.getScoreTransformation(), scoreCalibrationOptionsT.getDefaultScore());
    }

    public static void startScoreCalibrationOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ScoreCalibrationOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float defaultScore() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public byte scoreTransformation() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ScoreCalibrationOptionsT unpack() {
        ScoreCalibrationOptionsT scoreCalibrationOptionsT = new ScoreCalibrationOptionsT();
        unpackTo(scoreCalibrationOptionsT);
        return scoreCalibrationOptionsT;
    }

    public void unpackTo(ScoreCalibrationOptionsT scoreCalibrationOptionsT) {
        scoreCalibrationOptionsT.setScoreTransformation(scoreTransformation());
        scoreCalibrationOptionsT.setDefaultScore(defaultScore());
    }

    public static ScoreCalibrationOptions getRootAsScoreCalibrationOptions(ByteBuffer byteBuffer, ScoreCalibrationOptions scoreCalibrationOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return scoreCalibrationOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
