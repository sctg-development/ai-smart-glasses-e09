package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class RandomOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public RandomOptions get(int i) {
            return get(new RandomOptions(), i);
        }

        public RandomOptions get(RandomOptions randomOptions, int i) {
            return randomOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addSeed(vr5 vr5Var, long j) {
        vr5Var.addLong(0, j, 0L);
    }

    public static void addSeed2(vr5 vr5Var, long j) {
        vr5Var.addLong(1, j, 0L);
    }

    public static int createRandomOptions(vr5 vr5Var, long j, long j2) {
        vr5Var.startTable(2);
        addSeed2(vr5Var, j2);
        addSeed(vr5Var, j);
        return endRandomOptions(vr5Var);
    }

    public static int endRandomOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static RandomOptions getRootAsRandomOptions(ByteBuffer byteBuffer) {
        return getRootAsRandomOptions(byteBuffer, new RandomOptions());
    }

    public static int pack(vr5 vr5Var, RandomOptionsT randomOptionsT) {
        if (randomOptionsT == null) {
            return 0;
        }
        return createRandomOptions(vr5Var, randomOptionsT.getSeed(), randomOptionsT.getSeed2());
    }

    public static void startRandomOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public RandomOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public long seed() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public long seed2() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public RandomOptionsT unpack() {
        RandomOptionsT randomOptionsT = new RandomOptionsT();
        unpackTo(randomOptionsT);
        return randomOptionsT;
    }

    public void unpackTo(RandomOptionsT randomOptionsT) {
        randomOptionsT.setSeed(seed());
        randomOptionsT.setSeed2(seed2());
    }

    public static RandomOptions getRootAsRandomOptions(ByteBuffer byteBuffer, RandomOptions randomOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return randomOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
