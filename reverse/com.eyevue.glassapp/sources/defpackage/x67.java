package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class x67 extends a7d {
    public static final int j = 0;
    public static final String k = x8h.intToStringMaxRadix(1);
    public static final String l = x8h.intToStringMaxRadix(2);
    public final boolean h;
    public final boolean i;

    public x67() {
        this.h = false;
        this.i = false;
    }

    @f4h
    public static x67 fromBundle(Bundle bundle) {
        r80.checkArgument(bundle.getInt(a7d.g, -1) == 0);
        return bundle.getBoolean(k, false) ? new x67(bundle.getBoolean(l, false)) : new x67();
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof x67)) {
            return false;
        }
        x67 x67Var = (x67) obj;
        return this.i == x67Var.i && this.h == x67Var.h;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.h), Boolean.valueOf(this.i));
    }

    public boolean isHeart() {
        return this.i;
    }

    @Override // defpackage.a7d
    public boolean isRated() {
        return this.h;
    }

    @Override // defpackage.a7d
    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a7d.g, 0);
        bundle.putBoolean(k, this.h);
        bundle.putBoolean(l, this.i);
        return bundle;
    }

    public x67(boolean z) {
        this.h = true;
        this.i = z;
    }
}
