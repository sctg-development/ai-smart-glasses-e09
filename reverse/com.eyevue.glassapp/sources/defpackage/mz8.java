package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class mz8 extends lc6 {
    public static final int H = 0;

    @dza
    public final tvg F;

    public mz8(@dza tvg tvgVar) {
        super(true, null);
        this.F = tvgVar;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mz8) && t08.areEqual(this.F, ((mz8) obj).F);
    }

    @dza
    public final tvg getTypeface() {
        return this.F;
    }

    public int hashCode() {
        return this.F.hashCode();
    }

    @dza
    public String toString() {
        return "LoadedFontFamily(typeface=" + this.F + ')';
    }
}
