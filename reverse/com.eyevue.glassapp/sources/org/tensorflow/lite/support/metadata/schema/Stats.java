package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.xt5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Stats extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Stats get(int i) {
            return get(new Stats(), i);
        }

        public Stats get(Stats stats, int i) {
            return stats.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addMax(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addMin(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createMaxVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createMinVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createStats(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addMin(vr5Var, i2);
        addMax(vr5Var, i);
        return endStats(vr5Var);
    }

    public static int endStats(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Stats getRootAsStats(ByteBuffer byteBuffer) {
        return getRootAsStats(byteBuffer, new Stats());
    }

    public static int pack(vr5 vr5Var, StatsT statsT) {
        if (statsT == null) {
            return 0;
        }
        return createStats(vr5Var, statsT.getMax() != null ? createMaxVector(vr5Var, statsT.getMax()) : 0, statsT.getMin() != null ? createMinVector(vr5Var, statsT.getMin()) : 0);
    }

    public static void startMaxVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startMinVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startStats(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public Stats __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float max(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer maxAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer maxInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int maxLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 maxVector() {
        return maxVector(new xt5());
    }

    public float min(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer minAsByteBuffer() {
        return __vector_as_bytebuffer(6, 4);
    }

    public ByteBuffer minInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 4);
    }

    public int minLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 minVector() {
        return minVector(new xt5());
    }

    public StatsT unpack() {
        StatsT statsT = new StatsT();
        unpackTo(statsT);
        return statsT;
    }

    public void unpackTo(StatsT statsT) {
        float[] fArr = new float[maxLength()];
        for (int i = 0; i < maxLength(); i++) {
            fArr[i] = max(i);
        }
        statsT.setMax(fArr);
        float[] fArr2 = new float[minLength()];
        for (int i2 = 0; i2 < minLength(); i2++) {
            fArr2[i2] = min(i2);
        }
        statsT.setMin(fArr2);
    }

    public static Stats getRootAsStats(ByteBuffer byteBuffer, Stats stats) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return stats.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public xt5 maxVector(xt5 xt5Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public xt5 minVector(xt5 xt5Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
