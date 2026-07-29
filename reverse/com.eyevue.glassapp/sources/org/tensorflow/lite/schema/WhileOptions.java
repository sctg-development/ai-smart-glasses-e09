package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class WhileOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public WhileOptions get(int i) {
            return get(new WhileOptions(), i);
        }

        public WhileOptions get(WhileOptions whileOptions, int i) {
            return whileOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBodySubgraphIndex(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addCondSubgraphIndex(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createWhileOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addBodySubgraphIndex(vr5Var, i2);
        addCondSubgraphIndex(vr5Var, i);
        return endWhileOptions(vr5Var);
    }

    public static int endWhileOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static WhileOptions getRootAsWhileOptions(ByteBuffer byteBuffer) {
        return getRootAsWhileOptions(byteBuffer, new WhileOptions());
    }

    public static int pack(vr5 vr5Var, WhileOptionsT whileOptionsT) {
        if (whileOptionsT == null) {
            return 0;
        }
        return createWhileOptions(vr5Var, whileOptionsT.getCondSubgraphIndex(), whileOptionsT.getBodySubgraphIndex());
    }

    public static void startWhileOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public WhileOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int bodySubgraphIndex() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int condSubgraphIndex() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public WhileOptionsT unpack() {
        WhileOptionsT whileOptionsT = new WhileOptionsT();
        unpackTo(whileOptionsT);
        return whileOptionsT;
    }

    public void unpackTo(WhileOptionsT whileOptionsT) {
        whileOptionsT.setCondSubgraphIndex(condSubgraphIndex());
        whileOptionsT.setBodySubgraphIndex(bodySubgraphIndex());
    }

    public static WhileOptions getRootAsWhileOptions(ByteBuffer byteBuffer, WhileOptions whileOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return whileOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
