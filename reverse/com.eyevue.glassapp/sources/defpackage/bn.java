package defpackage;

import com.blankj.utilcode.util.f;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class bn<T> extends u24<T> {
    public final Iterable<oi9<? super T>> a;

    public bn(Iterable<oi9<? super T>> iterable) {
        this.a = iterable;
    }

    @kd5
    public static <T> oi9<T> allOf(Iterable<oi9<? super T>> iterable) {
        return new bn(iterable);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendList(wja.c, " and ", wja.d, this.a);
    }

    @Override // defpackage.u24
    public boolean matches(Object obj, i04 i04Var) {
        for (oi9<? super T> oi9Var : this.a) {
            if (!oi9Var.matches(obj)) {
                i04Var.appendDescriptionOf(oi9Var).appendText(f.z);
                oi9Var.describeMismatch(obj, i04Var);
                return false;
            }
        }
        return true;
    }

    @kd5
    public static <T> oi9<T> allOf(oi9<? super T>... oi9VarArr) {
        return allOf(Arrays.asList(oi9VarArr));
    }

    @kd5
    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        return allOf(arrayList);
    }

    @kd5
    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        return allOf(arrayList);
    }

    @kd5
    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        arrayList.add(oi9Var4);
        return allOf(arrayList);
    }

    @kd5
    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5) {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        arrayList.add(oi9Var4);
        arrayList.add(oi9Var5);
        return allOf(arrayList);
    }

    @kd5
    public static <T> oi9<T> allOf(oi9<? super T> oi9Var, oi9<? super T> oi9Var2, oi9<? super T> oi9Var3, oi9<? super T> oi9Var4, oi9<? super T> oi9Var5, oi9<? super T> oi9Var6) {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(oi9Var);
        arrayList.add(oi9Var2);
        arrayList.add(oi9Var3);
        arrayList.add(oi9Var4);
        arrayList.add(oi9Var5);
        arrayList.add(oi9Var6);
        return allOf(arrayList);
    }
}
