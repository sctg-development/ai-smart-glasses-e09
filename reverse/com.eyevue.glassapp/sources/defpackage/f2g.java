package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class f2g implements CharSequence {
    public static final int e = 8;

    @dza
    public final CharSequence a;
    public final long b;

    @k1b
    public final e6g c;

    @k1b
    public final zvb<e4g, e6g> d;

    public /* synthetic */ f2g(CharSequence charSequence, long j, e6g e6gVar, zvb zvbVar, oo3 oo3Var) {
        this(charSequence, j, e6gVar, zvbVar);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return get(i);
    }

    public final boolean contentEquals(@dza CharSequence charSequence) {
        return ulf.contentEquals(this.a, charSequence);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f2g.class != obj.getClass()) {
            return false;
        }
        f2g f2gVar = (f2g) obj;
        return e6g.m1546equalsimpl0(this.b, f2gVar.b) && t08.areEqual(this.c, f2gVar.c) && t08.areEqual(this.d, f2gVar.d) && contentEquals(f2gVar.a);
    }

    public char get(int i) {
        return this.a.charAt(i);
    }

    @k1b
    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final e6g m1755getCompositionMzsxiRA() {
        return this.c;
    }

    @k1b
    public final zvb<e4g, e6g> getHighlight() {
        return this.d;
    }

    public int getLength() {
        return this.a.length();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1756getSelectiond9O1mEE() {
        return this.b;
    }

    @dza
    public final CharSequence getText() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + e6g.m1554hashCodeimpl(this.b)) * 31;
        e6g e6gVar = this.c;
        int iM1554hashCodeimpl = (iHashCode + (e6gVar != null ? e6g.m1554hashCodeimpl(e6gVar.m1557unboximpl()) : 0)) * 31;
        zvb<e4g, e6g> zvbVar = this.d;
        return iM1554hashCodeimpl + (zvbVar != null ? zvbVar.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final boolean shouldShowSelection() {
        return this.d == null;
    }

    @Override // java.lang.CharSequence
    @dza
    public CharSequence subSequence(int i, int i2) {
        return this.a.subSequence(i, i2);
    }

    public final void toCharArray(@dza char[] cArr, int i, int i2, int i3) {
        qdg.toCharArray(this.a, cArr, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    @dza
    public String toString() {
        return this.a.toString();
    }

    private f2g(CharSequence charSequence, long j, e6g e6gVar, zvb<e4g, e6g> zvbVar) {
        this.a = charSequence instanceof f2g ? ((f2g) charSequence).a : charSequence;
        this.b = f6g.m1768coerceIn8ffj60Q(j, 0, charSequence.length());
        this.c = e6gVar != null ? e6g.m1541boximpl(f6g.m1768coerceIn8ffj60Q(e6gVar.m1557unboximpl(), 0, charSequence.length())) : null;
        this.d = zvbVar != null ? zvb.copy$default(zvbVar, null, e6g.m1541boximpl(f6g.m1768coerceIn8ffj60Q(zvbVar.getSecond().m1557unboximpl(), 0, charSequence.length())), 1, null) : null;
    }

    public /* synthetic */ f2g(String str, long j, e6g e6gVar, zvb zvbVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? e6g.b.m1558getZerod9O1mEE() : j, (i & 4) != 0 ? null : e6gVar, (i & 8) != 0 ? null : zvbVar, null);
    }
}
