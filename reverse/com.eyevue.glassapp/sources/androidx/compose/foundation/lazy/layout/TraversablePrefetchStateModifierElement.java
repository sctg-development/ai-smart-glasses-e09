package androidx.compose.foundation.lazy.layout;

import defpackage.dza;
import defpackage.erg;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.nn8;
import defpackage.t08;
import defpackage.u55;

/* JADX INFO: loaded from: classes.dex */
@u55
final class TraversablePrefetchStateModifierElement extends gha<erg> {

    @dza
    public final nn8 c;

    public TraversablePrefetchStateModifierElement(@dza nn8 nn8Var) {
        this.c = nn8Var;
    }

    private final nn8 component1() {
        return this.c;
    }

    public static /* synthetic */ TraversablePrefetchStateModifierElement copy$default(TraversablePrefetchStateModifierElement traversablePrefetchStateModifierElement, nn8 nn8Var, int i, Object obj) {
        if ((i & 1) != 0) {
            nn8Var = traversablePrefetchStateModifierElement.c;
        }
        return traversablePrefetchStateModifierElement.copy(nn8Var);
    }

    @dza
    public final TraversablePrefetchStateModifierElement copy(@dza nn8 nn8Var) {
        return new TraversablePrefetchStateModifierElement(nn8Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && t08.areEqual(this.c, ((TraversablePrefetchStateModifierElement) obj).c);
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("traversablePrefetchState");
        ms7Var.setValue(this.c);
    }

    @dza
    public String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public erg create() {
        return new erg(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza erg ergVar) {
        ergVar.setPrefetchState(this.c);
    }
}
