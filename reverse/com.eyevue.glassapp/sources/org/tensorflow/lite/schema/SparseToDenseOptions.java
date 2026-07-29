package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SparseToDenseOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SparseToDenseOptions get(int i) {
            return get(new SparseToDenseOptions(), i);
        }

        public SparseToDenseOptions get(SparseToDenseOptions sparseToDenseOptions, int i) {
            return sparseToDenseOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addValidateIndices(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static int createSparseToDenseOptions(vr5 vr5Var, boolean z) {
        vr5Var.startTable(1);
        addValidateIndices(vr5Var, z);
        return endSparseToDenseOptions(vr5Var);
    }

    public static int endSparseToDenseOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SparseToDenseOptions getRootAsSparseToDenseOptions(ByteBuffer byteBuffer) {
        return getRootAsSparseToDenseOptions(byteBuffer, new SparseToDenseOptions());
    }

    public static int pack(vr5 vr5Var, SparseToDenseOptionsT sparseToDenseOptionsT) {
        if (sparseToDenseOptionsT == null) {
            return 0;
        }
        return createSparseToDenseOptions(vr5Var, sparseToDenseOptionsT.getValidateIndices());
    }

    public static void startSparseToDenseOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public SparseToDenseOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SparseToDenseOptionsT unpack() {
        SparseToDenseOptionsT sparseToDenseOptionsT = new SparseToDenseOptionsT();
        unpackTo(sparseToDenseOptionsT);
        return sparseToDenseOptionsT;
    }

    public void unpackTo(SparseToDenseOptionsT sparseToDenseOptionsT) {
        sparseToDenseOptionsT.setValidateIndices(validateIndices());
    }

    public boolean validateIndices() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public static SparseToDenseOptions getRootAsSparseToDenseOptions(ByteBuffer byteBuffer, SparseToDenseOptions sparseToDenseOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return sparseToDenseOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
