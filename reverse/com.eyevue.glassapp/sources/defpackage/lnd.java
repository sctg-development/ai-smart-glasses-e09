package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class lnd implements mf3, lf3.a<Object> {
    public volatile jga.a<?> C;
    public File F;
    public mnd H;
    public final mf3.a a;
    public final pj3<?> b;
    public int c;
    public int d = -1;
    public md8 e;
    public List<jga<File, ?>> f;
    public int m;

    public lnd(pj3<?> pj3Var, mf3.a aVar) {
        this.b = pj3Var;
        this.a = aVar;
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
        this.a.onDataFetcherReady(this.e, obj, this.C.c, ig3.RESOURCE_DISK_CACHE, this.H);
    }

    @Override // lf3.a
    public void onLoadFailed(@kya Exception exc) {
        this.a.onDataFetcherFailed(this.H, exc, this.C.c, ig3.RESOURCE_DISK_CACHE);
    }

    @Override // defpackage.mf3
    public boolean startNext() {
        wu6.beginSection("ResourceCacheGenerator.startNext");
        try {
            List<md8> listC = this.b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                wu6.endSection();
                return false;
            }
            List<Class<?>> listM = this.b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    wu6.endSection();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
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
                if (i2 >= listM.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= listC.size()) {
                        wu6.endSection();
                        return false;
                    }
                    this.d = 0;
                }
                md8 md8Var = listC.get(this.c);
                Class<?> cls = listM.get(this.d);
                this.H = new mnd(this.b.b(), md8Var, this.b.p(), this.b.t(), this.b.f(), this.b.s(cls), cls, this.b.k());
                File file = this.b.d().get(this.H);
                this.F = file;
                if (file != null) {
                    this.e = md8Var;
                    this.f = this.b.j(file);
                    this.m = 0;
                }
            }
        } catch (Throwable th) {
            wu6.endSection();
            throw th;
        }
    }
}
