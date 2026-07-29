package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class iqe {
    public static final String d = "androidx.browser.trusted.sharing.KEY_TITLE";
    public static final String e = "androidx.browser.trusted.sharing.KEY_TEXT";
    public static final String f = "androidx.browser.trusted.sharing.KEY_URIS";

    @l1b
    public final String a;

    @l1b
    public final String b;

    @l1b
    public final List<Uri> c;

    public iqe(@l1b String str, @l1b String str2, @l1b List<Uri> list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    @kya
    public static iqe fromBundle(@kya Bundle bundle) {
        return new iqe(bundle.getString("androidx.browser.trusted.sharing.KEY_TITLE"), bundle.getString("androidx.browser.trusted.sharing.KEY_TEXT"), bundle.getParcelableArrayList(f));
    }

    @kya
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.a);
        bundle.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.b);
        if (this.c != null) {
            bundle.putParcelableArrayList(f, new ArrayList<>(this.c));
        }
        return bundle;
    }
}
