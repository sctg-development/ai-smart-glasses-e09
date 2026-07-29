package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class xp2<T> {
    public static final c<Object> a = new c<>();

    public static final class b<T> extends xp2<T> {
        public final T b;
        public final i04 c;

        @Override // defpackage.xp2
        public <U> xp2<U> and(d<? super T, U> dVar) {
            return dVar.apply(this.b, this.c);
        }

        @Override // defpackage.xp2
        public boolean matching(oi9<T> oi9Var, String str) {
            if (oi9Var.matches(this.b)) {
                return true;
            }
            this.c.appendText(str);
            oi9Var.describeMismatch(this.b, this.c);
            return false;
        }

        private b(T t, i04 i04Var) {
            super();
            this.b = t;
            this.c = i04Var;
        }
    }

    public static final class c<T> extends xp2<T> {
        private c() {
            super();
        }

        @Override // defpackage.xp2
        public <U> xp2<U> and(d<? super T, U> dVar) {
            return xp2.notMatched();
        }

        @Override // defpackage.xp2
        public boolean matching(oi9<T> oi9Var, String str) {
            return false;
        }
    }

    public interface d<I, O> {
        xp2<O> apply(I i, i04 i04Var);
    }

    public static <T> xp2<T> matched(T t, i04 i04Var) {
        return new b(t, i04Var);
    }

    public static <T> xp2<T> notMatched() {
        return a;
    }

    public abstract <U> xp2<U> and(d<? super T, U> dVar);

    public final boolean matching(oi9<T> oi9Var) {
        return matching(oi9Var, "");
    }

    public abstract boolean matching(oi9<T> oi9Var, String str);

    public final <U> xp2<U> then(d<? super T, U> dVar) {
        return and(dVar);
    }

    private xp2() {
    }
}
