package defpackage;

import androidx.compose.ui.b;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class jf8 extends b {

    @k1b
    public final Object C;

    @dza
    public final String e;

    @k1b
    public final Object f;

    @k1b
    public final Object m;

    public jf8(@dza String str, @k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        super(gm6Var, an6Var);
        this.e = str;
        this.f = obj;
        this.m = obj2;
        this.C = obj3;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof jf8) {
            jf8 jf8Var = (jf8) obj;
            if (t08.areEqual(this.e, jf8Var.e) && t08.areEqual(this.f, jf8Var.f) && t08.areEqual(this.m, jf8Var.m) && t08.areEqual(this.C, jf8Var.C)) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final String getFqName() {
        return this.e;
    }

    @k1b
    public final Object getKey1() {
        return this.f;
    }

    @k1b
    public final Object getKey2() {
        return this.m;
    }

    @k1b
    public final Object getKey3() {
        return this.C;
    }

    public int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        Object obj = this.f;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.m;
        int iHashCode3 = (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object obj3 = this.C;
        return iHashCode3 + (obj3 != null ? obj3.hashCode() : 0);
    }
}
