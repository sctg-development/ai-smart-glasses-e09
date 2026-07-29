package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Pool2DOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Pool2DOptions get(int i) {
            return get(new Pool2DOptions(), i);
        }

        public Pool2DOptions get(Pool2DOptions pool2DOptions, int i) {
            return pool2DOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addFilterHeight(vr5 vr5Var, int i) {
        vr5Var.addInt(4, i, 0);
    }

    public static void addFilterWidth(vr5 vr5Var, int i) {
        vr5Var.addInt(3, i, 0);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(5, b, 0);
    }

    public static void addPadding(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addStrideH(vr5 vr5Var, int i) {
        vr5Var.addInt(2, i, 0);
    }

    public static void addStrideW(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static int createPool2DOptions(vr5 vr5Var, byte b, int i, int i2, int i3, int i4, byte b2) {
        vr5Var.startTable(6);
        addFilterHeight(vr5Var, i4);
        addFilterWidth(vr5Var, i3);
        addStrideH(vr5Var, i2);
        addStrideW(vr5Var, i);
        addFusedActivationFunction(vr5Var, b2);
        addPadding(vr5Var, b);
        return endPool2DOptions(vr5Var);
    }

    public static int endPool2DOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Pool2DOptions getRootAsPool2DOptions(ByteBuffer byteBuffer) {
        return getRootAsPool2DOptions(byteBuffer, new Pool2DOptions());
    }

    public static int pack(vr5 vr5Var, Pool2DOptionsT pool2DOptionsT) {
        if (pool2DOptionsT == null) {
            return 0;
        }
        return createPool2DOptions(vr5Var, pool2DOptionsT.getPadding(), pool2DOptionsT.getStrideW(), pool2DOptionsT.getStrideH(), pool2DOptionsT.getFilterWidth(), pool2DOptionsT.getFilterHeight(), pool2DOptionsT.getFusedActivationFunction());
    }

    public static void startPool2DOptions(vr5 vr5Var) {
        vr5Var.startTable(6);
    }

    public Pool2DOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int filterHeight() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int filterWidth() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public byte padding() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public int strideH() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int strideW() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public Pool2DOptionsT unpack() {
        Pool2DOptionsT pool2DOptionsT = new Pool2DOptionsT();
        unpackTo(pool2DOptionsT);
        return pool2DOptionsT;
    }

    public void unpackTo(Pool2DOptionsT pool2DOptionsT) {
        pool2DOptionsT.setPadding(padding());
        pool2DOptionsT.setStrideW(strideW());
        pool2DOptionsT.setStrideH(strideH());
        pool2DOptionsT.setFilterWidth(filterWidth());
        pool2DOptionsT.setFilterHeight(filterHeight());
        pool2DOptionsT.setFusedActivationFunction(fusedActivationFunction());
    }

    public static Pool2DOptions getRootAsPool2DOptions(ByteBuffer byteBuffer, Pool2DOptions pool2DOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return pool2DOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
