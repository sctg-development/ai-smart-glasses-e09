package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class MatrixDiagOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public MatrixDiagOptions get(int i) {
            return get(new MatrixDiagOptions(), i);
        }

        public MatrixDiagOptions get(MatrixDiagOptions matrixDiagOptions, int i) {
            return matrixDiagOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endMatrixDiagOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static MatrixDiagOptions getRootAsMatrixDiagOptions(ByteBuffer byteBuffer) {
        return getRootAsMatrixDiagOptions(byteBuffer, new MatrixDiagOptions());
    }

    public static int pack(vr5 vr5Var, MatrixDiagOptionsT matrixDiagOptionsT) {
        if (matrixDiagOptionsT == null) {
            return 0;
        }
        startMatrixDiagOptions(vr5Var);
        return endMatrixDiagOptions(vr5Var);
    }

    public static void startMatrixDiagOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public MatrixDiagOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public MatrixDiagOptionsT unpack() {
        MatrixDiagOptionsT matrixDiagOptionsT = new MatrixDiagOptionsT();
        unpackTo(matrixDiagOptionsT);
        return matrixDiagOptionsT;
    }

    public void unpackTo(MatrixDiagOptionsT matrixDiagOptionsT) {
    }

    public static MatrixDiagOptions getRootAsMatrixDiagOptions(ByteBuffer byteBuffer, MatrixDiagOptions matrixDiagOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return matrixDiagOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
