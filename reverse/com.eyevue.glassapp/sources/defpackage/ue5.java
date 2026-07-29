package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ue5<T, U> extends dvg<T> {
    public static final ydd f = new ydd("featureValueOf", 1, 0);
    public final oi9<? super U> c;
    public final String d;
    public final String e;

    public ue5(oi9<? super U> oi9Var, String str, String str2) {
        super(f);
        this.c = oi9Var;
        this.d = str;
        this.e = str2;
    }

    public abstract U a(T t);

    @Override // defpackage.hee
    public final void describeTo(i04 i04Var) {
        i04Var.appendText(this.d).appendText(f.z).appendDescriptionOf(this.c);
    }

    @Override // defpackage.dvg
    public boolean matchesSafely(T t, i04 i04Var) {
        U uA = a(t);
        if (this.c.matches(uA)) {
            return true;
        }
        i04Var.appendText(this.e).appendText(f.z);
        this.c.describeMismatch(uA, i04Var);
        return false;
    }
}
