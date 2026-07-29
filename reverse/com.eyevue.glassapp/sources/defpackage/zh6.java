package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class zh6 extends gcg {
    public final gcg e;

    public zh6(gcg gcgVar) {
        this.e = gcgVar;
    }

    @Override // defpackage.gcg
    public final boolean equals(@l1b Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.gcg
    public int getFirstWindowIndex(boolean z) {
        return this.e.getFirstWindowIndex(z);
    }

    @Override // defpackage.gcg
    public int getIndexOfPeriod(Object obj) {
        return this.e.getIndexOfPeriod(obj);
    }

    @Override // defpackage.gcg
    public int getLastWindowIndex(boolean z) {
        return this.e.getLastWindowIndex(z);
    }

    @Override // defpackage.gcg
    public int getNextWindowIndex(int i, int i2, boolean z) {
        return this.e.getNextWindowIndex(i, i2, z);
    }

    @Override // defpackage.gcg
    public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
        return this.e.getPeriod(i, bVar, z);
    }

    @Override // defpackage.gcg
    public final gcg.b getPeriodByUid(Object obj, gcg.b bVar) {
        return super.getPeriodByUid(obj, bVar);
    }

    @Override // defpackage.gcg
    public int getPeriodCount() {
        return this.e.getPeriodCount();
    }

    @Override // defpackage.gcg
    public int getPreviousWindowIndex(int i, int i2, boolean z) {
        return this.e.getPreviousWindowIndex(i, i2, z);
    }

    @Override // defpackage.gcg
    public Object getUidOfPeriod(int i) {
        return this.e.getUidOfPeriod(i);
    }

    @Override // defpackage.gcg
    public gcg.d getWindow(int i, gcg.d dVar, long j) {
        return this.e.getWindow(i, dVar, j);
    }

    @Override // defpackage.gcg
    public int getWindowCount() {
        return this.e.getWindowCount();
    }

    @Override // defpackage.gcg
    public final int hashCode() {
        return super.hashCode();
    }
}
