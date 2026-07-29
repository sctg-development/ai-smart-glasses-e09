package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class mi3 {

    @dza
    public final y03 a;

    @k1b
    public final u13 b;
    public final long c;

    @dza
    public final List<StackTraceElement> d;

    @dza
    public final String e;

    @k1b
    public final Thread f;

    @k1b
    public final u13 g;

    @dza
    public final List<StackTraceElement> h;

    public mi3(@dza ni3 ni3Var, @dza y03 y03Var) {
        this.a = y03Var;
        this.b = ni3Var.getCreationStackBottom$kotlinx_coroutines_core();
        this.c = ni3Var.b;
        this.d = ni3Var.getCreationStackTrace();
        this.e = ni3Var.getState$kotlinx_coroutines_core();
        this.f = ni3Var.lastObservedThread;
        this.g = ni3Var.getLastObservedFrame$kotlinx_coroutines_core();
        this.h = ni3Var.lastObservedStackTrace$kotlinx_coroutines_core();
    }

    @dza
    public final y03 getContext() {
        return this.a;
    }

    @k1b
    public final u13 getCreationStackBottom$kotlinx_coroutines_core() {
        return this.b;
    }

    @dza
    public final List<StackTraceElement> getCreationStackTrace() {
        return this.d;
    }

    @k1b
    public final u13 getLastObservedFrame() {
        return this.g;
    }

    @k1b
    public final Thread getLastObservedThread() {
        return this.f;
    }

    public final long getSequenceNumber() {
        return this.c;
    }

    @dza
    public final String getState() {
        return this.e;
    }

    @fb8(name = "lastObservedStackTrace")
    @dza
    public final List<StackTraceElement> lastObservedStackTrace() {
        return this.h;
    }
}
