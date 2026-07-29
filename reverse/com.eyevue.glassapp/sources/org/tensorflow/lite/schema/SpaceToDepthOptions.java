package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SpaceToDepthOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SpaceToDepthOptions get(int i) {
            return get(new SpaceToDepthOptions(), i);
        }

        public SpaceToDepthOptions get(SpaceToDepthOptions spaceToDepthOptions, int i) {
            return spaceToDepthOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBlockSize(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createSpaceToDepthOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addBlockSize(vr5Var, i);
        return endSpaceToDepthOptions(vr5Var);
    }

    public static int endSpaceToDepthOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SpaceToDepthOptions getRootAsSpaceToDepthOptions(ByteBuffer byteBuffer) {
        return getRootAsSpaceToDepthOptions(byteBuffer, new SpaceToDepthOptions());
    }

    public static int pack(vr5 vr5Var, SpaceToDepthOptionsT spaceToDepthOptionsT) {
        if (spaceToDepthOptionsT == null) {
            return 0;
        }
        return createSpaceToDepthOptions(vr5Var, spaceToDepthOptionsT.getBlockSize());
    }

    public static void startSpaceToDepthOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public SpaceToDepthOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int blockSize() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public SpaceToDepthOptionsT unpack() {
        SpaceToDepthOptionsT spaceToDepthOptionsT = new SpaceToDepthOptionsT();
        unpackTo(spaceToDepthOptionsT);
        return spaceToDepthOptionsT;
    }

    public void unpackTo(SpaceToDepthOptionsT spaceToDepthOptionsT) {
        spaceToDepthOptionsT.setBlockSize(blockSize());
    }

    public static SpaceToDepthOptions getRootAsSpaceToDepthOptions(ByteBuffer byteBuffer, SpaceToDepthOptions spaceToDepthOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return spaceToDepthOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
