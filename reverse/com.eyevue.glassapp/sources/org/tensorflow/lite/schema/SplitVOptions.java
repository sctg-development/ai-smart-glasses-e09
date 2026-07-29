package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SplitVOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SplitVOptions get(int i) {
            return get(new SplitVOptions(), i);
        }

        public SplitVOptions get(SplitVOptions splitVOptions, int i) {
            return splitVOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addNumSplits(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createSplitVOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addNumSplits(vr5Var, i);
        return endSplitVOptions(vr5Var);
    }

    public static int endSplitVOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SplitVOptions getRootAsSplitVOptions(ByteBuffer byteBuffer) {
        return getRootAsSplitVOptions(byteBuffer, new SplitVOptions());
    }

    public static int pack(vr5 vr5Var, SplitVOptionsT splitVOptionsT) {
        if (splitVOptionsT == null) {
            return 0;
        }
        return createSplitVOptions(vr5Var, splitVOptionsT.getNumSplits());
    }

    public static void startSplitVOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public SplitVOptions __assign(int i, ByteBuffer byteBuffer) {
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

    public SplitVOptionsT unpack() {
        SplitVOptionsT splitVOptionsT = new SplitVOptionsT();
        unpackTo(splitVOptionsT);
        return splitVOptionsT;
    }

    public void unpackTo(SplitVOptionsT splitVOptionsT) {
        splitVOptionsT.setNumSplits(numSplits());
    }

    public static SplitVOptions getRootAsSplitVOptions(ByteBuffer byteBuffer, SplitVOptions splitVOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return splitVOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
