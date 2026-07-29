package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class wz<T> extends cse<T> {
    public wz(Iterable<oi9<? super T>> iterable) {
        super(iterable);
    }

    @kd5
    public static <T> wz<T> anyOf(Iterable<oi9<? super T>> iterable) {
        return new wz<>(iterable);
    }

    @Override // defpackage.cse
    public /* bridge */ /* synthetic */ void describeTo(i04 i04Var, String str) {
        super.describeTo(i04Var, str);
    }

    @Override // defpackage.cse, defpackage.oi9
    public boolean matches(Object obj) {
        return a(obj, true);
    }

    @kd5
    public static <T> wz<T> anyOf(oi9<? super T>... oi9VarArr) {
        return anyOf(Arrays.asList(oi9VarArr));
    }

    @Override // defpackage.cse, defpackage.hee
    public void describeTo(i04 i04Var) {
        describeTo(i04Var, "or");
    }

    @kd5
    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        return anyOf(arrayList);
    }

    @kd5
    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        return anyOf(arrayList);
    }

    @kd5
    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        arrayList.add(oi9Var4);
        return anyOf(arrayList);
    }

    @kd5
    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        arrayList.add(oi9Var4);
        arrayList.add(oi9Var5);
        return anyOf(arrayList);
    }

    @kd5
    public static <T> wz<T> anyOf(oi9<T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5, oi9<? super T> oi9Var6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        arrayList.add(oi9Var4);
        arrayList.add(oi9Var5);
        arrayList.add(oi9Var6);
        return anyOf(arrayList);
    }
}
