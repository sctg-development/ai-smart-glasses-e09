package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import defpackage.c00;
import defpackage.dr1;
import defpackage.kya;
import defpackage.la4;
import defpackage.mkh;
import defpackage.smd;
import defpackage.t19;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class LocaleManagerCompat {

    @smd(21)
    public static class Api21Impl {
        private Api21Impl() {
        }

        @la4
        public static String toLanguageTag(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @smd(24)
    public static class Api24Impl {
        private Api24Impl() {
        }

        @la4
        public static t19 getLocales(Configuration configuration) {
            return t19.forLanguageTags(configuration.getLocales().toLanguageTags());
        }
    }

    @smd(33)
    public static class Api33Impl {
        private Api33Impl() {
        }

        @la4
        public static LocaleList localeManagerGetApplicationLocales(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @la4
        public static LocaleList localeManagerGetSystemLocales(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    private LocaleManagerCompat() {
    }

    @c00
    @kya
    public static t19 getApplicationLocales(@kya Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return t19.forLanguageTags(AppLocalesStorageHelper.readLocales(context));
        }
        Object localeManagerForApplication = getLocaleManagerForApplication(context);
        return localeManagerForApplication != null ? t19.wrap(Api33Impl.localeManagerGetApplicationLocales(localeManagerForApplication)) : t19.getEmptyLocaleList();
    }

    @mkh
    public static t19 getConfigurationLocales(Configuration configuration) {
        return Api24Impl.getLocales(configuration);
    }

    @smd(33)
    private static Object getLocaleManagerForApplication(Context context) {
        return context.getSystemService(dr1.B);
    }

    @c00
    @kya
    public static t19 getSystemLocales(@kya Context context) {
        t19 emptyLocaleList = t19.getEmptyLocaleList();
        if (Build.VERSION.SDK_INT < 33) {
            return getConfigurationLocales(Resources.getSystem().getConfiguration());
        }
        Object localeManagerForApplication = getLocaleManagerForApplication(context);
        return localeManagerForApplication != null ? t19.wrap(Api33Impl.localeManagerGetSystemLocales(localeManagerForApplication)) : emptyLocaleList;
    }
}
