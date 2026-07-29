package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class f03 {
    public static <T> oi9<T> allOf(Iterable<oi9<? super T>> iterable) {
        return bn.allOf(iterable);
    }

    public static <T> oi9<T> any(Class<T> cls) {
        return v28.any(cls);
    }

    public static <T> wz<T> anyOf(Iterable<oi9<? super T>> iterable) {
        return wz.anyOf(iterable);
    }

    public static oi9<Object> anything() {
        return m28.anything();
    }

    public static <LHS> ib2.a<LHS> both(oi9<? super LHS> oi9Var) {
        return ib2.both(oi9Var);
    }

    public static oi9<String> containsString(String str) {
        return zjf.containsString(str);
    }

    public static <T> oi9<T> describedAs(String str, oi9<T> oi9Var, Object... objArr) {
        return h04.describedAs(str, oi9Var, objArr);
    }

    public static <LHS> ib2.b<LHS> either(oi9<? super LHS> oi9Var) {
        return ib2.either(oi9Var);
    }

    public static oi9<String> endsWith(String str) {
        return dkf.endsWith(str);
    }

    public static <T> oi9<T> equalTo(T t) {
        return u28.equalTo(t);
    }

    public static <U> oi9<Iterable<U>> everyItem(oi9<U> oi9Var) {
        return ty4.everyItem(oi9Var);
    }

    public static <T> oi9<Iterable<? super T>> hasItem(T t) {
        return n28.hasItem(t);
    }

    public static <T> oi9<Iterable<T>> hasItems(T... tArr) {
        return n28.hasItems(tArr);
    }

    public static <T> oi9<T> instanceOf(Class<?> cls) {
        return v28.instanceOf(cls);
    }

    public static <T> oi9<T> is(T t) {
        return l28.is(t);
    }

    public static <T> oi9<T> isA(Class<T> cls) {
        return l28.isA(cls);
    }

    public static <T> oi9<T> not(oi9<T> oi9Var) {
        return w28.not((oi9) oi9Var);
    }

    public static oi9<Object> notNullValue() {
        return x28.notNullValue();
    }

    public static oi9<Object> nullValue() {
        return x28.nullValue();
    }

    public static <T> oi9<T> sameInstance(T t) {
        return y28.sameInstance(t);
    }

    public static oi9<String> startsWith(String str) {
        return wkf.startsWith(str);
    }

    public static <T> oi9<T> theInstance(T t) {
        return y28.theInstance(t);
    }

    public static <T> oi9<T> allOf(oi9<? super T>... oi9VarArr) {
        return bn.allOf(oi9VarArr);
    }

    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3) {
        return wz.anyOf(oi9Var, oi9Var2, oi9Var3);
    }

    public static oi9<Object> anything(String str) {
        return m28.anything(str);
    }

    public static <T> oi9<Iterable<? super T>> hasItem(oi9<? super T> oi9Var) {
        return n28.hasItem((oi9) oi9Var);
    }

    public static <T> oi9<Iterable<T>> hasItems(oi9<? super T>... oi9VarArr) {
        return n28.hasItems((oi9[]) oi9VarArr);
    }

    public static <T> oi9<T> is(oi9<T> oi9Var) {
        return l28.is((oi9) oi9Var);
    }

    public static <T> oi9<T> not(T t) {
        return w28.not(t);
    }

    public static <T> oi9<T> notNullValue(Class<T> cls) {
        return x28.notNullValue(cls);
    }

    public static <T> oi9<T> nullValue(Class<T> cls) {
        return x28.nullValue(cls);
    }

    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2) {
        return bn.allOf(oi9Var, oi9Var2);
    }

    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4) {
        return wz.anyOf(oi9Var, oi9Var2, oi9Var3, oi9Var4);
    }

    public static <T> oi9<T> is(Class<T> cls) {
        return l28.is((Class) cls);
    }

    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3) {
        return bn.allOf(oi9Var, oi9Var2, oi9Var3);
    }

    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5) {
        return wz.anyOf(oi9Var, oi9Var2, oi9Var3, oi9Var4, oi9Var5);
    }

    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4) {
        return bn.allOf(oi9Var, oi9Var2, oi9Var3, oi9Var4);
    }

    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5, oi9<? super T> oi9Var6) {
        return wz.anyOf(oi9Var, oi9Var2, oi9Var3, oi9Var4, oi9Var5, oi9Var6);
    }

    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5) {
        return bn.allOf(oi9Var, oi9Var2, oi9Var3, oi9Var4, oi9Var5);
    }

    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2) {
        return wz.anyOf(oi9Var, oi9Var2);
    }

    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5, oi9<? super T> oi9Var6) {
        return bn.allOf(oi9Var, oi9Var2, oi9Var3, oi9Var4, oi9Var5, oi9Var6);
    }

    public static <T> wz<T> anyOf(oi9<? super T>... oi9VarArr) {
        return wz.anyOf(oi9VarArr);
    }
}
