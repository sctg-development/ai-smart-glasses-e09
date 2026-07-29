package androidx.compose.foundation.lazy.layout;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dl5;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ex6;
import defpackage.fb1;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.gx6;
import defpackage.hu7;
import defpackage.ibh;
import defpackage.jqa;
import defpackage.k1b;
import defpackage.l17;
import defpackage.ns5;
import defpackage.o7f;
import defpackage.of1;
import defpackage.oo3;
import defpackage.opd;
import defpackage.p9f;
import defpackage.pcf;
import defpackage.qw;
import defpackage.r13;
import defpackage.rb2;
import defpackage.si3;
import defpackage.sy;
import defpackage.ty;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.wm8;
import defpackage.yrf;
import java.util.concurrent.CancellationException;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n81#2:305\n107#2,2:306\n81#2:308\n107#2,2:309\n81#2:311\n107#2,2:312\n81#2:314\n107#2,2:315\n81#2:317\n107#2,2:318\n1#3:320\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n56#1:305\n56#1:306,2\n62#1:308\n62#1:309,2\n68#1:311\n68#1:312,2\n74#1:314\n74#1:315,2\n106#1:317\n106#1:318,2\n*E\n"})
public final class a {

    @dza
    public static final b s = new b(null);
    public static final int t = 8;
    public static final long u = hu7.IntOffset(Integer.MAX_VALUE, Integer.MAX_VALUE);

    @dza
    public final r13 a;

    @k1b
    public final ex6 b;

    @dza
    public final dm6<u1h> c;

    @k1b
    public dl5<Float> d;

    @k1b
    public dl5<gu7> e;

    @k1b
    public dl5<Float> f;
    public boolean g;

    @dza
    public final jqa h;

    @dza
    public final jqa i;

    @dza
    public final jqa j;

    @dza
    public final jqa k;
    public long l;
    public long m;

    @k1b
    public gx6 n;

    @dza
    public final qw<gu7, ty> o;

    @dza
    public final qw<Float, sy> p;

    @dza
    public final jqa q;
    public long r;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a$a, reason: collision with other inner class name */
    public static final class C0085a extends ah8 implements dm6<u1h> {
        public static final C0085a a = new C0085a();

        public C0085a() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getNotInitialized-nOcc-ac, reason: not valid java name */
        public final long m445getNotInitializednOccac() {
            return a.u;
        }

        private b() {
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {l17.r}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new c(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                qw qwVar = a.this.p;
                Float fBoxFloat = fb1.boxFloat(1.0f);
                this.a = 1;
                if (qwVar.snapTo(fBoxFloat, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {rb2.s, 197}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ a c;
        public final /* synthetic */ dl5<Float> d;
        public final /* synthetic */ gx6 e;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a$d$a, reason: collision with other inner class name */
        public static final class C0086a extends ah8 implements gm6<qw<Float, sy>, u1h> {
            public final /* synthetic */ gx6 a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0086a(gx6 gx6Var, a aVar) {
                super(1);
                this.a = gx6Var;
                this.b = aVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(qw<Float, sy> qwVar) {
                invoke2(qwVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza qw<Float, sy> qwVar) {
                this.a.setAlpha(qwVar.getValue().floatValue());
                this.b.c.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, a aVar, dl5<Float> dl5Var, gx6 gx6Var, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.b = z;
            this.c = aVar;
            this.d = dl5Var;
            this.e = gx6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new d(this.b, this.c, this.d, this.e, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    this.c.setAppearanceAnimationInProgress(false);
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                if (this.b) {
                    qw qwVar = this.c.p;
                    Float fBoxFloat = fb1.boxFloat(0.0f);
                    this.a = 1;
                    if (qwVar.snapTo(fBoxFloat, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                qw qwVar2 = this.c.p;
                Float fBoxFloat2 = fb1.boxFloat(1.0f);
                dl5<Float> dl5Var = this.d;
                C0086a c0086a = new C0086a(this.e, this.c);
                this.a = 2;
                if (qw.animateTo$default(qwVar2, fBoxFloat2, dl5Var, null, c0086a, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.c.setAppearanceAnimationInProgress(false);
                return u1h.a;
            } catch (Throwable th) {
                this.c.setAppearanceAnimationInProgress(false);
                throw th;
            }
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ dl5<Float> c;
        public final /* synthetic */ gx6 d;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a$e$a, reason: collision with other inner class name */
        public static final class C0087a extends ah8 implements gm6<qw<Float, sy>, u1h> {
            public final /* synthetic */ gx6 a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0087a(gx6 gx6Var, a aVar) {
                super(1);
                this.a = gx6Var;
                this.b = aVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(qw<Float, sy> qwVar) {
                invoke2(qwVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza qw<Float, sy> qwVar) {
                this.a.setAlpha(qwVar.getValue().floatValue());
                this.b.c.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(dl5<Float> dl5Var, gx6 gx6Var, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.c = dl5Var;
            this.d = gx6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new e(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    qw qwVar = a.this.p;
                    Float fBoxFloat = fb1.boxFloat(0.0f);
                    dl5<Float> dl5Var = this.c;
                    C0087a c0087a = new C0087a(this.d, a.this);
                    this.a = 1;
                    if (qw.animateTo$default(qwVar, fBoxFloat, dl5Var, null, c0087a, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                a.this.setDisappearanceAnimationFinished(true);
                a.this.setDisappearanceAnimationInProgress(false);
                return u1h.a;
            } catch (Throwable th) {
                a.this.setDisappearanceAnimationInProgress(false);
                throw th;
            }
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", i = {0}, l = {151, 158}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
    public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ dl5<gu7> d;
        public final /* synthetic */ long e;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a$f$a, reason: collision with other inner class name */
        public static final class C0088a extends ah8 implements gm6<qw<gu7, ty>, u1h> {
            public final /* synthetic */ a a;
            public final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0088a(a aVar, long j) {
                super(1);
                this.a = aVar;
                this.b = j;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(qw<gu7, ty> qwVar) {
                invoke2(qwVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza qw<gu7, ty> qwVar) {
                this.a.m436setPlacementDeltagyyYBs(gu7.m2082minusqkQi6aY(qwVar.getValue().m2088unboximpl(), this.b));
                this.a.c.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(dl5<gu7> dl5Var, long j, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.d = dl5Var;
            this.e = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new f(this.d, this.e, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[RETURN] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            dl5 dl5Var;
            dl5 dl5Var2;
            dl5 dl5Var3;
            qw qwVar;
            gu7 gu7VarM2070boximpl;
            C0088a c0088a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            try {
                if (i != 0) {
                    if (i == 1) {
                        dl5Var2 = (dl5) this.a;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    a.this.setPlacementAnimationInProgress(false);
                    a.this.g = false;
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                if (a.this.o.isRunning()) {
                    dl5<gu7> dl5Var4 = this.d;
                    dl5Var = dl5Var4 instanceof pcf ? (pcf) dl5Var4 : wm8.a;
                } else {
                    dl5Var = this.d;
                }
                dl5Var2 = dl5Var;
                if (!a.this.o.isRunning()) {
                    qw qwVar2 = a.this.o;
                    gu7 gu7VarM2070boximpl2 = gu7.m2070boximpl(this.e);
                    this.a = dl5Var2;
                    this.b = 1;
                    if (qwVar2.snapTo(gu7VarM2070boximpl2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                dl5Var3 = dl5Var2;
                long jM2082minusqkQi6aY = gu7.m2082minusqkQi6aY(((gu7) a.this.o.getValue()).m2088unboximpl(), this.e);
                qwVar = a.this.o;
                gu7VarM2070boximpl = gu7.m2070boximpl(jM2082minusqkQi6aY);
                c0088a = new C0088a(a.this, jM2082minusqkQi6aY);
                this.a = null;
                this.b = 2;
                if (qw.animateTo$default(qwVar, gu7VarM2070boximpl, dl5Var3, null, c0088a, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                a.this.setPlacementAnimationInProgress(false);
                a.this.g = false;
                return u1h.a;
                a.this.c.invoke();
                dl5Var3 = dl5Var2;
                long jM2082minusqkQi6aY2 = gu7.m2082minusqkQi6aY(((gu7) a.this.o.getValue()).m2088unboximpl(), this.e);
                qwVar = a.this.o;
                gu7VarM2070boximpl = gu7.m2070boximpl(jM2082minusqkQi6aY2);
                c0088a = new C0088a(a.this, jM2082minusqkQi6aY2);
                this.a = null;
                this.b = 2;
                if (qw.animateTo$default(qwVar, gu7VarM2070boximpl, dl5Var3, null, c0088a, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                a.this.setPlacementAnimationInProgress(false);
                a.this.g = false;
            } catch (CancellationException unused) {
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {BuiltinOperator.MATRIX_SET_DIAG}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public g(uy2<? super g> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new g(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                qw qwVar = a.this.o;
                gu7 gu7VarM2070boximpl = gu7.m2070boximpl(gu7.b.m2089getZeronOccac());
                this.a = 1;
                if (qwVar.snapTo(gu7VarM2070boximpl, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            a.this.m436setPlacementDeltagyyYBs(gu7.b.m2089getZeronOccac());
            a.this.setPlacementAnimationInProgress(false);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public h(uy2<? super h> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new h(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                qw qwVar = a.this.o;
                this.a = 1;
                if (qwVar.stop(this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public i(uy2<? super i> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new i(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((i) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                qw qwVar = a.this.p;
                this.a = 1;
                if (qwVar.stop(this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", f = "LazyLayoutItemAnimation.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public j(uy2<? super j> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a.this.new j(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((j) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                qw qwVar = a.this.p;
                this.a = 1;
                if (qwVar.stop(this) == coroutine_suspended) {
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

    public a(@dza r13 r13Var, @k1b ex6 ex6Var, @dza dm6<u1h> dm6Var) {
        this.a = r13Var;
        this.b = ex6Var;
        this.c = dm6Var;
        Boolean bool = Boolean.FALSE;
        this.h = o7f.mutableStateOf$default(bool, null, 2, null);
        this.i = o7f.mutableStateOf$default(bool, null, 2, null);
        this.j = o7f.mutableStateOf$default(bool, null, 2, null);
        this.k = o7f.mutableStateOf$default(bool, null, 2, null);
        long j2 = u;
        this.l = j2;
        gu7.a aVar = gu7.b;
        this.m = aVar.m2089getZeronOccac();
        this.n = ex6Var != null ? ex6Var.createGraphicsLayer() : null;
        this.o = new qw<>(gu7.m2070boximpl(aVar.m2089getZeronOccac()), ibh.getVectorConverter(aVar), null, null, 12, null);
        this.p = new qw<>(Float.valueOf(1.0f), ibh.getVectorConverter(ns5.a), null, null, 12, null);
        this.q = o7f.mutableStateOf$default(gu7.m2070boximpl(aVar.m2089getZeronOccac()), null, 2, null);
        this.r = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAppearanceAnimationInProgress(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDisappearanceAnimationFinished(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDisappearanceAnimationInProgress(boolean z) {
        this.j.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPlacementAnimationInProgress(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPlacementDelta--gyyYBs, reason: not valid java name */
    public final void m436setPlacementDeltagyyYBs(long j2) {
        this.q.setValue(gu7.m2070boximpl(j2));
    }

    public final void animateAppearance() {
        gx6 gx6Var = this.n;
        dl5<Float> dl5Var = this.d;
        if (isAppearanceAnimationInProgress() || dl5Var == null || gx6Var == null) {
            if (isDisappearanceAnimationInProgress()) {
                if (gx6Var != null) {
                    gx6Var.setAlpha(1.0f);
                }
                of1.launch$default(this.a, null, null, new c(null), 3, null);
                return;
            }
            return;
        }
        setAppearanceAnimationInProgress(true);
        boolean zIsDisappearanceAnimationInProgress = isDisappearanceAnimationInProgress();
        boolean z = !zIsDisappearanceAnimationInProgress;
        if (!zIsDisappearanceAnimationInProgress) {
            gx6Var.setAlpha(0.0f);
        }
        of1.launch$default(this.a, null, null, new d(z, this, dl5Var, gx6Var, null), 3, null);
    }

    public final void animateDisappearance() {
        gx6 gx6Var = this.n;
        dl5<Float> dl5Var = this.f;
        if (gx6Var == null || isDisappearanceAnimationInProgress() || dl5Var == null) {
            return;
        }
        setDisappearanceAnimationInProgress(true);
        of1.launch$default(this.a, null, null, new e(dl5Var, gx6Var, null), 3, null);
    }

    /* JADX INFO: renamed from: animatePlacementDelta-ar5cAso, reason: not valid java name */
    public final void m437animatePlacementDeltaar5cAso(long j2, boolean z) {
        dl5<gu7> dl5Var = this.e;
        if (dl5Var == null) {
            return;
        }
        long jM2082minusqkQi6aY = gu7.m2082minusqkQi6aY(m440getPlacementDeltanOccac(), j2);
        m436setPlacementDeltagyyYBs(jM2082minusqkQi6aY);
        setPlacementAnimationInProgress(true);
        this.g = z;
        of1.launch$default(this.a, null, null, new f(dl5Var, jM2082minusqkQi6aY, null), 3, null);
    }

    public final void cancelPlacementAnimation() {
        if (isPlacementAnimationInProgress()) {
            of1.launch$default(this.a, null, null, new g(null), 3, null);
        }
    }

    @k1b
    public final dl5<Float> getFadeInSpec() {
        return this.d;
    }

    @k1b
    public final dl5<Float> getFadeOutSpec() {
        return this.f;
    }

    /* JADX INFO: renamed from: getFinalOffset-nOcc-ac, reason: not valid java name */
    public final long m438getFinalOffsetnOccac() {
        return this.m;
    }

    @k1b
    public final gx6 getLayer() {
        return this.n;
    }

    /* JADX INFO: renamed from: getLookaheadOffset-nOcc-ac, reason: not valid java name */
    public final long m439getLookaheadOffsetnOccac() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPlacementDelta-nOcc-ac, reason: not valid java name */
    public final long m440getPlacementDeltanOccac() {
        return ((gu7) this.q.getValue()).m2088unboximpl();
    }

    @k1b
    public final dl5<gu7> getPlacementSpec() {
        return this.e;
    }

    /* JADX INFO: renamed from: getRawOffset-nOcc-ac, reason: not valid java name */
    public final long m441getRawOffsetnOccac() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isAppearanceAnimationInProgress() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isDisappearanceAnimationFinished() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isDisappearanceAnimationInProgress() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isPlacementAnimationInProgress() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public final boolean isRunningMovingAwayAnimation() {
        return this.g;
    }

    public final void release() {
        ex6 ex6Var;
        if (isPlacementAnimationInProgress()) {
            setPlacementAnimationInProgress(false);
            of1.launch$default(this.a, null, null, new h(null), 3, null);
        }
        if (isAppearanceAnimationInProgress()) {
            setAppearanceAnimationInProgress(false);
            of1.launch$default(this.a, null, null, new i(null), 3, null);
        }
        if (isDisappearanceAnimationInProgress()) {
            setDisappearanceAnimationInProgress(false);
            of1.launch$default(this.a, null, null, new j(null), 3, null);
        }
        this.g = false;
        m436setPlacementDeltagyyYBs(gu7.b.m2089getZeronOccac());
        this.l = u;
        gx6 gx6Var = this.n;
        if (gx6Var != null && (ex6Var = this.b) != null) {
            ex6Var.releaseGraphicsLayer(gx6Var);
        }
        this.n = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public final void setFadeInSpec(@k1b dl5<Float> dl5Var) {
        this.d = dl5Var;
    }

    public final void setFadeOutSpec(@k1b dl5<Float> dl5Var) {
        this.f = dl5Var;
    }

    /* JADX INFO: renamed from: setFinalOffset--gyyYBs, reason: not valid java name */
    public final void m442setFinalOffsetgyyYBs(long j2) {
        this.m = j2;
    }

    /* JADX INFO: renamed from: setLookaheadOffset--gyyYBs, reason: not valid java name */
    public final void m443setLookaheadOffsetgyyYBs(long j2) {
        this.r = j2;
    }

    public final void setPlacementSpec(@k1b dl5<gu7> dl5Var) {
        this.e = dl5Var;
    }

    /* JADX INFO: renamed from: setRawOffset--gyyYBs, reason: not valid java name */
    public final void m444setRawOffsetgyyYBs(long j2) {
        this.l = j2;
    }

    public /* synthetic */ a(r13 r13Var, ex6 ex6Var, dm6 dm6Var, int i2, oo3 oo3Var) {
        this(r13Var, (i2 & 2) != 0 ? null : ex6Var, (i2 & 4) != 0 ? C0085a.a : dm6Var);
    }
}
