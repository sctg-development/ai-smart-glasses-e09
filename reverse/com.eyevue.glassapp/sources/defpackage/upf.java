package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class upf extends bk3 implements npf {

    @l1b
    public npf e;
    public long f;

    @Override // defpackage.bk3, defpackage.le1
    public void clear() {
        super.clear();
        this.e = null;
    }

    @Override // defpackage.npf
    public List<d93> getCues(long j) {
        return ((npf) r80.checkNotNull(this.e)).getCues(j - this.f);
    }

    @Override // defpackage.npf
    public long getEventTime(int i) {
        return ((npf) r80.checkNotNull(this.e)).getEventTime(i) + this.f;
    }

    @Override // defpackage.npf
    public int getEventTimeCount() {
        return ((npf) r80.checkNotNull(this.e)).getEventTimeCount();
    }

    @Override // defpackage.npf
    public int getNextEventTimeIndex(long j) {
        return ((npf) r80.checkNotNull(this.e)).getNextEventTimeIndex(j - this.f);
    }

    public void setContent(long j, npf npfVar, long j2) {
        this.b = j;
        this.e = npfVar;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f = j;
    }
}
