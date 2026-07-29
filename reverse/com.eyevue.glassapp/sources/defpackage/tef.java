package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class tef implements mre {
    @Override // defpackage.mre
    @dza
    public iu5<kre> command(@dza eff<Integer> effVar) {
        return mv5.flow(new a(effVar, null));
    }

    @dza
    public String toString() {
        return "SharingStarted.Lazily";
    }

    @si3(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<dv5<? super kre>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ eff<Integer> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(eff<Integer> effVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = effVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super kre> dv5Var, uy2<? super u1h> uy2Var) {
            return ((a) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                gdd.a aVar = new gdd.a();
                eff<Integer> effVar = this.c;
                C0692a c0692a = new C0692a(aVar, dv5Var);
                this.a = 1;
                if (effVar.collect(c0692a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            throw new bg8();
        }

        /* JADX INFO: renamed from: tef$a$a, reason: collision with other inner class name */
        public static final class C0692a<T> implements dv5 {
            public final /* synthetic */ gdd.a a;
            public final /* synthetic */ dv5<kre> b;

            /* JADX INFO: renamed from: tef$a$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", i = {}, l = {154}, m = "emit", n = {}, s = {})
            public static final class C0693a extends xy2 {
                public /* synthetic */ Object a;
                public final /* synthetic */ C0692a<T> b;
                public int c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0693a(C0692a<? super T> c0692a, uy2<? super C0693a> uy2Var) {
                    super(uy2Var);
                    this.b = c0692a;
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.c |= Integer.MIN_VALUE;
                    return this.b.emit(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0692a(gdd.a aVar, dv5<? super kre> dv5Var) {
                this.a = aVar;
                this.b = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(int i, uy2<? super u1h> uy2Var) {
                C0693a c0693a;
                if (uy2Var instanceof C0693a) {
                    c0693a = (C0693a) uy2Var;
                    int i2 = c0693a.c;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0693a.c = i2 - Integer.MIN_VALUE;
                    } else {
                        c0693a = new C0693a(this, uy2Var);
                    }
                } else {
                    c0693a = new C0693a(this, uy2Var);
                }
                Object obj = c0693a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i3 = c0693a.c;
                if (i3 == 0) {
                    opd.throwOnFailure(obj);
                    if (i > 0) {
                        gdd.a aVar = this.a;
                        if (!aVar.a) {
                            aVar.a = true;
                            dv5<kre> dv5Var = this.b;
                            kre kreVar = kre.START;
                            c0693a.c = 1;
                            if (dv5Var.emit(kreVar, c0693a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return u1h.a;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return u1h.a;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit(((Number) obj).intValue(), (uy2<? super u1h>) uy2Var);
            }
        }
    }
}
