package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LogicalNotOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LogicalNotOptions get(int i) {
            return get(new LogicalNotOptions(), i);
        }

        public LogicalNotOptions get(LogicalNotOptions logicalNotOptions, int i) {
            return logicalNotOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endLogicalNotOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LogicalNotOptions getRootAsLogicalNotOptions(ByteBuffer byteBuffer) {
        return getRootAsLogicalNotOptions(byteBuffer, new LogicalNotOptions());
    }

    public static int pack(vr5 vr5Var, LogicalNotOptionsT logicalNotOptionsT) {
        if (logicalNotOptionsT == null) {
            return 0;
        }
        startLogicalNotOptions(vr5Var);
        return endLogicalNotOptions(vr5Var);
    }

    public static void startLogicalNotOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public LogicalNotOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public LogicalNotOptionsT unpack() {
        LogicalNotOptionsT logicalNotOptionsT = new LogicalNotOptionsT();
        unpackTo(logicalNotOptionsT);
        return logicalNotOptionsT;
    }

    public void unpackTo(LogicalNotOptionsT logicalNotOptionsT) {
    }

    public static LogicalNotOptions getRootAsLogicalNotOptions(ByteBuffer byteBuffer, LogicalNotOptions logicalNotOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return logicalNotOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
