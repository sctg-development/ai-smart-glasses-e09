package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class jof<T> implements tqe<T> {

    @dza
    public final tqe<T> a;

    @dza
    public final wm6<dv5<? super T>, uy2<? super u1h>, Object> b;

    @si3(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", i = {}, l = {yy4.d}, m = "collect", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public final /* synthetic */ jof<T> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(jof<T> jofVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.b = jofVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jof(@dza tqe<? extends T> tqeVar, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.a = tqeVar;
        this.b = wm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.tqe, defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<?> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, uy2Var);
            }
        } else {
            aVar = new a(this, uy2Var);
        }
        Object obj = aVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            tqe<T> tqeVar = this.a;
            iof iofVar = new iof(dv5Var, this.b);
            aVar.c = 1;
            if (tqeVar.collect(iofVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    @Override // defpackage.tqe
    @dza
    public List<T> getReplayCache() {
        return this.a.getReplayCache();
    }
}
