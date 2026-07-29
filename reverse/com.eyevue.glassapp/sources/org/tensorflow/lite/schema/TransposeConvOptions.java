package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TransposeConvOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TransposeConvOptions get(int i) {
            return get(new TransposeConvOptions(), i);
        }

        public TransposeConvOptions get(TransposeConvOptions transposeConvOptions, int i) {
            return transposeConvOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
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

    public static int createTransposeConvOptions(vr5 vr5Var, byte b, int i, int i2, byte b2) {
        vr5Var.startTable(4);
        addStrideH(vr5Var, i2);
        addStrideW(vr5Var, i);
        addFusedActivationFunction(vr5Var, b2);
        addPadding(vr5Var, b);
        return endTransposeConvOptions(vr5Var);
    }

    public static int endTransposeConvOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TransposeConvOptions getRootAsTransposeConvOptions(ByteBuffer byteBuffer) {
        return getRootAsTransposeConvOptions(byteBuffer, new TransposeConvOptions());
    }

    public static int pack(vr5 vr5Var, TransposeConvOptionsT transposeConvOptionsT) {
        if (transposeConvOptionsT == null) {
            return 0;
        }
        return createTransposeConvOptions(vr5Var, transposeConvOptionsT.getPadding(), transposeConvOptionsT.getStrideW(), transposeConvOptionsT.getStrideH(), transposeConvOptionsT.getFusedActivationFunction());
    }

    public static void startTransposeConvOptions(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public TransposeConvOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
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

    public TransposeConvOptionsT unpack() {
        TransposeConvOptionsT transposeConvOptionsT = new TransposeConvOptionsT();
        unpackTo(transposeConvOptionsT);
        return transposeConvOptionsT;
    }

    public void unpackTo(TransposeConvOptionsT transposeConvOptionsT) {
        transposeConvOptionsT.setPadding(padding());
        transposeConvOptionsT.setStrideW(strideW());
        transposeConvOptionsT.setStrideH(strideH());
        transposeConvOptionsT.setFusedActivationFunction(fusedActivationFunction());
    }

    public static TransposeConvOptions getRootAsTransposeConvOptions(ByteBuffer byteBuffer, TransposeConvOptions transposeConvOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return transposeConvOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
