package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mo7 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nInfiniteAnimationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteAnimationPolicy.kt\nandroidx/compose/animation/core/InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2\n*L\n1#1,42:1\n*E\n"})
    public static final class a<R> extends ah8 implements gm6<Long, R> {
        public final /* synthetic */ gm6<Long, R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super Long, ? extends R> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        public final R invoke(long j) {
            return this.a.invoke(Long.valueOf(j / 1000000));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Long l) {
            return invoke(l.longValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<R> extends yrf implements gm6<uy2<? super R>, Object> {
        public int a;
        public final /* synthetic */ gm6<Long, R> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super Long, ? extends R> gm6Var, uy2<? super b> uy2Var) {
            super(1, uy2Var);
            this.b = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new b(this.b, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super R> uy2Var) {
            return ((b) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                gm6<Long, R> gm6Var = this.b;
                this.a = 1;
                obj = gia.withFrameNanos(gm6Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @k1b
    public static final <R> Object withInfiniteAnimationFrameMillis(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        return withInfiniteAnimationFrameNanos(new a(gm6Var), uy2Var);
    }

    private static final <R> Object withInfiniteAnimationFrameMillis$$forInline(gm6<? super Long, ? extends R> gm6Var, uy2<? super R> uy2Var) {
        a aVar = new a(gm6Var);
        wp7.mark(0);
        Object objWithInfiniteAnimationFrameNanos = withInfiniteAnimationFrameNanos(aVar, uy2Var);
        wp7.mark(1);
        return objWithInfiniteAnimationFrameNanos;
    }

    @k1b
    public static final <R> Object withInfiniteAnimationFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        lo7 lo7Var = (lo7) uy2Var.getContext().get(lo7.x);
        return lo7Var == null ? gia.withFrameNanos(gm6Var, uy2Var) : lo7Var.onInfiniteOperation(new b(gm6Var, null), uy2Var);
    }
}
