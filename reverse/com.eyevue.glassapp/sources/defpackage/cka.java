package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@nx7
public final class cka {
    public static final int h = 8;

    @dza
    public final zja<Object> a;

    @k1b
    public final Object b;

    @dza
    public final nz2 c;

    @dza
    public final d5f d;

    @dza
    public final ao e;

    @dza
    public List<? extends zvb<nad, ? extends Object>> f;

    @dza
    public final r9c g;

    public cka(@dza zja<Object> zjaVar, @k1b Object obj, @dza nz2 nz2Var, @dza d5f d5fVar, @dza ao aoVar, @dza List<? extends zvb<nad, ? extends Object>> list, @dza r9c r9cVar) {
        this.a = zjaVar;
        this.b = obj;
        this.c = nz2Var;
        this.d = d5fVar;
        this.e = aoVar;
        this.f = list;
        this.g = r9cVar;
    }

    @dza
    public final ao getAnchor$runtime_release() {
        return this.e;
    }

    @dza
    public final nz2 getComposition$runtime_release() {
        return this.c;
    }

    @dza
    public final zja<Object> getContent$runtime_release() {
        return this.a;
    }

    @dza
    public final List<zvb<nad, Object>> getInvalidations$runtime_release() {
        return this.f;
    }

    @dza
    public final r9c getLocals$runtime_release() {
        return this.g;
    }

    @k1b
    public final Object getParameter$runtime_release() {
        return this.b;
    }

    @dza
    public final d5f getSlotTable$runtime_release() {
        return this.d;
    }

    public final void setInvalidations$runtime_release(@dza List<? extends zvb<nad, ? extends Object>> list) {
        this.f = list;
    }
}
