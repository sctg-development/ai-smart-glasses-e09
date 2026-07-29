package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CumsumOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CumsumOptions get(int i) {
            return get(new CumsumOptions(), i);
        }

        public CumsumOptions get(CumsumOptions cumsumOptions, int i) {
            return cumsumOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addExclusive(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static void addReverse(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(1, z, false);
    }

    public static int createCumsumOptions(vr5 vr5Var, boolean z, boolean z2) {
        vr5Var.startTable(2);
        addReverse(vr5Var, z2);
        addExclusive(vr5Var, z);
        return endCumsumOptions(vr5Var);
    }

    public static int endCumsumOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CumsumOptions getRootAsCumsumOptions(ByteBuffer byteBuffer) {
        return getRootAsCumsumOptions(byteBuffer, new CumsumOptions());
    }

    public static int pack(vr5 vr5Var, CumsumOptionsT cumsumOptionsT) {
        if (cumsumOptionsT == null) {
            return 0;
        }
        return createCumsumOptions(vr5Var, cumsumOptionsT.getExclusive(), cumsumOptionsT.getReverse());
    }

    public static void startCumsumOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public CumsumOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean exclusive() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean reverse() {
        int i__offset = __offset(6);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public CumsumOptionsT unpack() {
        CumsumOptionsT cumsumOptionsT = new CumsumOptionsT();
        unpackTo(cumsumOptionsT);
        return cumsumOptionsT;
    }

    public void unpackTo(CumsumOptionsT cumsumOptionsT) {
        cumsumOptionsT.setExclusive(exclusive());
        cumsumOptionsT.setReverse(reverse());
    }

    public static CumsumOptions getRootAsCumsumOptions(ByteBuffer byteBuffer, CumsumOptions cumsumOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return cumsumOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
