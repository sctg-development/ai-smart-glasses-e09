package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gnh {
    public static final String b = x8h.intToStringMaxRadix(0);
    public final String a;

    public gnh(String str) {
        this.a = str;
    }

    public static gnh fromBundle(Bundle bundle) {
        return new gnh((String) r80.checkNotNull(bundle.getString(b)));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(b, this.a);
        return bundle;
    }
}
