package defpackage;

import java.util.concurrent.CancellationException;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSuspendAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendAnimation.kt\nandroidx/compose/animation/core/SuspendAnimationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n*L\n1#1,363:1\n1#2:364\n54#3,7:365\n*S KotlinDebug\n*F\n+ 1 SuspendAnimation.kt\nandroidx/compose/animation/core/SuspendAnimationKt\n*L\n312#1:365,7\n*E\n"})
public final class vrf {

    /* JADX INFO: Add missing generic type declarations: [T, V] */
    public static final class a<T, V> extends ah8 implements gm6<ly<T, V>, u1h> {
        public final /* synthetic */ wm6<T, T, u1h> a;
        public final /* synthetic */ wtg<T, V> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super T, ? super T, u1h> wm6Var, wtg<T, V> wtgVar) {
            super(1);
            this.a = wm6Var;
            this.b = wtgVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke((ly) obj);
            return u1h.a;
        }

        public final void invoke(@dza ly<T, V> lyVar) {
            this.a.invoke(lyVar.getValue(), this.b.getConvertFromVector().invoke(lyVar.getVelocityVector()));
        }
    }

    @si3(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {239, MediaPlayer.Event.ESSelected}, m = "animate", n = {"$this$animate", pu6.m, "block", "lateInitScope", "$this$animate", pu6.m, "block", "lateInitScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    public static final class b<T, V extends wy> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return vrf.animate(null, null, 0L, null, this);
        }
    }

    public static final class c extends ah8 implements gm6<ly<Object, Object>, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ly<Object, Object> lyVar) {
            invoke2(lyVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ly<Object, Object> lyVar) {
        }
    }

    public static final class d extends ah8 implements gm6<Long, u1h> {
        public final /* synthetic */ gdd.h<ly<T, V>> a;
        public final /* synthetic */ T b;
        public final /* synthetic */ dy<T, V> c;

        /* JADX INFO: Incorrect field signature: TV; */
        public final /* synthetic */ wy d;
        public final /* synthetic */ oy<T, V> e;
        public final /* synthetic */ float f;
        public final /* synthetic */ gm6<ly<T, V>, u1h> m;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ oy<T, V> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(oy<T, V> oyVar) {
                super(0);
                this.a = oyVar;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.setRunning$animation_core_release(false);
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lgdd$h<Lly<TT;TV;>;>;TT;Ldy<TT;TV;>;TV;Loy<TT;TV;>;FLgm6<-Lly<TT;TV;>;Lu1h;>;)V */
        /* JADX WARN: Multi-variable type inference failed */
        public d(gdd.h hVar, Object obj, dy dyVar, wy wyVar, oy oyVar, float f, gm6 gm6Var) {
            super(1);
            this.a = hVar;
            this.b = obj;
            this.c = dyVar;
            this.d = wyVar;
            this.e = oyVar;
            this.f = f;
            this.m = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference failed for: r12v0, types: [T, ly] */
        public final void invoke(long j) {
            gdd.h<ly<T, V>> hVar = this.a;
            ?? lyVar = new ly(this.b, this.c.getTypeConverter(), this.d, j, this.c.getTargetValue(), j, true, new a(this.e));
            vrf.doAnimationFrameWithScale(lyVar, j, this.f, this.c, this.e, this.m);
            hVar.a = lyVar;
        }
    }

    public static final class e extends ah8 implements dm6<u1h> {
        public final /* synthetic */ oy<T, V> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(oy<T, V> oyVar) {
            super(0);
            this.a = oyVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.setRunning$animation_core_release(false);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }
    }

    public static final class f extends ah8 implements gm6<Long, u1h> {
        public final /* synthetic */ gdd.h<ly<T, V>> a;
        public final /* synthetic */ float b;
        public final /* synthetic */ dy<T, V> c;
        public final /* synthetic */ oy<T, V> d;
        public final /* synthetic */ gm6<ly<T, V>, u1h> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(gdd.h<ly<T, V>> hVar, float f, dy<T, V> dyVar, oy<T, V> oyVar, gm6<? super ly<T, V>, u1h> gm6Var) {
            super(1);
            this.a = hVar;
            this.b = f;
            this.c = dyVar;
            this.d = oyVar;
            this.e = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(long j) {
            T t = this.a.a;
            t08.checkNotNull(t);
            vrf.doAnimationFrameWithScale((ly) t, j, this.b, this.c, this.d, this.e);
        }
    }

    public static final class g extends ah8 implements gm6<ly<Float, sy>, u1h> {
        public final /* synthetic */ wm6<Float, Float, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(wm6<? super Float, ? super Float, u1h> wm6Var) {
            super(1);
            this.a = wm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
            invoke2(lyVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ly<Float, sy> lyVar) {
            this.a.invoke(lyVar.getValue(), Float.valueOf(((sy) lyVar.getVelocityVector()).getValue()));
        }
    }

    public static final class h extends ah8 implements gm6<ly<Object, Object>, u1h> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ly<Object, Object> lyVar) {
            invoke2(lyVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ly<Object, Object> lyVar) {
        }
    }

    public static final class i extends ah8 implements gm6<ly<Object, Object>, u1h> {
        public static final i a = new i();

        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ly<Object, Object> lyVar) {
            invoke2(lyVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ly<Object, Object> lyVar) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    public static final class j<R> extends ah8 implements gm6<Long, R> {
        public final /* synthetic */ gm6<Long, R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(gm6<? super Long, ? extends R> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Long l) {
            return invoke(l.longValue());
        }

        public final R invoke(long j) {
            return this.a.invoke(Long.valueOf(j));
        }
    }

    @k1b
    public static final Object animate(float f2, float f3, float f4, @dza my<Float> myVar, @dza wm6<? super Float, ? super Float, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAnimate = animate(ibh.getVectorConverter(ns5.a), fb1.boxFloat(f2), fb1.boxFloat(f3), fb1.boxFloat(f4), myVar, wm6Var, uy2Var);
        return objAnimate == w08.getCOROUTINE_SUSPENDED() ? objAnimate : u1h.a;
    }

    public static /* synthetic */ Object animate$default(float f2, float f3, float f4, my myVar, wm6 wm6Var, uy2 uy2Var, int i2, Object obj) {
        float f5 = (i2 & 4) != 0 ? 0.0f : f4;
        if ((i2 & 8) != 0) {
            myVar = ny.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return animate(f2, f3, f5, myVar, wm6Var, uy2Var);
    }

    @k1b
    public static final Object animateDecay(float f2, float f3, @dza os5 os5Var, @dza wm6<? super Float, ? super Float, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAnimate$default = animate$default(py.AnimationState$default(f2, f3, 0L, 0L, false, 28, null), hy.DecayAnimation(os5Var, f2, f3), 0L, new g(wm6Var), uy2Var, 2, null);
        return objAnimate$default == w08.getCOROUTINE_SUSPENDED() ? objAnimate$default : u1h.a;
    }

    public static /* synthetic */ Object animateDecay$default(oy oyVar, ij3 ij3Var, boolean z, gm6 gm6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            gm6Var = h.a;
        }
        return animateDecay(oyVar, ij3Var, z, gm6Var, (uy2<? super u1h>) uy2Var);
    }

    @k1b
    public static final <T, V extends wy> Object animateTo(@dza oy<T, V> oyVar, T t, @dza my<T> myVar, boolean z, @dza gm6<? super ly<T, V>, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAnimate = animate(oyVar, new rxf(myVar, oyVar.getTypeConverter(), oyVar.getValue(), t, oyVar.getVelocityVector()), z ? oyVar.getLastFrameTimeNanos() : Long.MIN_VALUE, gm6Var, uy2Var);
        return objAnimate == w08.getCOROUTINE_SUSPENDED() ? objAnimate : u1h.a;
    }

    public static /* synthetic */ Object animateTo$default(oy oyVar, Object obj, my myVar, boolean z, gm6 gm6Var, uy2 uy2Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            myVar = ny.spring$default(0.0f, 0.0f, null, 7, null);
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            gm6Var = i.a;
        }
        return animateTo(oyVar, obj, myVar2, z2, gm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R, T, V extends wy> Object callWithFrameNanos(dy<T, V> dyVar, gm6<? super Long, ? extends R> gm6Var, uy2<? super R> uy2Var) {
        return dyVar.isInfinite() ? mo7.withInfiniteAnimationFrameNanos(gm6Var, uy2Var) : gia.withFrameNanos(new j(gm6Var), uy2Var);
    }

    private static final <T, V extends wy> void doAnimationFrame(ly<T, V> lyVar, long j2, long j3, dy<T, V> dyVar, oy<T, V> oyVar, gm6<? super ly<T, V>, u1h> gm6Var) {
        lyVar.setLastFrameTimeNanos$animation_core_release(j2);
        lyVar.setValue$animation_core_release(dyVar.getValueFromNanos(j3));
        lyVar.setVelocityVector$animation_core_release(dyVar.getVelocityVectorFromNanos(j3));
        if (dyVar.isFinishedFromNanos(j3)) {
            lyVar.setFinishedTimeNanos$animation_core_release(lyVar.getLastFrameTimeNanos());
            lyVar.setRunning$animation_core_release(false);
        }
        updateState(lyVar, oyVar);
        gm6Var.invoke(lyVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends wy> void doAnimationFrameWithScale(ly<T, V> lyVar, long j2, float f2, dy<T, V> dyVar, oy<T, V> oyVar, gm6<? super ly<T, V>, u1h> gm6Var) {
        doAnimationFrame(lyVar, j2, f2 == 0.0f ? dyVar.getDurationNanos() : (long) ((j2 - lyVar.getStartTimeNanos()) / f2), dyVar, oyVar, gm6Var);
    }

    public static final float getDurationScale(@dza y03 y03Var) {
        aja ajaVar = (aja) y03Var.get(aja.O);
        float scaleFactor = ajaVar != null ? ajaVar.getScaleFactor() : 1.0f;
        if (!(scaleFactor >= 0.0f)) {
            iqc.throwIllegalStateException("negative scale factor");
        }
        return scaleFactor;
    }

    public static final <T, V extends wy> void updateState(@dza ly<T, V> lyVar, @dza oy<T, V> oyVar) {
        oyVar.setValue$animation_core_release(lyVar.getValue());
        xy.copyFrom(oyVar.getVelocityVector(), lyVar.getVelocityVector());
        oyVar.setFinishedTimeNanos$animation_core_release(lyVar.getFinishedTimeNanos());
        oyVar.setLastFrameTimeNanos$animation_core_release(lyVar.getLastFrameTimeNanos());
        oyVar.setRunning$animation_core_release(lyVar.isRunning());
    }

    @k1b
    public static final <T, V extends wy> Object animateDecay(@dza oy<T, V> oyVar, @dza ij3<T> ij3Var, boolean z, @dza gm6<? super ly<T, V>, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAnimate = animate(oyVar, new hj3((ij3) ij3Var, (wtg<T, wy>) oyVar.getTypeConverter(), (Object) oyVar.getValue(), oyVar.getVelocityVector()), z ? oyVar.getLastFrameTimeNanos() : Long.MIN_VALUE, gm6Var, uy2Var);
        return objAnimate == w08.getCOROUTINE_SUSPENDED() ? objAnimate : u1h.a;
    }

    public static /* synthetic */ Object animate$default(oy oyVar, dy dyVar, long j2, gm6 gm6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = Long.MIN_VALUE;
        }
        long j3 = j2;
        if ((i2 & 4) != 0) {
            gm6Var = c.a;
        }
        return animate(oyVar, dyVar, j3, gm6Var, uy2Var);
    }

    @k1b
    public static final <T, V extends wy> Object animate(@dza wtg<T, V> wtgVar, T t, T t2, @k1b T t3, @dza my<T> myVar, @dza wm6<? super T, ? super T, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        V vNewInstance;
        if (t3 == null || (vNewInstance = wtgVar.getConvertToVector().invoke(t3)) == null) {
            vNewInstance = xy.newInstance(wtgVar.getConvertToVector().invoke(t));
        }
        Object objAnimate$default = animate$default(new oy(wtgVar, t, vNewInstance, 0L, 0L, false, 56, null), new rxf(myVar, wtgVar, t, t2, vNewInstance), 0L, new a(wm6Var, wtgVar), uy2Var, 2, null);
        return objAnimate$default == w08.getCOROUTINE_SUSPENDED() ? objAnimate$default : u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, ly] */
    @k1b
    public static final <T, V extends wy> Object animate(@dza oy<T, V> oyVar, @dza dy<T, V> dyVar, long j2, @dza gm6<? super ly<T, V>, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        b bVar;
        gdd.h hVar;
        gm6<? super ly<T, V>, u1h> gm6Var2;
        oy<T, V> oyVar2;
        ly lyVar;
        ly lyVar2;
        f fVar;
        oy<T, V> oyVar3 = oyVar;
        dy<T, V> dyVar2 = dyVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i2 = bVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.f = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        b bVar2 = bVar;
        Object obj = bVar2.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = bVar2.f;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            T valueFromNanos = dyVar2.getValueFromNanos(0L);
            wy velocityVectorFromNanos = dyVar2.getVelocityVectorFromNanos(0L);
            gdd.h hVar2 = new gdd.h();
            try {
                if (j2 == Long.MIN_VALUE) {
                    d dVar = new d(hVar2, valueFromNanos, dyVar, velocityVectorFromNanos, oyVar, getDurationScale(bVar2.getContext()), gm6Var);
                    bVar2.a = oyVar3;
                    bVar2.b = dyVar2;
                    gm6Var2 = gm6Var;
                    bVar2.c = gm6Var2;
                    bVar2.d = hVar2;
                    bVar2.f = 1;
                    if (callWithFrameNanos(dyVar2, dVar, bVar2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    gm6Var2 = gm6Var;
                    try {
                        ?? r13 = (T) new ly(valueFromNanos, dyVar.getTypeConverter(), velocityVectorFromNanos, j2, dyVar.getTargetValue(), j2, true, new e(oyVar3));
                        hVar2 = hVar2;
                        doAnimationFrameWithScale(r13, j2, getDurationScale(bVar2.getContext()), dyVar, oyVar, gm6Var);
                        hVar2.a = r13;
                    } catch (CancellationException e2) {
                        e = e2;
                        hVar2 = hVar2;
                        hVar = hVar2;
                        lyVar = (ly) hVar.a;
                        if (lyVar != null) {
                            lyVar.setRunning$animation_core_release(false);
                        }
                        lyVar2 = (ly) hVar.a;
                        if (lyVar2 != null && lyVar2.getLastFrameTimeNanos() == oyVar3.getLastFrameTimeNanos()) {
                            oyVar3.setRunning$animation_core_release(false);
                        }
                        throw e;
                    }
                }
                oyVar2 = oyVar3;
                hVar = hVar2;
            } catch (CancellationException e3) {
                e = e3;
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) bVar2.d;
            gm6<? super ly<T, V>, u1h> gm6Var3 = (gm6) bVar2.c;
            dy<T, V> dyVar3 = (dy) bVar2.b;
            oyVar2 = (oy) bVar2.a;
            try {
                opd.throwOnFailure(obj);
                gm6Var2 = gm6Var3;
                dyVar2 = dyVar3;
            } catch (CancellationException e4) {
                e = e4;
                oyVar3 = oyVar2;
                lyVar = (ly) hVar.a;
                if (lyVar != null) {
                    lyVar.setRunning$animation_core_release(false);
                }
                lyVar2 = (ly) hVar.a;
                if (lyVar2 != null) {
                    oyVar3.setRunning$animation_core_release(false);
                }
                throw e;
            }
        }
        do {
            T t = hVar.a;
            t08.checkNotNull(t);
            if (((ly) t).isRunning()) {
                fVar = new f(hVar, getDurationScale(bVar2.getContext()), dyVar2, oyVar2, gm6Var2);
                bVar2.a = oyVar2;
                bVar2.b = dyVar2;
                bVar2.c = gm6Var2;
                bVar2.d = hVar;
                bVar2.f = 2;
            } else {
                return u1h.a;
            }
        } while (callWithFrameNanos(dyVar2, fVar, bVar2) != coroutine_suspended);
        return coroutine_suspended;
    }
}
