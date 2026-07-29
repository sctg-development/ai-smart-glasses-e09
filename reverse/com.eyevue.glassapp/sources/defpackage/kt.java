package defpackage;

import android.util.Log;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class kt implements dgc {
    public static final int a = 0;

    @Override // defpackage.dgc
    @dza
    public r19 getCurrent() {
        return new r19((List<p19>) s82.listOf(new p19(Locale.getDefault())));
    }

    @Override // defpackage.dgc
    @dza
    public Locale parseLanguageTag(@dza String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (t08.areEqual(localeForLanguageTag.toLanguageTag(), ij1.n1)) {
            Log.e(mt.a, "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtags delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }
}
