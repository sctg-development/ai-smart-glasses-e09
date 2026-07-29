package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.b3b;
import defpackage.bo;
import defpackage.co;
import defpackage.df9;
import defpackage.dm6;
import defpackage.dtb;
import defpackage.dv5;
import defpackage.dza;
import defpackage.en6;
import defpackage.eo;
import defpackage.fb1;
import defpackage.fh4;
import defpackage.gdd;
import defpackage.gh4;
import defpackage.gm6;
import defpackage.ij3;
import defpackage.iu5;
import defpackage.j7f;
import defpackage.k1b;
import defpackage.kj3;
import defpackage.ly;
import defpackage.npa;
import defpackage.of1;
import defpackage.okc;
import defpackage.opd;
import defpackage.oy;
import defpackage.p9f;
import defpackage.py;
import defpackage.r13;
import defpackage.s13;
import defpackage.s68;
import defpackage.si3;
import defpackage.sy;
import defpackage.u1h;
import defpackage.u55;
import defpackage.uy2;
import defpackage.v13;
import defpackage.voa;
import defpackage.vrf;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xqb;
import defpackage.xy2;
import defpackage.y6d;
import defpackage.yrf;
import defpackage.zn;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n+ 2 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1225:1\n1221#1,4:1226\n428#2,3:1230\n373#2,6:1233\n383#2,3:1240\n386#2,2:1244\n431#2,2:1246\n389#2,6:1248\n433#2:1254\n428#2,3:1255\n373#2,6:1258\n383#2,3:1265\n386#2,2:1269\n431#2,2:1271\n389#2,6:1273\n433#2:1279\n1810#3:1239\n1672#3:1243\n1810#3:1264\n1672#3:1268\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n996#1:1226,4\n1200#1:1230,3\n1200#1:1233,6\n1200#1:1240,3\n1200#1:1244,2\n1200#1:1246,2\n1200#1:1248,6\n1200#1:1254\n1211#1:1255,3\n1211#1:1258,6\n1211#1:1265,3\n1211#1:1269,2\n1211#1:1271,2\n1211#1:1273,6\n1211#1:1279\n1200#1:1239\n1200#1:1243\n1211#1:1264\n1211#1:1268\n*E\n"})
public final class a {

    @dza
    public static final gm6<okc, Boolean> a = C0046a.a;
    public static final boolean b = false;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$a, reason: collision with other inner class name */
    public static final class C0046a extends ah8 implements gm6<okc, Boolean> {
        public static final C0046a a = new C0046a();

        public C0046a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza okc okcVar) {
            return Boolean.TRUE;
        }
    }

    public static final class b extends ah8 implements wm6<Float, Float, u1h> {
        public final /* synthetic */ co a;
        public final /* synthetic */ gdd.e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(co coVar, gdd.e eVar) {
            super(2);
            this.a = coVar;
            this.b = eVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return u1h.a;
        }

        public final void invoke(float f, float f2) {
            this.a.dragTo(f, f2);
            this.b.a = f;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", i = {}, l = {zn.b0}, m = "invokeSuspend", n = {}, s = {})
    public static final class c<T> extends yrf implements en6<co, fh4<T>, T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ eo<T> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(eo<T> eoVar, uy2<? super c> uy2Var) {
            super(4, uy2Var);
            this.e = eoVar;
        }

        @Override // defpackage.en6
        @k1b
        public final Object invoke(@dza co coVar, @dza fh4<T> fh4Var, T t, @k1b uy2<? super u1h> uy2Var) {
            c cVar = new c(this.e, uy2Var);
            cVar.b = coVar;
            cVar.c = fh4Var;
            cVar.d = t;
            return cVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                co coVar = (co) this.b;
                fh4 fh4Var = (fh4) this.c;
                Object obj2 = this.d;
                eo<T> eoVar = this.e;
                float lastVelocity = eoVar.getLastVelocity();
                this.b = null;
                this.c = null;
                this.a = 1;
                if (a.animateTo(eoVar, lastVelocity, coVar, fh4Var, obj2, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {0, 0}, l = {1049}, m = "animateToWithDecay", n = {"remainingVelocity", "velocity"}, s = {"L$0", "F$0"})
    public static final class d<T> extends xy2 {
        public float a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return a.animateToWithDecay(null, null, 0.0f, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n+ 2 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1#1,1225:1\n1221#2,4:1226\n1221#2,4:1230\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n*L\n1064#1:1226,4\n1075#1:1230,4\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", i = {}, l = {1059, 1077, 1092}, m = "invokeSuspend", n = {}, s = {})
    public static final class e<T> extends yrf implements en6<co, fh4<T>, T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ eo<T> e;
        public final /* synthetic */ float f;
        public final /* synthetic */ gdd.e m;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$e$a, reason: collision with other inner class name */
        public static final class C0047a extends ah8 implements gm6<ly<Float, sy>, u1h> {
            public final /* synthetic */ float a;
            public final /* synthetic */ co b;
            public final /* synthetic */ gdd.e c;
            public final /* synthetic */ gdd.e d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0047a(float f, co coVar, gdd.e eVar, gdd.e eVar2) {
                super(1);
                this.a = f;
                this.b = coVar;
                this.c = eVar;
                this.d = eVar2;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<Float, sy> lyVar) {
                if (Math.abs(lyVar.getValue().floatValue()) < Math.abs(this.a)) {
                    this.b.dragTo(lyVar.getValue().floatValue(), lyVar.getVelocity().floatValue());
                    this.c.a = lyVar.getVelocity().floatValue();
                    this.d.a = lyVar.getValue().floatValue();
                } else {
                    float fCoerceToTarget = a.coerceToTarget(lyVar.getValue().floatValue(), this.a);
                    this.b.dragTo(fCoerceToTarget, lyVar.getVelocity().floatValue());
                    this.c.a = Float.isNaN(lyVar.getVelocity().floatValue()) ? 0.0f : lyVar.getVelocity().floatValue();
                    this.d.a = fCoerceToTarget;
                    lyVar.cancelAnimation();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(eo<T> eoVar, float f, gdd.e eVar, uy2<? super e> uy2Var) {
            super(4, uy2Var);
            this.e = eoVar;
            this.f = f;
            this.m = eVar;
        }

        @Override // defpackage.en6
        @k1b
        public final Object invoke(@dza co coVar, @dza fh4<T> fh4Var, T t, @k1b uy2<? super u1h> uy2Var) {
            e eVar = new e(this.e, this.f, this.m, uy2Var);
            eVar.b = coVar;
            eVar.c = fh4Var;
            eVar.d = t;
            return eVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                co coVar = (co) this.b;
                fh4 fh4Var = (fh4) this.c;
                Object obj2 = this.d;
                float fPositionOf = fh4Var.positionOf(obj2);
                if (!Float.isNaN(fPositionOf)) {
                    gdd.e eVar = new gdd.e();
                    float offset = Float.isNaN(this.e.getOffset()) ? 0.0f : this.e.getOffset();
                    eVar.a = offset;
                    if (offset != fPositionOf) {
                        float f = this.f;
                        if ((fPositionOf - offset) * f < 0.0f || f == 0.0f) {
                            eo<T> eoVar = this.e;
                            this.b = null;
                            this.c = null;
                            this.a = 1;
                            if (a.animateTo(eoVar, f, coVar, fh4Var, obj2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.m.a = 0.0f;
                        } else {
                            float fCalculateTargetValue = kj3.calculateTargetValue(this.e.getDecayAnimationSpec(), eVar.a, this.f);
                            float f2 = this.f;
                            if (f2 <= 0.0f ? fCalculateTargetValue > fPositionOf : fCalculateTargetValue < fPositionOf) {
                                eo<T> eoVar2 = this.e;
                                this.b = null;
                                this.c = null;
                                this.a = 3;
                                if (a.animateTo(eoVar2, f2, coVar, fh4Var, obj2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.m.a = 0.0f;
                            } else {
                                oy oyVarAnimationState$default = py.AnimationState$default(eVar.a, f2, 0L, 0L, false, 28, null);
                                ij3<Float> decayAnimationSpec = this.e.getDecayAnimationSpec();
                                C0047a c0047a = new C0047a(fPositionOf, coVar, this.m, eVar);
                                this.b = null;
                                this.c = null;
                                this.a = 2;
                                if (vrf.animateDecay$default(oyVarAnimationState$default, decayAnimationSpec, false, c0047a, this, 2, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                    }
                }
            } else if (i == 1) {
                opd.throwOnFailure(obj);
                this.m.a = 0.0f;
            } else if (i == 2) {
                opd.throwOnFailure(obj);
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                this.m.a = 0.0f;
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {1116}, m = "restartable", n = {}, s = {})
    public static final class f<I> extends xy2 {
        public /* synthetic */ Object a;
        public int b;

        public f(uy2<? super f> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return a.restartable(null, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {1119}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ dm6<I> c;
        public final /* synthetic */ wm6<I, uy2<? super u1h>, Object> d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a, reason: collision with other inner class name */
        public static final class C0048a<T> implements dv5 {
            public final /* synthetic */ gdd.h<s68> a;
            public final /* synthetic */ r13 b;
            public final /* synthetic */ wm6<I, uy2<? super u1h>, Object> c;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {1125}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0049a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wm6<I, uy2<? super u1h>, Object> b;
                public final /* synthetic */ I c;
                public final /* synthetic */ r13 d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0049a(wm6<? super I, ? super uy2<? super u1h>, ? extends Object> wm6Var, I i, r13 r13Var, uy2<? super C0049a> uy2Var) {
                    super(2, uy2Var);
                    this.b = wm6Var;
                    this.c = i;
                    this.d = r13Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0049a(this.b, this.c, this.d, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0049a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        wm6<I, uy2<? super u1h>, Object> wm6Var = this.b;
                        I i2 = this.c;
                        this.a = 1;
                        if (wm6Var.invoke(i2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    s13.cancel(this.d, new bo());
                    return u1h.a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a$b */
            @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0, 0}, l = {1122}, m = "emit", n = {"this", "latestInputs"}, s = {"L$0", "L$1"})
            public static final class b extends xy2 {
                public Object a;
                public Object b;
                public Object c;
                public /* synthetic */ Object d;
                public final /* synthetic */ C0048a<T> e;
                public int f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C0048a<? super T> c0048a, uy2<? super b> uy2Var) {
                    super(uy2Var);
                    this.e = c0048a;
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    this.d = obj;
                    this.f |= Integer.MIN_VALUE;
                    return this.e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0048a(gdd.h<s68> hVar, r13 r13Var, wm6<? super I, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
                this.a = hVar;
                this.b = r13Var;
                this.c = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            @k1b
            public final Object emit(I i, @dza uy2<? super u1h> uy2Var) {
                b bVar;
                C0048a<T> c0048a;
                Object obj;
                if (uy2Var instanceof b) {
                    bVar = (b) uy2Var;
                    int i2 = bVar.f;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        bVar.f = i2 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, uy2Var);
                    }
                } else {
                    bVar = new b(this, uy2Var);
                }
                Object obj2 = bVar.d;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i3 = bVar.f;
                if (i3 == 0) {
                    opd.throwOnFailure(obj2);
                    s68 s68Var = this.a.a;
                    if (s68Var != null) {
                        s68Var.cancel((CancellationException) new bo());
                        bVar.a = this;
                        bVar.b = i;
                        bVar.c = s68Var;
                        bVar.f = 1;
                        if (s68Var.join(bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c0048a = this;
                    obj = i;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.b;
                    c0048a = (C0048a) bVar.a;
                    opd.throwOnFailure(obj2);
                    obj = obj3;
                }
                gdd.h<s68> hVar = c0048a.a;
                r13 r13Var = c0048a.b;
                hVar.a = (T) of1.launch$default(r13Var, null, v13.UNDISPATCHED, new C0049a(c0048a.c, obj, r13Var, null), 1, null);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(dm6<? extends I> dm6Var, wm6<? super I, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super g> uy2Var) {
            super(2, uy2Var);
            this.c = dm6Var;
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            g gVar = new g(this.c, this.d, uy2Var);
            gVar.b = obj;
            return gVar;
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
                r13 r13Var = (r13) this.b;
                gdd.h hVar = new gdd.h();
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(this.c);
                C0048a c0048a = new C0048a(hVar, r13Var, this.d);
                this.a = 1;
                if (iu5VarSnapshotFlow.collect(c0048a, this) == coroutine_suspended) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h<T> extends yrf implements en6<co, fh4<T>, T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public /* synthetic */ Object d;

        public h(uy2<? super h> uy2Var) {
            super(4, uy2Var);
        }

        @Override // defpackage.en6
        @k1b
        public final Object invoke(@dza co coVar, @dza fh4<T> fh4Var, T t, @k1b uy2<? super u1h> uy2Var) {
            h hVar = new h(uy2Var);
            hVar.b = coVar;
            hVar.c = fh4Var;
            hVar.d = t;
            return hVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            co coVar = (co) this.b;
            float fPositionOf = ((fh4) this.c).positionOf(this.d);
            if (!Float.isNaN(fPositionOf)) {
                co.dragTo$default(coVar, fPositionOf, 0.0f, 2, null);
            }
            return u1h.a;
        }
    }

    @dza
    @u55
    public static final <T> fh4<T> DraggableAnchors(@dza gm6<? super gh4<T>, u1h> gm6Var) {
        gh4 gh4Var = new gh4();
        gm6Var.invoke(gh4Var);
        return new df9(gh4Var.getAnchors$foundation_release());
    }

    @dza
    @u55
    public static final <T> androidx.compose.ui.e anchoredDraggable(@dza androidx.compose.ui.e eVar, @dza eo<T> eoVar, boolean z, @dza xqb xqbVar, boolean z2, @k1b voa voaVar, @k1b dtb dtbVar, boolean z3) {
        return eVar.then(new AnchoredDraggableElement(eoVar, xqbVar, z2, Boolean.valueOf(z), voaVar, z3, dtbVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object animateTo(eo<T> eoVar, float f2, co coVar, fh4<T> fh4Var, T t, uy2<? super u1h> uy2Var) {
        Object objAnimate;
        float fPositionOf = fh4Var.positionOf(t);
        gdd.e eVar = new gdd.e();
        eVar.a = Float.isNaN(eoVar.getOffset()) ? 0.0f : eoVar.getOffset();
        if (!Float.isNaN(fPositionOf)) {
            float f3 = eVar.a;
            if (f3 != fPositionOf && (objAnimate = vrf.animate(f3, fPositionOf, f2, eoVar.getSnapAnimationSpec(), new b(coVar, eVar), uy2Var)) == w08.getCOROUTINE_SUSPENDED()) {
                return objAnimate;
            }
        }
        return u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @u55
    @k1b
    public static final <T> Object animateToWithDecay(@dza eo<T> eoVar, T t, float f2, @dza uy2<? super Float> uy2Var) {
        d dVar;
        gdd.e eVar;
        if (uy2Var instanceof d) {
            dVar = (d) uy2Var;
            int i = dVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.d = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(uy2Var);
            }
        } else {
            dVar = new d(uy2Var);
        }
        d dVar2 = dVar;
        Object obj = dVar2.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = dVar2.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.e eVar2 = new gdd.e();
            eVar2.a = f2;
            e eVar3 = new e(eoVar, f2, eVar2, null);
            dVar2.b = eVar2;
            dVar2.a = f2;
            dVar2.d = 1;
            if (eo.anchoredDrag$default(eoVar, t, null, eVar3, dVar2, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f2 = dVar2.a;
            eVar = (gdd.e) dVar2.b;
            opd.throwOnFailure(obj);
        }
        return fb1.boxFloat(f2 - eVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float coerceToTarget(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return f3 > 0.0f ? y6d.coerceAtMost(f2, f3) : y6d.coerceAtLeast(f2, f3);
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> df9<T> emptyDraggableAnchors() {
        return new df9<>(new npa(0, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[DONT_INVERT, PHI: r2
      0x004c: PHI (r2v3 float) = (r2v2 float), (r2v4 float) binds: [B:10:0x0025, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[LOOP:0: B:9:0x0017->B:21:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[EDGE_INSN: B:24:0x0051->B:22:0x0051 BREAK  A[LOOP:0: B:9:0x0017->B:21:0x004e], SYNTHETIC] */
    public static final <K> float maxValueOrNaN(b3b<K> b3bVar) {
        if (b3bVar.getSize() == 1) {
            return Float.NaN;
        }
        float[] fArr = b3bVar.c;
        long[] jArr = b3bVar.a;
        int length = jArr.length - 2;
        float f2 = Float.NEGATIVE_INFINITY;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            float f3 = fArr[(i << 3) + i3];
                            if (f3 >= f2) {
                                f2 = f3;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[DONT_INVERT, PHI: r2
      0x004c: PHI (r2v3 float) = (r2v2 float), (r2v4 float) binds: [B:10:0x0025, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[LOOP:0: B:9:0x0017->B:21:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[EDGE_INSN: B:24:0x0051->B:22:0x0051 BREAK  A[LOOP:0: B:9:0x0017->B:21:0x004e], SYNTHETIC] */
    public static final <K> float minValueOrNaN(b3b<K> b3bVar) {
        if (b3bVar.getSize() == 1) {
            return Float.NaN;
        }
        float[] fArr = b3bVar.c;
        long[] jArr = b3bVar.a;
        int length = jArr.length - 2;
        float f2 = Float.POSITIVE_INFINITY;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            float f3 = fArr[(i << 3) + i3];
                            if (f3 <= f2) {
                                f2 = f3;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object restartable(dm6<? extends I> dm6Var, wm6<? super I, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super u1h> uy2Var) {
        f fVar;
        if (uy2Var instanceof f) {
            fVar = (f) uy2Var;
            int i = fVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.b = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(uy2Var);
            }
        } else {
            fVar = new f(uy2Var);
        }
        Object obj = fVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = fVar.b;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                g gVar = new g(dm6Var, wm6Var, null);
                fVar.b = 1;
                if (s13.coroutineScope(gVar, fVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
        } catch (bo unused) {
        }
        return u1h.a;
    }

    @u55
    @k1b
    public static final <T> Object snapTo(@dza eo<T> eoVar, T t, @dza uy2<? super u1h> uy2Var) {
        Object objAnchoredDrag$default = eo.anchoredDrag$default(eoVar, t, null, new h(null), uy2Var, 2, null);
        return objAnchoredDrag$default == w08.getCOROUTINE_SUSPENDED() ? objAnchoredDrag$default : u1h.a;
    }

    public static /* synthetic */ androidx.compose.ui.e anchoredDraggable$default(androidx.compose.ui.e eVar, eo eoVar, xqb xqbVar, boolean z, voa voaVar, dtb dtbVar, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        voa voaVar2 = (i & 8) != 0 ? null : voaVar;
        dtb dtbVar2 = (i & 16) != 0 ? null : dtbVar;
        if ((i & 32) != 0) {
            z2 = eoVar.isAnimationRunning();
        }
        return anchoredDraggable(eVar, eoVar, xqbVar, z3, voaVar2, dtbVar2, z2);
    }

    @dza
    @u55
    public static final <T> androidx.compose.ui.e anchoredDraggable(@dza androidx.compose.ui.e eVar, @dza eo<T> eoVar, @dza xqb xqbVar, boolean z, @k1b voa voaVar, @k1b dtb dtbVar, boolean z2) {
        return eVar.then(new AnchoredDraggableElement(eoVar, xqbVar, z, null, voaVar, z2, dtbVar));
    }

    @u55
    @k1b
    public static final <T> Object animateTo(@dza eo<T> eoVar, T t, @dza uy2<? super u1h> uy2Var) {
        Object objAnchoredDrag$default = eo.anchoredDrag$default(eoVar, t, null, new c(eoVar, null), uy2Var, 2, null);
        return objAnchoredDrag$default == w08.getCOROUTINE_SUSPENDED() ? objAnchoredDrag$default : u1h.a;
    }
}
