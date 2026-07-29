package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n1#2:344\n*E\n"})
public final class py {
    @dza
    public static final oy<Float, sy> AnimationState(float f, float f2, long j, long j2, boolean z) {
        return new oy<>(ibh.getVectorConverter(ns5.a), Float.valueOf(f), xy.AnimationVector(f2), j, j2, z);
    }

    public static /* synthetic */ oy AnimationState$default(float f, float f2, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        long j3 = (i & 4) != 0 ? Long.MIN_VALUE : j;
        long j4 = (i & 8) == 0 ? j2 : Long.MIN_VALUE;
        if ((i & 16) != 0) {
            z = false;
        }
        return AnimationState(f, f2, j3, j4, z);
    }

    @dza
    public static final <T, V extends wy> oy<T, V> copy(@dza oy<T, V> oyVar, T t, @k1b V v, long j, long j2, boolean z) {
        return new oy<>(oyVar.getTypeConverter(), t, v, j, j2, z);
    }

    public static /* synthetic */ oy copy$default(oy oyVar, Object obj, wy wyVar, long j, long j2, boolean z, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = oyVar.getValue();
        }
        if ((i & 2) != 0) {
            wyVar = xy.copy(oyVar.getVelocityVector());
        }
        wy wyVar2 = wyVar;
        if ((i & 4) != 0) {
            j = oyVar.getLastFrameTimeNanos();
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = oyVar.getFinishedTimeNanos();
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            z = oyVar.isRunning();
        }
        return copy((oy<Object, wy>) oyVar, obj, wyVar2, j3, j4, z);
    }

    @dza
    public static final <T, V extends wy> V createZeroVectorFrom(@dza wtg<T, V> wtgVar, T t) {
        V vInvoke = wtgVar.getConvertToVector().invoke(t);
        vInvoke.reset$animation_core_release();
        return vInvoke;
    }

    public static final boolean isFinished(@dza oy<?, ?> oyVar) {
        return oyVar.getFinishedTimeNanos() != Long.MIN_VALUE;
    }

    @dza
    public static final oy<Float, sy> copy(@dza oy<Float, sy> oyVar, float f, float f2, long j, long j2, boolean z) {
        return new oy<>(oyVar.getTypeConverter(), Float.valueOf(f), xy.AnimationVector(f2), j, j2, z);
    }

    @dza
    public static final <T, V extends wy> oy<T, V> AnimationState(@dza wtg<T, V> wtgVar, T t, T t2, long j, long j2, boolean z) {
        return new oy<>(wtgVar, t, wtgVar.getConvertToVector().invoke(t2), j, j2, z);
    }

    public static /* synthetic */ oy copy$default(oy oyVar, float f, float f2, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            f = ((Number) oyVar.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((sy) oyVar.getVelocityVector()).getValue();
        }
        float f3 = f2;
        if ((i & 4) != 0) {
            j = oyVar.getLastFrameTimeNanos();
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = oyVar.getFinishedTimeNanos();
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            z = oyVar.isRunning();
        }
        return copy((oy<Float, sy>) oyVar, f, f3, j3, j4, z);
    }
}
