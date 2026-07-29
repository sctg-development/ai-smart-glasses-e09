package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class VarHandleOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public VarHandleOptions get(int i) {
            return get(new VarHandleOptions(), i);
        }

        public VarHandleOptions get(VarHandleOptions varHandleOptions, int i) {
            return varHandleOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addContainer(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addSharedName(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createVarHandleOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addSharedName(vr5Var, i2);
        addContainer(vr5Var, i);
        return endVarHandleOptions(vr5Var);
    }

    public static int endVarHandleOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static VarHandleOptions getRootAsVarHandleOptions(ByteBuffer byteBuffer) {
        return getRootAsVarHandleOptions(byteBuffer, new VarHandleOptions());
    }

    public static int pack(vr5 vr5Var, VarHandleOptionsT varHandleOptionsT) {
        if (varHandleOptionsT == null) {
            return 0;
        }
        return createVarHandleOptions(vr5Var, varHandleOptionsT.getContainer() == null ? 0 : vr5Var.createString(varHandleOptionsT.getContainer()), varHandleOptionsT.getSharedName() != null ? vr5Var.createString(varHandleOptionsT.getSharedName()) : 0);
    }

    public static void startVarHandleOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public VarHandleOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public String container() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer containerAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer containerInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public String sharedName() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer sharedNameAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer sharedNameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public VarHandleOptionsT unpack() {
        VarHandleOptionsT varHandleOptionsT = new VarHandleOptionsT();
        unpackTo(varHandleOptionsT);
        return varHandleOptionsT;
    }

    public void unpackTo(VarHandleOptionsT varHandleOptionsT) {
        varHandleOptionsT.setContainer(container());
        varHandleOptionsT.setSharedName(sharedName());
    }

    public static VarHandleOptions getRootAsVarHandleOptions(ByteBuffer byteBuffer, VarHandleOptions varHandleOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return varHandleOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
