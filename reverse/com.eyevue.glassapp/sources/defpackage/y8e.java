package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y8e {

    @si3(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {40}, m = "animateScrollBy", n = {"previousValue"}, s = {"L$0"})
    public static final class a extends xy2 {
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
            return y8e.animateScrollBy(null, 0.0f, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ float c;
        public final /* synthetic */ my<Float> d;
        public final /* synthetic */ gdd.e e;

        public static final class a extends ah8 implements wm6<Float, Float, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ c9e b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.e eVar, c9e c9eVar) {
                super(2);
                this.a = eVar;
                this.b = c9eVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return u1h.a;
            }

            public final void invoke(float f, float f2) {
                gdd.e eVar = this.a;
                float f3 = eVar.a;
                eVar.a = f3 + this.b.scrollBy(f - f3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, my<Float> myVar, gdd.e eVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = f;
            this.d = myVar;
            this.e = eVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, this.e, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                c9e c9eVar = (c9e) this.b;
                float f = this.c;
                my<Float> myVar = this.d;
                a aVar = new a(this.e, c9eVar);
                this.a = 1;
                if (vrf.animate$default(0.0f, f, 0.0f, myVar, aVar, this, 4, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {61}, m = "scrollBy", n = {"consumed"}, s = {"L$0"})
    public static final class c extends xy2 {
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
            return y8e.scrollBy(null, 0.0f, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gdd.e c;
        public final /* synthetic */ float d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(gdd.e eVar, float f, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = eVar;
            this.d = f;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = new d(this.c, this.d, uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            c9e c9eVar = (c9e) this.b;
            this.c.a = c9eVar.scrollBy(this.d);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$2", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;

        public e(uy2<? super e> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new e(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return u1h.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @k1b
    public static final Object animateScrollBy(@dza h9e h9eVar, float f, @dza my<Float> myVar, @dza uy2<? super Float> uy2Var) {
        a aVar;
        gdd.e eVar;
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
        a aVar2 = aVar;
        Object obj = aVar2.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.e eVar2 = new gdd.e();
            b bVar = new b(f, myVar, eVar2, null);
            aVar2.a = eVar2;
            aVar2.c = 1;
            if (h9e.scroll$default(h9eVar, null, bVar, aVar2, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (gdd.e) aVar2.a;
            opd.throwOnFailure(obj);
        }
        return fb1.boxFloat(eVar.a);
    }

    public static /* synthetic */ Object animateScrollBy$default(h9e h9eVar, float f, my myVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            myVar = ny.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return animateScrollBy(h9eVar, f, myVar, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @k1b
    public static final Object scrollBy(@dza h9e h9eVar, float f, @dza uy2<? super Float> uy2Var) {
        c cVar;
        gdd.e eVar;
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
        c cVar2 = cVar;
        Object obj = cVar2.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.e eVar2 = new gdd.e();
            d dVar = new d(eVar2, f, null);
            cVar2.a = eVar2;
            cVar2.c = 1;
            if (h9e.scroll$default(h9eVar, null, dVar, cVar2, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (gdd.e) cVar2.a;
            opd.throwOnFailure(obj);
        }
        return fb1.boxFloat(eVar.a);
    }

    @k1b
    public static final Object stopScroll(@dza h9e h9eVar, @dza tqa tqaVar, @dza uy2<? super u1h> uy2Var) {
        Object objScroll = h9eVar.scroll(tqaVar, new e(null), uy2Var);
        return objScroll == w08.getCOROUTINE_SUSPENDED() ? objScroll : u1h.a;
    }

    public static /* synthetic */ Object stopScroll$default(h9e h9eVar, tqa tqaVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return stopScroll(h9eVar, tqaVar, uy2Var);
    }
}
