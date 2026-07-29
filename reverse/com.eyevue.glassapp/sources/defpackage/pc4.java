package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pc4 {
    public final int a;
    public final int b;
    public final String c;

    private pc4(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @l1b
    public static pc4 parse(o0c o0cVar) {
        String str;
        o0cVar.skipBytes(2);
        int unsignedByte = o0cVar.readUnsignedByte();
        int i = unsignedByte >> 1;
        int unsignedByte2 = ((o0cVar.readUnsignedByte() >> 3) & 31) | ((unsignedByte & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(unsignedByte2 < 10 ? ".0" : ".");
        sb.append(unsignedByte2);
        return new pc4(i, unsignedByte2, sb.toString());
    }
}
