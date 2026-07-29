package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class sv5 {

    @si3(c = "kotlinx.coroutines.flow.FlowKt__CountKt", f = "Count.kt", i = {0}, l = {13}, m = "count", n = {"i"}, s = {"L$0"})
    public static final class a<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.count(null, this);
        }
    }

    public static final class b<T> implements dv5 {
        public final /* synthetic */ gdd.f a;

        public b(gdd.f fVar) {
            this.a = fVar;
        }

        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            this.a.a++;
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__CountKt", f = "Count.kt", i = {0}, l = {25}, m = "count", n = {"i"}, s = {"L$0"})
    public static final class c<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.count(null, null, this);
        }
    }

    public static final class d<T> implements dv5 {
        public final /* synthetic */ wm6<T, uy2<? super Boolean>, Object> a;
        public final /* synthetic */ gdd.f b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__CountKt$count$4", f = "Count.kt", i = {0}, l = {26}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ d<T> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.c = dVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, gdd.f fVar) {
            this.a = wm6Var;
            this.b = fVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            d<T> dVar;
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
            Object objInvoke = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.d;
            if (i2 == 0) {
                opd.throwOnFailure(objInvoke);
                wm6<T, uy2<? super Boolean>, Object> wm6Var = this.a;
                aVar.a = this;
                aVar.d = 1;
                objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.a;
                opd.throwOnFailure(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                dVar.b.a++;
            }
            return u1h.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object count(@dza iu5<? extends T> iu5Var, @dza uy2<? super Integer> uy2Var) {
        a aVar;
        gdd.f fVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.f fVar2 = new gdd.f();
            dv5<? super Object> bVar = new b<>(fVar2);
            aVar.a = fVar2;
            aVar.c = 1;
            if (iu5Var.collect(bVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            fVar = fVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (gdd.f) aVar.a;
            opd.throwOnFailure(obj);
        }
        return fb1.boxInt(fVar.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object count(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super Integer> uy2Var) {
        c cVar;
        gdd.f fVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.c = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object obj = cVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.f fVar2 = new gdd.f();
            dv5<? super Object> dVar = new d<>(wm6Var, fVar2);
            cVar.a = fVar2;
            cVar.c = 1;
            if (iu5Var.collect(dVar, cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            fVar = fVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (gdd.f) cVar.a;
            opd.throwOnFailure(obj);
        }
        return fb1.boxInt(fVar.a);
    }
}
