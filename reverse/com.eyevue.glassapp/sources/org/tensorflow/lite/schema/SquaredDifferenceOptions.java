package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SquaredDifferenceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SquaredDifferenceOptions get(int i) {
            return get(new SquaredDifferenceOptions(), i);
        }

        public SquaredDifferenceOptions get(SquaredDifferenceOptions squaredDifferenceOptions, int i) {
            return squaredDifferenceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSquaredDifferenceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SquaredDifferenceOptions getRootAsSquaredDifferenceOptions(ByteBuffer byteBuffer) {
        return getRootAsSquaredDifferenceOptions(byteBuffer, new SquaredDifferenceOptions());
    }

    public static int pack(vr5 vr5Var, SquaredDifferenceOptionsT squaredDifferenceOptionsT) {
        if (squaredDifferenceOptionsT == null) {
            return 0;
        }
        startSquaredDifferenceOptions(vr5Var);
        return endSquaredDifferenceOptions(vr5Var);
    }

    public static void startSquaredDifferenceOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SquaredDifferenceOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SquaredDifferenceOptionsT unpack() {
        SquaredDifferenceOptionsT squaredDifferenceOptionsT = new SquaredDifferenceOptionsT();
        unpackTo(squaredDifferenceOptionsT);
        return squaredDifferenceOptionsT;
    }

    public void unpackTo(SquaredDifferenceOptionsT squaredDifferenceOptionsT) {
    }

    public static SquaredDifferenceOptions getRootAsSquaredDifferenceOptions(ByteBuffer byteBuffer, SquaredDifferenceOptions squaredDifferenceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return squaredDifferenceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
