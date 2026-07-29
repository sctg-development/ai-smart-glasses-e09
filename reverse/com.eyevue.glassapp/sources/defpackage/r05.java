package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public final class r05 {
    @q55
    public static /* synthetic */ void CloseableCoroutineDispatcher$annotations() {
    }

    @dza
    public static final Executor asExecutor(@dza g13 g13Var) {
        Executor executor;
        k05 k05Var = g13Var instanceof k05 ? (k05) g13Var : null;
        return (k05Var == null || (executor = k05Var.getExecutor()) == null) ? new e84(g13Var) : executor;
    }

    @fb8(name = svg.h.c)
    @dza
    public static final k05 from(@dza ExecutorService executorService) {
        return new l05(executorService);
    }

    @fb8(name = svg.h.c)
    @dza
    public static final g13 from(@dza Executor executor) {
        g13 g13Var;
        e84 e84Var = executor instanceof e84 ? (e84) executor : null;
        return (e84Var == null || (g13Var = e84Var.a) == null) ? new l05(executor) : g13Var;
    }
}
