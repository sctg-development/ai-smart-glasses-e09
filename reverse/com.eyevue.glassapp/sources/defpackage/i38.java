package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class i38 extends CancellationException {
    public final int a;

    @dza
    public final oy<Float, sy> b;

    public i38(int i, @dza oy<Float, sy> oyVar) {
        this.a = i;
        this.b = oyVar;
    }

    public final int getItemOffset() {
        return this.a;
    }

    @dza
    public final oy<Float, sy> getPreviousAnimation() {
        return this.b;
    }
}
