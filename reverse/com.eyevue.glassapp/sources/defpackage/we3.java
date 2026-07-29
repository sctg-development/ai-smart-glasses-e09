package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class we3 implements mf3, lf3.a<Object> {
    public volatile jga.a<?> C;
    public File F;
    public final List<md8> a;
    public final pj3<?> b;
    public final mf3.a c;
    public int d;
    public md8 e;
    public List<jga<File, ?>> f;
    public int m;

    public we3(pj3<?> pj3Var, mf3.a aVar) {
        this(pj3Var.c(), pj3Var, aVar);
    }

    private boolean hasNextModelLoader() {
        return this.m < this.f.size();
    }

    @Override // defpackage.mf3
    public void cancel() {
        jga.a<?> aVar = this.C;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // lf3.a
    public void onDataReady(Object obj) {
        this.c.onDataFetcherReady(this.e, obj, this.C.c, ig3.DATA_DISK_CACHE, this.e);
    }

    @Override // lf3.a
    public void onLoadFailed(@kya Exception exc) {
        this.c.onDataFetcherFailed(this.e, exc, this.C.c, ig3.DATA_DISK_CACHE);
    }

    @Override // defpackage.mf3
    public boolean startNext() {
        wu6.beginSection("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.f != null && hasNextModelLoader()) {
                    this.C = null;
                    while (!z && hasNextModelLoader()) {
                        List<jga<File, ?>> list = this.f;
                        int i = this.m;
                        this.m = i + 1;
                        this.C = list.get(i).buildLoadData(this.F, this.b.t(), this.b.f(), this.b.k());
                        if (this.C != null && this.b.u(this.C.c.getDataClass())) {
                            this.C.c.loadData(this.b.l(), this);
                            z = true;
                        }
                    }
                    wu6.endSection();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= this.a.size()) {
                    wu6.endSection();
                    return false;
                }
                md8 md8Var = this.a.get(this.d);
                File file = this.b.d().get(new xe3(md8Var, this.b.p()));
                this.F = file;
                if (file != null) {
                    this.e = md8Var;
                    this.f = this.b.j(file);
                    this.m = 0;
                }
            } catch (Throwable th) {
                wu6.endSection();
                throw th;
            }
        }
    }

    public we3(List<md8> list, pj3<?> pj3Var, mf3.a aVar) {
        this.d = -1;
        this.a = list;
        this.b = pj3Var;
        this.c = aVar;
    }
}
