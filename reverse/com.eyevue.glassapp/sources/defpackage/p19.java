package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class p19 {

    @dza
    public static final a b = new a(null);
    public static final int c = 0;

    @dza
    public final Locale a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final p19 getCurrent() {
            return egc.getPlatformLocaleDelegate().getCurrent().get(0);
        }

        private a() {
        }
    }

    public p19(@dza Locale locale) {
        this.a = locale;
    }

    public boolean equals(@k1b Object obj) {
        if (obj == null || !(obj instanceof p19)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return t08.areEqual(toLanguageTag(), ((p19) obj).toLanguageTag());
    }

    @dza
    public final String getLanguage() {
        return this.a.getLanguage();
    }

    @dza
    public final Locale getPlatformLocale() {
        return this.a;
    }

    @dza
    public final String getRegion() {
        return fgc.getRegion(this.a);
    }

    @dza
    public final String getScript() {
        return this.a.getScript();
    }

    public int hashCode() {
        return toLanguageTag().hashCode();
    }

    @dza
    public final String toLanguageTag() {
        return fgc.getLanguageTag(this.a);
    }

    @dza
    public String toString() {
        return toLanguageTag();
    }

    public p19(@dza String str) {
        this(egc.getPlatformLocaleDelegate().parseLanguageTag(str));
    }
}
