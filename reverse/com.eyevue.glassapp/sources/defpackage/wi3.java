package defpackage;

import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,616:1\n146#1:634\n147#1,4:636\n152#1,5:641\n146#1:646\n147#1,4:648\n152#1,5:653\n1#2:617\n1#2:635\n1#2:647\n774#3:618\n865#3,2:619\n1216#3,2:621\n1246#3,4:623\n1863#3,2:661\n360#3,7:669\n1827#3,8:676\n607#4:627\n607#4:640\n607#4:652\n607#4:658\n1317#4,2:659\n37#5,2:628\n37#5,2:630\n37#5,2:632\n1682#6,6:663\n1790#6,6:684\n*S KotlinDebug\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n241#1:634\n241#1:636,4\n241#1:641,5\n248#1:646\n248#1:648,4\n248#1:653,5\n241#1:635\n248#1:647\n106#1:618\n106#1:619,2\n107#1:621,2\n107#1:623,4\n303#1:661,2\n412#1:669,7\n502#1:676,8\n150#1:627\n241#1:640\n248#1:652\n283#1:658\n284#1:659,2\n207#1:628,2\n208#1:630,2\n209#1:632,2\n351#1:663,6\n554#1:684,6\n*E\n"})
@o1d
public final class wi3 {

    @dza
    public static final wi3 a;

    @dza
    public static final StackTraceElement b;

    @dza
    public static final SimpleDateFormat c;

    @k1b
    public static Thread d;

    @dza
    public static final up2<a<?>, Boolean> e;
    public static boolean f;
    public static boolean g;
    public static boolean h;

    @k1b
    public static final gm6<Boolean, u1h> i;

    @dza
    public static final up2<u13, ni3> j;
    public static final /* synthetic */ b k;

    public static final class a<T> implements uy2<T>, u13 {

        @dza
        @cb8
        public final uy2<T> a;

        @dza
        @cb8
        public final ni3 b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza uy2<? super T> uy2Var, @dza ni3 ni3Var) {
            this.a = uy2Var;
            this.b = ni3Var;
        }

        private final jdf getFrame() {
            return this.b.getCreationStackBottom$kotlinx_coroutines_core();
        }

        @Override // defpackage.u13
        @k1b
        public u13 getCallerFrame() {
            jdf frame = getFrame();
            if (frame != null) {
                return frame.getCallerFrame();
            }
            return null;
        }

        @Override // defpackage.uy2
        @dza
        public y03 getContext() {
            return this.a.getContext();
        }

        @Override // defpackage.u13
        @k1b
        public StackTraceElement getStackTraceElement() {
            jdf frame = getFrame();
            if (frame != null) {
                return frame.getStackTraceElement();
            }
            return null;
        }

        @Override // defpackage.uy2
        public void resumeWith(@dza Object obj) {
            wi3.a.probeCoroutineCompleted(this);
            this.a.resumeWith(obj);
        }

        @dza
        public String toString() {
            return this.a.toString();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ AtomicIntegerFieldUpdater a = AtomicIntegerFieldUpdater.newUpdater(b.class, "installations$volatile");
        public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(b.class, "sequenceNumber$volatile");
        private volatile /* synthetic */ int installations$volatile;
        private volatile /* synthetic */ long sequenceNumber$volatile;

        private b() {
        }

        private final /* synthetic */ int getInstallations$volatile() {
            return this.installations$volatile;
        }

        private final /* synthetic */ long getSequenceNumber$volatile() {
            return this.sequenceNumber$volatile;
        }

        private final /* synthetic */ void setInstallations$volatile(int i) {
            this.installations$volatile = i;
        }

        private final /* synthetic */ void setSequenceNumber$volatile(long j) {
            this.sequenceNumber$volatile = j;
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }
    }

    @p9f({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,616:1\n1#2:617\n241#3:618\n*E\n"})
    public static final class c implements gm6<a<?>, mi3> {
        @Override // defpackage.gm6
        public final mi3 invoke(a<?> aVar) {
            y03 context;
            if (wi3.a.isFinished(aVar) || (context = aVar.b.getContext()) == null) {
                return null;
            }
            return new mi3(aVar.b, context);
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,102:1\n150#2:103\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Long.valueOf(((a) t).b.b), Long.valueOf(((a) t2).b.b));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,616:1\n1#2:617\n*E\n"})
    public static final class e<R> implements gm6<a<?>, R> {
        public final /* synthetic */ wm6<a<?>, y03, R> a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(wm6<? super a<?>, ? super y03, ? extends R> wm6Var) {
            this.a = wm6Var;
        }

        @Override // defpackage.gm6
        public final R invoke(a<?> aVar) {
            y03 context;
            if (wi3.a.isFinished(aVar) || (context = aVar.b.getContext()) == null) {
                return null;
            }
            return this.a.invoke(aVar, context);
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,102:1\n283#2:103\n*E\n"})
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Long.valueOf(((a) t).b.b), Long.valueOf(((a) t2).b.b));
        }
    }

    @p9f({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,616:1\n1#2:617\n248#3:618\n*E\n"})
    public static final class g implements gm6<a<?>, gj3> {
        @Override // defpackage.gm6
        public final gj3 invoke(a<?> aVar) {
            y03 context;
            if (wi3.a.isFinished(aVar) || (context = aVar.b.getContext()) == null) {
                return null;
            }
            return new gj3(aVar.b, context);
        }
    }

    static {
        wi3 wi3Var = new wi3();
        a = wi3Var;
        b = new d80().coroutineCreation();
        c = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        oo3 oo3Var = null;
        e = new up2<>(false, 1, oo3Var);
        f = true;
        h = true;
        i = wi3Var.getDynamicAttach();
        j = new up2<>(true);
        k = new b(oo3Var);
    }

    private wi3() {
    }

    private final void build(s68 s68Var, Map<s68, ni3> map, StringBuilder sb, String str) {
        ni3 ni3Var = map.get(s68Var);
        if (ni3Var != null) {
            StackTraceElement stackTraceElement = (StackTraceElement) d92.firstOrNull((List) ni3Var.lastObservedStackTrace$kotlinx_coroutines_core());
            sb.append(str + getDebugString(s68Var) + ", continuation is " + ni3Var.getState$kotlinx_coroutines_core() + " at line " + stackTraceElement + '\n');
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append('\t');
            str = sb2.toString();
        } else if (!(s68Var instanceof c8e)) {
            sb.append(str + getDebugString(s68Var) + '\n');
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append('\t');
            str = sb3.toString();
        }
        Iterator<s68> it = s68Var.getChildren().iterator();
        while (it.hasNext()) {
            build(it.next(), map, sb, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> uy2<T> createOwner(uy2<? super T> uy2Var, jdf jdfVar) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            return uy2Var;
        }
        a<?> aVar = new a<>(uy2Var, new ni3(uy2Var.getContext(), jdfVar, b.b.incrementAndGet(k)));
        up2<a<?>, Boolean> up2Var = e;
        up2Var.put(aVar, Boolean.TRUE);
        if (!isInstalled$kotlinx_coroutines_debug()) {
            up2Var.clear();
        }
        return aVar;
    }

    private final <R> List<R> dumpCoroutinesInfoImpl(wm6<? super a<?>, ? super y03, ? extends R> wm6Var) {
        if (isInstalled$kotlinx_coroutines_debug()) {
            return xge.toList(xge.mapNotNull(xge.sortedWith(d92.asSequence(getCapturedCoroutines()), new d()), new e(wm6Var)));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    private final void dumpCoroutinesSynchronized(PrintStream printStream) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        printStream.print("Coroutines dump " + c.format(Long.valueOf(System.currentTimeMillis())));
        for (a aVar : xge.sortedWith(xge.filter(d92.asSequence(getCapturedCoroutines()), new gm6() { // from class: ui3
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return Boolean.valueOf(wi3.dumpCoroutinesSynchronized$lambda$14((wi3.a) obj));
            }
        }), new f())) {
            ni3 ni3Var = aVar.b;
            List<StackTraceElement> listLastObservedStackTrace$kotlinx_coroutines_core = ni3Var.lastObservedStackTrace$kotlinx_coroutines_core();
            wi3 wi3Var = a;
            List<StackTraceElement> listEnhanceStackTraceWithThreadDumpImpl = wi3Var.enhanceStackTraceWithThreadDumpImpl(ni3Var.getState$kotlinx_coroutines_core(), ni3Var.lastObservedThread, listLastObservedStackTrace$kotlinx_coroutines_core);
            printStream.print("\n\nCoroutine " + aVar.a + ", state: " + ((t08.areEqual(ni3Var.getState$kotlinx_coroutines_core(), oi3.b) && listEnhanceStackTraceWithThreadDumpImpl == listLastObservedStackTrace$kotlinx_coroutines_core) ? ni3Var.getState$kotlinx_coroutines_core() + " (Last suspension stacktrace, not an actual stacktrace)" : ni3Var.getState$kotlinx_coroutines_core()));
            if (listLastObservedStackTrace$kotlinx_coroutines_core.isEmpty()) {
                printStream.print("\n\tat " + b);
                wi3Var.printStackTrace(printStream, ni3Var.getCreationStackTrace());
            } else {
                wi3Var.printStackTrace(printStream, listEnhanceStackTraceWithThreadDumpImpl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dumpCoroutinesSynchronized$lambda$14(a aVar) {
        return !a.isFinished(aVar);
    }

    private final List<StackTraceElement> enhanceStackTraceWithThreadDumpImpl(String str, Thread thread, List<StackTraceElement> list) {
        Object objM3125constructorimpl;
        if (!t08.areEqual(str, oi3.b) || thread == null) {
            return list;
        }
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(thread.getStackTrace());
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
            objM3125constructorimpl = null;
        }
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) objM3125constructorimpl;
        if (stackTraceElementArr == null) {
            return list;
        }
        int length = stackTraceElementArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            if (t08.areEqual(stackTraceElement.getClassName(), kdf.a) && t08.areEqual(stackTraceElement.getMethodName(), "resumeWith") && t08.areEqual(stackTraceElement.getFileName(), "ContinuationImpl.kt")) {
                break;
            }
            i2++;
        }
        zvb<Integer, Integer> zvbVarFindContinuationStartIndex = findContinuationStartIndex(i2, stackTraceElementArr, list);
        int iIntValue = zvbVarFindContinuationStartIndex.component1().intValue();
        int iIntValue2 = zvbVarFindContinuationStartIndex.component2().intValue();
        if (iIntValue == -1) {
            return list;
        }
        ArrayList arrayList = new ArrayList((((list.size() + i2) - iIntValue) - 1) - iIntValue2);
        int i3 = i2 - iIntValue2;
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(stackTraceElementArr[i4]);
        }
        int size = list.size();
        for (int i5 = iIntValue + 1; i5 < size; i5++) {
            arrayList.add(list.get(i5));
        }
        return arrayList;
    }

    private final zvb<Integer, Integer> findContinuationStartIndex(int i2, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        for (int i3 = 0; i3 < 3; i3++) {
            int iFindIndexOfFrame = a.findIndexOfFrame((i2 - 1) - i3, stackTraceElementArr, list);
            if (iFindIndexOfFrame != -1) {
                return rtg.to(Integer.valueOf(iFindIndexOfFrame), Integer.valueOf(i3));
            }
        }
        return rtg.to(-1, 0);
    }

    private final int findIndexOfFrame(int i2, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        StackTraceElement stackTraceElement = (StackTraceElement) a80.getOrNull(stackTraceElementArr, i2);
        if (stackTraceElement == null) {
            return -1;
        }
        int i3 = 0;
        for (StackTraceElement stackTraceElement2 : list) {
            if (t08.areEqual(stackTraceElement2.getFileName(), stackTraceElement.getFileName()) && t08.areEqual(stackTraceElement2.getClassName(), stackTraceElement.getClassName()) && t08.areEqual(stackTraceElement2.getMethodName(), stackTraceElement.getMethodName())) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    private final Set<a<?>> getCapturedCoroutines() {
        return e.keySet();
    }

    private final String getDebugString(s68 s68Var) {
        return s68Var instanceof b78 ? ((b78) s68Var).toDebugString() : s68Var.toString();
    }

    private static /* synthetic */ void getDebugString$annotations(s68 s68Var) {
    }

    private final gm6<Boolean, u1h> getDynamicAttach() {
        Object objM3125constructorimpl;
        try {
            lpd.a aVar = lpd.b;
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            objM3125constructorimpl = lpd.m3125constructorimpl((gm6) kug.beforeCheckcastToFunctionOfArity(objNewInstance, 1));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        return (gm6) (lpd.m3131isFailureimpl(objM3125constructorimpl) ? null : objM3125constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFinished(a<?> aVar) {
        s68 s68Var;
        y03 context = aVar.b.getContext();
        if (context == null || (s68Var = (s68) context.get(s68.y)) == null || !s68Var.isCompleted()) {
            return false;
        }
        e.remove(aVar);
        return true;
    }

    private final boolean isInternalMethod(StackTraceElement stackTraceElement) {
        return ulf.startsWith$default(stackTraceElement.getClassName(), "kotlinx.coroutines", false, 2, null);
    }

    private final a<?> owner(uy2<?> uy2Var) {
        u13 u13Var = uy2Var instanceof u13 ? (u13) uy2Var : null;
        if (u13Var != null) {
            return owner(u13Var);
        }
        return null;
    }

    private final void printStackTrace(PrintStream printStream, List<StackTraceElement> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            printStream.print("\n\tat " + ((StackTraceElement) it.next()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void probeCoroutineCompleted(a<?> aVar) {
        u13 u13VarRealCaller;
        e.remove(aVar);
        u13 lastObservedFrame$kotlinx_coroutines_core = aVar.b.getLastObservedFrame$kotlinx_coroutines_core();
        if (lastObservedFrame$kotlinx_coroutines_core == null || (u13VarRealCaller = realCaller(lastObservedFrame$kotlinx_coroutines_core)) == null) {
            return;
        }
        j.remove(u13VarRealCaller);
    }

    private final u13 realCaller(u13 u13Var) {
        do {
            u13Var = u13Var.getCallerFrame();
            if (u13Var == null) {
                return null;
            }
        } while (u13Var.getStackTraceElement() == null);
        return u13Var;
    }

    private final <T extends Throwable> List<StackTraceElement> sanitizeStackTrace(T t) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i3 = length2 - 1;
                if (t08.areEqual(stackTrace[length2].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
                    i2 = length2;
                    break;
                }
                if (i3 < 0) {
                    break;
                }
                length2 = i3;
            }
        }
        int i4 = i2 + 1;
        if (!f) {
            int i5 = length - i4;
            ArrayList arrayList = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList.add(stackTrace[i6 + i4]);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList((length - i4) + 1);
        while (i4 < length) {
            if (isInternalMethod(stackTrace[i4])) {
                arrayList2.add(stackTrace[i4]);
                int i7 = i4 + 1;
                while (i7 < length && isInternalMethod(stackTrace[i7])) {
                    i7++;
                }
                int i8 = i7 - 1;
                int i9 = i8;
                while (i9 > i4 && stackTrace[i9].getFileName() == null) {
                    i9--;
                }
                if (i9 > i4 && i9 < i8) {
                    arrayList2.add(stackTrace[i9]);
                }
                arrayList2.add(stackTrace[i8]);
                i4 = i7;
            } else {
                arrayList2.add(stackTrace[i4]);
                i4++;
            }
        }
        return arrayList2;
    }

    private final void startWeakRefCleanerThread() {
        d = o9g.thread$default(false, true, null, "Coroutines Debugger Cleaner", 0, new dm6() { // from class: vi3
            @Override // defpackage.dm6
            public final Object invoke() {
                return wi3.startWeakRefCleanerThread$lambda$2();
            }
        }, 21, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h startWeakRefCleanerThread$lambda$2() {
        j.runWeakRefQueueCleaningLoopUntilInterrupted();
        return u1h.a;
    }

    private final void stopWeakRefCleanerThread() throws InterruptedException {
        Thread thread = d;
        if (thread == null) {
            return;
        }
        d = null;
        thread.interrupt();
        thread.join();
    }

    private final jdf toStackTraceFrame(List<StackTraceElement> list) {
        jdf jdfVar = null;
        if (!list.isEmpty()) {
            ListIterator<StackTraceElement> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                jdfVar = new jdf(jdfVar, listIterator.previous());
            }
        }
        return new jdf(jdfVar, b);
    }

    private final String toStringRepr(Object obj) {
        return xi3.repr(obj.toString());
    }

    private final void updateRunningState(u13 u13Var, String str) {
        boolean z;
        if (isInstalled$kotlinx_coroutines_debug()) {
            up2<u13, ni3> up2Var = j;
            ni3 ni3VarRemove = up2Var.remove(u13Var);
            if (ni3VarRemove != null) {
                z = false;
            } else {
                a<?> aVarOwner = owner(u13Var);
                if (aVarOwner == null || (ni3VarRemove = aVarOwner.b) == null) {
                    return;
                }
                u13 lastObservedFrame$kotlinx_coroutines_core = ni3VarRemove.getLastObservedFrame$kotlinx_coroutines_core();
                u13 u13VarRealCaller = lastObservedFrame$kotlinx_coroutines_core != null ? realCaller(lastObservedFrame$kotlinx_coroutines_core) : null;
                if (u13VarRealCaller != null) {
                    up2Var.remove(u13VarRealCaller);
                }
                z = true;
            }
            t08.checkNotNull(u13Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            ni3VarRemove.updateState$kotlinx_coroutines_core(str, (uy2) u13Var, z);
            u13 u13VarRealCaller2 = realCaller(u13Var);
            if (u13VarRealCaller2 == null) {
                return;
            }
            up2Var.put(u13VarRealCaller2, ni3VarRemove);
        }
    }

    private final void updateState(uy2<?> uy2Var, String str) {
        if (isInstalled$kotlinx_coroutines_debug()) {
            if (h && uy2Var.getContext() == tr4.a) {
                return;
            }
            if (t08.areEqual(str, oi3.b)) {
                u13 u13Var = uy2Var instanceof u13 ? (u13) uy2Var : null;
                if (u13Var == null) {
                    return;
                }
                updateRunningState(u13Var, str);
                return;
            }
            a<?> aVarOwner = owner(uy2Var);
            if (aVarOwner == null) {
                return;
            }
            updateState(aVarOwner, uy2Var, str);
        }
    }

    @fb8(name = "dumpCoroutines")
    public final void dumpCoroutines(@dza PrintStream printStream) {
        synchronized (printStream) {
            a.dumpCoroutinesSynchronized(printStream);
            u1h u1hVar = u1h.a;
        }
    }

    @dza
    public final List<mi3> dumpCoroutinesInfo() {
        if (isInstalled$kotlinx_coroutines_debug()) {
            return xge.toList(xge.mapNotNull(xge.sortedWith(d92.asSequence(getCapturedCoroutines()), new d()), new c()));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @dza
    public final Object[] dumpCoroutinesInfoAsJsonAndReferences() {
        String name;
        List<mi3> listDumpCoroutinesInfo = dumpCoroutinesInfo();
        int size = listDumpCoroutinesInfo.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        ArrayList arrayList3 = new ArrayList(size);
        for (mi3 mi3Var : listDumpCoroutinesInfo) {
            y03 context = mi3Var.getContext();
            o13 o13Var = (o13) context.get(o13.c);
            Long lValueOf = null;
            String stringRepr = (o13Var == null || (name = o13Var.getName()) == null) ? null : toStringRepr(name);
            g13 g13Var = (g13) context.get(g13.b);
            String stringRepr2 = g13Var != null ? toStringRepr(g13Var) : null;
            StringBuilder sb = new StringBuilder();
            sb.append("\n                {\n                    \"name\": ");
            sb.append(stringRepr);
            sb.append(",\n                    \"id\": ");
            l13 l13Var = (l13) context.get(l13.c);
            if (l13Var != null) {
                lValueOf = Long.valueOf(l13Var.getId());
            }
            sb.append(lValueOf);
            sb.append(",\n                    \"dispatcher\": ");
            sb.append(stringRepr2);
            sb.append(",\n                    \"sequenceNumber\": ");
            sb.append(mi3Var.getSequenceNumber());
            sb.append(",\n                    \"state\": \"");
            sb.append(mi3Var.getState());
            sb.append("\"\n                } \n                ");
            arrayList3.add(nlf.trimIndent(sb.toString()));
            arrayList2.add(mi3Var.getLastObservedFrame());
            arrayList.add(mi3Var.getLastObservedThread());
        }
        return new Object[]{g2.k + d92.joinToString$default(arrayList3, null, null, null, 0, null, null, 63, null) + g2.l, arrayList.toArray(new Thread[0]), arrayList2.toArray(new u13[0]), listDumpCoroutinesInfo.toArray(new mi3[0])};
    }

    @dza
    public final List<gj3> dumpDebuggerInfo() {
        if (isInstalled$kotlinx_coroutines_debug()) {
            return xge.toList(xge.mapNotNull(xge.sortedWith(d92.asSequence(getCapturedCoroutines()), new d()), new g()));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @dza
    public final List<StackTraceElement> enhanceStackTraceWithThreadDump(@dza mi3 mi3Var, @dza List<StackTraceElement> list) {
        return enhanceStackTraceWithThreadDumpImpl(mi3Var.getState(), mi3Var.getLastObservedThread(), list);
    }

    @dza
    public final String enhanceStackTraceWithThreadDumpAsJson(@dza mi3 mi3Var) {
        List<StackTraceElement> listEnhanceStackTraceWithThreadDump = enhanceStackTraceWithThreadDump(mi3Var, mi3Var.lastObservedStackTrace());
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : listEnhanceStackTraceWithThreadDump) {
            StringBuilder sb = new StringBuilder();
            sb.append("\n                {\n                    \"declaringClass\": \"");
            sb.append(stackTraceElement.getClassName());
            sb.append("\",\n                    \"methodName\": \"");
            sb.append(stackTraceElement.getMethodName());
            sb.append("\",\n                    \"fileName\": ");
            String fileName = stackTraceElement.getFileName();
            sb.append(fileName != null ? toStringRepr(fileName) : null);
            sb.append(",\n                    \"lineNumber\": ");
            sb.append(stackTraceElement.getLineNumber());
            sb.append("\n                }\n                ");
            arrayList.add(nlf.trimIndent(sb.toString()));
        }
        return g2.k + d92.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + g2.l;
    }

    public final boolean getEnableCreationStackTraces$kotlinx_coroutines_core() {
        return g;
    }

    public final boolean getIgnoreCoroutinesWithEmptyContext() {
        return h;
    }

    public final boolean getSanitizeStackTraces$kotlinx_coroutines_core() {
        return f;
    }

    @dza
    public final String hierarchyToString$kotlinx_coroutines_core(@dza s68 s68Var) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        Set<a<?>> capturedCoroutines = getCapturedCoroutines();
        ArrayList<a> arrayList = new ArrayList();
        for (Object obj : capturedCoroutines) {
            if (((a) obj).a.getContext().get(s68.y) != null) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(arrayList, 10)), 16));
        for (a aVar : arrayList) {
            linkedHashMap.put(x68.getJob(aVar.a.getContext()), aVar.b);
        }
        StringBuilder sb = new StringBuilder();
        a.build(s68Var, linkedHashMap, sb, "");
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void install$kotlinx_coroutines_core() {
        gm6<Boolean, u1h> gm6Var;
        if (b.a.incrementAndGet(k) > 1) {
            return;
        }
        startWeakRefCleanerThread();
        if (pi.a.isInstalledStatically$kotlinx_coroutines_core() || (gm6Var = i) == null) {
            return;
        }
        gm6Var.invoke(Boolean.TRUE);
    }

    @fb8(name = "isInstalled$kotlinx_coroutines_debug")
    public final boolean isInstalled$kotlinx_coroutines_debug() {
        return b.a.get(k) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final <T> uy2<T> probeCoroutineCreated$kotlinx_coroutines_core(@dza uy2<? super T> uy2Var) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            return uy2Var;
        }
        if (!(h && uy2Var.getContext() == tr4.a) && owner(uy2Var) == null) {
            return createOwner(uy2Var, g ? toStackTraceFrame(sanitizeStackTrace(new Exception())) : null);
        }
        return uy2Var;
    }

    public final void probeCoroutineResumed$kotlinx_coroutines_core(@dza uy2<?> uy2Var) {
        updateState(uy2Var, oi3.b);
    }

    public final void probeCoroutineSuspended$kotlinx_coroutines_core(@dza uy2<?> uy2Var) {
        updateState(uy2Var, oi3.c);
    }

    public final void setEnableCreationStackTraces$kotlinx_coroutines_core(boolean z) {
        g = z;
    }

    public final void setIgnoreCoroutinesWithEmptyContext(boolean z) {
        h = z;
    }

    public final void setSanitizeStackTraces$kotlinx_coroutines_core(boolean z) {
        f = z;
    }

    public final void uninstall$kotlinx_coroutines_core() throws InterruptedException {
        gm6<Boolean, u1h> gm6Var;
        if (!isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Agent was not installed");
        }
        if (b.a.decrementAndGet(k) != 0) {
            return;
        }
        stopWeakRefCleanerThread();
        e.clear();
        j.clear();
        if (pi.a.isInstalledStatically$kotlinx_coroutines_core() || (gm6Var = i) == null) {
            return;
        }
        gm6Var.invoke(Boolean.FALSE);
    }

    private final a<?> owner(u13 u13Var) {
        while (!(u13Var instanceof a)) {
            u13Var = u13Var.getCallerFrame();
            if (u13Var == null) {
                return null;
            }
        }
        return (a) u13Var;
    }

    private final void updateState(a<?> aVar, uy2<?> uy2Var, String str) {
        if (isInstalled$kotlinx_coroutines_debug()) {
            aVar.b.updateState$kotlinx_coroutines_core(str, uy2Var, true);
        }
    }
}
