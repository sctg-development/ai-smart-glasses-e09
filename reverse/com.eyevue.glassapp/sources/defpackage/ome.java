package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@db8
@fpd({fpd.a.LIBRARY_GROUP})
@px7
public final class ome<T> {

    @dza
    public final AtomicReference<a<T>> a;

    public static final class a<T> {

        @dza
        public final s68 a;
        public final T b;

        public a(@dza s68 s68Var, T t) {
            this.a = s68Var;
            this.b = t;
        }

        @dza
        public final s68 getJob() {
            return this.a;
        }

        public final T getValue() {
            return this.b;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", i = {0, 1}, l = {66, 68}, m = "invokeSuspend", n = {"newSession", "newSession"}, s = {"L$0", "L$0"})
    public static final class b<R> extends yrf implements wm6<r13, uy2<? super R>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gm6<r13, T> c;
        public final /* synthetic */ AtomicReference<a<T>> d;
        public final /* synthetic */ wm6<T, uy2<? super R>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super r13, ? extends T> gm6Var, AtomicReference<a<T>> atomicReference, wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
            this.d = atomicReference;
            this.e = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, this.e, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super R> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            a<T> aVar;
            s68 job;
            a<T> aVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    aVar = new a<>(x68.getJob(r13Var.getCoroutineContext()), this.c.invoke(r13Var));
                    a<T> andSet = this.d.getAndSet(aVar);
                    if (andSet != null && (job = andSet.getJob()) != null) {
                        this.b = aVar;
                        this.a = 1;
                        if (x68.cancelAndJoin(job, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = (a) this.b;
                        try {
                            opd.throwOnFailure(obj);
                            fra.a(this.d, aVar2, null);
                            return obj;
                        } catch (Throwable th) {
                            th = th;
                            fra.a(this.d, aVar2, null);
                            throw th;
                        }
                    }
                    aVar = (a) this.b;
                    opd.throwOnFailure(obj);
                }
                wm6<T, uy2<? super R>, Object> wm6Var = this.e;
                T value = aVar.getValue();
                this.b = aVar;
                this.a = 2;
                obj = wm6Var.invoke(value, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar2 = aVar;
                fra.a(this.d, aVar2, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                aVar2 = aVar;
                fra.a(this.d, aVar2, null);
                throw th;
            }
        }
    }

    private /* synthetic */ ome(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ome m3774boximpl(AtomicReference atomicReference) {
        return new ome(atomicReference);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static <T> AtomicReference<a<T>> m3776constructorimpl(AtomicReference<a<T>> atomicReference) {
        return atomicReference;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3777equalsimpl(AtomicReference<a<T>> atomicReference, Object obj) {
        return (obj instanceof ome) && t08.areEqual(atomicReference, ((ome) obj).m3783unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3778equalsimpl0(AtomicReference<a<T>> atomicReference, AtomicReference<a<T>> atomicReference2) {
        return t08.areEqual(atomicReference, atomicReference2);
    }

    @k1b
    /* JADX INFO: renamed from: getCurrentSession-impl, reason: not valid java name */
    public static final T m3779getCurrentSessionimpl(AtomicReference<a<T>> atomicReference) {
        a<T> aVar = atomicReference.get();
        if (aVar != null) {
            return aVar.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3780hashCodeimpl(AtomicReference<a<T>> atomicReference) {
        return atomicReference.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3781toStringimpl(AtomicReference<a<T>> atomicReference) {
        return "SessionMutex(currentSessionHolder=" + atomicReference + ')';
    }

    @k1b
    /* JADX INFO: renamed from: withSessionCancellingPrevious-impl, reason: not valid java name */
    public static final <R> Object m3782withSessionCancellingPreviousimpl(AtomicReference<a<T>> atomicReference, @dza gm6<? super r13, ? extends T> gm6Var, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        return s13.coroutineScope(new b(gm6Var, atomicReference, wm6Var, null), uy2Var);
    }

    public boolean equals(Object obj) {
        return m3777equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3780hashCodeimpl(this.a);
    }

    public String toString() {
        return m3781toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ AtomicReference m3783unboximpl() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> AtomicReference<a<T>> m3775constructorimpl() {
        return m3776constructorimpl(new AtomicReference(null));
    }
}
