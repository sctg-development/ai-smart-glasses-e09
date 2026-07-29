package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SoftmaxOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SoftmaxOptions get(int i) {
            return get(new SoftmaxOptions(), i);
        }

        public SoftmaxOptions get(SoftmaxOptions softmaxOptions, int i) {
            return softmaxOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBeta(vr5 vr5Var, float f) {
        vr5Var.addFloat(0, f, 0.0d);
    }

    public static int createSoftmaxOptions(vr5 vr5Var, float f) {
        vr5Var.startTable(1);
        addBeta(vr5Var, f);
        return endSoftmaxOptions(vr5Var);
    }

    public static int endSoftmaxOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SoftmaxOptions getRootAsSoftmaxOptions(ByteBuffer byteBuffer) {
        return getRootAsSoftmaxOptions(byteBuffer, new SoftmaxOptions());
    }

    public static int pack(vr5 vr5Var, SoftmaxOptionsT softmaxOptionsT) {
        if (softmaxOptionsT == null) {
            return 0;
        }
        return createSoftmaxOptions(vr5Var, softmaxOptionsT.getBeta());
    }

    public static void startSoftmaxOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public SoftmaxOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public float beta() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public SoftmaxOptionsT unpack() {
        SoftmaxOptionsT softmaxOptionsT = new SoftmaxOptionsT();
        unpackTo(softmaxOptionsT);
        return softmaxOptionsT;
    }

    public void unpackTo(SoftmaxOptionsT softmaxOptionsT) {
        softmaxOptionsT.setBeta(beta());
    }

    public static SoftmaxOptions getRootAsSoftmaxOptions(ByteBuffer byteBuffer, SoftmaxOptions softmaxOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return softmaxOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
