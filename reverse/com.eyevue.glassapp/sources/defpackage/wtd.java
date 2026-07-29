package defpackage;

import androidx.compose.foundation.layout.k;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class wtd {
    public static final int e = 8;
    public float a;
    public boolean b;

    @k1b
    public k c;

    @k1b
    public jw5 d;

    public wtd() {
        this(0.0f, false, null, null, 15, null);
    }

    public static /* synthetic */ wtd copy$default(wtd wtdVar, float f, boolean z, k kVar, jw5 jw5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = wtdVar.a;
        }
        if ((i & 2) != 0) {
            z = wtdVar.b;
        }
        if ((i & 4) != 0) {
            kVar = wtdVar.c;
        }
        if ((i & 8) != 0) {
            jw5Var = wtdVar.d;
        }
        return wtdVar.copy(f, z, kVar, jw5Var);
    }

    public final float component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    @k1b
    public final k component3() {
        return this.c;
    }

    @k1b
    public final jw5 component4() {
        return this.d;
    }

    @dza
    public final wtd copy(float f, boolean z, @k1b k kVar, @k1b jw5 jw5Var) {
        return new wtd(f, z, kVar, jw5Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wtd)) {
            return false;
        }
        wtd wtdVar = (wtd) obj;
        return Float.compare(this.a, wtdVar.a) == 0 && this.b == wtdVar.b && t08.areEqual(this.c, wtdVar.c) && t08.areEqual(this.d, wtdVar.d);
    }

    @k1b
    public final k getCrossAxisAlignment() {
        return this.c;
    }

    public final boolean getFill() {
        return this.b;
    }

    @k1b
    public final jw5 getFlowLayoutData() {
        return this.d;
    }

    public final float getWeight() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.a) * 31) + Boolean.hashCode(this.b)) * 31;
        k kVar = this.c;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        jw5 jw5Var = this.d;
        return iHashCode2 + (jw5Var != null ? jw5Var.hashCode() : 0);
    }

    public final void setCrossAxisAlignment(@k1b k kVar) {
        this.c = kVar;
    }

    public final void setFill(boolean z) {
        this.b = z;
    }

    public final void setFlowLayoutData(@k1b jw5 jw5Var) {
        this.d = jw5Var;
    }

    public final void setWeight(float f) {
        this.a = f;
    }

    @dza
    public String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=" + this.d + ')';
    }

    public wtd(float f, boolean z, @k1b k kVar, @k1b jw5 jw5Var) {
        this.a = f;
        this.b = z;
        this.c = kVar;
        this.d = jw5Var;
    }

    public /* synthetic */ wtd(float f, boolean z, k kVar, jw5 jw5Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : kVar, (i & 8) != 0 ? null : jw5Var);
    }
}
