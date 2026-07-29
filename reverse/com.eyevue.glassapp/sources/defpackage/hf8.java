package defpackage;

import androidx.compose.ui.b;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class hf8 extends b {

    @dza
    public final String e;

    @k1b
    public final Object f;

    public hf8(@dza String str, @k1b Object obj, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        super(gm6Var, an6Var);
        this.e = str;
        this.f = obj;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof hf8) {
            hf8 hf8Var = (hf8) obj;
            if (t08.areEqual(this.e, hf8Var.e) && t08.areEqual(this.f, hf8Var.f)) {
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

    public int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        Object obj = this.f;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
