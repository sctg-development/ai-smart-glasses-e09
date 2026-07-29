package androidx.compose.ui.semantics;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ks4;
import defpackage.ms7;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class EmptySemanticsElement extends gha<ks4> {
    public static final int d = 0;

    @dza
    public final ks4 c;

    public EmptySemanticsElement(@dza ks4 ks4Var) {
        this.c = ks4Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        return obj == this;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @Override // defpackage.gha
    @dza
    public ks4 create() {
        return this.c;
    }

    @Override // defpackage.gha
    public void update(@dza ks4 ks4Var) {
    }
}
