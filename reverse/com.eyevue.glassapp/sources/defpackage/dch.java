package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class dch<V extends wy> {
    public static final int d = 0;

    @dza
    public final V a;

    @dza
    public final en4 b;
    public final int c;

    public /* synthetic */ dch(wy wyVar, en4 en4Var, int i, oo3 oo3Var) {
        this(wyVar, en4Var, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-2NF0KzA$default, reason: not valid java name */
    public static /* synthetic */ dch m1300copy2NF0KzA$default(dch dchVar, wy wyVar, en4 en4Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wyVar = dchVar.a;
        }
        if ((i2 & 2) != 0) {
            en4Var = dchVar.b;
        }
        if ((i2 & 4) != 0) {
            i = dchVar.c;
        }
        return dchVar.m1302copy2NF0KzA(wyVar, en4Var, i);
    }

    @dza
    public final V component1() {
        return this.a;
    }

    @dza
    public final en4 component2() {
        return this.b;
    }

    /* JADX INFO: renamed from: component3--9T-Mq4, reason: not valid java name */
    public final int m1301component39TMq4() {
        return this.c;
    }

    @dza
    /* JADX INFO: renamed from: copy-2NF0KzA, reason: not valid java name */
    public final dch<V> m1302copy2NF0KzA(@dza V v, @dza en4 en4Var, int i) {
        return new dch<>(v, en4Var, i, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dch)) {
            return false;
        }
        dch dchVar = (dch) obj;
        return t08.areEqual(this.a, dchVar.a) && t08.areEqual(this.b, dchVar.b) && s40.m4262equalsimpl0(this.c, dchVar.c);
    }

    /* JADX INFO: renamed from: getArcMode--9T-Mq4, reason: not valid java name */
    public final int m1303getArcMode9TMq4() {
        return this.c;
    }

    @dza
    public final en4 getEasing() {
        return this.b;
    }

    @dza
    public final V getVectorValue() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + s40.m4263hashCodeimpl(this.c);
    }

    @dza
    public String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.a + ", easing=" + this.b + ", arcMode=" + ((Object) s40.m4264toStringimpl(this.c)) + ')';
    }

    private dch(V v, en4 en4Var, int i) {
        this.a = v;
        this.b = en4Var;
        this.c = i;
    }
}
