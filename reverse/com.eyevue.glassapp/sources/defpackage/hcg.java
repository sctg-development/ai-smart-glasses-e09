package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class hcg extends zh6 {
    public final h1a f;

    public hcg(gcg gcgVar, h1a h1aVar) {
        super(gcgVar);
        this.f = h1aVar;
    }

    @Override // defpackage.zh6, defpackage.gcg
    public gcg.d getWindow(int i, gcg.d dVar, long j) {
        super.getWindow(i, dVar, j);
        h1a h1aVar = this.f;
        dVar.c = h1aVar;
        h1a.h hVar = h1aVar.b;
        dVar.b = hVar != null ? hVar.i : null;
        return dVar;
    }
}
