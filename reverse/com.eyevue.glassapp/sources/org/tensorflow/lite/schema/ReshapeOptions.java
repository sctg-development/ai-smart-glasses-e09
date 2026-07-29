package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ReshapeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ReshapeOptions get(int i) {
            return get(new ReshapeOptions(), i);
        }

        public ReshapeOptions get(ReshapeOptions reshapeOptions, int i) {
            return reshapeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addNewShape(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createNewShapeVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createReshapeOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addNewShape(vr5Var, i);
        return endReshapeOptions(vr5Var);
    }

    public static int endReshapeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ReshapeOptions getRootAsReshapeOptions(ByteBuffer byteBuffer) {
        return getRootAsReshapeOptions(byteBuffer, new ReshapeOptions());
    }

    public static int pack(vr5 vr5Var, ReshapeOptionsT reshapeOptionsT) {
        if (reshapeOptionsT == null) {
            return 0;
        }
        return createReshapeOptions(vr5Var, reshapeOptionsT.getNewShape() != null ? createNewShapeVector(vr5Var, reshapeOptionsT.getNewShape()) : 0);
    }

    public static void startNewShapeVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startReshapeOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public ReshapeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int newShape(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer newShapeAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer newShapeInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int newShapeLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 newShapeVector() {
        return newShapeVector(new ev7());
    }

    public ReshapeOptionsT unpack() {
        ReshapeOptionsT reshapeOptionsT = new ReshapeOptionsT();
        unpackTo(reshapeOptionsT);
        return reshapeOptionsT;
    }

    public void unpackTo(ReshapeOptionsT reshapeOptionsT) {
        int[] iArr = new int[newShapeLength()];
        for (int i = 0; i < newShapeLength(); i++) {
            iArr[i] = newShape(i);
        }
        reshapeOptionsT.setNewShape(iArr);
    }

    public static ReshapeOptions getRootAsReshapeOptions(ByteBuffer byteBuffer, ReshapeOptions reshapeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return reshapeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 newShapeVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
