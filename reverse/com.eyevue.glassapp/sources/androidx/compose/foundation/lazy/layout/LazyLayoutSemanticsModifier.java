package androidx.compose.foundation.lazy.layout;

import defpackage.an8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.on8;
import defpackage.rn8;
import defpackage.t08;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends gha<rn8> {

    @dza
    public final dm6<an8> c;

    @dza
    public final on8 d;

    @dza
    public final xqb e;
    public final boolean f;
    public final boolean m;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyLayoutSemanticsModifier(@dza dm6<? extends an8> dm6Var, @dza on8 on8Var, @dza xqb xqbVar, boolean z, boolean z2) {
        this.c = dm6Var;
        this.d = on8Var;
        this.e = xqbVar;
        this.f = z;
        this.m = z2;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.c == lazyLayoutSemanticsModifier.c && t08.areEqual(this.d, lazyLayoutSemanticsModifier.d) && this.e == lazyLayoutSemanticsModifier.e && this.f == lazyLayoutSemanticsModifier.f && this.m == lazyLayoutSemanticsModifier.m;
    }

    @dza
    public final dm6<an8> getItemProviderLambda() {
        return this.c;
    }

    @dza
    public final xqb getOrientation() {
        return this.e;
    }

    public final boolean getReverseScrolling() {
        return this.m;
    }

    @dza
    public final on8 getState() {
        return this.d;
    }

    public final boolean getUserScrollEnabled() {
        return this.f;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.m);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @Override // defpackage.gha
    @dza
    public rn8 create() {
        return new rn8(this.c, this.d, this.e, this.f, this.m);
    }

    @Override // defpackage.gha
    public void update(@dza rn8 rn8Var) {
        rn8Var.update(this.c, this.d, this.e, this.f, this.m);
    }
}
