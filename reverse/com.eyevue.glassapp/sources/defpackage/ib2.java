package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class ib2<T> extends dvg<T> {
    public final oi9<? super T> c;

    public static final class a<X> {
        public final oi9<? super X> a;

        public a(oi9<? super X> oi9Var) {
            this.a = oi9Var;
        }

        public ib2<X> and(oi9<? super X> oi9Var) {
            return new ib2(this.a).and(oi9Var);
        }
    }

    public static final class b<X> {
        public final oi9<? super X> a;

        public b(oi9<? super X> oi9Var) {
            this.a = oi9Var;
        }

        public ib2<X> or(oi9<? super X> oi9Var) {
            return new ib2(this.a).or(oi9Var);
        }
    }

    public ib2(oi9<? super T> oi9Var) {
        this.c = oi9Var;
    }

    @kd5
    public static <LHS> a<LHS> both(oi9<? super LHS> oi9Var) {
        return new a<>(oi9Var);
    }

    @kd5
    public static <LHS> b<LHS> either(oi9<? super LHS> oi9Var) {
        return new b<>(oi9Var);
    }

    private ArrayList<oi9<? super T>> templatedListWith(oi9<? super T> oi9Var) {
        ArrayList<oi9<? super T>> arrayList = new ArrayList<>();
        arrayList.add(this.c);
        arrayList.add(oi9Var);
        return arrayList;
    }

    public ib2<T> and(oi9<? super T> oi9Var) {
        return new ib2<>(new bn(templatedListWith(oi9Var)));
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendDescriptionOf(this.c);
    }

    @Override // defpackage.dvg
    public boolean matchesSafely(T t, i04 i04Var) {
        if (this.c.matches(t)) {
            return true;
        }
        this.c.describeMismatch(t, i04Var);
        return false;
    }

    public ib2<T> or(oi9<? super T> oi9Var) {
        return new ib2<>(new wz(templatedListWith(oi9Var)));
    }
}
