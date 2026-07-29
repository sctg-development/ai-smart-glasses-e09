package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UnpackOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnpackOptions get(int i) {
            return get(new UnpackOptions(), i);
        }

        public UnpackOptions get(UnpackOptions unpackOptions, int i) {
            return unpackOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAxis(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addNum(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createUnpackOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addAxis(vr5Var, i2);
        addNum(vr5Var, i);
        return endUnpackOptions(vr5Var);
    }

    public static int endUnpackOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UnpackOptions getRootAsUnpackOptions(ByteBuffer byteBuffer) {
        return getRootAsUnpackOptions(byteBuffer, new UnpackOptions());
    }

    public static int pack(vr5 vr5Var, UnpackOptionsT unpackOptionsT) {
        if (unpackOptionsT == null) {
            return 0;
        }
        return createUnpackOptions(vr5Var, unpackOptionsT.getNum(), unpackOptionsT.getAxis());
    }

    public static void startUnpackOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public UnpackOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int axis() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int num() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public UnpackOptionsT unpack() {
        UnpackOptionsT unpackOptionsT = new UnpackOptionsT();
        unpackTo(unpackOptionsT);
        return unpackOptionsT;
    }

    public void unpackTo(UnpackOptionsT unpackOptionsT) {
        unpackOptionsT.setNum(num());
        unpackOptionsT.setAxis(axis());
    }

    public static UnpackOptions getRootAsUnpackOptions(ByteBuffer byteBuffer, UnpackOptions unpackOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unpackOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
