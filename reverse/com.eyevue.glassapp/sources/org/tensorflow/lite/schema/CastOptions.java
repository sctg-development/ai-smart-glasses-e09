package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CastOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CastOptions get(int i) {
            return get(new CastOptions(), i);
        }

        public CastOptions get(CastOptions castOptions, int i) {
            return castOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addInDataType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addOutDataType(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static int createCastOptions(vr5 vr5Var, byte b, byte b2) {
        vr5Var.startTable(2);
        addOutDataType(vr5Var, b2);
        addInDataType(vr5Var, b);
        return endCastOptions(vr5Var);
    }

    public static int endCastOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CastOptions getRootAsCastOptions(ByteBuffer byteBuffer) {
        return getRootAsCastOptions(byteBuffer, new CastOptions());
    }

    public static int pack(vr5 vr5Var, CastOptionsT castOptionsT) {
        if (castOptionsT == null) {
            return 0;
        }
        return createCastOptions(vr5Var, castOptionsT.getInDataType(), castOptionsT.getOutDataType());
    }

    public static void startCastOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public CastOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte inDataType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public byte outDataType() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public CastOptionsT unpack() {
        CastOptionsT castOptionsT = new CastOptionsT();
        unpackTo(castOptionsT);
        return castOptionsT;
    }

    public void unpackTo(CastOptionsT castOptionsT) {
        castOptionsT.setInDataType(inDataType());
        castOptionsT.setOutDataType(outDataType());
    }

    public static CastOptions getRootAsCastOptions(ByteBuffer byteBuffer, CastOptions castOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return castOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
