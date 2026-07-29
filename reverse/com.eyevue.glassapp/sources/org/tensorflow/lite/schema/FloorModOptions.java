package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class FloorModOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public FloorModOptions get(int i) {
            return get(new FloorModOptions(), i);
        }

        public FloorModOptions get(FloorModOptions floorModOptions, int i) {
            return floorModOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endFloorModOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static FloorModOptions getRootAsFloorModOptions(ByteBuffer byteBuffer) {
        return getRootAsFloorModOptions(byteBuffer, new FloorModOptions());
    }

    public static int pack(vr5 vr5Var, FloorModOptionsT floorModOptionsT) {
        if (floorModOptionsT == null) {
            return 0;
        }
        startFloorModOptions(vr5Var);
        return endFloorModOptions(vr5Var);
    }

    public static void startFloorModOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public FloorModOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public FloorModOptionsT unpack() {
        FloorModOptionsT floorModOptionsT = new FloorModOptionsT();
        unpackTo(floorModOptionsT);
        return floorModOptionsT;
    }

    public void unpackTo(FloorModOptionsT floorModOptionsT) {
    }

    public static FloorModOptions getRootAsFloorModOptions(ByteBuffer byteBuffer, FloorModOptions floorModOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return floorModOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
