package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LogicalOrOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LogicalOrOptions get(int i) {
            return get(new LogicalOrOptions(), i);
        }

        public LogicalOrOptions get(LogicalOrOptions logicalOrOptions, int i) {
            return logicalOrOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endLogicalOrOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LogicalOrOptions getRootAsLogicalOrOptions(ByteBuffer byteBuffer) {
        return getRootAsLogicalOrOptions(byteBuffer, new LogicalOrOptions());
    }

    public static int pack(vr5 vr5Var, LogicalOrOptionsT logicalOrOptionsT) {
        if (logicalOrOptionsT == null) {
            return 0;
        }
        startLogicalOrOptions(vr5Var);
        return endLogicalOrOptions(vr5Var);
    }

    public static void startLogicalOrOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public LogicalOrOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public LogicalOrOptionsT unpack() {
        LogicalOrOptionsT logicalOrOptionsT = new LogicalOrOptionsT();
        unpackTo(logicalOrOptionsT);
        return logicalOrOptionsT;
    }

    public void unpackTo(LogicalOrOptionsT logicalOrOptionsT) {
    }

    public static LogicalOrOptions getRootAsLogicalOrOptions(ByteBuffer byteBuffer, LogicalOrOptions logicalOrOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return logicalOrOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
