package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class FloorDivOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public FloorDivOptions get(int i) {
            return get(new FloorDivOptions(), i);
        }

        public FloorDivOptions get(FloorDivOptions floorDivOptions, int i) {
            return floorDivOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endFloorDivOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static FloorDivOptions getRootAsFloorDivOptions(ByteBuffer byteBuffer) {
        return getRootAsFloorDivOptions(byteBuffer, new FloorDivOptions());
    }

    public static int pack(vr5 vr5Var, FloorDivOptionsT floorDivOptionsT) {
        if (floorDivOptionsT == null) {
            return 0;
        }
        startFloorDivOptions(vr5Var);
        return endFloorDivOptions(vr5Var);
    }

    public static void startFloorDivOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public FloorDivOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public FloorDivOptionsT unpack() {
        FloorDivOptionsT floorDivOptionsT = new FloorDivOptionsT();
        unpackTo(floorDivOptionsT);
        return floorDivOptionsT;
    }

    public void unpackTo(FloorDivOptionsT floorDivOptionsT) {
    }

    public static FloorDivOptions getRootAsFloorDivOptions(ByteBuffer byteBuffer, FloorDivOptions floorDivOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return floorDivOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
