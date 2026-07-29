package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TensorMap extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TensorMap get(int i) {
            return get(new TensorMap(), i);
        }

        public TensorMap get(TensorMap tensorMap, int i) {
            return tensorMap.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addTensorIndex(vr5 vr5Var, long j) {
        vr5Var.addInt(1, (int) j, 0);
    }

    public static int createTensorMap(vr5 vr5Var, int i, long j) {
        vr5Var.startTable(2);
        addTensorIndex(vr5Var, j);
        addName(vr5Var, i);
        return endTensorMap(vr5Var);
    }

    public static int endTensorMap(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TensorMap getRootAsTensorMap(ByteBuffer byteBuffer) {
        return getRootAsTensorMap(byteBuffer, new TensorMap());
    }

    public static int pack(vr5 vr5Var, TensorMapT tensorMapT) {
        if (tensorMapT == null) {
            return 0;
        }
        return createTensorMap(vr5Var, tensorMapT.getName() != null ? vr5Var.createString(tensorMapT.getName()) : 0, tensorMapT.getTensorIndex());
    }

    public static void startTensorMap(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public TensorMap __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public long tensorIndex() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public TensorMapT unpack() {
        TensorMapT tensorMapT = new TensorMapT();
        unpackTo(tensorMapT);
        return tensorMapT;
    }

    public void unpackTo(TensorMapT tensorMapT) {
        tensorMapT.setName(name());
        tensorMapT.setTensorIndex(tensorIndex());
    }

    public static TensorMap getRootAsTensorMap(ByteBuffer byteBuffer, TensorMap tensorMap) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return tensorMap.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
