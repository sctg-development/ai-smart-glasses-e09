package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDebugCoroutineInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugCoroutineInfoImpl.kt\nkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
@o1d
public final class ni3 {

    @cb8
    @k1b
    public volatile WeakReference<u13> _lastObservedFrame;

    @dza
    @cb8
    public volatile String _state = oi3.a;

    @k1b
    public final jdf a;

    @cb8
    public final long b;

    @dza
    public final WeakReference<y03> c;
    public int d;

    @cb8
    @k1b
    public volatile Thread lastObservedThread;

    @si3(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$creationStackTrace$1", f = "DebugCoroutineInfoImpl.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends jpd implements wm6<age<? super StackTraceElement>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ jdf d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(jdf jdfVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.d = jdfVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = ni3.this.new a(this.d, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super StackTraceElement> ageVar, uy2<? super u1h> uy2Var) {
            return ((a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                age ageVar = (age) this.b;
                ni3 ni3Var = ni3.this;
                u13 callerFrame = this.d.getCallerFrame();
                this.a = 1;
                if (ni3Var.yieldFrames(ageVar, callerFrame, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", f = "DebugCoroutineInfoImpl.kt", i = {0, 0}, l = {cea.F}, m = "yieldFrames", n = {"$this$yieldFrames", svg.a.L}, s = {"L$0", "L$1"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return ni3.this.yieldFrames(null, null, this);
        }
    }

    public ni3(@k1b y03 y03Var, @k1b jdf jdfVar, long j) {
        this.a = jdfVar;
        this.b = j;
        this.c = new WeakReference<>(y03Var);
    }

    private final List<StackTraceElement> creationStackTrace() {
        jdf jdfVar = this.a;
        return jdfVar == null ? t82.emptyList() : xge.toList(dge.sequence(new a(jdfVar, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004b -> B:25:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:24:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x004d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object yieldFrames(defpackage.age<? super java.lang.StackTraceElement> r5, defpackage.u13 r6, defpackage.uy2<? super defpackage.u1h> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ni3.b
            if (r0 == 0) goto L13
            r0 = r7
            ni3$b r0 = (ni3.b) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ni3$b r0 = new ni3$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.c
            ni3 r5 = (defpackage.ni3) r5
            java.lang.Object r6 = r0.b
            u13 r6 = (defpackage.u13) r6
            java.lang.Object r2 = r0.a
            age r2 = (defpackage.age) r2
            defpackage.opd.throwOnFailure(r7)
            goto L5f
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            defpackage.opd.throwOnFailure(r7)
            r7 = r6
            r6 = r4
        L42:
            if (r7 != 0) goto L47
            u1h r5 = defpackage.u1h.a
            return r5
        L47:
            java.lang.StackTraceElement r2 = r7.getStackTraceElement()
            if (r2 == 0) goto L62
            r0.a = r5
            r0.b = r7
            r0.c = r6
            r0.f = r3
            java.lang.Object r2 = r5.yield(r2, r0)
            if (r2 != r1) goto L5c
            return r1
        L5c:
            r2 = r5
            r5 = r6
            r6 = r7
        L5f:
            r7 = r6
            r6 = r5
            r5 = r2
        L62:
            u13 r7 = r7.getCallerFrame()
            if (r7 == 0) goto L69
            goto L42
        L69:
            u1h r5 = defpackage.u1h.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni3.yieldFrames(age, u13, uy2):java.lang.Object");
    }

    @k1b
    public final y03 getContext() {
        return this.c.get();
    }

    @k1b
    public final jdf getCreationStackBottom$kotlinx_coroutines_core() {
        return this.a;
    }

    @dza
    public final List<StackTraceElement> getCreationStackTrace() {
        return creationStackTrace();
    }

    @k1b
    public final u13 getLastObservedFrame$kotlinx_coroutines_core() {
        WeakReference<u13> weakReference = this._lastObservedFrame;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @dza
    public final String getState$kotlinx_coroutines_core() {
        return this._state;
    }

    @dza
    public final List<StackTraceElement> lastObservedStackTrace$kotlinx_coroutines_core() {
        u13 lastObservedFrame$kotlinx_coroutines_core = getLastObservedFrame$kotlinx_coroutines_core();
        if (lastObservedFrame$kotlinx_coroutines_core == null) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        while (lastObservedFrame$kotlinx_coroutines_core != null) {
            StackTraceElement stackTraceElement = lastObservedFrame$kotlinx_coroutines_core.getStackTraceElement();
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
            lastObservedFrame$kotlinx_coroutines_core = lastObservedFrame$kotlinx_coroutines_core.getCallerFrame();
        }
        return arrayList;
    }

    public final void setLastObservedFrame$kotlinx_coroutines_core(@k1b u13 u13Var) {
        this._lastObservedFrame = u13Var != null ? new WeakReference<>(u13Var) : null;
    }

    @dza
    public String toString() {
        return "DebugCoroutineInfo(state=" + getState$kotlinx_coroutines_core() + ",context=" + getContext() + ')';
    }

    public final synchronized void updateState$kotlinx_coroutines_core(@dza String str, @dza uy2<?> uy2Var, boolean z) {
        try {
            if (t08.areEqual(this._state, oi3.b) && t08.areEqual(str, oi3.b) && z) {
                this.d++;
            } else if (this.d > 0 && t08.areEqual(str, oi3.c)) {
                this.d--;
                return;
            }
            if (t08.areEqual(this._state, str) && t08.areEqual(str, oi3.c) && getLastObservedFrame$kotlinx_coroutines_core() != null) {
                return;
            }
            this._state = str;
            setLastObservedFrame$kotlinx_coroutines_core(uy2Var instanceof u13 ? (u13) uy2Var : null);
            this.lastObservedThread = t08.areEqual(str, oi3.b) ? Thread.currentThread() : null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
