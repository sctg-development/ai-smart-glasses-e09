package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandDimsOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ExpandDimsOptions get(int i) {
            return get(new ExpandDimsOptions(), i);
        }

        public ExpandDimsOptions get(ExpandDimsOptions expandDimsOptions, int i) {
            return expandDimsOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endExpandDimsOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ExpandDimsOptions getRootAsExpandDimsOptions(ByteBuffer byteBuffer) {
        return getRootAsExpandDimsOptions(byteBuffer, new ExpandDimsOptions());
    }

    public static int pack(vr5 vr5Var, ExpandDimsOptionsT expandDimsOptionsT) {
        if (expandDimsOptionsT == null) {
            return 0;
        }
        startExpandDimsOptions(vr5Var);
        return endExpandDimsOptions(vr5Var);
    }

    public static void startExpandDimsOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ExpandDimsOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ExpandDimsOptionsT unpack() {
        ExpandDimsOptionsT expandDimsOptionsT = new ExpandDimsOptionsT();
        unpackTo(expandDimsOptionsT);
        return expandDimsOptionsT;
    }

    public void unpackTo(ExpandDimsOptionsT expandDimsOptionsT) {
    }

    public static ExpandDimsOptions getRootAsExpandDimsOptions(ByteBuffer byteBuffer, ExpandDimsOptions expandDimsOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return expandDimsOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
