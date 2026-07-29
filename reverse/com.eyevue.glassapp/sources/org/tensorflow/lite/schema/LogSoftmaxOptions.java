package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class LogSoftmaxOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public LogSoftmaxOptions get(int i) {
            return get(new LogSoftmaxOptions(), i);
        }

        public LogSoftmaxOptions get(LogSoftmaxOptions logSoftmaxOptions, int i) {
            return logSoftmaxOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endLogSoftmaxOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static LogSoftmaxOptions getRootAsLogSoftmaxOptions(ByteBuffer byteBuffer) {
        return getRootAsLogSoftmaxOptions(byteBuffer, new LogSoftmaxOptions());
    }

    public static int pack(vr5 vr5Var, LogSoftmaxOptionsT logSoftmaxOptionsT) {
        if (logSoftmaxOptionsT == null) {
            return 0;
        }
        startLogSoftmaxOptions(vr5Var);
        return endLogSoftmaxOptions(vr5Var);
    }

    public static void startLogSoftmaxOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public LogSoftmaxOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public LogSoftmaxOptionsT unpack() {
        LogSoftmaxOptionsT logSoftmaxOptionsT = new LogSoftmaxOptionsT();
        unpackTo(logSoftmaxOptionsT);
        return logSoftmaxOptionsT;
    }

    public void unpackTo(LogSoftmaxOptionsT logSoftmaxOptionsT) {
    }

    public static LogSoftmaxOptions getRootAsLogSoftmaxOptions(ByteBuffer byteBuffer, LogSoftmaxOptions logSoftmaxOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return logSoftmaxOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
