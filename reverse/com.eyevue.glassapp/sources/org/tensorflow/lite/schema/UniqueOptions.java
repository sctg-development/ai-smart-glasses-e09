package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class UniqueOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UniqueOptions get(int i) {
            return get(new UniqueOptions(), i);
        }

        public UniqueOptions get(UniqueOptions uniqueOptions, int i) {
            return uniqueOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addIdxOutType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 2);
    }

    public static int createUniqueOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addIdxOutType(vr5Var, b);
        return endUniqueOptions(vr5Var);
    }

    public static int endUniqueOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static UniqueOptions getRootAsUniqueOptions(ByteBuffer byteBuffer) {
        return getRootAsUniqueOptions(byteBuffer, new UniqueOptions());
    }

    public static int pack(vr5 vr5Var, UniqueOptionsT uniqueOptionsT) {
        if (uniqueOptionsT == null) {
            return 0;
        }
        return createUniqueOptions(vr5Var, uniqueOptionsT.getIdxOutType());
    }

    public static void startUniqueOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public UniqueOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte idxOutType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 2;
    }

    public UniqueOptionsT unpack() {
        UniqueOptionsT uniqueOptionsT = new UniqueOptionsT();
        unpackTo(uniqueOptionsT);
        return uniqueOptionsT;
    }

    public void unpackTo(UniqueOptionsT uniqueOptionsT) {
        uniqueOptionsT.setIdxOutType(idxOutType());
    }

    public static UniqueOptions getRootAsUniqueOptions(ByteBuffer byteBuffer, UniqueOptions uniqueOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return uniqueOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
