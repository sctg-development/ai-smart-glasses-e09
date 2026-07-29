package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SVDFOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SVDFOptions get(int i) {
            return get(new SVDFOptions(), i);
        }

        public SVDFOptions get(SVDFOptions sVDFOptions, int i) {
            return sVDFOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAsymmetricQuantizeInputs(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addFusedActivationFunction(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static void addRank(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createSVDFOptions(vr5 vr5Var, int i, byte b, boolean z) {
        vr5Var.startTable(3);
        addRank(vr5Var, i);
        addAsymmetricQuantizeInputs(vr5Var, z);
        addFusedActivationFunction(vr5Var, b);
        return endSVDFOptions(vr5Var);
    }

    public static int endSVDFOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SVDFOptions getRootAsSVDFOptions(ByteBuffer byteBuffer) {
        return getRootAsSVDFOptions(byteBuffer, new SVDFOptions());
    }

    public static int pack(vr5 vr5Var, SVDFOptionsT sVDFOptionsT) {
        if (sVDFOptionsT == null) {
            return 0;
        }
        return createSVDFOptions(vr5Var, sVDFOptionsT.getRank(), sVDFOptionsT.getFusedActivationFunction(), sVDFOptionsT.getAsymmetricQuantizeInputs());
    }

    public static void startSVDFOptions(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public SVDFOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public int rank() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public SVDFOptionsT unpack() {
        SVDFOptionsT sVDFOptionsT = new SVDFOptionsT();
        unpackTo(sVDFOptionsT);
        return sVDFOptionsT;
    }

    public void unpackTo(SVDFOptionsT sVDFOptionsT) {
        sVDFOptionsT.setRank(rank());
        sVDFOptionsT.setFusedActivationFunction(fusedActivationFunction());
        sVDFOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
    }

    public static SVDFOptions getRootAsSVDFOptions(ByteBuffer byteBuffer, SVDFOptions sVDFOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return sVDFOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
