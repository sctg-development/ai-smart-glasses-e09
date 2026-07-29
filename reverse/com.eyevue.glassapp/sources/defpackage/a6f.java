package defpackage;

import androidx.compose.foundation.gestures.g;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior\n+ 2 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n503#2,4:508\n503#2,4:512\n503#2,4:516\n503#2,4:520\n1#3:524\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior\n*L\n112#1:508,4\n203#1:512,4\n206#1:516,4\n226#1:520,4\n*E\n"})
@qz3(message = "Please use the snapFlingBehavior function", replaceWith = @bkd(expression = "androidx.compose.foundation.gestures.snapping.snapFlingBehavior", imports = {}))
@ddf(parameters = 1)
@u55
public final class a6f implements lyf {
    public static final int e = 0;

    @dza
    public final c6f a;

    @dza
    public final ij3<Float> b;

    @dza
    public final my<Float> c;

    @dza
    public aja d = g.getDefaultScrollMotionDurationScale();

    @si3(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0}, l = {123}, m = "fling", n = {"onRemainingScrollOffsetUpdate"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return a6f.this.fling(null, 0.0f, null, this);
        }
    }

    @p9f({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior$fling$result$1\n+ 2 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n1#1,507:1\n503#2,4:508\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior$fling$result$1\n*L\n159#1:508,4\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {142, 161}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"})
    public static final class b extends yrf implements wm6<r13, uy2<? super jy<Float, sy>>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ float d;
        public final /* synthetic */ gm6<Float, u1h> e;
        public final /* synthetic */ c9e f;

        public static final class a extends ah8 implements gm6<Float, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ gm6<Float, u1h> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(gdd.e eVar, gm6<? super Float, u1h> gm6Var) {
                super(1);
                this.a = eVar;
                this.b = gm6Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Float f) {
                invoke(f.floatValue());
                return u1h.a;
            }

            public final void invoke(float f) {
                gdd.e eVar = this.a;
                float f2 = eVar.a - f;
                eVar.a = f2;
                this.b.invoke(Float.valueOf(f2));
            }
        }

        /* JADX INFO: renamed from: a6f$b$b, reason: collision with other inner class name */
        public static final class C0003b extends ah8 implements gm6<Float, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ gm6<Float, u1h> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0003b(gdd.e eVar, gm6<? super Float, u1h> gm6Var) {
                super(1);
                this.a = eVar;
                this.b = gm6Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Float f) {
                invoke(f.floatValue());
                return u1h.a;
            }

            public final void invoke(float f) {
                gdd.e eVar = this.a;
                float f2 = eVar.a - f;
                eVar.a = f2;
                this.b.invoke(Float.valueOf(f2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f, gm6<? super Float, u1h> gm6Var, c9e c9eVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.d = f;
            this.e = gm6Var;
            this.f = c9eVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return a6f.this.new b(this.d, this.e, this.f, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super jy<Float, sy>> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            gdd.e eVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    eVar = (gdd.e) this.a;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
            }
            opd.throwOnFailure(obj);
            float fCalculateApproachOffset = a6f.this.a.calculateApproachOffset(this.d, kj3.calculateTargetValue(a6f.this.b, 0.0f, this.d));
            if (Float.isNaN(fCalculateApproachOffset)) {
                throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            eVar = new gdd.e();
            float fAbs = Math.abs(fCalculateApproachOffset) * Math.signum(this.d);
            eVar.a = fAbs;
            this.e.invoke(fb1.boxFloat(fAbs));
            a6f a6fVar = a6f.this;
            c9e c9eVar = this.f;
            float f = eVar.a;
            float f2 = this.d;
            C0003b c0003b = new C0003b(eVar, this.e);
            this.a = eVar;
            this.b = 1;
            obj = a6fVar.tryApproach(c9eVar, f, f2, c0003b, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            oy oyVar = (oy) obj;
            float fCalculateSnapOffset = a6f.this.a.calculateSnapOffset(((Number) oyVar.getVelocity()).floatValue());
            if (Float.isNaN(fCalculateSnapOffset)) {
                throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
            }
            eVar.a = fCalculateSnapOffset;
            c9e c9eVar2 = this.f;
            oy oyVarCopy$default = py.copy$default(oyVar, 0.0f, 0.0f, 0L, 0L, false, 30, (Object) null);
            my myVar = a6f.this.c;
            a aVar = new a(eVar, this.e);
            this.a = null;
            this.b = 2;
            obj = b6f.animateWithTarget(c9eVar2, fCalculateSnapOffset, fCalculateSnapOffset, oyVarCopy$default, myVar, aVar, this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {BuiltinOperator.RANK}, m = "performFling", n = {}, s = {})
    public static final class c extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return a6f.this.performFling(null, 0.0f, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {uq9.q2}, m = "tryApproach", n = {}, s = {})
    public static final class d extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return a6f.this.tryApproach(null, 0.0f, 0.0f, null, this);
        }
    }

    public a6f(@dza c6f c6fVar, @dza ij3<Float> ij3Var, @dza my<Float> myVar) {
        this.a = c6fVar;
        this.b = ij3Var;
        this.c = myVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fling(c9e c9eVar, float f, gm6<? super Float, u1h> gm6Var, uy2<? super jy<Float, sy>> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objWithContext = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(objWithContext);
            aja ajaVar = this.d;
            b bVar = new b(f, gm6Var, c9eVar, null);
            aVar.a = gm6Var;
            aVar.d = 1;
            objWithContext = mf1.withContext(ajaVar, bVar, aVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gm6Var = (gm6) aVar.a;
            opd.throwOnFailure(objWithContext);
        }
        jy jyVar = (jy) objWithContext;
        gm6Var.invoke(fb1.boxFloat(0.0f));
        return jyVar;
    }

    private final boolean isDecayApproachPossible(float f, float f2) {
        return Math.abs(kj3.calculateTargetValue(this.b, 0.0f, f2)) >= Math.abs(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object runApproach(c9e c9eVar, float f, float f2, gm6<? super Float, u1h> gm6Var, uy2<? super jy<Float, sy>> uy2Var) {
        return b6f.approach(c9eVar, f, f2, isDecayApproachPossible(f, f2) ? new lj3(this.b) : new qxf(this.c), gm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object tryApproach(c9e c9eVar, float f, float f2, gm6<? super Float, u1h> gm6Var, uy2<? super oy<Float, sy>> uy2Var) {
        d dVar;
        if (uy2Var instanceof d) {
            dVar = (d) uy2Var;
            int i = dVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.c = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(uy2Var);
            }
        } else {
            dVar = new d(uy2Var);
        }
        d dVar2 = dVar;
        Object objRunApproach = dVar2.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = dVar2.c;
        if (i2 == 0) {
            opd.throwOnFailure(objRunApproach);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return py.AnimationState$default(f, f2, 0L, 0L, false, 28, null);
            }
            dVar2.c = 1;
            objRunApproach = runApproach(c9eVar, f, f2, gm6Var, dVar2);
            if (objRunApproach == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objRunApproach);
        }
        return ((jy) objRunApproach).getCurrentAnimationState();
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof a6f)) {
            return false;
        }
        a6f a6fVar = (a6f) obj;
        return t08.areEqual(a6fVar.c, this.c) && t08.areEqual(a6fVar.b, this.b) && t08.areEqual(a6fVar.a, this.a);
    }

    @dza
    public final aja getMotionScaleDuration$foundation_release() {
        return this.d;
    }

    public int hashCode() {
        return (((this.c.hashCode() * 31) + this.b.hashCode()) * 31) + this.a.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.lyf
    @k1b
    public Object performFling(@dza c9e c9eVar, float f, @dza gm6<? super Float, u1h> gm6Var, @dza uy2<? super Float> uy2Var) {
        c cVar;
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
        Object objFling = cVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(objFling);
            cVar.c = 1;
            objFling = fling(c9eVar, f, gm6Var, cVar);
            if (objFling == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objFling);
        }
        jy jyVar = (jy) objFling;
        return fb1.boxFloat(((Number) jyVar.component1()).floatValue() != 0.0f ? ((Number) jyVar.component2().getVelocity()).floatValue() : 0.0f);
    }

    public final void setMotionScaleDuration$foundation_release(@dza aja ajaVar) {
        this.d = ajaVar;
    }
}
