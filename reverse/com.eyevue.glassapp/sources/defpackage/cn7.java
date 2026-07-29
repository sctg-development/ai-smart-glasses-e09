package defpackage;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cn7<T extends Animator> {
    public dn7 a;
    public final float[] b;
    public final int[] c;

    public cn7(int i) {
        this.b = new float[i * 2];
        this.c = new int[i];
    }

    public float a(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    public void b(@kya dn7 dn7Var) {
        this.a = dn7Var;
    }

    public abstract void cancelAnimatorImmediately();

    public abstract void invalidateSpecValues();

    public abstract void registerAnimatorsCompleteCallback(@kya sw.a aVar);

    public abstract void requestCancelAnimatorAfterCurrentCycle();

    public abstract void startAnimator();

    public abstract void unregisterAnimatorsCompleteCallback();
}
