package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class uo3 implements ho7 {

    @dza
    public static final uo3 a = new uo3();

    public static final class a extends e.d implements th4 {

        @dza
        public final ww7 X;
        public boolean Y;
        public boolean Z;
        public boolean g1;

        /* JADX INFO: renamed from: uo3$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0716a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;

            /* JADX INFO: renamed from: uo3$a$a$a, reason: collision with other inner class name */
            public static final class C0717a<T> implements dv5 {
                public final /* synthetic */ gdd.f a;
                public final /* synthetic */ gdd.f b;
                public final /* synthetic */ gdd.f c;
                public final /* synthetic */ a d;

                public C0717a(gdd.f fVar, gdd.f fVar2, gdd.f fVar3, a aVar) {
                    this.a = fVar;
                    this.b = fVar2;
                    this.c = fVar3;
                    this.d = aVar;
                }

                @Override // defpackage.dv5
                public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                    return emit((vw7) obj, (uy2<? super u1h>) uy2Var);
                }

                @k1b
                public final Object emit(@dza vw7 vw7Var, @dza uy2<? super u1h> uy2Var) {
                    boolean z = true;
                    if (vw7Var instanceof xsc.b) {
                        this.a.a++;
                    } else if (vw7Var instanceof xsc.c) {
                        this.a.a--;
                    } else if (vw7Var instanceof xsc.a) {
                        this.a.a--;
                    } else if (vw7Var instanceof g97.a) {
                        this.b.a++;
                    } else if (vw7Var instanceof g97.b) {
                        this.b.a--;
                    } else if (vw7Var instanceof za6.a) {
                        this.c.a++;
                    } else if (vw7Var instanceof za6.b) {
                        this.c.a--;
                    }
                    boolean z2 = false;
                    boolean z3 = this.a.a > 0;
                    boolean z4 = this.b.a > 0;
                    boolean z5 = this.c.a > 0;
                    if (this.d.Y != z3) {
                        this.d.Y = z3;
                        z2 = true;
                    }
                    if (this.d.Z != z4) {
                        this.d.Z = z4;
                        z2 = true;
                    }
                    if (this.d.g1 != z5) {
                        this.d.g1 = z5;
                    } else {
                        z = z2;
                    }
                    if (z) {
                        uh4.invalidateDraw(this.d);
                    }
                    return u1h.a;
                }
            }

            public C0716a(uy2<? super C0716a> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return a.this.new C0716a(uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0716a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    gdd.f fVar = new gdd.f();
                    gdd.f fVar2 = new gdd.f();
                    gdd.f fVar3 = new gdd.f();
                    iu5<vw7> interactions = a.this.X.getInteractions();
                    C0717a c0717a = new C0717a(fVar, fVar2, fVar3, a.this);
                    this.a = 1;
                    if (interactions.collect(c0717a, this) == coroutine_suspended) {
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

        public a(@dza ww7 ww7Var) {
            this.X = ww7Var;
        }

        @Override // defpackage.th4
        public void draw(@dza lv2 lv2Var) {
            lv2Var.drawContent();
            if (this.Y) {
                wh4.m5070drawRectnJ9OG0$default(lv2Var, e92.m1583copywmQWz5c$default(e92.b.m1610getBlack0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, lv2Var.mo4389getSizeNHjbRc(), 0.0f, null, null, 0, 122, null);
            } else if (this.Z || this.g1) {
                wh4.m5070drawRectnJ9OG0$default(lv2Var, e92.m1583copywmQWz5c$default(e92.b.m1610getBlack0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, lv2Var.mo4389getSizeNHjbRc(), 0.0f, null, null, 0, 122, null);
            }
        }

        @Override // androidx.compose.ui.e.d
        public void onAttach() {
            of1.launch$default(getCoroutineScope(), null, null, new C0716a(null), 3, null);
        }
    }

    private uo3() {
    }

    @Override // defpackage.ho7
    @dza
    public ww3 create(@dza ww7 ww7Var) {
        return new a(ww7Var);
    }

    @Override // defpackage.ho7
    public boolean equals(@k1b Object obj) {
        return obj == this;
    }

    @Override // defpackage.ho7
    public int hashCode() {
        return -1;
    }
}
