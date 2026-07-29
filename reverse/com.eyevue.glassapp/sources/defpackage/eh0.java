package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eh0 implements crf.c {

    @dza
    public final crf.c a;

    @dza
    public final ch0 b;

    public eh0(@dza crf.c cVar, @dza ch0 ch0Var) {
        t08.checkNotNullParameter(cVar, "delegate");
        t08.checkNotNullParameter(ch0Var, "autoCloser");
        this.a = cVar;
        this.b = ch0Var;
    }

    @Override // crf.c
    @dza
    public dh0 create(@dza crf.b bVar) {
        t08.checkNotNullParameter(bVar, "configuration");
        return new dh0(this.a.create(bVar), this.b);
    }
}
