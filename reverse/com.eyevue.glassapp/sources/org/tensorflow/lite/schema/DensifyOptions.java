package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DensifyOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DensifyOptions get(int i) {
            return get(new DensifyOptions(), i);
        }

        public DensifyOptions get(DensifyOptions densifyOptions, int i) {
            return densifyOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endDensifyOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DensifyOptions getRootAsDensifyOptions(ByteBuffer byteBuffer) {
        return getRootAsDensifyOptions(byteBuffer, new DensifyOptions());
    }

    public static int pack(vr5 vr5Var, DensifyOptionsT densifyOptionsT) {
        if (densifyOptionsT == null) {
            return 0;
        }
        startDensifyOptions(vr5Var);
        return endDensifyOptions(vr5Var);
    }

    public static void startDensifyOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public DensifyOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public DensifyOptionsT unpack() {
        DensifyOptionsT densifyOptionsT = new DensifyOptionsT();
        unpackTo(densifyOptionsT);
        return densifyOptionsT;
    }

    public void unpackTo(DensifyOptionsT densifyOptionsT) {
    }

    public static DensifyOptions getRootAsDensifyOptions(ByteBuffer byteBuffer, DensifyOptions densifyOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return densifyOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
