package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class vz7 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a<T> extends yrf implements wm6<r13, uy2<? super T>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ dm6<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends T> dm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = dm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super T> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return vz7.runInterruptibleInExpectedContext(((r13) this.b).getCoroutineContext(), this.c);
        }
    }

    @k1b
    public static final <T> Object runInterruptible(@dza y03 y03Var, @dza dm6<? extends T> dm6Var, @dza uy2<? super T> uy2Var) {
        return mf1.withContext(y03Var, new a(dm6Var, null), uy2Var);
    }

    public static /* synthetic */ Object runInterruptible$default(y03 y03Var, dm6 dm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        return runInterruptible(y03Var, dm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T runInterruptibleInExpectedContext(y03 y03Var, dm6<? extends T> dm6Var) throws Throwable {
        try {
            i9g i9gVar = new i9g();
            i9gVar.setup(x68.getJob(y03Var));
            try {
                return dm6Var.invoke();
            } finally {
                i9gVar.clearInterrupt();
            }
        } catch (InterruptedException e) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
        }
    }
}
