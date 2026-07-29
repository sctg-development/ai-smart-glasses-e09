package defpackage;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class rxd implements crf.c {

    @k1b
    public final String a;

    @k1b
    public final File b;

    @k1b
    public final Callable<InputStream> c;

    @dza
    public final crf.c d;

    public rxd(@k1b String str, @k1b File file, @k1b Callable<InputStream> callable, @dza crf.c cVar) {
        t08.checkNotNullParameter(cVar, "mDelegate");
        this.a = str;
        this.b = file;
        this.c = callable;
        this.d = cVar;
    }

    @Override // crf.c
    @dza
    public crf create(@dza crf.b bVar) {
        t08.checkNotNullParameter(bVar, "configuration");
        return new qxd(bVar.a, this.a, this.b, this.c, bVar.c.a, this.d.create(bVar));
    }
}
