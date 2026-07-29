package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SplitOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SplitOptions get(int i) {
            return get(new SplitOptions(), i);
        }

        public SplitOptions get(SplitOptions splitOptions, int i) {
            return splitOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addNumSplits(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createSplitOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addNumSplits(vr5Var, i);
        return endSplitOptions(vr5Var);
    }

    public static int endSplitOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SplitOptions getRootAsSplitOptions(ByteBuffer byteBuffer) {
        return getRootAsSplitOptions(byteBuffer, new SplitOptions());
    }

    public static int pack(vr5 vr5Var, SplitOptionsT splitOptionsT) {
        if (splitOptionsT == null) {
            return 0;
        }
        return createSplitOptions(vr5Var, splitOptionsT.getNumSplits());
    }

    public static void startSplitOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public SplitOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int numSplits() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public SplitOptionsT unpack() {
        SplitOptionsT splitOptionsT = new SplitOptionsT();
        unpackTo(splitOptionsT);
        return splitOptionsT;
    }

    public void unpackTo(SplitOptionsT splitOptionsT) {
        splitOptionsT.setNumSplits(numSplits());
    }

    public static SplitOptions getRootAsSplitOptions(ByteBuffer byteBuffer, SplitOptions splitOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return splitOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
