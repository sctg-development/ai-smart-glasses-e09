package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SubOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SubOptions get(int i) {
            return get(new SubOptions(), i);
        }

        public SubOptions get(SubOptions subOptions, int i) {
            return subOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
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

    public static int createSubOptions(vr5 vr5Var, byte b, boolean z) {
        vr5Var.startTable(2);
        addPotScaleInt16(vr5Var, z);
        addFusedActivationFunction(vr5Var, b);
        return endSubOptions(vr5Var);
    }

    public static int endSubOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SubOptions getRootAsSubOptions(ByteBuffer byteBuffer) {
        return getRootAsSubOptions(byteBuffer, new SubOptions());
    }

    public static int pack(vr5 vr5Var, SubOptionsT subOptionsT) {
        if (subOptionsT == null) {
            return 0;
        }
        return createSubOptions(vr5Var, subOptionsT.getFusedActivationFunction(), subOptionsT.getPotScaleInt16());
    }

    public static void startSubOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public SubOptions __assign(int i, ByteBuffer byteBuffer) {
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

    public SubOptionsT unpack() {
        SubOptionsT subOptionsT = new SubOptionsT();
        unpackTo(subOptionsT);
        return subOptionsT;
    }

    public void unpackTo(SubOptionsT subOptionsT) {
        subOptionsT.setFusedActivationFunction(fusedActivationFunction());
        subOptionsT.setPotScaleInt16(potScaleInt16());
    }

    public static SubOptions getRootAsSubOptions(ByteBuffer byteBuffer, SubOptions subOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return subOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
