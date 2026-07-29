package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SquareOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SquareOptions get(int i) {
            return get(new SquareOptions(), i);
        }

        public SquareOptions get(SquareOptions squareOptions, int i) {
            return squareOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSquareOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SquareOptions getRootAsSquareOptions(ByteBuffer byteBuffer) {
        return getRootAsSquareOptions(byteBuffer, new SquareOptions());
    }

    public static int pack(vr5 vr5Var, SquareOptionsT squareOptionsT) {
        if (squareOptionsT == null) {
            return 0;
        }
        startSquareOptions(vr5Var);
        return endSquareOptions(vr5Var);
    }

    public static void startSquareOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SquareOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SquareOptionsT unpack() {
        SquareOptionsT squareOptionsT = new SquareOptionsT();
        unpackTo(squareOptionsT);
        return squareOptionsT;
    }

    public void unpackTo(SquareOptionsT squareOptionsT) {
    }

    public static SquareOptions getRootAsSquareOptions(ByteBuffer byteBuffer, SquareOptions squareOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return squareOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
