package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dgd {
    public static final int c = 8;

    @dza
    public cgd a;

    @k1b
    public ao b;

    public dgd(@dza cgd cgdVar, @k1b ao aoVar) {
        this.a = cgdVar;
        this.b = aoVar;
    }

    @k1b
    public final ao getAfter() {
        return this.b;
    }

    @dza
    public final cgd getWrapped() {
        return this.a;
    }

    public final void setAfter(@k1b ao aoVar) {
        this.b = aoVar;
    }

    public final void setWrapped(@dza cgd cgdVar) {
        this.a = cgdVar;
    }
}
