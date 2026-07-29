package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class eag extends a7d {
    public static final int j = 3;
    public static final String k = x8h.intToStringMaxRadix(1);
    public static final String l = x8h.intToStringMaxRadix(2);
    public final boolean h;
    public final boolean i;

    public eag() {
        this.h = false;
        this.i = false;
    }

    @f4h
    public static eag fromBundle(Bundle bundle) {
        r80.checkArgument(bundle.getInt(a7d.g, -1) == 3);
        return bundle.getBoolean(k, false) ? new eag(bundle.getBoolean(l, false)) : new eag();
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof eag)) {
            return false;
        }
        eag eagVar = (eag) obj;
        return this.i == eagVar.i && this.h == eagVar.h;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.h), Boolean.valueOf(this.i));
    }

    @Override // defpackage.a7d
    public boolean isRated() {
        return this.h;
    }

    public boolean isThumbsUp() {
        return this.i;
    }

    @Override // defpackage.a7d
    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a7d.g, 3);
        bundle.putBoolean(k, this.h);
        bundle.putBoolean(l, this.i);
        return bundle;
    }

    public eag(boolean z) {
        this.h = true;
        this.i = z;
    }
}
