package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class MaximumMinimumOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public MaximumMinimumOptions get(int i) {
            return get(new MaximumMinimumOptions(), i);
        }

        public MaximumMinimumOptions get(MaximumMinimumOptions maximumMinimumOptions, int i) {
            return maximumMinimumOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endMaximumMinimumOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static MaximumMinimumOptions getRootAsMaximumMinimumOptions(ByteBuffer byteBuffer) {
        return getRootAsMaximumMinimumOptions(byteBuffer, new MaximumMinimumOptions());
    }

    public static int pack(vr5 vr5Var, MaximumMinimumOptionsT maximumMinimumOptionsT) {
        if (maximumMinimumOptionsT == null) {
            return 0;
        }
        startMaximumMinimumOptions(vr5Var);
        return endMaximumMinimumOptions(vr5Var);
    }

    public static void startMaximumMinimumOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public MaximumMinimumOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public MaximumMinimumOptionsT unpack() {
        MaximumMinimumOptionsT maximumMinimumOptionsT = new MaximumMinimumOptionsT();
        unpackTo(maximumMinimumOptionsT);
        return maximumMinimumOptionsT;
    }

    public void unpackTo(MaximumMinimumOptionsT maximumMinimumOptionsT) {
    }

    public static MaximumMinimumOptions getRootAsMaximumMinimumOptions(ByteBuffer byteBuffer, MaximumMinimumOptions maximumMinimumOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return maximumMinimumOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
