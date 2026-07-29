package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ShapeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ShapeOptions get(int i) {
            return get(new ShapeOptions(), i);
        }

        public ShapeOptions get(ShapeOptions shapeOptions, int i) {
            return shapeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addOutType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createShapeOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addOutType(vr5Var, b);
        return endShapeOptions(vr5Var);
    }

    public static int endShapeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ShapeOptions getRootAsShapeOptions(ByteBuffer byteBuffer) {
        return getRootAsShapeOptions(byteBuffer, new ShapeOptions());
    }

    public static int pack(vr5 vr5Var, ShapeOptionsT shapeOptionsT) {
        if (shapeOptionsT == null) {
            return 0;
        }
        return createShapeOptions(vr5Var, shapeOptionsT.getOutType());
    }

    public static void startShapeOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public ShapeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte outType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ShapeOptionsT unpack() {
        ShapeOptionsT shapeOptionsT = new ShapeOptionsT();
        unpackTo(shapeOptionsT);
        return shapeOptionsT;
    }

    public void unpackTo(ShapeOptionsT shapeOptionsT) {
        shapeOptionsT.setOutType(outType());
    }

    public static ShapeOptions getRootAsShapeOptions(ByteBuffer byteBuffer, ShapeOptions shapeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return shapeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
