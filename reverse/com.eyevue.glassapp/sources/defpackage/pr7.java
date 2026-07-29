package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pr7 {
    @dza
    @edf
    public static final nr7 allCaps(@dza nr7 nr7Var, @dza p19 p19Var) {
        return then(nr7Var, new wm(p19Var));
    }

    @dza
    @edf
    public static final nr7 byValue(@dza nr7 nr7Var, @dza wm6<? super CharSequence, ? super CharSequence, ? extends CharSequence> wm6Var) {
        return then(nr7Var, new or7(wm6Var));
    }

    @dza
    @edf
    public static final nr7 maxLength(@dza nr7 nr7Var, int i) {
        return then(nr7Var, new ar9(i));
    }

    @dza
    @edf
    public static final nr7 then(@dza nr7 nr7Var, @dza nr7 nr7Var2) {
        return new uj5(nr7Var, nr7Var2);
    }
}
