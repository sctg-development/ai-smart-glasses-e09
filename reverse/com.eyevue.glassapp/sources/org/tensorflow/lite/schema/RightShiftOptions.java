package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class RightShiftOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public RightShiftOptions get(int i) {
            return get(new RightShiftOptions(), i);
        }

        public RightShiftOptions get(RightShiftOptions rightShiftOptions, int i) {
            return rightShiftOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endRightShiftOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static RightShiftOptions getRootAsRightShiftOptions(ByteBuffer byteBuffer) {
        return getRootAsRightShiftOptions(byteBuffer, new RightShiftOptions());
    }

    public static int pack(vr5 vr5Var, RightShiftOptionsT rightShiftOptionsT) {
        if (rightShiftOptionsT == null) {
            return 0;
        }
        startRightShiftOptions(vr5Var);
        return endRightShiftOptions(vr5Var);
    }

    public static void startRightShiftOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public RightShiftOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public RightShiftOptionsT unpack() {
        RightShiftOptionsT rightShiftOptionsT = new RightShiftOptionsT();
        unpackTo(rightShiftOptionsT);
        return rightShiftOptionsT;
    }

    public void unpackTo(RightShiftOptionsT rightShiftOptionsT) {
    }

    public static RightShiftOptions getRootAsRightShiftOptions(ByteBuffer byteBuffer, RightShiftOptions rightShiftOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return rightShiftOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
