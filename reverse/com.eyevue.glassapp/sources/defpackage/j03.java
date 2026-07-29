package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class j03 extends e.d implements qee {
    public static final int g1 = 8;
    public boolean X;
    public boolean Y;

    @dza
    public gm6<? super dfe, u1h> Z;

    public j03(boolean z, boolean z2, @dza gm6<? super dfe, u1h> gm6Var) {
        this.X = z;
        this.Y = z2;
        this.Z = gm6Var;
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        this.Z.invoke(dfeVar);
    }

    public final boolean getMergeDescendants() {
        return this.X;
    }

    @dza
    public final gm6<dfe, u1h> getProperties() {
        return this.Z;
    }

    @Override // defpackage.qee
    public boolean getShouldClearDescendantSemantics() {
        return this.Y;
    }

    @Override // defpackage.qee
    public boolean getShouldMergeDescendantSemantics() {
        return this.X;
    }

    public final boolean isClearingSemantics() {
        return this.Y;
    }

    public final void setClearingSemantics(boolean z) {
        this.Y = z;
    }

    public final void setMergeDescendants(boolean z) {
        this.X = z;
    }

    public final void setProperties(@dza gm6<? super dfe, u1h> gm6Var) {
        this.Z = gm6Var;
    }
}
