package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LeakyReluOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LeakyReluOptions get(int i) {
            return get(new LeakyReluOptions(), i);
        }

        public LeakyReluOptions get(LeakyReluOptions leakyReluOptions, int i) {
            return leakyReluOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAlpha(vr5 vr5Var, float f) {
        vr5Var.addFloat(0, f, 0.0d);
    }

    public static int createLeakyReluOptions(vr5 vr5Var, float f) {
        vr5Var.startTable(1);
        addAlpha(vr5Var, f);
        return endLeakyReluOptions(vr5Var);
    }

    public static int endLeakyReluOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LeakyReluOptions getRootAsLeakyReluOptions(ByteBuffer byteBuffer) {
        return getRootAsLeakyReluOptions(byteBuffer, new LeakyReluOptions());
    }

    public static int pack(vr5 vr5Var, LeakyReluOptionsT leakyReluOptionsT) {
        if (leakyReluOptionsT == null) {
            return 0;
        }
        return createLeakyReluOptions(vr5Var, leakyReluOptionsT.getAlpha());
    }

    public static void startLeakyReluOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public LeakyReluOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float alpha() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public LeakyReluOptionsT unpack() {
        LeakyReluOptionsT leakyReluOptionsT = new LeakyReluOptionsT();
        unpackTo(leakyReluOptionsT);
        return leakyReluOptionsT;
    }

    public void unpackTo(LeakyReluOptionsT leakyReluOptionsT) {
        leakyReluOptionsT.setAlpha(alpha());
    }

    public static LeakyReluOptions getRootAsLeakyReluOptions(ByteBuffer byteBuffer, LeakyReluOptions leakyReluOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return leakyReluOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
