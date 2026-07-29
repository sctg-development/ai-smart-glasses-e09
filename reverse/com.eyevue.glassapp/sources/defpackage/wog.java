package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
@p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2183:1\n81#2:2184\n107#2,2:2185\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionState\n*L\n125#1:2184\n125#1:2185,2\n*E\n"})
public abstract class wog<S> {
    public static final int b = 0;

    @dza
    public final jqa a;

    public /* synthetic */ wog(oo3 oo3Var) {
        this();
    }

    public abstract S getCurrentState();

    public abstract S getTargetState();

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isRunning$animation_core_release() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public abstract void setCurrentState$animation_core_release(S s);

    public final void setRunning$animation_core_release(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }

    public abstract void setTargetState$animation_core_release(S s);

    public abstract void transitionConfigured$animation_core_release(@dza hog<S> hogVar);

    public abstract void transitionRemoved$animation_core_release();

    private wog() {
        this.a = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }
}
