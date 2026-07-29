package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class HardSwishOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public HardSwishOptions get(int i) {
            return get(new HardSwishOptions(), i);
        }

        public HardSwishOptions get(HardSwishOptions hardSwishOptions, int i) {
            return hardSwishOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endHardSwishOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static HardSwishOptions getRootAsHardSwishOptions(ByteBuffer byteBuffer) {
        return getRootAsHardSwishOptions(byteBuffer, new HardSwishOptions());
    }

    public static int pack(vr5 vr5Var, HardSwishOptionsT hardSwishOptionsT) {
        if (hardSwishOptionsT == null) {
            return 0;
        }
        startHardSwishOptions(vr5Var);
        return endHardSwishOptions(vr5Var);
    }

    public static void startHardSwishOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public HardSwishOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public HardSwishOptionsT unpack() {
        HardSwishOptionsT hardSwishOptionsT = new HardSwishOptionsT();
        unpackTo(hardSwishOptionsT);
        return hardSwishOptionsT;
    }

    public void unpackTo(HardSwishOptionsT hardSwishOptionsT) {
    }

    public static HardSwishOptions getRootAsHardSwishOptions(ByteBuffer byteBuffer, HardSwishOptions hardSwishOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return hardSwishOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
