package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
@p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/MutableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2183:1\n81#2:2184\n107#2,2:2185\n81#2:2187\n107#2,2:2188\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/MutableTransitionState\n*L\n171#1:2184\n171#1:2185,2\n183#1:2187\n183#1:2188,2\n*E\n"})
public final class lqa<S> extends wog<S> {
    public static final int e = 0;

    @dza
    public final jqa c;

    @dza
    public final jqa d;

    public lqa(S s) {
        super(null);
        this.c = o7f.mutableStateOf$default(s, null, 2, null);
        this.d = o7f.mutableStateOf$default(s, null, 2, null);
    }

    @Override // defpackage.wog
    public S getCurrentState() {
        return (S) this.c.getValue();
    }

    @Override // defpackage.wog
    public S getTargetState() {
        return (S) this.d.getValue();
    }

    public final boolean isIdle() {
        return t08.areEqual(getCurrentState(), getTargetState()) && !isRunning$animation_core_release();
    }

    @Override // defpackage.wog
    public void setCurrentState$animation_core_release(S s) {
        this.c.setValue(s);
    }

    @Override // defpackage.wog
    /* JADX INFO: renamed from: setTargetState, reason: merged with bridge method [inline-methods] */
    public void setTargetState$animation_core_release(S s) {
        this.d.setValue(s);
    }

    @Override // defpackage.wog
    public void transitionConfigured$animation_core_release(@dza hog<S> hogVar) {
    }

    @Override // defpackage.wog
    public void transitionRemoved$animation_core_release() {
    }
}
