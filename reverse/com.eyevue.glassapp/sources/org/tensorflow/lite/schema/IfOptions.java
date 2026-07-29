package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class IfOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public IfOptions get(int i) {
            return get(new IfOptions(), i);
        }

        public IfOptions get(IfOptions ifOptions, int i) {
            return ifOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addElseSubgraphIndex(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addThenSubgraphIndex(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createIfOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addElseSubgraphIndex(vr5Var, i2);
        addThenSubgraphIndex(vr5Var, i);
        return endIfOptions(vr5Var);
    }

    public static int endIfOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static IfOptions getRootAsIfOptions(ByteBuffer byteBuffer) {
        return getRootAsIfOptions(byteBuffer, new IfOptions());
    }

    public static int pack(vr5 vr5Var, IfOptionsT ifOptionsT) {
        if (ifOptionsT == null) {
            return 0;
        }
        return createIfOptions(vr5Var, ifOptionsT.getThenSubgraphIndex(), ifOptionsT.getElseSubgraphIndex());
    }

    public static void startIfOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public IfOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int elseSubgraphIndex() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int thenSubgraphIndex() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public IfOptionsT unpack() {
        IfOptionsT ifOptionsT = new IfOptionsT();
        unpackTo(ifOptionsT);
        return ifOptionsT;
    }

    public void unpackTo(IfOptionsT ifOptionsT) {
        ifOptionsT.setThenSubgraphIndex(thenSubgraphIndex());
        ifOptionsT.setElseSubgraphIndex(elseSubgraphIndex());
    }

    public static IfOptions getRootAsIfOptions(ByteBuffer byteBuffer, IfOptions ifOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return ifOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
