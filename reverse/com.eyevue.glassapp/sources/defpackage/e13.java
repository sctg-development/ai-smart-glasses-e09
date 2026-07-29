package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCoroutineDebugging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineDebugging.kt\n_COROUTINE/CoroutineDebuggingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class e13 {

    @dza
    public static final String a = "_COROUTINE";

    /* JADX INFO: Access modifiers changed from: private */
    public static final StackTraceElement artificialFrame(Throwable th, String str) {
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        return new StackTraceElement(a + jo7.c + str, j43.m, stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    @dza
    public static final String getARTIFICIAL_FRAME_PACKAGE_NAME() {
        return a;
    }
}
