package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xy {
    @dza
    public static final sy AnimationVector(float f) {
        return new sy(f);
    }

    @dza
    public static final <T extends wy> T copy(@dza T t) {
        T t2 = (T) newInstance(t);
        int size$animation_core_release = t2.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            t2.set$animation_core_release(i, t.get$animation_core_release(i));
        }
        return t2;
    }

    public static final <T extends wy> void copyFrom(@dza T t, @dza T t2) {
        int size$animation_core_release = t.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            t.set$animation_core_release(i, t2.get$animation_core_release(i));
        }
    }

    @dza
    public static final <T extends wy> T newInstance(@dza T t) {
        T t2 = (T) t.newVector$animation_core_release();
        t08.checkNotNull(t2, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t2;
    }

    @dza
    public static final ty AnimationVector(float f, float f2) {
        return new ty(f, f2);
    }

    @dza
    public static final uy AnimationVector(float f, float f2, float f3) {
        return new uy(f, f2, f3);
    }

    @dza
    public static final vy AnimationVector(float f, float f2, float f3, float f4) {
        return new vy(f, f2, f3, f4);
    }
}
