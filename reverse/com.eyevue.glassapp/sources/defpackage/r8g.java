package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/ThreadLocalEventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
public final class r8g {

    @dza
    public static final r8g a = new r8g();

    @dza
    public static final ThreadLocal<xx4> b = t8g.commonThreadLocal(new usf("ThreadLocalEventLoop"));

    private r8g() {
    }

    @k1b
    public final xx4 currentOrNull$kotlinx_coroutines_core() {
        return b.get();
    }

    @dza
    public final xx4 getEventLoop$kotlinx_coroutines_core() {
        ThreadLocal<xx4> threadLocal = b;
        xx4 xx4Var = threadLocal.get();
        if (xx4Var != null) {
            return xx4Var;
        }
        xx4 xx4VarCreateEventLoop = ay4.createEventLoop();
        threadLocal.set(xx4VarCreateEventLoop);
        return xx4VarCreateEventLoop;
    }

    public final void resetEventLoop$kotlinx_coroutines_core() {
        b.set(null);
    }

    public final void setEventLoop$kotlinx_coroutines_core(@dza xx4 xx4Var) {
        b.set(xx4Var);
    }
}
