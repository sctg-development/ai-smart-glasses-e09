package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class fgc {
    @dza
    public static final String getLanguage(@dza Locale locale) {
        return locale.getLanguage();
    }

    @dza
    public static final String getLanguageTag(@dza Locale locale) {
        return locale.toLanguageTag();
    }

    @dza
    public static final String getRegion(@dza Locale locale) {
        return locale.getCountry();
    }

    @dza
    public static final String getScript(@dza Locale locale) {
        return locale.getScript();
    }
}
