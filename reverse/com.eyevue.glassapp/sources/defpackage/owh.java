package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class owh implements ybe {
    public static final int e = 8;

    @dza
    public final CharSequence c;

    @dza
    public final nwh d;

    public owh(@dza CharSequence charSequence, @dza nwh nwhVar) {
        this.c = charSequence;
        this.d = nwhVar;
    }

    @Override // defpackage.ybe
    public int nextEndBoundary(int i) {
        do {
            i = this.d.nextBoundary(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.c.charAt(i - 1)));
        return i;
    }

    @Override // defpackage.ybe
    public int nextStartBoundary(int i) {
        do {
            i = this.d.nextBoundary(i);
            if (i == -1 || i == this.c.length()) {
                return -1;
            }
        } while (Character.isWhitespace(this.c.charAt(i)));
        return i;
    }

    @Override // defpackage.ybe
    public int previousEndBoundary(int i) {
        do {
            i = this.d.prevBoundary(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(this.c.charAt(i - 1)));
        return i;
    }

    @Override // defpackage.ybe
    public int previousStartBoundary(int i) {
        do {
            i = this.d.prevBoundary(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.c.charAt(i)));
        return i;
    }
}
