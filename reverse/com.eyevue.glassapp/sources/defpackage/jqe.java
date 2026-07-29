package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jqe {

    @nrf({"IntentName"})
    public static final String e = "androidx.browser.trusted.sharing.KEY_ACTION";
    public static final String f = "androidx.browser.trusted.sharing.KEY_METHOD";
    public static final String g = "androidx.browser.trusted.sharing.KEY_ENCTYPE";
    public static final String h = "androidx.browser.trusted.sharing.KEY_PARAMS";
    public static final String i = "GET";
    public static final String j = "POST";
    public static final String k = "application/x-www-form-urlencoded";
    public static final String l = "multipart/form-data";

    @kya
    public final String a;

    @l1b
    public final String b;

    @l1b
    public final String c;

    @kya
    public final c d;

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static final class b {
        public static final String c = "androidx.browser.trusted.sharing.KEY_FILE_NAME";
        public static final String d = "androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES";

        @kya
        public final String a;

        @kya
        public final List<String> b;

        public b(@kya String str, @kya List<String> list) {
            this.a = str;
            this.b = Collections.unmodifiableList(list);
        }

        @l1b
        public static b a(@l1b Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            String string = bundle.getString(c);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(d);
            if (string == null || stringArrayList == null) {
                return null;
            }
            return new b(string, stringArrayList);
        }

        @kya
        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString(c, this.a);
            bundle.putStringArrayList(d, new ArrayList<>(this.b));
            return bundle;
        }
    }

    public static class c {
        public static final String d = "androidx.browser.trusted.sharing.KEY_TITLE";
        public static final String e = "androidx.browser.trusted.sharing.KEY_TEXT";
        public static final String f = "androidx.browser.trusted.sharing.KEY_FILES";

        @l1b
        public final String a;

        @l1b
        public final String b;

        @l1b
        public final List<b> c;

        public c(@l1b String str, @l1b String str2, @l1b List<b> list) {
            this.a = str;
            this.b = str2;
            this.c = list;
        }

        @l1b
        public static c a(@l1b Bundle bundle) {
            ArrayList arrayList = null;
            if (bundle == null) {
                return null;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f);
            if (parcelableArrayList != null) {
                arrayList = new ArrayList();
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(b.a((Bundle) it.next()));
                }
            }
            return new c(bundle.getString("androidx.browser.trusted.sharing.KEY_TITLE"), bundle.getString("androidx.browser.trusted.sharing.KEY_TEXT"), arrayList);
        }

        @kya
        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.a);
            bundle.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.b);
            if (this.c != null) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator<b> it = this.c.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().b());
                }
                bundle.putParcelableArrayList(f, arrayList);
            }
            return bundle;
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public jqe(@kya String str, @l1b String str2, @l1b String str3, @kya c cVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = cVar;
    }

    @l1b
    public static jqe fromBundle(@kya Bundle bundle) {
        String string = bundle.getString(e);
        String string2 = bundle.getString(f);
        String string3 = bundle.getString(g);
        c cVarA = c.a(bundle.getBundle(h));
        if (string == null || cVarA == null) {
            return null;
        }
        return new jqe(string, string2, string3, cVarA);
    }

    @kya
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(e, this.a);
        bundle.putString(f, this.b);
        bundle.putString(g, this.c);
        bundle.putBundle(h, this.d.b());
        return bundle;
    }
}
