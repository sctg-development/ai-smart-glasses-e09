package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 4)
public final class ky<T, V extends wy> {
    public static final int c = 0;

    @dza
    public final oy<T, V> a;

    @dza
    public final fy b;

    public ky(@dza oy<T, V> oyVar, @dza fy fyVar) {
        this.a = oyVar;
        this.b = fyVar;
    }

    @dza
    public final fy getEndReason() {
        return this.b;
    }

    @dza
    public final oy<T, V> getEndState() {
        return this.a;
    }

    @dza
    public String toString() {
        return "AnimationResult(endReason=" + this.b + ", endState=" + this.a + ')';
    }
}
