package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class w98 implements hy7 {

    @dza
    public char[] b = gt1.c.take();
    public int c;

    private final void appendStringSlowPath(int i, int i2, String str) {
        byte b;
        int length = str.length();
        while (i < length) {
            int iEnsureTotalCapacity = ensureTotalCapacity(i2, 2);
            char cCharAt = str.charAt(i);
            if (cCharAt >= rkf.getESCAPE_MARKERS().length || (b = rkf.getESCAPE_MARKERS()[cCharAt]) == 0) {
                int i3 = iEnsureTotalCapacity + 1;
                this.b[iEnsureTotalCapacity] = cCharAt;
                i2 = i3;
            } else if (b == 1) {
                String str2 = rkf.getESCAPE_STRINGS()[cCharAt];
                t08.checkNotNull(str2);
                int iEnsureTotalCapacity2 = ensureTotalCapacity(iEnsureTotalCapacity, str2.length());
                str2.getChars(0, str2.length(), this.b, iEnsureTotalCapacity2);
                i2 = iEnsureTotalCapacity2 + str2.length();
                this.c = i2;
            } else {
                char[] cArr = this.b;
                cArr[iEnsureTotalCapacity] = '\\';
                cArr[iEnsureTotalCapacity + 1] = (char) b;
                i2 = iEnsureTotalCapacity + 2;
                this.c = i2;
            }
            i++;
        }
        int iEnsureTotalCapacity3 = ensureTotalCapacity(i2, 1);
        this.b[iEnsureTotalCapacity3] = '\"';
        this.c = iEnsureTotalCapacity3 + 1;
    }

    private final void ensureAdditionalCapacity(int i) {
        ensureTotalCapacity(this.c, i);
    }

    private final int ensureTotalCapacity(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.b;
        if (cArr.length <= i3) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, y6d.coerceAtLeast(i3, i * 2));
            t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.b = cArrCopyOf;
        }
        return i;
    }

    @Override // defpackage.hy7
    public void release() {
        gt1.c.release(this.b);
    }

    @dza
    public String toString() {
        return new String(this.b, 0, this.c);
    }

    @Override // defpackage.hy7
    public void write(@dza String str) {
        t08.checkNotNullParameter(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        ensureAdditionalCapacity(length);
        str.getChars(0, str.length(), this.b, this.c);
        this.c += length;
    }

    @Override // defpackage.hy7
    public void writeChar(char c) {
        ensureAdditionalCapacity(1);
        char[] cArr = this.b;
        int i = this.c;
        this.c = i + 1;
        cArr[i] = c;
    }

    @Override // defpackage.hy7
    public void writeLong(long j) {
        write(String.valueOf(j));
    }

    @Override // defpackage.hy7
    public void writeQuoted(@dza String str) {
        t08.checkNotNullParameter(str, "text");
        ensureAdditionalCapacity(str.length() + 2);
        char[] cArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            char c = cArr[i4];
            if (c < rkf.getESCAPE_MARKERS().length && rkf.getESCAPE_MARKERS()[c] != 0) {
                appendStringSlowPath(i4 - i2, i4, str);
                return;
            }
        }
        cArr[i3] = '\"';
        this.c = i3 + 1;
    }
}
