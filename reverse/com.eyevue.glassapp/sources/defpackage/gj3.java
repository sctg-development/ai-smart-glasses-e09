package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class gj3 implements Serializable {
    public final long C;

    @k1b
    public final Long a;

    @k1b
    public final String b;

    @k1b
    public final String c;

    @dza
    public final String d;

    @k1b
    public final String e;

    @k1b
    public final String f;

    @dza
    public final List<StackTraceElement> m;

    public gj3(@dza ni3 ni3Var, @dza y03 y03Var) {
        Thread.State state;
        l13 l13Var = (l13) y03Var.get(l13.c);
        this.a = l13Var != null ? Long.valueOf(l13Var.getId()) : null;
        yy2 yy2Var = (yy2) y03Var.get(yy2.s);
        this.b = yy2Var != null ? yy2Var.toString() : null;
        o13 o13Var = (o13) y03Var.get(o13.c);
        this.c = o13Var != null ? o13Var.getName() : null;
        this.d = ni3Var.getState$kotlinx_coroutines_core();
        Thread thread = ni3Var.lastObservedThread;
        this.e = (thread == null || (state = thread.getState()) == null) ? null : state.toString();
        Thread thread2 = ni3Var.lastObservedThread;
        this.f = thread2 != null ? thread2.getName() : null;
        this.m = ni3Var.lastObservedStackTrace$kotlinx_coroutines_core();
        this.C = ni3Var.b;
    }

    @k1b
    public final Long getCoroutineId() {
        return this.a;
    }

    @k1b
    public final String getDispatcher() {
        return this.b;
    }

    @dza
    public final List<StackTraceElement> getLastObservedStackTrace() {
        return this.m;
    }

    @k1b
    public final String getLastObservedThreadName() {
        return this.f;
    }

    @k1b
    public final String getLastObservedThreadState() {
        return this.e;
    }

    @k1b
    public final String getName() {
        return this.c;
    }

    public final long getSequenceNumber() {
        return this.C;
    }

    @dza
    public final String getState() {
        return this.d;
    }
}
