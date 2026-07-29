package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SqueezeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SqueezeOptions get(int i) {
            return get(new SqueezeOptions(), i);
        }

        public SqueezeOptions get(SqueezeOptions squeezeOptions, int i) {
            return squeezeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addSqueezeDims(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createSqueezeDimsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSqueezeOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addSqueezeDims(vr5Var, i);
        return endSqueezeOptions(vr5Var);
    }

    public static int endSqueezeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SqueezeOptions getRootAsSqueezeOptions(ByteBuffer byteBuffer) {
        return getRootAsSqueezeOptions(byteBuffer, new SqueezeOptions());
    }

    public static int pack(vr5 vr5Var, SqueezeOptionsT squeezeOptionsT) {
        if (squeezeOptionsT == null) {
            return 0;
        }
        return createSqueezeOptions(vr5Var, squeezeOptionsT.getSqueezeDims() != null ? createSqueezeDimsVector(vr5Var, squeezeOptionsT.getSqueezeDims()) : 0);
    }

    public static void startSqueezeDimsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSqueezeOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public SqueezeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int squeezeDims(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer squeezeDimsAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer squeezeDimsInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int squeezeDimsLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 squeezeDimsVector() {
        return squeezeDimsVector(new ev7());
    }

    public SqueezeOptionsT unpack() {
        SqueezeOptionsT squeezeOptionsT = new SqueezeOptionsT();
        unpackTo(squeezeOptionsT);
        return squeezeOptionsT;
    }

    public void unpackTo(SqueezeOptionsT squeezeOptionsT) {
        int[] iArr = new int[squeezeDimsLength()];
        for (int i = 0; i < squeezeDimsLength(); i++) {
            iArr[i] = squeezeDims(i);
        }
        squeezeOptionsT.setSqueezeDims(iArr);
    }

    public static SqueezeOptions getRootAsSqueezeOptions(ByteBuffer byteBuffer, SqueezeOptions squeezeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return squeezeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 squeezeDimsVector(ev7 ev7Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
