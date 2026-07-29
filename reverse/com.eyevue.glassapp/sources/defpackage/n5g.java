package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class n5g {
    public static final int e = 0;

    @k1b
    public final eaf a;

    @k1b
    public final eaf b;

    @k1b
    public final eaf c;

    @k1b
    public final eaf d;

    public n5g() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n5g)) {
            return false;
        }
        n5g n5gVar = (n5g) obj;
        return t08.areEqual(this.a, n5gVar.a) && t08.areEqual(this.b, n5gVar.b) && t08.areEqual(this.c, n5gVar.c) && t08.areEqual(this.d, n5gVar.d);
    }

    @k1b
    public final eaf getFocusedStyle() {
        return this.b;
    }

    @k1b
    public final eaf getHoveredStyle() {
        return this.c;
    }

    @k1b
    public final eaf getPressedStyle() {
        return this.d;
    }

    @k1b
    public final eaf getStyle() {
        return this.a;
    }

    public int hashCode() {
        eaf eafVar = this.a;
        int iHashCode = (eafVar != null ? eafVar.hashCode() : 0) * 31;
        eaf eafVar2 = this.b;
        int iHashCode2 = (iHashCode + (eafVar2 != null ? eafVar2.hashCode() : 0)) * 31;
        eaf eafVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (eafVar3 != null ? eafVar3.hashCode() : 0)) * 31;
        eaf eafVar4 = this.d;
        return iHashCode3 + (eafVar4 != null ? eafVar4.hashCode() : 0);
    }

    public n5g(@k1b eaf eafVar, @k1b eaf eafVar2, @k1b eaf eafVar3, @k1b eaf eafVar4) {
        this.a = eafVar;
        this.b = eafVar2;
        this.c = eafVar3;
        this.d = eafVar4;
    }

    public /* synthetic */ n5g(eaf eafVar, eaf eafVar2, eaf eafVar3, eaf eafVar4, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : eafVar, (i & 2) != 0 ? null : eafVar2, (i & 4) != 0 ? null : eafVar3, (i & 8) != 0 ? null : eafVar4);
    }
}
