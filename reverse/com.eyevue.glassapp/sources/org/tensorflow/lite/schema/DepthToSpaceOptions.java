package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DepthToSpaceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DepthToSpaceOptions get(int i) {
            return get(new DepthToSpaceOptions(), i);
        }

        public DepthToSpaceOptions get(DepthToSpaceOptions depthToSpaceOptions, int i) {
            return depthToSpaceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBlockSize(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createDepthToSpaceOptions(vr5 vr5Var, int i) {
        vr5Var.startTable(1);
        addBlockSize(vr5Var, i);
        return endDepthToSpaceOptions(vr5Var);
    }

    public static int endDepthToSpaceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DepthToSpaceOptions getRootAsDepthToSpaceOptions(ByteBuffer byteBuffer) {
        return getRootAsDepthToSpaceOptions(byteBuffer, new DepthToSpaceOptions());
    }

    public static int pack(vr5 vr5Var, DepthToSpaceOptionsT depthToSpaceOptionsT) {
        if (depthToSpaceOptionsT == null) {
            return 0;
        }
        return createDepthToSpaceOptions(vr5Var, depthToSpaceOptionsT.getBlockSize());
    }

    public static void startDepthToSpaceOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public DepthToSpaceOptions __assign(int i, ByteBuffer byteBuffer) {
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

    public DepthToSpaceOptionsT unpack() {
        DepthToSpaceOptionsT depthToSpaceOptionsT = new DepthToSpaceOptionsT();
        unpackTo(depthToSpaceOptionsT);
        return depthToSpaceOptionsT;
    }

    public void unpackTo(DepthToSpaceOptionsT depthToSpaceOptionsT) {
        depthToSpaceOptionsT.setBlockSize(blockSize());
    }

    public static DepthToSpaceOptions getRootAsDepthToSpaceOptions(ByteBuffer byteBuffer, DepthToSpaceOptions depthToSpaceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return depthToSpaceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
