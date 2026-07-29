package defpackage;

import androidx.compose.ui.b;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class if8 extends b {

    @dza
    public final String e;

    @k1b
    public final Object f;

    @k1b
    public final Object m;

    public if8(@dza String str, @k1b Object obj, @k1b Object obj2, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        super(gm6Var, an6Var);
        this.e = str;
        this.f = obj;
        this.m = obj2;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof if8) {
            if8 if8Var = (if8) obj;
            if (t08.areEqual(this.e, if8Var.e) && t08.areEqual(this.f, if8Var.f) && t08.areEqual(this.m, if8Var.m)) {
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

    public int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        Object obj = this.f;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.m;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }
}
