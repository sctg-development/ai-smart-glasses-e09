package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class cud implements kh8 {
    public static final String c = x8h.intToStringMaxRadix(0);
    public static final String d = x8h.intToStringMaxRadix(1);
    public final String a;
    public final int b;

    public cud(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static cud fromBundle(Bundle bundle) {
        return new cud((String) r80.checkNotNull(bundle.getString(c)), bundle.getInt(d));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(c, this.a);
        bundle.putInt(d, this.b);
        return bundle;
    }
}
