package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@mkh(otherwise = 3)
public final class u1f extends zh6 {
    public final mf f;

    public u1f(gcg gcgVar, mf mfVar) {
        super(gcgVar);
        r80.checkState(gcgVar.getPeriodCount() == 1);
        r80.checkState(gcgVar.getWindowCount() == 1);
        this.f = mfVar;
    }

    @Override // defpackage.zh6, defpackage.gcg
    public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
        this.e.getPeriod(i, bVar, z);
        long j = bVar.d;
        if (j == ij1.b) {
            j = this.f.d;
        }
        bVar.set(bVar.a, bVar.b, bVar.c, j, bVar.getPositionInWindowUs(), this.f, bVar.f);
        return bVar;
    }
}
