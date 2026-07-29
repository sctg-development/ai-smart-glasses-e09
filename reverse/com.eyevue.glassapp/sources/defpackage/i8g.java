package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nThreadContextElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadContextElement.kt\nkotlinx/coroutines/ThreadContextElementKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n262#1:285\n1#2:286\n*S KotlinDebug\n*F\n+ 1 ThreadContextElement.kt\nkotlinx/coroutines/ThreadContextElementKt\n*L\n283#1:285\n*E\n"})
public final class i8g {
    @dza
    public static final <T> h8g<T> asContextElement(@dza ThreadLocal<T> threadLocal, T t) {
        return new q8g(t, threadLocal);
    }

    public static /* synthetic */ h8g asContextElement$default(ThreadLocal threadLocal, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = threadLocal.get();
        }
        return asContextElement(threadLocal, obj);
    }

    @k1b
    public static final Object ensurePresent(@dza ThreadLocal<?> threadLocal, @dza uy2<? super u1h> uy2Var) {
        if (uy2Var.getContext().get(new s8g(threadLocal)) != null) {
            return u1h.a;
        }
        throw new IllegalStateException(("ThreadLocal " + threadLocal + " is missing from context " + uy2Var.getContext()).toString());
    }

    private static final Object ensurePresent$$forInline(ThreadLocal<?> threadLocal, uy2<? super u1h> uy2Var) {
        wp7.mark(3);
        throw null;
    }

    @k1b
    public static final Object isPresent(@dza ThreadLocal<?> threadLocal, @dza uy2<? super Boolean> uy2Var) {
        return fb1.boxBoolean(uy2Var.getContext().get(new s8g(threadLocal)) != null);
    }

    private static final Object isPresent$$forInline(ThreadLocal<?> threadLocal, uy2<? super Boolean> uy2Var) {
        wp7.mark(3);
        throw null;
    }
}
