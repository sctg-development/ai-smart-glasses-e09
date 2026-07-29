package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DepthwiseConv2DOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DepthwiseConv2DOptions get(int i) {
            return get(new DepthwiseConv2DOptions(), i);
        }

        public DepthwiseConv2DOptions get(DepthwiseConv2DOptions depthwiseConv2DOptions, int i) {
            return depthwiseConv2DOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDepthMultiplier(vr5 vr5Var, int i) {
        vr5Var.addInt(3, i, 0);
    }

    public static void addDilationHFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(6, i, 1);
    }

    public static void addDilationWFactor(vr5 vr5Var, int i) {
        vr5Var.addInt(5, i, 1);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(4, b, 0);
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

    public static int createDepthwiseConv2DOptions(vr5 vr5Var, byte b, int i, int i2, int i3, byte b2, int i4, int i5) {
        vr5Var.startTable(7);
        addDilationHFactor(vr5Var, i5);
        addDilationWFactor(vr5Var, i4);
        addDepthMultiplier(vr5Var, i3);
        addStrideH(vr5Var, i2);
        addStrideW(vr5Var, i);
        addFusedActivationFunction(vr5Var, b2);
        addPadding(vr5Var, b);
        return endDepthwiseConv2DOptions(vr5Var);
    }

    public static int endDepthwiseConv2DOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DepthwiseConv2DOptions getRootAsDepthwiseConv2DOptions(ByteBuffer byteBuffer) {
        return getRootAsDepthwiseConv2DOptions(byteBuffer, new DepthwiseConv2DOptions());
    }

    public static int pack(vr5 vr5Var, DepthwiseConv2DOptionsT depthwiseConv2DOptionsT) {
        if (depthwiseConv2DOptionsT == null) {
            return 0;
        }
        return createDepthwiseConv2DOptions(vr5Var, depthwiseConv2DOptionsT.getPadding(), depthwiseConv2DOptionsT.getStrideW(), depthwiseConv2DOptionsT.getStrideH(), depthwiseConv2DOptionsT.getDepthMultiplier(), depthwiseConv2DOptionsT.getFusedActivationFunction(), depthwiseConv2DOptionsT.getDilationWFactor(), depthwiseConv2DOptionsT.getDilationHFactor());
    }

    public static void startDepthwiseConv2DOptions(vr5 vr5Var) {
        vr5Var.startTable(7);
    }

    public DepthwiseConv2DOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int depthMultiplier() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int dilationHFactor() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public int dilationWFactor() {
        int i__offset = __offset(14);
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

    public DepthwiseConv2DOptionsT unpack() {
        DepthwiseConv2DOptionsT depthwiseConv2DOptionsT = new DepthwiseConv2DOptionsT();
        unpackTo(depthwiseConv2DOptionsT);
        return depthwiseConv2DOptionsT;
    }

    public void unpackTo(DepthwiseConv2DOptionsT depthwiseConv2DOptionsT) {
        depthwiseConv2DOptionsT.setPadding(padding());
        depthwiseConv2DOptionsT.setStrideW(strideW());
        depthwiseConv2DOptionsT.setStrideH(strideH());
        depthwiseConv2DOptionsT.setDepthMultiplier(depthMultiplier());
        depthwiseConv2DOptionsT.setFusedActivationFunction(fusedActivationFunction());
        depthwiseConv2DOptionsT.setDilationWFactor(dilationWFactor());
        depthwiseConv2DOptionsT.setDilationHFactor(dilationHFactor());
    }

    public static DepthwiseConv2DOptions getRootAsDepthwiseConv2DOptions(ByteBuffer byteBuffer, DepthwiseConv2DOptions depthwiseConv2DOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return depthwiseConv2DOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
