package androidx.compose.ui;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.wn2;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class CompositionLocalMapInjectionElement extends gha<d> {
    public static final int d = 0;

    @dza
    public final wn2 c;

    public CompositionLocalMapInjectionElement(@dza wn2 wn2Var) {
        this.c = wn2Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        return (obj instanceof CompositionLocalMapInjectionElement) && t08.areEqual(((CompositionLocalMapInjectionElement) obj).c, this.c);
    }

    @dza
    public final wn2 getMap() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("<Injected CompositionLocalMap>");
    }

    @Override // defpackage.gha
    @dza
    public d create() {
        return new d(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza d dVar) {
        dVar.setMap(this.c);
    }
}
