package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DivOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DivOptions get(int i) {
            return get(new DivOptions(), i);
        }

        public DivOptions get(DivOptions divOptions, int i) {
            return divOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static int createDivOptions(vr5 vr5Var, byte b) {
        vr5Var.startTable(1);
        addFusedActivationFunction(vr5Var, b);
        return endDivOptions(vr5Var);
    }

    public static int endDivOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DivOptions getRootAsDivOptions(ByteBuffer byteBuffer) {
        return getRootAsDivOptions(byteBuffer, new DivOptions());
    }

    public static int pack(vr5 vr5Var, DivOptionsT divOptionsT) {
        if (divOptionsT == null) {
            return 0;
        }
        return createDivOptions(vr5Var, divOptionsT.getFusedActivationFunction());
    }

    public static void startDivOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public DivOptions __assign(int i, ByteBuffer byteBuffer) {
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

    public DivOptionsT unpack() {
        DivOptionsT divOptionsT = new DivOptionsT();
        unpackTo(divOptionsT);
        return divOptionsT;
    }

    public void unpackTo(DivOptionsT divOptionsT) {
        divOptionsT.setFusedActivationFunction(fusedActivationFunction());
    }

    public static DivOptions getRootAsDivOptions(ByteBuffer byteBuffer, DivOptions divOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return divOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
