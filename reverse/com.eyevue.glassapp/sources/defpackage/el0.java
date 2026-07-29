package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class el0 implements cl0 {
    public static final int e = 16;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    private el0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static el0 parseFrom(o0c o0cVar) {
        int littleEndianInt = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(8);
        int littleEndianInt2 = o0cVar.readLittleEndianInt();
        int littleEndianInt3 = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(4);
        int littleEndianInt4 = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(12);
        return new el0(littleEndianInt, littleEndianInt2, littleEndianInt3, littleEndianInt4);
    }

    @Override // defpackage.cl0
    public int getType() {
        return dl0.x;
    }

    public boolean hasIndex() {
        return (this.b & 16) == 16;
    }
}
