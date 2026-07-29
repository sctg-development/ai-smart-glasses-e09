package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStackTraceRecovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1790#2,6:213\n12511#2,2:221\n1682#2,6:223\n12511#2,2:229\n1682#2,6:232\n37#3,2:219\n1#4:231\n*S KotlinDebug\n*F\n+ 1 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n39#1:213,6\n127#1:221,2\n137#1:223,6\n169#1:229,2\n190#1:232,6\n102#1:219,2\n*E\n"})
public final class kdf {

    @dza
    public static final String a = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";

    @dza
    public static final String b = "kotlinx.coroutines.internal.StackTraceRecoveryKt";

    @dza
    public static final StackTraceElement c = new d80().coroutineBoundary();
    public static final String d;
    public static final String e;

    static {
        Object objM3125constructorimpl;
        Object objM3125constructorimpl2;
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(wo0.class.getCanonicalName());
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (lpd.m3128exceptionOrNullimpl(objM3125constructorimpl) != null) {
            objM3125constructorimpl = a;
        }
        d = (String) objM3125constructorimpl;
        try {
            lpd.a aVar3 = lpd.b;
            objM3125constructorimpl2 = lpd.m3125constructorimpl(kdf.class.getCanonicalName());
        } catch (Throwable th2) {
            lpd.a aVar4 = lpd.b;
            objM3125constructorimpl2 = lpd.m3125constructorimpl(opd.createFailure(th2));
        }
        if (lpd.m3128exceptionOrNullimpl(objM3125constructorimpl2) != null) {
            objM3125constructorimpl2 = b;
        }
        e = (String) objM3125constructorimpl2;
    }

    public static /* synthetic */ void CoroutineStackFrame$annotations() {
    }

    public static /* synthetic */ void StackTraceElement$annotations() {
    }

    private static final <E extends Throwable> zvb<E, StackTraceElement[]> causeAndStacktrace(E e2) {
        Throwable cause = e2.getCause();
        if (cause == null || !t08.areEqual(cause.getClass(), e2.getClass())) {
            return rtg.to(e2, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = e2.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (isArtificial(stackTraceElement)) {
                return rtg.to(cause, stackTrace);
            }
        }
        return rtg.to(e2, new StackTraceElement[0]);
    }

    private static final <E extends Throwable> E createFinalException(E e2, E e3, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(c);
        StackTraceElement[] stackTrace = e2.getStackTrace();
        int iFirstFrameIndex = firstFrameIndex(stackTrace, d);
        int i = 0;
        if (iFirstFrameIndex == -1) {
            e3.setStackTrace((StackTraceElement[]) arrayDeque.toArray(new StackTraceElement[0]));
            return e3;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + iFirstFrameIndex];
        for (int i2 = 0; i2 < iFirstFrameIndex; i2++) {
            stackTraceElementArr[i2] = stackTrace[i2];
        }
        Iterator<T> it = arrayDeque.iterator();
        while (it.hasNext()) {
            stackTraceElementArr[i + iFirstFrameIndex] = (StackTraceElement) it.next();
            i++;
        }
        e3.setStackTrace(stackTraceElementArr);
        return e3;
    }

    private static final ArrayDeque<StackTraceElement> createStackTrace(u13 u13Var) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElement = u13Var.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            u13Var = u13Var.getCallerFrame();
            if (u13Var == null) {
                return arrayDeque;
            }
            StackTraceElement stackTraceElement2 = u13Var.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
    }

    private static final boolean elementWiseEquals(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && t08.areEqual(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && t08.areEqual(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && t08.areEqual(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    private static final int firstFrameIndex(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (t08.areEqual(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }

    public static final void initCause(@dza Throwable th, @dza Throwable th2) {
        th.initCause(th2);
    }

    public static final boolean isArtificial(@dza StackTraceElement stackTraceElement) {
        return ulf.startsWith$default(stackTraceElement.getClassName(), e13.getARTIFICIAL_FRAME_PACKAGE_NAME(), false, 2, null);
    }

    private static final void mergeRecoveredTraces(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (isArtificial(stackTraceElementArr[i])) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (i2 > length2) {
            return;
        }
        while (true) {
            if (elementWiseEquals(stackTraceElementArr[length2], arrayDeque.getLast())) {
                arrayDeque.removeLast();
            }
            arrayDeque.addFirst(stackTraceElementArr[length2]);
            if (length2 == i2) {
                return;
            } else {
                length2--;
            }
        }
    }

    @k1b
    public static final Object recoverAndThrow(@dza Throwable th, @dza uy2<?> uy2Var) throws Throwable {
        throw th;
    }

    private static final Object recoverAndThrow$$forInline(Throwable th, uy2<?> uy2Var) throws Throwable {
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> E recoverFromStackFrame(E e2, u13 u13Var) {
        zvb zvbVarCauseAndStacktrace = causeAndStacktrace(e2);
        Throwable th = (Throwable) zvbVarCauseAndStacktrace.component1();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zvbVarCauseAndStacktrace.component2();
        Throwable thTryCopyException = nz4.tryCopyException(th);
        if (thTryCopyException == null) {
            return e2;
        }
        ArrayDeque<StackTraceElement> arrayDequeCreateStackTrace = createStackTrace(u13Var);
        if (arrayDequeCreateStackTrace.isEmpty()) {
            return e2;
        }
        if (th != e2) {
            mergeRecoveredTraces(stackTraceElementArr, arrayDequeCreateStackTrace);
        }
        return (E) createFinalException(th, thTryCopyException, arrayDequeCreateStackTrace);
    }

    @dza
    public static final <E extends Throwable> E recoverStackTrace(@dza E e2) {
        return e2;
    }

    private static final <E extends Throwable> E sanitizeStackTrace(E e2) {
        StackTraceElement[] stackTrace = e2.getStackTrace();
        int length = stackTrace.length;
        int length2 = stackTrace.length - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i = length2 - 1;
            if (t08.areEqual(e, stackTrace[length2].getClassName())) {
                break;
            }
            if (i < 0) {
                length2 = -1;
                break;
            }
            length2 = i;
        }
        int i2 = length2 + 1;
        int iFirstFrameIndex = firstFrameIndex(stackTrace, d);
        int i3 = 0;
        int i4 = (length - length2) - (iFirstFrameIndex == -1 ? 0 : length - iFirstFrameIndex);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i4];
        while (i3 < i4) {
            stackTraceElementArr[i3] = i3 == 0 ? c : stackTrace[(i2 + i3) - 1];
            i3++;
        }
        e2.setStackTrace(stackTraceElementArr);
        return e2;
    }

    @dza
    @o1d
    public static final <E extends Throwable> E unwrap(@dza E e2) {
        return e2;
    }

    @dza
    @o1d
    public static final <E extends Throwable> E unwrapImpl(@dza E e2) {
        E e3 = (E) e2.getCause();
        if (e3 != null && t08.areEqual(e3.getClass(), e2.getClass())) {
            for (StackTraceElement stackTraceElement : e2.getStackTrace()) {
                if (isArtificial(stackTraceElement)) {
                    return e3;
                }
            }
        }
        return e2;
    }

    @dza
    public static final <E extends Throwable> E recoverStackTrace(@dza E e2, @dza uy2<?> uy2Var) {
        return e2;
    }
}
