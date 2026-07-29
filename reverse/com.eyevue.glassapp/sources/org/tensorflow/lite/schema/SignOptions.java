package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SignOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SignOptions get(int i) {
            return get(new SignOptions(), i);
        }

        public SignOptions get(SignOptions signOptions, int i) {
            return signOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSignOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SignOptions getRootAsSignOptions(ByteBuffer byteBuffer) {
        return getRootAsSignOptions(byteBuffer, new SignOptions());
    }

    public static int pack(vr5 vr5Var, SignOptionsT signOptionsT) {
        if (signOptionsT == null) {
            return 0;
        }
        startSignOptions(vr5Var);
        return endSignOptions(vr5Var);
    }

    public static void startSignOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SignOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SignOptionsT unpack() {
        SignOptionsT signOptionsT = new SignOptionsT();
        unpackTo(signOptionsT);
        return signOptionsT;
    }

    public void unpackTo(SignOptionsT signOptionsT) {
    }

    public static SignOptions getRootAsSignOptions(ByteBuffer byteBuffer, SignOptions signOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return signOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
