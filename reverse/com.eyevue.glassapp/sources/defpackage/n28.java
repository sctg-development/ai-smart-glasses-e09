package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class n28<T> extends dvg<Iterable<? super T>> {
    public final oi9<? super T> c;

    public n28(oi9<? super T> oi9Var) {
        this.c = oi9Var;
    }

    @kd5
    public static <T> oi9<Iterable<? super T>> hasItem(oi9<? super T> oi9Var) {
        return new n28(oi9Var);
    }

    @kd5
    public static <T> oi9<Iterable<T>> hasItems(oi9<? super T>... oi9VarArr) {
        ArrayList arrayList = new ArrayList(oi9VarArr.length);
        for (oi9<? super T> oi9Var : oi9VarArr) {
            arrayList.add(new n28(oi9Var));
        }
        return bn.allOf(arrayList);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("a collection containing ").appendDescriptionOf(this.c);
    }

    @kd5
    public static <T> oi9<Iterable<? super T>> hasItem(T t) {
        return new n28(u28.equalTo(t));
    }

    @Override // defpackage.dvg
    public boolean matchesSafely(Iterable<? super T> iterable, i04 i04Var) {
        boolean z = false;
        for (T t : iterable) {
            if (this.c.matches(t)) {
                return true;
            }
            if (z) {
                i04Var.appendText(", ");
            }
            this.c.describeMismatch(t, i04Var);
            z = true;
        }
        return false;
    }

    @kd5
    public static <T> oi9<Iterable<T>> hasItems(T... tArr) {
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t : tArr) {
            arrayList.add(hasItem(t));
        }
        return bn.allOf(arrayList);
    }
}
