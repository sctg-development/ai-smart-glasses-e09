package androidx.compose.foundation.layout;

import defpackage.cub;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.gub;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesElement extends gha<gub> {

    @dza
    public final cub c;

    @dza
    public final gm6<ms7, u1h> d;

    /* JADX WARN: Multi-variable type inference failed */
    public PaddingValuesElement(@dza cub cubVar, @dza gm6<? super ms7, u1h> gm6Var) {
        this.c = cubVar;
        this.d = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return t08.areEqual(this.c, paddingValuesElement.c);
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.d;
    }

    @dza
    public final cub getPaddingValues() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.d.invoke(ms7Var);
    }

    @Override // defpackage.gha
    @dza
    public gub create() {
        return new gub(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza gub gubVar) {
        gubVar.setPaddingValues(this.c);
    }
}
