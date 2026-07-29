package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class vnb extends e.d implements ni8 {

    @dza
    public gm6<? super xu7, u1h> X;
    public final boolean Y = true;
    public long Z = yu7.IntSize(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public vnb(@dza gm6<? super xu7, u1h> gm6Var) {
        this.X = gm6Var;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.Y;
    }

    @Override // defpackage.ni8
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public void mo2295onRemeasuredozmzZPI(long j) {
        if (xu7.m5246equalsimpl0(this.Z, j)) {
            return;
        }
        this.X.invoke(xu7.m5240boximpl(j));
        this.Z = j;
    }

    public final void update(@dza gm6<? super xu7, u1h> gm6Var) {
        this.X = gm6Var;
        this.Z = yu7.IntSize(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
