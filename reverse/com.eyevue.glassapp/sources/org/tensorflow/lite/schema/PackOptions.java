package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class PackOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public PackOptions get(int i) {
            return get(new PackOptions(), i);
        }

        public PackOptions get(PackOptions packOptions, int i) {
            return packOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addAxis(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addValuesCount(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createPackOptions(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addAxis(vr5Var, i2);
        addValuesCount(vr5Var, i);
        return endPackOptions(vr5Var);
    }

    public static int endPackOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static PackOptions getRootAsPackOptions(ByteBuffer byteBuffer) {
        return getRootAsPackOptions(byteBuffer, new PackOptions());
    }

    public static int pack(vr5 vr5Var, PackOptionsT packOptionsT) {
        if (packOptionsT == null) {
            return 0;
        }
        return createPackOptions(vr5Var, packOptionsT.getValuesCount(), packOptionsT.getAxis());
    }

    public static void startPackOptions(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public PackOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int axis() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public PackOptionsT unpack() {
        PackOptionsT packOptionsT = new PackOptionsT();
        unpackTo(packOptionsT);
        return packOptionsT;
    }

    public void unpackTo(PackOptionsT packOptionsT) {
        packOptionsT.setValuesCount(valuesCount());
        packOptionsT.setAxis(axis());
    }

    public int valuesCount() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public static PackOptions getRootAsPackOptions(ByteBuffer byteBuffer, PackOptions packOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return packOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
