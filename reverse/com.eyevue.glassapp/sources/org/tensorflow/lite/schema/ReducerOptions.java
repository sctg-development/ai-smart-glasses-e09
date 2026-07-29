package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ReducerOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ReducerOptions get(int i) {
            return get(new ReducerOptions(), i);
        }

        public ReducerOptions get(ReducerOptions reducerOptions, int i) {
            return reducerOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addKeepDims(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static int createReducerOptions(vr5 vr5Var, boolean z) {
        vr5Var.startTable(1);
        addKeepDims(vr5Var, z);
        return endReducerOptions(vr5Var);
    }

    public static int endReducerOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ReducerOptions getRootAsReducerOptions(ByteBuffer byteBuffer) {
        return getRootAsReducerOptions(byteBuffer, new ReducerOptions());
    }

    public static int pack(vr5 vr5Var, ReducerOptionsT reducerOptionsT) {
        if (reducerOptionsT == null) {
            return 0;
        }
        return createReducerOptions(vr5Var, reducerOptionsT.getKeepDims());
    }

    public static void startReducerOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public ReducerOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean keepDims() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public ReducerOptionsT unpack() {
        ReducerOptionsT reducerOptionsT = new ReducerOptionsT();
        unpackTo(reducerOptionsT);
        return reducerOptionsT;
    }

    public void unpackTo(ReducerOptionsT reducerOptionsT) {
        reducerOptionsT.setKeepDims(keepDims());
    }

    public static ReducerOptions getRootAsReducerOptions(ByteBuffer byteBuffer, ReducerOptions reducerOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return reducerOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
