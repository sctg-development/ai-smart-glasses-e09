package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class AddOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AddOptions get(int i) {
            return get(new AddOptions(), i);
        }

        public AddOptions get(AddOptions addOptions, int i) {
            return addOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addPotScaleInt16(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(1, z, true);
    }

    public static int createAddOptions(vr5 vr5Var, byte b, boolean z) {
        vr5Var.startTable(2);
        addPotScaleInt16(vr5Var, z);
        addFusedActivationFunction(vr5Var, b);
        return endAddOptions(vr5Var);
    }

    public static int endAddOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static AddOptions getRootAsAddOptions(ByteBuffer byteBuffer) {
        return getRootAsAddOptions(byteBuffer, new AddOptions());
    }

    public static int pack(vr5 vr5Var, AddOptionsT addOptionsT) {
        if (addOptionsT == null) {
            return 0;
        }
        return createAddOptions(vr5Var, addOptionsT.getFusedActivationFunction(), addOptionsT.getPotScaleInt16());
    }

    public static void startAddOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public AddOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public boolean potScaleInt16() {
        int i__offset = __offset(6);
        return i__offset == 0 || this.bb.get(i__offset + this.bb_pos) != 0;
    }

    public AddOptionsT unpack() {
        AddOptionsT addOptionsT = new AddOptionsT();
        unpackTo(addOptionsT);
        return addOptionsT;
    }

    public void unpackTo(AddOptionsT addOptionsT) {
        addOptionsT.setFusedActivationFunction(fusedActivationFunction());
        addOptionsT.setPotScaleInt16(potScaleInt16());
    }

    public static AddOptions getRootAsAddOptions(ByteBuffer byteBuffer, AddOptions addOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return addOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
