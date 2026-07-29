package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class okf {

    @dza
    public static final pgc a = ev.ActualStringDelegate();

    @dza
    public static final String capitalize(@dza String str, @dza p19 p19Var) {
        return a.capitalize(str, p19Var.getPlatformLocale());
    }

    @dza
    public static final String decapitalize(@dza String str, @dza p19 p19Var) {
        return a.decapitalize(str, p19Var.getPlatformLocale());
    }

    @dza
    public static final String toLowerCase(@dza String str, @dza p19 p19Var) {
        return a.toLowerCase(str, p19Var.getPlatformLocale());
    }

    @dza
    public static final String toUpperCase(@dza String str, @dza p19 p19Var) {
        return a.toUpperCase(str, p19Var.getPlatformLocale());
    }

    @dza
    public static final String capitalize(@dza String str, @dza r19 r19Var) {
        return capitalize(str, r19Var.isEmpty() ? p19.b.getCurrent() : r19Var.get(0));
    }

    @dza
    public static final String decapitalize(@dza String str, @dza r19 r19Var) {
        return decapitalize(str, r19Var.isEmpty() ? p19.b.getCurrent() : r19Var.get(0));
    }

    @dza
    public static final String toLowerCase(@dza String str, @dza r19 r19Var) {
        return toLowerCase(str, r19Var.isEmpty() ? p19.b.getCurrent() : r19Var.get(0));
    }

    @dza
    public static final String toUpperCase(@dza String str, @dza r19 r19Var) {
        return toUpperCase(str, r19Var.isEmpty() ? p19.b.getCurrent() : r19Var.get(0));
    }
}
