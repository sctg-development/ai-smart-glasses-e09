package org.tensorflow.lite.schema;

import defpackage.vr5;

/* JADX INFO: loaded from: classes7.dex */
public class SparseIndexVectorUnion {
    private byte type = 0;
    private Object value = null;

    public static int pack(vr5 vr5Var, SparseIndexVectorUnion sparseIndexVectorUnion) {
        byte b = sparseIndexVectorUnion.type;
        if (b == 1) {
            return Int32Vector.pack(vr5Var, sparseIndexVectorUnion.asInt32Vector());
        }
        if (b == 2) {
            return Uint16Vector.pack(vr5Var, sparseIndexVectorUnion.asUint16Vector());
        }
        if (b != 3) {
            return 0;
        }
        return Uint8Vector.pack(vr5Var, sparseIndexVectorUnion.asUint8Vector());
    }

    public Int32VectorT asInt32Vector() {
        return (Int32VectorT) this.value;
    }

    public Uint16VectorT asUint16Vector() {
        return (Uint16VectorT) this.value;
    }

    public Uint8VectorT asUint8Vector() {
        return (Uint8VectorT) this.value;
    }

    public byte getType() {
        return this.type;
    }

    public Object getValue() {
        return this.value;
    }

    public void setType(byte b) {
        this.type = b;
    }

    public void setValue(Object obj) {
        this.value = obj;
    }
}
