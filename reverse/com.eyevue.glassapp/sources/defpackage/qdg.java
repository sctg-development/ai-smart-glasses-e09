package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qdg {
    public static final void toCharArray(@dza CharSequence charSequence, @dza char[] cArr, int i, int i2, int i3) {
        if (charSequence instanceof f2g) {
            ((f2g) charSequence).toCharArray(cArr, i, i2, i3);
            return;
        }
        while (i2 < i3) {
            cArr[i] = charSequence.charAt(i2);
            i2++;
            i++;
        }
    }
}
