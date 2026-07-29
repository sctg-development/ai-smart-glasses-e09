package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelLimitedFlowMerge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1863#2,2:97\n*S KotlinDebug\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelLimitedFlowMerge\n*L\n91#1:97,2\n*E\n"})
public final class ns1<T> extends es1<T> {

    @dza
    public final Iterable<iu5<T>> d;

    @si3(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ iu5<T> b;
        public final /* synthetic */ wfe<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(iu5<? extends T> iu5Var, wfe<T> wfeVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = iu5Var;
            this.c = wfeVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new a(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5<T> iu5Var = this.b;
                wfe<T> wfeVar = this.c;
                this.a = 1;
                if (iu5Var.collect(wfeVar, this) == coroutine_suspended) {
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

    public /* synthetic */ ns1(Iterable iterable, y03 y03Var, int i, pe1 pe1Var, int i2, oo3 oo3Var) {
        this(iterable, (i2 & 2) != 0 ? tr4.a : y03Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? pe1.SUSPEND : pe1Var);
    }

    @Override // defpackage.es1
    @k1b
    public Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var) {
        wfe wfeVar = new wfe(yvcVar);
        Iterator<iu5<T>> it = this.d.iterator();
        while (it.hasNext()) {
            of1.launch$default(yvcVar, null, null, new a(it.next(), wfeVar, null), 3, null);
        }
        return u1h.a;
    }

    @Override // defpackage.es1
    @dza
    public es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new ns1(this.d, y03Var, i, pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public bad<T> produceImpl(@dza r13 r13Var) {
        return uvc.produce(r13Var, this.a, this.b, getCollectToFun$kotlinx_coroutines_core());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ns1(@dza Iterable<? extends iu5<? extends T>> iterable, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(y03Var, i, pe1Var);
        this.d = iterable;
    }
}
