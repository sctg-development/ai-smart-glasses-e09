package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class CallOnceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public CallOnceOptions get(int i) {
            return get(new CallOnceOptions(), i);
        }

        public CallOnceOptions get(CallOnceOptions callOnceOptions, int i) {
            return callOnceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addInitSubgraphIndex(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createCallOnceOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addInitSubgraphIndex(vr5Var, i);
        return endCallOnceOptions(vr5Var);
    }

    public static int endCallOnceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static CallOnceOptions getRootAsCallOnceOptions(ByteBuffer byteBuffer) {
        return getRootAsCallOnceOptions(byteBuffer, new CallOnceOptions());
    }

    public static int pack(vr5 vr5Var, CallOnceOptionsT callOnceOptionsT) {
        if (callOnceOptionsT == null) {
            return 0;
        }
        return createCallOnceOptions(vr5Var, callOnceOptionsT.getInitSubgraphIndex());
    }

    public static void startCallOnceOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public CallOnceOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int initSubgraphIndex() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public CallOnceOptionsT unpack() {
        CallOnceOptionsT callOnceOptionsT = new CallOnceOptionsT();
        unpackTo(callOnceOptionsT);
        return callOnceOptionsT;
    }

    public void unpackTo(CallOnceOptionsT callOnceOptionsT) {
        callOnceOptionsT.setInitSubgraphIndex(initSubgraphIndex());
    }

    public static CallOnceOptions getRootAsCallOnceOptions(ByteBuffer byteBuffer, CallOnceOptions callOnceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return callOnceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
