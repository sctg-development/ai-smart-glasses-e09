package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Conv3DOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Conv3DOptions get(int i) {
            return get(new Conv3DOptions(), i);
        }

        public Conv3DOptions get(Conv3DOptions conv3DOptions, int i) {
            return conv3DOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDilationDFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(5, i, 1);
    }

    public static void addDilationHFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(7, i, 1);
    }

    public static void addDilationWFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(6, i, 1);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(4, b, 0);
    }

    public static void addPadding(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addStrideD(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addStrideH(vr5 vr5Var, int i) {
        vr5Var.addInt(3, i, 0);
    }

    public static void addStrideW(vr5 vr5Var, int i) {
        vr5Var.addInt(2, i, 0);
    }

    public static int createConv3DOptions(vr5 vr5Var, byte b, int i, int i2, int i3, byte b2, int i4, int i5, int i6) {
        vr5Var.startTable(8);
        addDilationHFactor(vr5Var, i6);
        addDilationWFactor(vr5Var, i5);
        addDilationDFactor(vr5Var, i4);
        addStrideH(vr5Var, i3);
        addStrideW(vr5Var, i2);
        addStrideD(vr5Var, i);
        addFusedActivationFunction(vr5Var, b2);
        addPadding(vr5Var, b);
        return endConv3DOptions(vr5Var);
    }

    public static int endConv3DOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Conv3DOptions getRootAsConv3DOptions(ByteBuffer byteBuffer) {
        return getRootAsConv3DOptions(byteBuffer, new Conv3DOptions());
    }

    public static int pack(vr5 vr5Var, Conv3DOptionsT conv3DOptionsT) {
        if (conv3DOptionsT == null) {
            return 0;
        }
        return createConv3DOptions(vr5Var, conv3DOptionsT.getPadding(), conv3DOptionsT.getStrideD(), conv3DOptionsT.getStrideW(), conv3DOptionsT.getStrideH(), conv3DOptionsT.getFusedActivationFunction(), conv3DOptionsT.getDilationDFactor(), conv3DOptionsT.getDilationWFactor(), conv3DOptionsT.getDilationHFactor());
    }

    public static void startConv3DOptions(vr5 vr5Var) {
        vr5Var.startTable(8);
    }

    public Conv3DOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int dilationDFactor() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public int dilationHFactor() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public int dilationWFactor() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(12);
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

    public int strideD() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int strideH() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int strideW() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public Conv3DOptionsT unpack() {
        Conv3DOptionsT conv3DOptionsT = new Conv3DOptionsT();
        unpackTo(conv3DOptionsT);
        return conv3DOptionsT;
    }

    public void unpackTo(Conv3DOptionsT conv3DOptionsT) {
        conv3DOptionsT.setPadding(padding());
        conv3DOptionsT.setStrideD(strideD());
        conv3DOptionsT.setStrideW(strideW());
        conv3DOptionsT.setStrideH(strideH());
        conv3DOptionsT.setFusedActivationFunction(fusedActivationFunction());
        conv3DOptionsT.setDilationDFactor(dilationDFactor());
        conv3DOptionsT.setDilationWFactor(dilationWFactor());
        conv3DOptionsT.setDilationHFactor(dilationHFactor());
    }

    public static Conv3DOptions getRootAsConv3DOptions(ByteBuffer byteBuffer, Conv3DOptions conv3DOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return conv3DOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
