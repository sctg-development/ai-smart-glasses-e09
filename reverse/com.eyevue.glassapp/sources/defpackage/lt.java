package defpackage;

import android.os.LocaleList;
import android.util.Log;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@smd(api = 24)
public final class lt implements dgc {
    public static final int d = 8;

    @k1b
    public LocaleList a;

    @k1b
    public r19 b;

    @dza
    public final gtf c = atf.createSynchronizedObject();

    @Override // defpackage.dgc
    @dza
    public r19 getCurrent() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (this.c) {
            r19 r19Var = this.b;
            if (r19Var != null && localeList == this.a) {
                return r19Var;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(new p19(localeList.get(i)));
            }
            r19 r19Var2 = new r19(arrayList);
            this.a = localeList;
            this.b = r19Var2;
            return r19Var2;
        }
    }

    @Override // defpackage.dgc
    @dza
    public Locale parseLanguageTag(@dza String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (t08.areEqual(localeForLanguageTag.toLanguageTag(), ij1.n1)) {
            Log.e(mt.a, "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }
}
