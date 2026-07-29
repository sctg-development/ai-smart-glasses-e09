package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Conv2DOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Conv2DOptions get(int i) {
            return get(new Conv2DOptions(), i);
        }

        public Conv2DOptions get(Conv2DOptions conv2DOptions, int i) {
            return conv2DOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDilationHFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(5, i, 1);
    }

    public static void addDilationWFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(4, i, 1);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(3, b, 0);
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

    public static int createConv2DOptions(vr5 vr5Var, byte b, int i, int i2, byte b2, int i3, int i4) {
        vr5Var.startTable(6);
        addDilationHFactor(vr5Var, i4);
        addDilationWFactor(vr5Var, i3);
        addStrideH(vr5Var, i2);
        addStrideW(vr5Var, i);
        addFusedActivationFunction(vr5Var, b2);
        addPadding(vr5Var, b);
        return endConv2DOptions(vr5Var);
    }

    public static int endConv2DOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Conv2DOptions getRootAsConv2DOptions(ByteBuffer byteBuffer) {
        return getRootAsConv2DOptions(byteBuffer, new Conv2DOptions());
    }

    public static int pack(vr5 vr5Var, Conv2DOptionsT conv2DOptionsT) {
        if (conv2DOptionsT == null) {
            return 0;
        }
        return createConv2DOptions(vr5Var, conv2DOptionsT.getPadding(), conv2DOptionsT.getStrideW(), conv2DOptionsT.getStrideH(), conv2DOptionsT.getFusedActivationFunction(), conv2DOptionsT.getDilationWFactor(), conv2DOptionsT.getDilationHFactor());
    }

    public static void startConv2DOptions(vr5 vr5Var) {
        vr5Var.startTable(6);
    }

    public Conv2DOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int dilationHFactor() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public int dilationWFactor() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(10);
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

    public Conv2DOptionsT unpack() {
        Conv2DOptionsT conv2DOptionsT = new Conv2DOptionsT();
        unpackTo(conv2DOptionsT);
        return conv2DOptionsT;
    }

    public void unpackTo(Conv2DOptionsT conv2DOptionsT) {
        conv2DOptionsT.setPadding(padding());
        conv2DOptionsT.setStrideW(strideW());
        conv2DOptionsT.setStrideH(strideH());
        conv2DOptionsT.setFusedActivationFunction(fusedActivationFunction());
        conv2DOptionsT.setDilationWFactor(dilationWFactor());
        conv2DOptionsT.setDilationHFactor(dilationHFactor());
    }

    public static Conv2DOptions getRootAsConv2DOptions(ByteBuffer byteBuffer, Conv2DOptions conv2DOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return conv2DOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
