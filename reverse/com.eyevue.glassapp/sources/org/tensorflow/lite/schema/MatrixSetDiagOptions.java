package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class MatrixSetDiagOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public MatrixSetDiagOptions get(int i) {
            return get(new MatrixSetDiagOptions(), i);
        }

        public MatrixSetDiagOptions get(MatrixSetDiagOptions matrixSetDiagOptions, int i) {
            return matrixSetDiagOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endMatrixSetDiagOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static MatrixSetDiagOptions getRootAsMatrixSetDiagOptions(ByteBuffer byteBuffer) {
        return getRootAsMatrixSetDiagOptions(byteBuffer, new MatrixSetDiagOptions());
    }

    public static int pack(vr5 vr5Var, MatrixSetDiagOptionsT matrixSetDiagOptionsT) {
        if (matrixSetDiagOptionsT == null) {
            return 0;
        }
        startMatrixSetDiagOptions(vr5Var);
        return endMatrixSetDiagOptions(vr5Var);
    }

    public static void startMatrixSetDiagOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public MatrixSetDiagOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public MatrixSetDiagOptionsT unpack() {
        MatrixSetDiagOptionsT matrixSetDiagOptionsT = new MatrixSetDiagOptionsT();
        unpackTo(matrixSetDiagOptionsT);
        return matrixSetDiagOptionsT;
    }

    public void unpackTo(MatrixSetDiagOptionsT matrixSetDiagOptionsT) {
    }

    public static MatrixSetDiagOptions getRootAsMatrixSetDiagOptions(ByteBuffer byteBuffer, MatrixSetDiagOptions matrixSetDiagOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return matrixSetDiagOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
