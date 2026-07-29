package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class WhereOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public WhereOptions get(int i) {
            return get(new WhereOptions(), i);
        }

        public WhereOptions get(WhereOptions whereOptions, int i) {
            return whereOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endWhereOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static WhereOptions getRootAsWhereOptions(ByteBuffer byteBuffer) {
        return getRootAsWhereOptions(byteBuffer, new WhereOptions());
    }

    public static int pack(vr5 vr5Var, WhereOptionsT whereOptionsT) {
        if (whereOptionsT == null) {
            return 0;
        }
        startWhereOptions(vr5Var);
        return endWhereOptions(vr5Var);
    }

    public static void startWhereOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public WhereOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public WhereOptionsT unpack() {
        WhereOptionsT whereOptionsT = new WhereOptionsT();
        unpackTo(whereOptionsT);
        return whereOptionsT;
    }

    public void unpackTo(WhereOptionsT whereOptionsT) {
    }

    public static WhereOptions getRootAsWhereOptions(ByteBuffer byteBuffer, WhereOptions whereOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return whereOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
