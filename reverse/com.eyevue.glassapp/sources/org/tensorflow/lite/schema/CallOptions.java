package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CallOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CallOptions get(int i) {
            return get(new CallOptions(), i);
        }

        public CallOptions get(CallOptions callOptions, int i) {
            return callOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addSubgraph(vr5 vr5Var, long j) {
        vr5Var.addInt(0, (int) j, 0);
    }

    public static int createCallOptions(vr5 vr5Var, long j) {
        vr5Var.startTable(1);
        addSubgraph(vr5Var, j);
        return endCallOptions(vr5Var);
    }

    public static int endCallOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CallOptions getRootAsCallOptions(ByteBuffer byteBuffer) {
        return getRootAsCallOptions(byteBuffer, new CallOptions());
    }

    public static int pack(vr5 vr5Var, CallOptionsT callOptionsT) {
        if (callOptionsT == null) {
            return 0;
        }
        return createCallOptions(vr5Var, callOptionsT.getSubgraph());
    }

    public static void startCallOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public CallOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public long subgraph() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public CallOptionsT unpack() {
        CallOptionsT callOptionsT = new CallOptionsT();
        unpackTo(callOptionsT);
        return callOptionsT;
    }

    public void unpackTo(CallOptionsT callOptionsT) {
        callOptionsT.setSubgraph(subgraph());
    }

    public static CallOptions getRootAsCallOptions(ByteBuffer byteBuffer, CallOptions callOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return callOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
