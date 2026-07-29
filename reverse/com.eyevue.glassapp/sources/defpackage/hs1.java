package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class hs1<T> extends es1<T> {

    @dza
    public final iu5<iu5<T>> d;
    public final int e;

    public /* synthetic */ hs1(iu5 iu5Var, int i, y03 y03Var, int i2, pe1 pe1Var, int i3, oo3 oo3Var) {
        this(iu5Var, i, (i3 & 4) != 0 ? tr4.a : y03Var, (i3 & 8) != 0 ? -2 : i2, (i3 & 16) != 0 ? pe1.SUSPEND : pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public String a() {
        return "concurrency=" + this.e;
    }

    @Override // defpackage.es1
    @k1b
    public Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = this.d.collect(new a((s68) uy2Var.getContext().get(s68.y), kfe.Semaphore$default(this.e, 0, 2, null), yvcVar, new wfe(yvcVar)), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    @Override // defpackage.es1
    @dza
    public es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new hs1(this.d, this.e, y03Var, i, pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public bad<T> produceImpl(@dza r13 r13Var) {
        return uvc.produce(r13Var, this.a, this.b, getCollectToFun$kotlinx_coroutines_core());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hs1(@dza iu5<? extends iu5<? extends T>> iu5Var, int i, @dza y03 y03Var, int i2, @dza pe1 pe1Var) {
        super(y03Var, i2, pe1Var);
        this.d = iu5Var;
        this.e = i;
    }

    public static final class a<T> implements dv5 {
        public final /* synthetic */ s68 a;
        public final /* synthetic */ gfe b;
        public final /* synthetic */ yvc<T> c;
        public final /* synthetic */ wfe<T> d;

        /* JADX INFO: renamed from: hs1$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", f = "Merge.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0408a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ iu5<T> b;
            public final /* synthetic */ wfe<T> c;
            public final /* synthetic */ gfe d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0408a(iu5<? extends T> iu5Var, wfe<T> wfeVar, gfe gfeVar, uy2<? super C0408a> uy2Var) {
                super(2, uy2Var);
                this.b = iu5Var;
                this.c = wfeVar;
                this.d = gfeVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new C0408a(this.b, this.c, this.d, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((C0408a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                try {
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
                    this.d.release();
                    return u1h.a;
                } catch (Throwable th) {
                    this.d.release();
                    throw th;
                }
            }
        }

        @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", f = "Merge.kt", i = {0, 0}, l = {62}, m = "emit", n = {"this", "inner"}, s = {"L$0", "L$1"})
        public static final class b extends xy2 {
            public Object a;
            public Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ a<T> d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, uy2<? super b> uy2Var) {
                super(uy2Var);
                this.d = aVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.e |= Integer.MIN_VALUE;
                return this.d.emit((iu5) null, (uy2<? super u1h>) this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(s68 s68Var, gfe gfeVar, yvc<? super T> yvcVar, wfe<T> wfeVar) {
            this.a = s68Var;
            this.b = gfeVar;
            this.c = yvcVar;
            this.d = wfeVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object emit(iu5<? extends T> iu5Var, uy2<? super u1h> uy2Var) {
            b bVar;
            a<T> aVar;
            if (uy2Var instanceof b) {
                bVar = (b) uy2Var;
                int i = bVar.e;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.e = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, uy2Var);
                }
            } else {
                bVar = new b(this, uy2Var);
            }
            Object obj = bVar.c;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = bVar.e;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                s68 s68Var = this.a;
                if (s68Var != null) {
                    x68.ensureActive(s68Var);
                }
                gfe gfeVar = this.b;
                bVar.a = this;
                bVar.b = iu5Var;
                bVar.e = 1;
                if (gfeVar.acquire(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iu5Var = (iu5) bVar.b;
                aVar = (a) bVar.a;
                opd.throwOnFailure(obj);
            }
            of1.launch$default(aVar.c, null, null, new C0408a(iu5Var, aVar.d, aVar.b, null), 3, null);
            return u1h.a;
        }

        @Override // defpackage.dv5
        public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
            return emit((iu5) obj, (uy2<? super u1h>) uy2Var);
        }
    }
}
