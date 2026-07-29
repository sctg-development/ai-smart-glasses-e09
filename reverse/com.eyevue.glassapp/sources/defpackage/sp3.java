package defpackage;

import androidx.compose.foundation.gestures.g;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class sp3 implements cs5 {
    public static final int d = 0;

    @dza
    public ij3<Float> a;

    @dza
    public final aja b;
    public int c;

    @si3(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", i = {0, 0}, l = {893}, m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"})
    public static final class a extends yrf implements wm6<r13, uy2<? super Float>, Object> {
        public Object a;
        public Object b;
        public int c;
        public final /* synthetic */ float d;
        public final /* synthetic */ sp3 e;
        public final /* synthetic */ c9e f;

        /* JADX INFO: renamed from: sp3$a$a, reason: collision with other inner class name */
        public static final class C0653a extends ah8 implements gm6<ly<Float, sy>, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ c9e b;
            public final /* synthetic */ gdd.e c;
            public final /* synthetic */ sp3 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0653a(gdd.e eVar, c9e c9eVar, gdd.e eVar2, sp3 sp3Var) {
                super(1);
                this.a = eVar;
                this.b = c9eVar;
                this.c = eVar2;
                this.d = sp3Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<Float, sy> lyVar) {
                float fFloatValue = lyVar.getValue().floatValue() - this.a.a;
                float fScrollBy = this.b.scrollBy(fFloatValue);
                this.a.a = lyVar.getValue().floatValue();
                this.c.a = lyVar.getVelocity().floatValue();
                if (Math.abs(fFloatValue - fScrollBy) > 0.5f) {
                    lyVar.cancelAnimation();
                }
                sp3 sp3Var = this.d;
                sp3Var.setLastAnimationCycleCount(sp3Var.getLastAnimationCycleCount() + 1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, sp3 sp3Var, c9e c9eVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.d = f;
            this.e = sp3Var;
            this.f = c9eVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.d, this.e, this.f, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super Float> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            float f;
            gdd.e eVar;
            oy oyVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                opd.throwOnFailure(obj);
                if (Math.abs(this.d) > 1.0f) {
                    gdd.e eVar2 = new gdd.e();
                    eVar2.a = this.d;
                    gdd.e eVar3 = new gdd.e();
                    oy oyVarAnimationState$default = py.AnimationState$default(0.0f, this.d, 0L, 0L, false, 28, null);
                    try {
                        ij3<Float> flingDecay = this.e.getFlingDecay();
                        C0653a c0653a = new C0653a(eVar3, this.f, eVar2, this.e);
                        this.a = eVar2;
                        this.b = oyVarAnimationState$default;
                        this.c = 1;
                        if (vrf.animateDecay$default(oyVarAnimationState$default, flingDecay, false, c0653a, this, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        eVar = eVar2;
                        f = eVar.a;
                    } catch (CancellationException unused) {
                        eVar = eVar2;
                        oyVar = oyVarAnimationState$default;
                        eVar.a = ((Number) oyVar.getVelocity()).floatValue();
                    }
                } else {
                    f = this.d;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oyVar = (oy) this.b;
                eVar = (gdd.e) this.a;
                try {
                    opd.throwOnFailure(obj);
                } catch (CancellationException unused2) {
                    eVar.a = ((Number) oyVar.getVelocity()).floatValue();
                }
                f = eVar.a;
            }
            return fb1.boxFloat(f);
        }
    }

    public sp3(@dza ij3<Float> ij3Var, @dza aja ajaVar) {
        this.a = ij3Var;
        this.b = ajaVar;
    }

    @dza
    public final ij3<Float> getFlingDecay() {
        return this.a;
    }

    public final int getLastAnimationCycleCount() {
        return this.c;
    }

    @Override // defpackage.cs5
    @k1b
    public Object performFling(@dza c9e c9eVar, float f, @dza uy2<? super Float> uy2Var) {
        this.c = 0;
        return mf1.withContext(this.b, new a(f, this, c9eVar, null), uy2Var);
    }

    public final void setFlingDecay(@dza ij3<Float> ij3Var) {
        this.a = ij3Var;
    }

    public final void setLastAnimationCycleCount(int i) {
        this.c = i;
    }

    public /* synthetic */ sp3(ij3 ij3Var, aja ajaVar, int i, oo3 oo3Var) {
        this(ij3Var, (i & 2) != 0 ? g.getDefaultScrollMotionDurationScale() : ajaVar);
    }
}
