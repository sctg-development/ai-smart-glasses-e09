package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class q9f implements mf3, mf3.a {
    public static final String C = "SourceGenerator";
    public final pj3<?> a;
    public final mf3.a b;
    public volatile int c;
    public volatile we3 d;
    public volatile Object e;
    public volatile jga.a<?> f;
    public volatile xe3 m;

    public class a implements lf3.a<Object> {
        public final /* synthetic */ jga.a a;

        public a(jga.a aVar) {
            this.a = aVar;
        }

        @Override // lf3.a
        public void onDataReady(@l1b Object obj) {
            if (q9f.this.a(this.a)) {
                q9f.this.b(this.a, obj);
            }
        }

        @Override // lf3.a
        public void onLoadFailed(@kya Exception exc) {
            if (q9f.this.a(this.a)) {
                q9f.this.c(this.a, exc);
            }
        }
    }

    public q9f(pj3<?> pj3Var, mf3.a aVar) {
        this.a = pj3Var;
        this.b = aVar;
    }

    private boolean cacheData(Object obj) throws Throwable {
        long logTime = k59.getLogTime();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.a<T> aVarO = this.a.o(obj);
            Object objRewindAndGet = aVarO.rewindAndGet();
            ft4<X> ft4VarQ = this.a.q(objRewindAndGet);
            ye3 ye3Var = new ye3(ft4VarQ, objRewindAndGet, this.a.k());
            xe3 xe3Var = new xe3(this.f.a, this.a.p());
            o74 o74VarD = this.a.d();
            o74VarD.put(xe3Var, ye3Var);
            if (Log.isLoggable(C, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Finished encoding source to cache, key: ");
                sb.append(xe3Var);
                sb.append(", data: ");
                sb.append(obj);
                sb.append(", encoder: ");
                sb.append(ft4VarQ);
                sb.append(", duration: ");
                sb.append(k59.getElapsedMillis(logTime));
            }
            if (o74VarD.get(xe3Var) != null) {
                this.m = xe3Var;
                this.d = new we3(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.cleanup();
                return true;
            }
            if (Log.isLoggable(C, 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Attempt to write: ");
                sb2.append(this.m);
                sb2.append(", data: ");
                sb2.append(obj);
                sb2.append(" to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.onDataFetcherReady(this.f.a, aVarO.rewindAndGet(), this.f.c, this.f.c.getDataSource(), this.f.a);
                return false;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.f.c.cleanup();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean hasNextModelLoader() {
        return this.c < this.a.g().size();
    }

    private void startNextLoad(jga.a<?> aVar) {
        this.f.c.loadData(this.a.l(), new a(aVar));
    }

    public boolean a(jga.a<?> aVar) {
        jga.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    public void b(jga.a<?> aVar, Object obj) {
        q74 q74VarE = this.a.e();
        if (obj != null && q74VarE.isDataCacheable(aVar.c.getDataSource())) {
            this.e = obj;
            this.b.reschedule();
        } else {
            mf3.a aVar2 = this.b;
            md8 md8Var = aVar.a;
            lf3<?> lf3Var = aVar.c;
            aVar2.onDataFetcherReady(md8Var, obj, lf3Var, lf3Var.getDataSource(), this.m);
        }
    }

    public void c(jga.a<?> aVar, @kya Exception exc) {
        mf3.a aVar2 = this.b;
        xe3 xe3Var = this.m;
        lf3<?> lf3Var = aVar.c;
        aVar2.onDataFetcherFailed(xe3Var, exc, lf3Var, lf3Var.getDataSource());
    }

    @Override // defpackage.mf3
    public void cancel() {
        jga.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // mf3.a
    public void onDataFetcherFailed(md8 md8Var, Exception exc, lf3<?> lf3Var, ig3 ig3Var) {
        this.b.onDataFetcherFailed(md8Var, exc, lf3Var, this.f.c.getDataSource());
    }

    @Override // mf3.a
    public void onDataFetcherReady(md8 md8Var, Object obj, lf3<?> lf3Var, ig3 ig3Var, md8 md8Var2) {
        this.b.onDataFetcherReady(md8Var, obj, lf3Var, this.f.c.getDataSource(), md8Var);
    }

    @Override // mf3.a
    public void reschedule() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.mf3
    public boolean startNext() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!cacheData(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable(C, 3);
            }
        }
        if (this.d != null && this.d.startNext()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && hasNextModelLoader()) {
            List<jga.a<?>> listG = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = listG.get(i);
            if (this.f != null && (this.a.e().isDataCacheable(this.f.c.getDataSource()) || this.a.u(this.f.c.getDataClass()))) {
                startNextLoad(this.f);
                z = true;
            }
        }
        return z;
    }
}
