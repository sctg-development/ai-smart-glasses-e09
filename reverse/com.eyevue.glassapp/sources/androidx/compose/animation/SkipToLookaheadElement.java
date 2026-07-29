package androidx.compose.animation;

import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.m4f;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class SkipToLookaheadElement extends gha<m4f> {

    @k1b
    public final j c;

    @dza
    public final dm6<Boolean> d;

    /* JADX WARN: Multi-variable type inference failed */
    public SkipToLookaheadElement() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SkipToLookaheadElement copy$default(SkipToLookaheadElement skipToLookaheadElement, j jVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            jVar = skipToLookaheadElement.c;
        }
        if ((i & 2) != 0) {
            dm6Var = skipToLookaheadElement.d;
        }
        return skipToLookaheadElement.copy(jVar, dm6Var);
    }

    @k1b
    public final j component1() {
        return this.c;
    }

    @dza
    public final dm6<Boolean> component2() {
        return this.d;
    }

    @dza
    public final SkipToLookaheadElement copy(@k1b j jVar, @dza dm6<Boolean> dm6Var) {
        return new SkipToLookaheadElement(jVar, dm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkipToLookaheadElement)) {
            return false;
        }
        SkipToLookaheadElement skipToLookaheadElement = (SkipToLookaheadElement) obj;
        return t08.areEqual(this.c, skipToLookaheadElement.c) && t08.areEqual(this.d, skipToLookaheadElement.d);
    }

    @k1b
    public final j getScaleToBounds() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        j jVar = this.c;
        return ((jVar == null ? 0 : jVar.hashCode()) * 31) + this.d.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("skipToLookahead");
        ms7Var.getProperties().set("scaleToBounds", this.c);
        ms7Var.getProperties().set("isEnabled", this.d);
    }

    @dza
    public final dm6<Boolean> isEnabled() {
        return this.d;
    }

    @dza
    public String toString() {
        return "SkipToLookaheadElement(scaleToBounds=" + this.c + ", isEnabled=" + this.d + ')';
    }

    public /* synthetic */ SkipToLookaheadElement(j jVar, dm6 dm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : jVar, (i & 2) != 0 ? o.a : dm6Var);
    }

    @Override // defpackage.gha
    @dza
    public m4f create() {
        return new m4f(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza m4f m4fVar) {
        m4fVar.setScaleToBounds(this.c);
        m4fVar.setEnabled(this.d);
    }

    public SkipToLookaheadElement(@k1b j jVar, @dza dm6<Boolean> dm6Var) {
        this.c = jVar;
        this.d = dm6Var;
    }
}
