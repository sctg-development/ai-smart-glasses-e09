package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@r88
public abstract class gy7 implements fy7 {

    @k1b
    public Character a;

    public abstract boolean exhausted();

    public abstract int nextCodePoint();

    @Override // defpackage.fy7
    public final int read(@dza char[] cArr, int i, int i2) {
        int i3;
        t08.checkNotNullParameter(cArr, "buffer");
        Character ch = this.a;
        if (ch != null) {
            t08.checkNotNull(ch);
            cArr[i] = ch.charValue();
            this.a = null;
            i3 = 1;
        } else {
            i3 = 0;
        }
        while (i3 < i2 && !exhausted()) {
            int iNextCodePoint = nextCodePoint();
            if (iNextCodePoint <= 65535) {
                cArr[i + i3] = (char) iNextCodePoint;
                i3++;
            } else {
                char c = (char) ((iNextCodePoint >>> 10) + 55232);
                char c2 = (char) ((iNextCodePoint & 1023) + 56320);
                cArr[i + i3] = c;
                int i4 = i3 + 1;
                if (i4 < i2) {
                    cArr[i4 + i] = c2;
                    i3 += 2;
                } else {
                    this.a = Character.valueOf(c2);
                    i3 = i4;
                }
            }
        }
        if (i3 > 0) {
            return i3;
        }
        return -1;
    }
}
