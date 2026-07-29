package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SpaceToBatchNDOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SpaceToBatchNDOptions get(int i) {
            return get(new SpaceToBatchNDOptions(), i);
        }

        public SpaceToBatchNDOptions get(SpaceToBatchNDOptions spaceToBatchNDOptions, int i) {
            return spaceToBatchNDOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSpaceToBatchNDOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SpaceToBatchNDOptions getRootAsSpaceToBatchNDOptions(ByteBuffer byteBuffer) {
        return getRootAsSpaceToBatchNDOptions(byteBuffer, new SpaceToBatchNDOptions());
    }

    public static int pack(vr5 vr5Var, SpaceToBatchNDOptionsT spaceToBatchNDOptionsT) {
        if (spaceToBatchNDOptionsT == null) {
            return 0;
        }
        startSpaceToBatchNDOptions(vr5Var);
        return endSpaceToBatchNDOptions(vr5Var);
    }

    public static void startSpaceToBatchNDOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SpaceToBatchNDOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SpaceToBatchNDOptionsT unpack() {
        SpaceToBatchNDOptionsT spaceToBatchNDOptionsT = new SpaceToBatchNDOptionsT();
        unpackTo(spaceToBatchNDOptionsT);
        return spaceToBatchNDOptionsT;
    }

    public void unpackTo(SpaceToBatchNDOptionsT spaceToBatchNDOptionsT) {
    }

    public static SpaceToBatchNDOptions getRootAsSpaceToBatchNDOptions(ByteBuffer byteBuffer, SpaceToBatchNDOptions spaceToBatchNDOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return spaceToBatchNDOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
