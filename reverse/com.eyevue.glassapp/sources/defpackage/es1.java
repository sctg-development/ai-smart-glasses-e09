package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nChannelFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelFlow.kt\nkotlinx/coroutines/flow/internal/ChannelFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
@sx7
public abstract class es1<T> implements ro6<T> {

    @dza
    @cb8
    public final y03 a;

    @cb8
    public final int b;

    @dza
    @cb8
    public final pe1 c;

    @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ dv5<T> c;
        public final /* synthetic */ es1<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(dv5<? super T> dv5Var, es1<T> es1Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = dv5Var;
            this.d = es1Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = obj;
            return aVar;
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
                r13 r13Var = (r13) this.b;
                dv5<T> dv5Var = this.c;
                bad<T> badVarProduceImpl = this.d.produceImpl(r13Var);
                this.a = 1;
                if (mv5.emitAll(dv5Var, badVarProduceImpl, this) == coroutine_suspended) {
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

    @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<yvc<? super T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ es1<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(es1<T> es1Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = es1Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super T> yvcVar, uy2<? super u1h> uy2Var) {
            return ((b) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                yvc<? super T> yvcVar = (yvc) this.b;
                es1<T> es1Var = this.c;
                this.a = 1;
                if (es1Var.c(yvcVar, this) == coroutine_suspended) {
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

    public es1(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        this.a = y03Var;
        this.b = i;
        this.c = pe1Var;
    }

    public static /* synthetic */ <T> Object b(es1<T> es1Var, dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(dv5Var, es1Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @k1b
    public String a() {
        return null;
    }

    @k1b
    public abstract Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var);

    @Override // defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        return b(this, dv5Var, uy2Var);
    }

    @dza
    public abstract es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var);

    @k1b
    public iu5<T> dropChannelOperators() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // defpackage.ro6
    @dza
    public iu5<T> fuse(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        y03 y03VarPlus = y03Var.plus(this.a);
        if (pe1Var == pe1.SUSPEND) {
            int i2 = this.b;
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            pe1Var = this.c;
        }
        return (t08.areEqual(y03VarPlus, this.a) && i == this.b && pe1Var == this.c) ? this : d(y03VarPlus, i, pe1Var);
    }

    @dza
    public final wm6<yvc<? super T>, uy2<? super u1h>, Object> getCollectToFun$kotlinx_coroutines_core() {
        return new b(this, null);
    }

    public final int getProduceCapacity$kotlinx_coroutines_core() {
        int i = this.b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    @dza
    public bad<T> produceImpl(@dza r13 r13Var) {
        return uvc.produce$default(r13Var, this.a, getProduceCapacity$kotlinx_coroutines_core(), this.c, v13.ATOMIC, null, getCollectToFun$kotlinx_coroutines_core(), 16, null);
    }

    @dza
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strA = a();
        if (strA != null) {
            arrayList.add(strA);
        }
        if (this.a != tr4.a) {
            arrayList.add("context=" + this.a);
        }
        if (this.b != -3) {
            arrayList.add("capacity=" + this.b);
        }
        if (this.c != pe1.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.c);
        }
        return aj3.getClassSimpleName(this) + g2.k + d92.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null) + g2.l;
    }
}
