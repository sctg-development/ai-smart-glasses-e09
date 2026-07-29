package defpackage;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class eb9<T> extends sb9<T> {
    public final T d;
    public final T e;
    public final Interpolator f;

    public eb9(T t, T t2) {
        this(t, t2, new LinearInterpolator());
    }

    public abstract T a(T t, T t2, float f);

    @Override // defpackage.sb9
    public T getValue(za9<T> za9Var) {
        return a(this.d, this.e, this.f.getInterpolation(za9Var.getOverallProgress()));
    }

    public eb9(T t, T t2, Interpolator interpolator) {
        this.d = t;
        this.e = t2;
        this.f = interpolator;
    }
}
