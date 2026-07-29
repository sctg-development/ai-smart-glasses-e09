package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class StridedSliceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public StridedSliceOptions get(int i) {
            return get(new StridedSliceOptions(), i);
        }

        public StridedSliceOptions get(StridedSliceOptions stridedSliceOptions, int i) {
            return stridedSliceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBeginMask(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static void addEllipsisMask(vr5 vr5Var, int i) {
        vr5Var.addInt(2, i, 0);
    }

    public static void addEndMask(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addNewAxisMask(vr5 vr5Var, int i) {
        vr5Var.addInt(3, i, 0);
    }

    public static void addOffset(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(5, z, false);
    }

    public static void addShrinkAxisMask(vr5 vr5Var, int i) {
        vr5Var.addInt(4, i, 0);
    }

    public static int createStridedSliceOptions(vr5 vr5Var, int i, int i2, int i3, int i4, int i5, boolean z) {
        vr5Var.startTable(6);
        addShrinkAxisMask(vr5Var, i5);
        addNewAxisMask(vr5Var, i4);
        addEllipsisMask(vr5Var, i3);
        addEndMask(vr5Var, i2);
        addBeginMask(vr5Var, i);
        addOffset(vr5Var, z);
        return endStridedSliceOptions(vr5Var);
    }

    public static int endStridedSliceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static StridedSliceOptions getRootAsStridedSliceOptions(ByteBuffer byteBuffer) {
        return getRootAsStridedSliceOptions(byteBuffer, new StridedSliceOptions());
    }

    public static int pack(vr5 vr5Var, StridedSliceOptionsT stridedSliceOptionsT) {
        if (stridedSliceOptionsT == null) {
            return 0;
        }
        return createStridedSliceOptions(vr5Var, stridedSliceOptionsT.getBeginMask(), stridedSliceOptionsT.getEndMask(), stridedSliceOptionsT.getEllipsisMask(), stridedSliceOptionsT.getNewAxisMask(), stridedSliceOptionsT.getShrinkAxisMask(), stridedSliceOptionsT.getOffset());
    }

    public static void startStridedSliceOptions(vr5 vr5Var) {
        vr5Var.startTable(6);
    }

    public StridedSliceOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int beginMask() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int ellipsisMask() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int endMask() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int newAxisMask() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public boolean offset() {
        int i__offset = __offset(14);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public int shrinkAxisMask() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public StridedSliceOptionsT unpack() {
        StridedSliceOptionsT stridedSliceOptionsT = new StridedSliceOptionsT();
        unpackTo(stridedSliceOptionsT);
        return stridedSliceOptionsT;
    }

    public void unpackTo(StridedSliceOptionsT stridedSliceOptionsT) {
        stridedSliceOptionsT.setBeginMask(beginMask());
        stridedSliceOptionsT.setEndMask(endMask());
        stridedSliceOptionsT.setEllipsisMask(ellipsisMask());
        stridedSliceOptionsT.setNewAxisMask(newAxisMask());
        stridedSliceOptionsT.setShrinkAxisMask(shrinkAxisMask());
        stridedSliceOptionsT.setOffset(offset());
    }

    public static StridedSliceOptions getRootAsStridedSliceOptions(ByteBuffer byteBuffer, StridedSliceOptions stridedSliceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return stridedSliceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
