package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gkf {
    public static final int findParagraphEnd(@dza CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int findParagraphStart(@dza CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final long getParagraphBoundary(@dza CharSequence charSequence, int i) {
        return f6g.TextRange(findParagraphStart(charSequence, i), findParagraphEnd(charSequence, i));
    }
}
