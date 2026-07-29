package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TileOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TileOptions get(int i) {
            return get(new TileOptions(), i);
        }

        public TileOptions get(TileOptions tileOptions, int i) {
            return tileOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endTileOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TileOptions getRootAsTileOptions(ByteBuffer byteBuffer) {
        return getRootAsTileOptions(byteBuffer, new TileOptions());
    }

    public static int pack(vr5 vr5Var, TileOptionsT tileOptionsT) {
        if (tileOptionsT == null) {
            return 0;
        }
        startTileOptions(vr5Var);
        return endTileOptions(vr5Var);
    }

    public static void startTileOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public TileOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public TileOptionsT unpack() {
        TileOptionsT tileOptionsT = new TileOptionsT();
        unpackTo(tileOptionsT);
        return tileOptionsT;
    }

    public void unpackTo(TileOptionsT tileOptionsT) {
    }

    public static TileOptions getRootAsTileOptions(ByteBuffer byteBuffer, TileOptions tileOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return tileOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
