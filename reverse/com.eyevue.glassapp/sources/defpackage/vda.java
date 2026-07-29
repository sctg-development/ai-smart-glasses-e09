package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class vda extends kvf {

    public static final class a extends ts0 {
        public a __assign(int i, int i2, ByteBuffer byteBuffer) {
            b(i, i2, byteBuffer);
            return this;
        }

        public vda get(int i) {
            return get(new vda(), i);
        }

        public vda get(vda vdaVar, int i) {
            return vdaVar.__assign(kvf.c(a(i), this.d), this.d);
        }
    }

    public static void ValidateVersion() {
        zt2.FLATBUFFERS_1_12_0();
    }

    public static void addList(ur5 ur5Var, int i) {
        ur5Var.addOffset(1, i, 0);
    }

    public static void addSourceSha(ur5 ur5Var, int i) {
        ur5Var.addOffset(2, i, 0);
    }

    public static void addVersion(ur5 ur5Var, int i) {
        ur5Var.addInt(0, i, 0);
    }

    public static int createListVector(ur5 ur5Var, int[] iArr) {
        ur5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            ur5Var.addOffset(iArr[length]);
        }
        return ur5Var.endVector();
    }

    public static int createMetadataList(ur5 ur5Var, int i, int i2, int i3) {
        ur5Var.startTable(3);
        addSourceSha(ur5Var, i3);
        addList(ur5Var, i2);
        addVersion(ur5Var, i);
        return endMetadataList(ur5Var);
    }

    public static int endMetadataList(ur5 ur5Var) {
        return ur5Var.endTable();
    }

    public static void finishMetadataListBuffer(ur5 ur5Var, int i) {
        ur5Var.finish(i);
    }

    public static void finishSizePrefixedMetadataListBuffer(ur5 ur5Var, int i) {
        ur5Var.finishSizePrefixed(i);
    }

    public static vda getRootAsMetadataList(ByteBuffer byteBuffer) {
        return getRootAsMetadataList(byteBuffer, new vda());
    }

    public static void startListVector(ur5 ur5Var, int i) {
        ur5Var.startVector(4, i, 4);
    }

    public static void startMetadataList(ur5 ur5Var) {
        ur5Var.startTable(3);
    }

    public vda __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        f(i, byteBuffer);
    }

    public uda list(int i) {
        return list(new uda(), i);
    }

    public int listLength() {
        int iD = d(6);
        if (iD != 0) {
            return n(iD);
        }
        return 0;
    }

    public uda.a listVector() {
        return listVector(new uda.a());
    }

    public String sourceSha() {
        int iD = d(8);
        if (iD != 0) {
            return g(iD + this.a);
        }
        return null;
    }

    public ByteBuffer sourceShaAsByteBuffer() {
        return l(8, 1);
    }

    public ByteBuffer sourceShaInByteBuffer(ByteBuffer byteBuffer) {
        return m(byteBuffer, 8, 1);
    }

    public int version() {
        int iD = d(4);
        if (iD != 0) {
            return this.b.getInt(iD + this.a);
        }
        return 0;
    }

    public static vda getRootAsMetadataList(ByteBuffer byteBuffer, vda vdaVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return vdaVar.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public uda list(uda udaVar, int i) {
        int iD = d(6);
        if (iD != 0) {
            return udaVar.__assign(b(k(iD) + (i * 4)), this.b);
        }
        return null;
    }

    public uda.a listVector(uda.a aVar) {
        int iD = d(6);
        if (iD != 0) {
            return aVar.__assign(k(iD), 4, this.b);
        }
        return null;
    }
}
