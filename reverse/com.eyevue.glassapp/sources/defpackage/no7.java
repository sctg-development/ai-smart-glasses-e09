package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class no7 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    public static final class a<R> extends yrf implements gm6<uy2<? super R>, Object> {
        public int a;
        public final /* synthetic */ gm6<Long, R> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super Long, ? extends R> gm6Var, uy2<? super a> uy2Var) {
            super(1, uy2Var);
            this.b = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new a(this.b, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super R> uy2Var) {
            return ((a) create(uy2Var)).invokeSuspend(u1h.a);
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
    public static final <R> Object withInfiniteAnimationFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        lo7 lo7Var = (lo7) uy2Var.getContext().get(lo7.x);
        return lo7Var == null ? gia.withFrameNanos(gm6Var, uy2Var) : lo7Var.onInfiniteOperation(new a(gm6Var, null), uy2Var);
    }
}
