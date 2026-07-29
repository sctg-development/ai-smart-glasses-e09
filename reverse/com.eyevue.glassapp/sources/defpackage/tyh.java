package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class tyh extends dn2<Void> {
    public static final Void M = null;
    public final q8a L;

    public tyh(q8a q8aVar) {
        this.L = q8aVar;
    }

    @Override // defpackage.dn2
    @l1b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final q8a.b r(Void r1, q8a.b bVar) {
        return z(bVar);
    }

    public long B(long j, @l1b q8a.b bVar) {
        return j;
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final long s(Void r1, long j, @l1b q8a.b bVar) {
        return B(j, bVar);
    }

    public int D(int i) {
        return i;
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final int t(Void r1, int i) {
        return D(i);
    }

    public void F(gcg gcgVar) {
        m(gcgVar);
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void lambda$prepareChildSource$0(Void r1, q8a q8aVar, gcg gcgVar) {
        F(gcgVar);
    }

    public final void H() {
        v(M, this.L);
    }

    public final void I() {
        w(M);
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return this.L.canUpdateMediaItem(h1aVar);
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        return this.L.createPeriod(bVar, gnVar, j);
    }

    @Override // defpackage.q8a
    @l1b
    public gcg getInitialTimeline() {
        return this.L.getInitialTimeline();
    }

    @Override // defpackage.q8a
    public h1a getMediaItem() {
        return this.L.getMediaItem();
    }

    @Override // defpackage.q8a
    public boolean isSingleWindow() {
        return this.L.isSingleWindow();
    }

    @Override // defpackage.dn2, defpackage.dq0
    public final void l(@l1b zmg zmgVar) {
        super.l(zmgVar);
        prepareSourceInternal();
    }

    public void prepareSourceInternal() {
        H();
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        this.L.releasePeriod(o4aVar);
    }

    @Override // defpackage.q8a
    public void updateMediaItem(h1a h1aVar) {
        this.L.updateMediaItem(h1aVar);
    }

    public final void x() {
        p(M);
    }

    public final void y() {
        q(M);
    }

    @l1b
    public q8a.b z(q8a.b bVar) {
        return bVar;
    }
}
