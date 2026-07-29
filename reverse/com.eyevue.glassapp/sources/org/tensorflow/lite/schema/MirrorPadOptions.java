package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class MirrorPadOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public MirrorPadOptions get(int i) {
            return get(new MirrorPadOptions(), i);
        }

        public MirrorPadOptions get(MirrorPadOptions mirrorPadOptions, int i) {
            return mirrorPadOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addMode(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createMirrorPadOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addMode(vr5Var, b);
        return endMirrorPadOptions(vr5Var);
    }

    public static int endMirrorPadOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static MirrorPadOptions getRootAsMirrorPadOptions(ByteBuffer byteBuffer) {
        return getRootAsMirrorPadOptions(byteBuffer, new MirrorPadOptions());
    }

    public static int pack(vr5 vr5Var, MirrorPadOptionsT mirrorPadOptionsT) {
        if (mirrorPadOptionsT == null) {
            return 0;
        }
        return createMirrorPadOptions(vr5Var, mirrorPadOptionsT.getMode());
    }

    public static void startMirrorPadOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public MirrorPadOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte mode() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public MirrorPadOptionsT unpack() {
        MirrorPadOptionsT mirrorPadOptionsT = new MirrorPadOptionsT();
        unpackTo(mirrorPadOptionsT);
        return mirrorPadOptionsT;
    }

    public void unpackTo(MirrorPadOptionsT mirrorPadOptionsT) {
        mirrorPadOptionsT.setMode(mode());
    }

    public static MirrorPadOptions getRootAsMirrorPadOptions(ByteBuffer byteBuffer, MirrorPadOptions mirrorPadOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return mirrorPadOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
