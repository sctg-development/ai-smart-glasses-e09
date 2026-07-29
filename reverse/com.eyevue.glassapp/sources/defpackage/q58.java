package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class q58 {
    @Deprecated
    public static <T> ib2.a<T> both(oi9<? super T> oi9Var) {
        return f03.both(oi9Var);
    }

    @Deprecated
    public static oi9<String> containsString(String str) {
        return f03.containsString(str);
    }

    @Deprecated
    public static <T> ib2.b<T> either(oi9<? super T> oi9Var) {
        return f03.either(oi9Var);
    }

    @Deprecated
    public static <T> oi9<Iterable<T>> everyItem(oi9<T> oi9Var) {
        return f03.everyItem(oi9Var);
    }

    @Deprecated
    public static <T> oi9<Iterable<? super T>> hasItem(T t) {
        return f03.hasItem(t);
    }

    @Deprecated
    public static <T> oi9<Iterable<T>> hasItems(T... tArr) {
        return f03.hasItems(tArr);
    }

    public static <T extends Exception> oi9<T> isException(oi9<T> oi9Var) {
        return mdf.isException(oi9Var);
    }

    public static <T extends Throwable> oi9<T> isThrowable(oi9<T> oi9Var) {
        return mdf.isThrowable(oi9Var);
    }

    @Deprecated
    public static <T> oi9<Iterable<? super T>> hasItem(oi9<? super T> oi9Var) {
        return f03.hasItem((oi9) oi9Var);
    }

    @Deprecated
    public static <T> oi9<Iterable<T>> hasItems(oi9<? super T>... oi9VarArr) {
        return f03.hasItems((oi9[]) oi9VarArr);
    }
}
