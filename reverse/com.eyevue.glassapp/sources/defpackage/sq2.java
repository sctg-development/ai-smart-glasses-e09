package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: loaded from: classes.dex */
public final class sq2 {

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }

        @la4
        public static void b(@kya Configuration configuration, @kya t19 t19Var) {
            configuration.setLocales((LocaleList) t19Var.unwrap());
        }
    }

    private sq2() {
    }

    @kya
    public static t19 getLocales(@kya Configuration configuration) {
        return t19.wrap(a.a(configuration));
    }

    public static void setLocales(@kya Configuration configuration, @kya t19 t19Var) {
        a.b(configuration, t19Var);
    }
}
