package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class BroadcastToOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BroadcastToOptions get(int i) {
            return get(new BroadcastToOptions(), i);
        }

        public BroadcastToOptions get(BroadcastToOptions broadcastToOptions, int i) {
            return broadcastToOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endBroadcastToOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static BroadcastToOptions getRootAsBroadcastToOptions(ByteBuffer byteBuffer) {
        return getRootAsBroadcastToOptions(byteBuffer, new BroadcastToOptions());
    }

    public static int pack(vr5 vr5Var, BroadcastToOptionsT broadcastToOptionsT) {
        if (broadcastToOptionsT == null) {
            return 0;
        }
        startBroadcastToOptions(vr5Var);
        return endBroadcastToOptions(vr5Var);
    }

    public static void startBroadcastToOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public BroadcastToOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public BroadcastToOptionsT unpack() {
        BroadcastToOptionsT broadcastToOptionsT = new BroadcastToOptionsT();
        unpackTo(broadcastToOptionsT);
        return broadcastToOptionsT;
    }

    public void unpackTo(BroadcastToOptionsT broadcastToOptionsT) {
    }

    public static BroadcastToOptions getRootAsBroadcastToOptions(ByteBuffer byteBuffer, BroadcastToOptions broadcastToOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return broadcastToOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
