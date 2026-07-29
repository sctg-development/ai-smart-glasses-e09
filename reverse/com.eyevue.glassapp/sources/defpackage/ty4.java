package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ty4<T> extends dvg<Iterable<T>> {
    public final oi9<? super T> c;

    public ty4(oi9<? super T> oi9Var) {
        this.c = oi9Var;
    }

    @kd5
    public static <U> oi9<Iterable<U>> everyItem(oi9<U> oi9Var) {
        return new ty4(oi9Var);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("every item is ").appendDescriptionOf(this.c);
    }

    @Override // defpackage.dvg
    public boolean matchesSafely(Iterable<T> iterable, i04 i04Var) {
        for (T t : iterable) {
            if (!this.c.matches(t)) {
                i04Var.appendText("an item ");
                this.c.describeMismatch(t, i04Var);
                return false;
            }
        }
        return true;
    }
}
