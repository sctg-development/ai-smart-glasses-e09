package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LSHProjectionOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LSHProjectionOptions get(int i) {
            return get(new LSHProjectionOptions(), i);
        }

        public LSHProjectionOptions get(LSHProjectionOptions lSHProjectionOptions, int i) {
            return lSHProjectionOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createLSHProjectionOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addType(vr5Var, b);
        return endLSHProjectionOptions(vr5Var);
    }

    public static int endLSHProjectionOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LSHProjectionOptions getRootAsLSHProjectionOptions(ByteBuffer byteBuffer) {
        return getRootAsLSHProjectionOptions(byteBuffer, new LSHProjectionOptions());
    }

    public static int pack(vr5 vr5Var, LSHProjectionOptionsT lSHProjectionOptionsT) {
        if (lSHProjectionOptionsT == null) {
            return 0;
        }
        return createLSHProjectionOptions(vr5Var, lSHProjectionOptionsT.getType());
    }

    public static void startLSHProjectionOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public LSHProjectionOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte type() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public LSHProjectionOptionsT unpack() {
        LSHProjectionOptionsT lSHProjectionOptionsT = new LSHProjectionOptionsT();
        unpackTo(lSHProjectionOptionsT);
        return lSHProjectionOptionsT;
    }

    public void unpackTo(LSHProjectionOptionsT lSHProjectionOptionsT) {
        lSHProjectionOptionsT.setType(type());
    }

    public static LSHProjectionOptions getRootAsLSHProjectionOptions(ByteBuffer byteBuffer, LSHProjectionOptions lSHProjectionOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return lSHProjectionOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
