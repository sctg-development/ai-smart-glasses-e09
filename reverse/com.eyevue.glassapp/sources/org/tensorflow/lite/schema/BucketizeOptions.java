package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.xt5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BucketizeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BucketizeOptions get(int i) {
            return get(new BucketizeOptions(), i);
        }

        public BucketizeOptions get(BucketizeOptions bucketizeOptions, int i) {
            return bucketizeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBoundaries(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createBoundariesVector(vr5 vr5Var, float[] fArr) {
        vr5Var.startVector(4, fArr.length, 4);
        for (int length = fArr.length - 1; length >= 0; length--) {
            vr5Var.addFloat(fArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createBucketizeOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addBoundaries(vr5Var, i);
        return endBucketizeOptions(vr5Var);
    }

    public static int endBucketizeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BucketizeOptions getRootAsBucketizeOptions(ByteBuffer byteBuffer) {
        return getRootAsBucketizeOptions(byteBuffer, new BucketizeOptions());
    }

    public static int pack(vr5 vr5Var, BucketizeOptionsT bucketizeOptionsT) {
        if (bucketizeOptionsT == null) {
            return 0;
        }
        return createBucketizeOptions(vr5Var, bucketizeOptionsT.getBoundaries() != null ? createBoundariesVector(vr5Var, bucketizeOptionsT.getBoundaries()) : 0);
    }

    public static void startBoundariesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startBucketizeOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public BucketizeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float boundaries(int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(__vector(i__offset) + (i * 4));
        }
        return 0.0f;
    }

    public ByteBuffer boundariesAsByteBuffer() {
        return __vector_as_bytebuffer(4, 4);
    }

    public ByteBuffer boundariesInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 4);
    }

    public int boundariesLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public xt5 boundariesVector() {
        return boundariesVector(new xt5());
    }

    public BucketizeOptionsT unpack() {
        BucketizeOptionsT bucketizeOptionsT = new BucketizeOptionsT();
        unpackTo(bucketizeOptionsT);
        return bucketizeOptionsT;
    }

    public void unpackTo(BucketizeOptionsT bucketizeOptionsT) {
        float[] fArr = new float[boundariesLength()];
        for (int i = 0; i < boundariesLength(); i++) {
            fArr[i] = boundaries(i);
        }
        bucketizeOptionsT.setBoundaries(fArr);
    }

    public static BucketizeOptions getRootAsBucketizeOptions(ByteBuffer byteBuffer, BucketizeOptions bucketizeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bucketizeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public xt5 boundariesVector(xt5 xt5Var) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return xt5Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }
}
