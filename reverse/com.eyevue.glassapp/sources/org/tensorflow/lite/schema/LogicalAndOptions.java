package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LogicalAndOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LogicalAndOptions get(int i) {
            return get(new LogicalAndOptions(), i);
        }

        public LogicalAndOptions get(LogicalAndOptions logicalAndOptions, int i) {
            return logicalAndOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endLogicalAndOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LogicalAndOptions getRootAsLogicalAndOptions(ByteBuffer byteBuffer) {
        return getRootAsLogicalAndOptions(byteBuffer, new LogicalAndOptions());
    }

    public static int pack(vr5 vr5Var, LogicalAndOptionsT logicalAndOptionsT) {
        if (logicalAndOptionsT == null) {
            return 0;
        }
        startLogicalAndOptions(vr5Var);
        return endLogicalAndOptions(vr5Var);
    }

    public static void startLogicalAndOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public LogicalAndOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public LogicalAndOptionsT unpack() {
        LogicalAndOptionsT logicalAndOptionsT = new LogicalAndOptionsT();
        unpackTo(logicalAndOptionsT);
        return logicalAndOptionsT;
    }

    public void unpackTo(LogicalAndOptionsT logicalAndOptionsT) {
    }

    public static LogicalAndOptions getRootAsLogicalAndOptions(ByteBuffer byteBuffer, LogicalAndOptions logicalAndOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return logicalAndOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
