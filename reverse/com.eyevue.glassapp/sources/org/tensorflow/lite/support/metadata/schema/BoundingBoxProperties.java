package org.tensorflow.lite.support.metadata.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BoundingBoxProperties extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BoundingBoxProperties get(int i) {
            return get(new BoundingBoxProperties(), i);
        }

        public BoundingBoxProperties get(BoundingBoxProperties boundingBoxProperties, int i) {
            return boundingBoxProperties.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addCoordinateType(vr5 vr5Var, byte b) {
        vr5Var.addByte(2, b, 0);
    }

    public static void addIndex(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addType(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static int createBoundingBoxProperties(vr5 vr5Var, int i, byte b, byte b2) {
        vr5Var.startTable(3);
        addIndex(vr5Var, i);
        addCoordinateType(vr5Var, b2);
        addType(vr5Var, b);
        return endBoundingBoxProperties(vr5Var);
    }

    public static int createIndexVector(vr5 vr5Var, long[] jArr) {
        vr5Var.startVector(4, jArr.length, 4);
        for (int length = jArr.length - 1; length >= 0; length--) {
            vr5Var.addInt((int) jArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endBoundingBoxProperties(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BoundingBoxProperties getRootAsBoundingBoxProperties(ByteBuffer byteBuffer) {
        return getRootAsBoundingBoxProperties(byteBuffer, new BoundingBoxProperties());
    }

    public static int pack(vr5 vr5Var, BoundingBoxPropertiesT boundingBoxPropertiesT) {
        if (boundingBoxPropertiesT == null) {
            return 0;
        }
        return createBoundingBoxProperties(vr5Var, boundingBoxPropertiesT.getIndex() != null ? createIndexVector(vr5Var, boundingBoxPropertiesT.getIndex()) : 0, boundingBoxPropertiesT.getType(), boundingBoxPropertiesT.getCoordinateType());
    }

    public static void startBoundingBoxProperties(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public static void startIndexVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public BoundingBoxProperties __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte coordinateType() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public long index(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(__vector(i__offset) + (i * 4))) & 4294967295L;
        }
        return 0L;
    }

    public ByteBuffer indexAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer indexInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int indexLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 indexVector() {
        return indexVector(new ev7());
    }

    public byte type() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public BoundingBoxPropertiesT unpack() {
        BoundingBoxPropertiesT boundingBoxPropertiesT = new BoundingBoxPropertiesT();
        unpackTo(boundingBoxPropertiesT);
        return boundingBoxPropertiesT;
    }

    public void unpackTo(BoundingBoxPropertiesT boundingBoxPropertiesT) {
        long[] jArr = new long[indexLength()];
        for (int i = 0; i < indexLength(); i++) {
            jArr[i] = index(i);
        }
        boundingBoxPropertiesT.setIndex(jArr);
        boundingBoxPropertiesT.setType(type());
        boundingBoxPropertiesT.setCoordinateType(coordinateType());
    }

    public static BoundingBoxProperties getRootAsBoundingBoxProperties(ByteBuffer byteBuffer, BoundingBoxProperties boundingBoxProperties) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return boundingBoxProperties.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 indexVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
