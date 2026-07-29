package defpackage;

import java.util.Collection;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCoroutineExceptionHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandlerImpl.kt\nkotlinx/coroutines/internal/CoroutineExceptionHandlerImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class i13 {

    @dza
    public static final Collection<h13> a = xge.toList(kge.asSequence(ServiceLoader.load(h13.class, h13.class.getClassLoader()).iterator()));

    public static final void ensurePlatformExceptionHandlerLoaded(@dza h13 h13Var) {
        if (!a.contains(h13Var)) {
            throw new IllegalStateException("Exception handler was not found via a ServiceLoader");
        }
    }

    @dza
    public static final Collection<h13> getPlatformExceptionHandlers() {
        return a;
    }

    public static final void propagateExceptionFinalResort(@dza Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
