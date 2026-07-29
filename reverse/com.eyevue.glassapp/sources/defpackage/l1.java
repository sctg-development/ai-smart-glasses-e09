package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@q55
public abstract class l1<T> implements iu5<T>, ro1<T> {

    @si3(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", i = {0}, l = {rb2.h}, m = "collect", n = {"safeCollector"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ l1<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l1<T> l1Var, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.c = l1Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.iu5
    @k1b
    public final Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) throws Throwable {
        a aVar;
        Throwable th;
        y1e y1eVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, uy2Var);
            }
        } else {
            aVar = new a(this, uy2Var);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y1eVar = (y1e) aVar.a;
            try {
                opd.throwOnFailure(obj);
                y1eVar.releaseIntercepted();
                return u1h.a;
            } catch (Throwable th2) {
                th = th2;
                y1eVar.releaseIntercepted();
                throw th;
            }
        }
        opd.throwOnFailure(obj);
        y1e y1eVar2 = new y1e(dv5Var, aVar.getContext());
        try {
            aVar.a = y1eVar2;
            aVar.d = 1;
            if (collectSafely(y1eVar2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            y1eVar = y1eVar2;
            y1eVar.releaseIntercepted();
            return u1h.a;
        } catch (Throwable th3) {
            th = th3;
            y1eVar = y1eVar2;
            y1eVar.releaseIntercepted();
            throw th;
        }
    }

    @k1b
    public abstract Object collectSafely(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var);
}
