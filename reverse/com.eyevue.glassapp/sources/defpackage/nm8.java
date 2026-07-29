package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class nm8 extends mm8 {
    @bq7
    private static final <T> T getValue(kk8<? extends T> kk8Var, Object obj, pc8<?> pc8Var) {
        t08.checkNotNullParameter(kk8Var, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        return kk8Var.getValue();
    }

    @dza
    public static final <T> kk8<T> lazyOf(T t) {
        return new cp7(t);
    }
}
