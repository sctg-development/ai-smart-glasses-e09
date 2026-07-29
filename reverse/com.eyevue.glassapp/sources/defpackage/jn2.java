package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class jn2 {
    public static final int a = 0;

    public abstract void composeInitial$runtime_release(@dza nz2 nz2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var);

    public abstract void deletedMovableContent$runtime_release(@dza cka ckaVar);

    public void doneComposing$runtime_release() {
    }

    public abstract boolean getCollectingCallByInformation$runtime_release();

    public abstract boolean getCollectingParameterInformation$runtime_release();

    public abstract boolean getCollectingSourceInformation$runtime_release();

    @dza
    public r9c getCompositionLocalScope$runtime_release() {
        return kn2.a;
    }

    public abstract int getCompoundHashKey$runtime_release();

    @dza
    public abstract y03 getEffectCoroutineContext();

    @k1b
    public bo2 getObserverHolder$runtime_release() {
        return null;
    }

    @dza
    public abstract y03 getRecomposeCoroutineContext$runtime_release();

    public abstract void insertMovableContent$runtime_release(@dza cka ckaVar);

    public abstract void invalidate$runtime_release(@dza nz2 nz2Var);

    public abstract void invalidateScope$runtime_release(@dza nad nadVar);

    public abstract void movableContentStateReleased$runtime_release(@dza cka ckaVar, @dza bka bkaVar);

    @k1b
    public bka movableContentStateResolve$runtime_release(@dza cka ckaVar) {
        return null;
    }

    public void recordInspectionTable$runtime_release(@dza Set<ln2> set) {
    }

    public void registerComposer$runtime_release(@dza jm2 jm2Var) {
    }

    public abstract void registerComposition$runtime_release(@dza nz2 nz2Var);

    public abstract void reportRemovedComposition$runtime_release(@dza nz2 nz2Var);

    public void startComposing$runtime_release() {
    }

    public void unregisterComposer$runtime_release(@dza jm2 jm2Var) {
    }

    public abstract void unregisterComposition$runtime_release(@dza nz2 nz2Var);
}
