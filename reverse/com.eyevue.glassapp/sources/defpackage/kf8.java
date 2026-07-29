package defpackage;

import androidx.compose.ui.b;
import androidx.compose.ui.e;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class kf8 extends b {

    @dza
    public final String e;

    @dza
    public final Object[] f;

    public kf8(@dza String str, @dza Object[] objArr, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        super(gm6Var, an6Var);
        this.e = str;
        this.f = objArr;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof kf8) {
            kf8 kf8Var = (kf8) obj;
            if (t08.areEqual(this.e, kf8Var.e) && Arrays.equals(this.f, kf8Var.f)) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final String getFqName() {
        return this.e;
    }

    @dza
    public final Object[] getKeys() {
        return this.f;
    }

    public int hashCode() {
        return (this.e.hashCode() * 31) + Arrays.hashCode(this.f);
    }
}
