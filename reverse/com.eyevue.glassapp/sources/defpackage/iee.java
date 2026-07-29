package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class iee<T> implements hee {
    public T a;

    public iee(T t) {
        this.a = t;
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendValue(this.a);
    }
}
