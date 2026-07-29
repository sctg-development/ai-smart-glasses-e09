package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatchersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class zd9 {

    @dza
    public static final String a = "kotlinx.coroutines.fast.service.loader";
    public static final boolean b = false;

    public static /* synthetic */ vfa a(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return createMissingDispatcher(th, str);
    }

    private static final vfa createMissingDispatcher(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        throwMissingMainDispatcherException();
        throw new bg8();
    }

    private static /* synthetic */ void getSUPPORT_MISSING$annotations() {
    }

    @sx7
    public static final boolean isMissing(@dza wd9 wd9Var) {
        return wd9Var.getImmediate() instanceof vfa;
    }

    @dza
    public static final Void throwMissingMainDispatcherException() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @sx7
    @dza
    public static final wd9 tryCreateDispatcher(@dza xd9 xd9Var, @dza List<? extends xd9> list) {
        try {
            return xd9Var.createDispatcher(list);
        } catch (Throwable th) {
            return createMissingDispatcher(th, xd9Var.hintOnError());
        }
    }
}
