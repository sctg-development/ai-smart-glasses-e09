package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class sb9<T> {
    public final za9<T> a;

    @l1b
    public pp0<?, ?> b;

    @l1b
    public T c;

    public sb9() {
        this.a = new za9<>();
        this.c = null;
    }

    @l1b
    public T getValue(za9<T> za9Var) {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public final T getValueInternal(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        return getValue(this.a.set(f, f2, t, t2, f3, f4, f5));
    }

    @fpd({fpd.a.LIBRARY})
    public final void setAnimation(@l1b pp0<?, ?> pp0Var) {
        this.b = pp0Var;
    }

    public final void setValue(@l1b T t) {
        this.c = t;
        pp0<?, ?> pp0Var = this.b;
        if (pp0Var != null) {
            pp0Var.notifyListeners();
        }
    }

    public sb9(@l1b T t) {
        this.a = new za9<>();
        this.c = t;
    }
}
