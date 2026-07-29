package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class uda extends kvf {

    public static final class a extends ts0 {
        public a __assign(int i, int i2, ByteBuffer byteBuffer) {
            b(i, i2, byteBuffer);
            return this;
        }

        public uda get(int i) {
            return get(new uda(), i);
        }

        public uda get(uda udaVar, int i) {
            return udaVar.__assign(kvf.c(a(i), this.d), this.d);
        }
    }

    public static void ValidateVersion() {
        zt2.FLATBUFFERS_1_12_0();
    }

    public static void addCodepoints(ur5 ur5Var, int i) {
        ur5Var.addOffset(6, i, 0);
    }

    public static void addCompatAdded(ur5 ur5Var, short s) {
        ur5Var.addShort(3, s, 0);
    }

    public static void addEmojiStyle(ur5 ur5Var, boolean z) {
        ur5Var.addBoolean(1, z, false);
    }

    public static void addHeight(ur5 ur5Var, short s) {
        ur5Var.addShort(5, s, 0);
    }

    public static void addId(ur5 ur5Var, int i) {
        ur5Var.addInt(0, i, 0);
    }

    public static void addSdkAdded(ur5 ur5Var, short s) {
        ur5Var.addShort(2, s, 0);
    }

    public static void addWidth(ur5 ur5Var, short s) {
        ur5Var.addShort(4, s, 0);
    }

    public static int createCodepointsVector(ur5 ur5Var, int[] iArr) {
        ur5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            ur5Var.addInt(iArr[length]);
        }
        return ur5Var.endVector();
    }

    public static int createMetadataItem(ur5 ur5Var, int i, boolean z, short s, short s2, short s3, short s4, int i2) {
        ur5Var.startTable(7);
        addCodepoints(ur5Var, i2);
        addId(ur5Var, i);
        addHeight(ur5Var, s4);
        addWidth(ur5Var, s3);
        addCompatAdded(ur5Var, s2);
        addSdkAdded(ur5Var, s);
        addEmojiStyle(ur5Var, z);
        return endMetadataItem(ur5Var);
    }

    public static int endMetadataItem(ur5 ur5Var) {
        return ur5Var.endTable();
    }

    public static uda getRootAsMetadataItem(ByteBuffer byteBuffer) {
        return getRootAsMetadataItem(byteBuffer, new uda());
    }

    public static void startCodepointsVector(ur5 ur5Var, int i) {
        ur5Var.startVector(4, i, 4);
    }

    public static void startMetadataItem(ur5 ur5Var) {
        ur5Var.startTable(7);
    }

    public uda __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        f(i, byteBuffer);
    }

    public int codepoints(int i) {
        int iD = d(16);
        if (iD != 0) {
            return this.b.getInt(k(iD) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer codepointsAsByteBuffer() {
        return l(16, 4);
    }

    public ByteBuffer codepointsInByteBuffer(ByteBuffer byteBuffer) {
        return m(byteBuffer, 16, 4);
    }

    public int codepointsLength() {
        int iD = d(16);
        if (iD != 0) {
            return n(iD);
        }
        return 0;
    }

    public fv7 codepointsVector() {
        return codepointsVector(new fv7());
    }

    public short compatAdded() {
        int iD = d(10);
        if (iD != 0) {
            return this.b.getShort(iD + this.a);
        }
        return (short) 0;
    }

    public boolean emojiStyle() {
        int iD = d(6);
        return (iD == 0 || this.b.get(iD + this.a) == 0) ? false : true;
    }

    public short height() {
        int iD = d(14);
        if (iD != 0) {
            return this.b.getShort(iD + this.a);
        }
        return (short) 0;
    }

    public int id() {
        int iD = d(4);
        if (iD != 0) {
            return this.b.getInt(iD + this.a);
        }
        return 0;
    }

    public short sdkAdded() {
        int iD = d(8);
        if (iD != 0) {
            return this.b.getShort(iD + this.a);
        }
        return (short) 0;
    }

    public short width() {
        int iD = d(12);
        if (iD != 0) {
            return this.b.getShort(iD + this.a);
        }
        return (short) 0;
    }

    public static uda getRootAsMetadataItem(ByteBuffer byteBuffer, uda udaVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return udaVar.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public fv7 codepointsVector(fv7 fv7Var) {
        int iD = d(16);
        if (iD != 0) {
            return fv7Var.__assign(k(iD), this.b);
        }
        return null;
    }
}
