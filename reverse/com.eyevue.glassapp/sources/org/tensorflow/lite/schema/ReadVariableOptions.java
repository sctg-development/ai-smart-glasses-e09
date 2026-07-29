package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ReadVariableOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ReadVariableOptions get(int i) {
            return get(new ReadVariableOptions(), i);
        }

        public ReadVariableOptions get(ReadVariableOptions readVariableOptions, int i) {
            return readVariableOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endReadVariableOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ReadVariableOptions getRootAsReadVariableOptions(ByteBuffer byteBuffer) {
        return getRootAsReadVariableOptions(byteBuffer, new ReadVariableOptions());
    }

    public static int pack(vr5 vr5Var, ReadVariableOptionsT readVariableOptionsT) {
        if (readVariableOptionsT == null) {
            return 0;
        }
        startReadVariableOptions(vr5Var);
        return endReadVariableOptions(vr5Var);
    }

    public static void startReadVariableOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public ReadVariableOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public ReadVariableOptionsT unpack() {
        ReadVariableOptionsT readVariableOptionsT = new ReadVariableOptionsT();
        unpackTo(readVariableOptionsT);
        return readVariableOptionsT;
    }

    public void unpackTo(ReadVariableOptionsT readVariableOptionsT) {
    }

    public static ReadVariableOptions getRootAsReadVariableOptions(ByteBuffer byteBuffer, ReadVariableOptions readVariableOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return readVariableOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
