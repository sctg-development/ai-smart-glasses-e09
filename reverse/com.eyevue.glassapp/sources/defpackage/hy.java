package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hy {
    public static final long a = 1000000;
    public static final long b = 1000;

    /* JADX INFO: Add missing generic type declarations: [V] */
    public static final class a<V> extends ah8 implements gm6<V, V> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Incorrect return type in method signature: (TV;)TV; */
        @Override // defpackage.gm6
        @dza
        public final wy invoke(@dza wy wyVar) {
            return wyVar;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V] */
    public static final class b<V> extends ah8 implements gm6<V, V> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Incorrect return type in method signature: (TV;)TV; */
        @Override // defpackage.gm6
        @dza
        public final wy invoke(@dza wy wyVar) {
            return wyVar;
        }
    }

    @dza
    public static final hj3<Float, sy> DecayAnimation(@dza os5 os5Var, float f, float f2) {
        return new hj3<>((ij3<Float>) kj3.generateDecayAnimationSpec(os5Var), ibh.getVectorConverter(ns5.a), Float.valueOf(f), xy.AnimationVector(f2));
    }

    public static /* synthetic */ hj3 DecayAnimation$default(os5 os5Var, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return DecayAnimation(os5Var, f, f2);
    }

    @dza
    public static final <T, V extends wy> rxf<T, V> TargetBasedAnimation(@dza my<T> myVar, @dza wtg<T, V> wtgVar, T t, T t2, T t3) {
        return new rxf<>(myVar, wtgVar, t, t2, wtgVar.getConvertToVector().invoke(t3));
    }

    @dza
    @fpd({fpd.a.LIBRARY})
    public static final <V extends wy> rxf<V, V> createAnimation(@dza vbh<V> vbhVar, @dza V v, @dza V v2, @dza V v3) {
        return new rxf<>(vbhVar, (wtg<V, V>) ibh.TwoWayConverter(a.a, b.a), v, v2, v3);
    }

    public static final long getDurationMillis(@dza dy<?, ?> dyVar) {
        return dyVar.getDurationNanos() / 1000000;
    }

    public static final <T, V extends wy> T getVelocityFromNanos(@dza dy<T, V> dyVar, long j) {
        return (T) dyVar.getTypeConverter().getConvertFromVector().invoke(dyVar.getVelocityVectorFromNanos(j));
    }
}
