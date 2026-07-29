package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class u3d implements crf, fx3 {

    @dza
    public final crf a;

    @dza
    public final Executor b;

    @dza
    public final lsd.g c;

    public u3d(@dza crf crfVar, @dza Executor executor, @dza lsd.g gVar) {
        t08.checkNotNullParameter(crfVar, "delegate");
        t08.checkNotNullParameter(executor, "queryCallbackExecutor");
        t08.checkNotNullParameter(gVar, "queryCallback");
        this.a = crfVar;
        this.b = executor;
        this.c = gVar;
    }

    @Override // defpackage.crf, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.crf
    @k1b
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // defpackage.fx3
    @dza
    public crf getDelegate() {
        return this.a;
    }

    @Override // defpackage.crf
    @dza
    public brf getReadableDatabase() {
        return new t3d(getDelegate().getReadableDatabase(), this.b, this.c);
    }

    @Override // defpackage.crf
    @dza
    public brf getWritableDatabase() {
        return new t3d(getDelegate().getWritableDatabase(), this.b, this.c);
    }

    @Override // defpackage.crf
    @smd(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }
}
