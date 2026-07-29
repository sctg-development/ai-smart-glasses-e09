package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class kog {
    public static final int g = 0;

    @k1b
    public final nd5 a;

    @k1b
    public final o4f b;

    @k1b
    public final wr1 c;

    @k1b
    public final z3e d;
    public final boolean e;

    @dza
    public final Map<mog<?>, log> f;

    public kog() {
        this(null, null, null, null, false, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ kog copy$default(kog kogVar, nd5 nd5Var, o4f o4fVar, wr1 wr1Var, z3e z3eVar, boolean z, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            nd5Var = kogVar.a;
        }
        if ((i & 2) != 0) {
            o4fVar = kogVar.b;
        }
        o4f o4fVar2 = o4fVar;
        if ((i & 4) != 0) {
            wr1Var = kogVar.c;
        }
        wr1 wr1Var2 = wr1Var;
        if ((i & 8) != 0) {
            z3eVar = kogVar.d;
        }
        z3e z3eVar2 = z3eVar;
        if ((i & 16) != 0) {
            z = kogVar.e;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            map = kogVar.f;
        }
        return kogVar.copy(nd5Var, o4fVar2, wr1Var2, z3eVar2, z2, map);
    }

    @k1b
    public final nd5 component1() {
        return this.a;
    }

    @k1b
    public final o4f component2() {
        return this.b;
    }

    @k1b
    public final wr1 component3() {
        return this.c;
    }

    @k1b
    public final z3e component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    @dza
    public final Map<mog<?>, log> component6() {
        return this.f;
    }

    @dza
    public final kog copy(@k1b nd5 nd5Var, @k1b o4f o4fVar, @k1b wr1 wr1Var, @k1b z3e z3eVar, boolean z, @dza Map<mog<?>, ? extends log> map) {
        return new kog(nd5Var, o4fVar, wr1Var, z3eVar, z, map);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kog)) {
            return false;
        }
        kog kogVar = (kog) obj;
        return t08.areEqual(this.a, kogVar.a) && t08.areEqual(this.b, kogVar.b) && t08.areEqual(this.c, kogVar.c) && t08.areEqual(this.d, kogVar.d) && this.e == kogVar.e && t08.areEqual(this.f, kogVar.f);
    }

    @k1b
    public final wr1 getChangeSize() {
        return this.c;
    }

    @dza
    public final Map<mog<?>, log> getEffectsMap() {
        return this.f;
    }

    @k1b
    public final nd5 getFade() {
        return this.a;
    }

    public final boolean getHold() {
        return this.e;
    }

    @k1b
    public final z3e getScale() {
        return this.d;
    }

    @k1b
    public final o4f getSlide() {
        return this.b;
    }

    public int hashCode() {
        nd5 nd5Var = this.a;
        int iHashCode = (nd5Var == null ? 0 : nd5Var.hashCode()) * 31;
        o4f o4fVar = this.b;
        int iHashCode2 = (iHashCode + (o4fVar == null ? 0 : o4fVar.hashCode())) * 31;
        wr1 wr1Var = this.c;
        int iHashCode3 = (iHashCode2 + (wr1Var == null ? 0 : wr1Var.hashCode())) * 31;
        z3e z3eVar = this.d;
        return ((((iHashCode3 + (z3eVar != null ? z3eVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.e)) * 31) + this.f.hashCode();
    }

    @dza
    public String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", hold=" + this.e + ", effectsMap=" + this.f + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kog(@k1b nd5 nd5Var, @k1b o4f o4fVar, @k1b wr1 wr1Var, @k1b z3e z3eVar, boolean z, @dza Map<mog<?>, ? extends log> map) {
        this.a = nd5Var;
        this.b = o4fVar;
        this.c = wr1Var;
        this.d = z3eVar;
        this.e = z;
        this.f = map;
    }

    public /* synthetic */ kog(nd5 nd5Var, o4f o4fVar, wr1 wr1Var, z3e z3eVar, boolean z, Map map, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : nd5Var, (i & 2) != 0 ? null : o4fVar, (i & 4) != 0 ? null : wr1Var, (i & 8) == 0 ? z3eVar : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? pg9.emptyMap() : map);
    }
}
