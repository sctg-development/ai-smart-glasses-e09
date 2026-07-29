package defpackage;

import android.os.LocaleList;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public final class z19 {
    private z19() {
    }

    public static t19 a(t19 t19Var, t19 t19Var2) {
        return (t19Var == null || t19Var.isEmpty()) ? t19.getEmptyLocaleList() : combineLocales(t19Var, t19Var2);
    }

    public static t19 b(LocaleList localeList, LocaleList localeList2) {
        return (localeList == null || localeList.isEmpty()) ? t19.getEmptyLocaleList() : combineLocales(t19.wrap(localeList), t19.wrap(localeList2));
    }

    private static t19 combineLocales(t19 t19Var, t19 t19Var2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < t19Var.size() + t19Var2.size()) {
            Locale locale = i < t19Var.size() ? t19Var.get(i) : t19Var2.get(i - t19Var.size());
            if (locale != null) {
                linkedHashSet.add(locale);
            }
            i++;
        }
        return t19.create((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }
}
