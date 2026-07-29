package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class v3d implements crf.c {

    @dza
    public final crf.c a;

    @dza
    public final Executor b;

    @dza
    public final lsd.g c;

    public v3d(@dza crf.c cVar, @dza Executor executor, @dza lsd.g gVar) {
        t08.checkNotNullParameter(cVar, "delegate");
        t08.checkNotNullParameter(executor, "queryCallbackExecutor");
        t08.checkNotNullParameter(gVar, "queryCallback");
        this.a = cVar;
        this.b = executor;
        this.c = gVar;
    }

    @Override // crf.c
    @dza
    public crf create(@dza crf.b bVar) {
        t08.checkNotNullParameter(bVar, "configuration");
        return new u3d(this.a.create(bVar), this.b, this.c);
    }
}
