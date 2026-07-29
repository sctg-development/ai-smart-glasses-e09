package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class FakeQuantOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public FakeQuantOptions get(int i) {
            return get(new FakeQuantOptions(), i);
        }

        public FakeQuantOptions get(FakeQuantOptions fakeQuantOptions, int i) {
            return fakeQuantOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addMax(vr5 vr5Var, float f) {
        vr5Var.addFloat(1, f, 0.0d);
    }

    public static void addMin(vr5 vr5Var, float f) {
        vr5Var.addFloat(0, f, 0.0d);
    }

    public static void addNarrowRange(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(3, z, false);
    }

    public static void addNumBits(vr5 vr5Var, int i) {
        vr5Var.addInt(2, i, 0);
    }

    public static int createFakeQuantOptions(vr5 vr5Var, float f, float f2, int i, boolean z) {
        vr5Var.startTable(4);
        addNumBits(vr5Var, i);
        addMax(vr5Var, f2);
        addMin(vr5Var, f);
        addNarrowRange(vr5Var, z);
        return endFakeQuantOptions(vr5Var);
    }

    public static int endFakeQuantOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static FakeQuantOptions getRootAsFakeQuantOptions(ByteBuffer byteBuffer) {
        return getRootAsFakeQuantOptions(byteBuffer, new FakeQuantOptions());
    }

    public static int pack(vr5 vr5Var, FakeQuantOptionsT fakeQuantOptionsT) {
        if (fakeQuantOptionsT == null) {
            return 0;
        }
        return createFakeQuantOptions(vr5Var, fakeQuantOptionsT.getMin(), fakeQuantOptionsT.getMax(), fakeQuantOptionsT.getNumBits(), fakeQuantOptionsT.getNarrowRange());
    }

    public static void startFakeQuantOptions(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public FakeQuantOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float max() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public float min() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public boolean narrowRange() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public int numBits() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public FakeQuantOptionsT unpack() {
        FakeQuantOptionsT fakeQuantOptionsT = new FakeQuantOptionsT();
        unpackTo(fakeQuantOptionsT);
        return fakeQuantOptionsT;
    }

    public void unpackTo(FakeQuantOptionsT fakeQuantOptionsT) {
        fakeQuantOptionsT.setMin(min());
        fakeQuantOptionsT.setMax(max());
        fakeQuantOptionsT.setNumBits(numBits());
        fakeQuantOptionsT.setNarrowRange(narrowRange());
    }

    public static FakeQuantOptions getRootAsFakeQuantOptions(ByteBuffer byteBuffer, FakeQuantOptions fakeQuantOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return fakeQuantOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
