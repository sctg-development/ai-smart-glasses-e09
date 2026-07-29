package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ScoreThresholdingOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ScoreThresholdingOptions get(int i) {
            return get(new ScoreThresholdingOptions(), i);
        }

        public ScoreThresholdingOptions get(ScoreThresholdingOptions scoreThresholdingOptions, int i) {
            return scoreThresholdingOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addGlobalScoreThreshold(vr5 vr5Var, float f) {
        vr5Var.addFloat(0, f, 0.0d);
    }

    public static int createScoreThresholdingOptions(vr5 vr5Var, float f) {
        vr5Var.startTable(1);
        addGlobalScoreThreshold(vr5Var, f);
        return endScoreThresholdingOptions(vr5Var);
    }

    public static int endScoreThresholdingOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ScoreThresholdingOptions getRootAsScoreThresholdingOptions(ByteBuffer byteBuffer) {
        return getRootAsScoreThresholdingOptions(byteBuffer, new ScoreThresholdingOptions());
    }

    public static int pack(vr5 vr5Var, ScoreThresholdingOptionsT scoreThresholdingOptionsT) {
        if (scoreThresholdingOptionsT == null) {
            return 0;
        }
        return createScoreThresholdingOptions(vr5Var, scoreThresholdingOptionsT.getGlobalScoreThreshold());
    }

    public static void startScoreThresholdingOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public ScoreThresholdingOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float globalScoreThreshold() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public ScoreThresholdingOptionsT unpack() {
        ScoreThresholdingOptionsT scoreThresholdingOptionsT = new ScoreThresholdingOptionsT();
        unpackTo(scoreThresholdingOptionsT);
        return scoreThresholdingOptionsT;
    }

    public void unpackTo(ScoreThresholdingOptionsT scoreThresholdingOptionsT) {
        scoreThresholdingOptionsT.setGlobalScoreThreshold(globalScoreThreshold());
    }

    public static ScoreThresholdingOptions getRootAsScoreThresholdingOptions(ByteBuffer byteBuffer, ScoreThresholdingOptions scoreThresholdingOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return scoreThresholdingOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
