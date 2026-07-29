package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public final class jy<T, V extends wy> {
    public final T a;

    @dza
    public final oy<T, V> b;

    public jy(T t, @dza oy<T, V> oyVar) {
        this.a = t;
        this.b = oyVar;
    }

    public final T component1() {
        return this.a;
    }

    @dza
    public final oy<T, V> component2() {
        return this.b;
    }

    @dza
    public final oy<T, V> getCurrentAnimationState() {
        return this.b;
    }

    public final T getRemainingOffset() {
        return this.a;
    }
}
