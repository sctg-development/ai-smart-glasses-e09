package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class GeluOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public GeluOptions get(int i) {
            return get(new GeluOptions(), i);
        }

        public GeluOptions get(GeluOptions geluOptions, int i) {
            return geluOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addApproximate(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(0, z, false);
    }

    public static int createGeluOptions(vr5 vr5Var, boolean z) {
        vr5Var.startTable(1);
        addApproximate(vr5Var, z);
        return endGeluOptions(vr5Var);
    }

    public static int endGeluOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static GeluOptions getRootAsGeluOptions(ByteBuffer byteBuffer) {
        return getRootAsGeluOptions(byteBuffer, new GeluOptions());
    }

    public static int pack(vr5 vr5Var, GeluOptionsT geluOptionsT) {
        if (geluOptionsT == null) {
            return 0;
        }
        return createGeluOptions(vr5Var, geluOptionsT.getApproximate());
    }

    public static void startGeluOptions(vr5 vr5Var) {
        vr5Var.startTable(1);
    }

    public GeluOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean approximate() {
        int i__offset = __offset(4);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public GeluOptionsT unpack() {
        GeluOptionsT geluOptionsT = new GeluOptionsT();
        unpackTo(geluOptionsT);
        return geluOptionsT;
    }

    public void unpackTo(GeluOptionsT geluOptionsT) {
        geluOptionsT.setApproximate(approximate());
    }

    public static GeluOptions getRootAsGeluOptions(ByteBuffer byteBuffer, GeluOptions geluOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return geluOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
