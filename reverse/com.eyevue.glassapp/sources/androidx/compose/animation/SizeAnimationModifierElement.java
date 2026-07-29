package androidx.compose.animation;

import defpackage.dl5;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.om;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.xu7;
import defpackage.y3f;

/* JADX INFO: loaded from: classes.dex */
final class SizeAnimationModifierElement extends gha<y3f> {

    @dza
    public final dl5<xu7> c;

    @dza
    public final om d;

    @k1b
    public final wm6<xu7, xu7, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public SizeAnimationModifierElement(@dza dl5<xu7> dl5Var, @dza om omVar, @k1b wm6<? super xu7, ? super xu7, u1h> wm6Var) {
        this.c = dl5Var;
        this.d = omVar;
        this.e = wm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SizeAnimationModifierElement copy$default(SizeAnimationModifierElement sizeAnimationModifierElement, dl5 dl5Var, om omVar, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dl5Var = sizeAnimationModifierElement.c;
        }
        if ((i & 2) != 0) {
            omVar = sizeAnimationModifierElement.d;
        }
        if ((i & 4) != 0) {
            wm6Var = sizeAnimationModifierElement.e;
        }
        return sizeAnimationModifierElement.copy(dl5Var, omVar, wm6Var);
    }

    @dza
    public final dl5<xu7> component1() {
        return this.c;
    }

    @dza
    public final om component2() {
        return this.d;
    }

    @k1b
    public final wm6<xu7, xu7, u1h> component3() {
        return this.e;
    }

    @dza
    public final SizeAnimationModifierElement copy(@dza dl5<xu7> dl5Var, @dza om omVar, @k1b wm6<? super xu7, ? super xu7, u1h> wm6Var) {
        return new SizeAnimationModifierElement(dl5Var, omVar, wm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement)) {
            return false;
        }
        SizeAnimationModifierElement sizeAnimationModifierElement = (SizeAnimationModifierElement) obj;
        return t08.areEqual(this.c, sizeAnimationModifierElement.c) && t08.areEqual(this.d, sizeAnimationModifierElement.d) && t08.areEqual(this.e, sizeAnimationModifierElement.e);
    }

    @dza
    public final om getAlignment() {
        return this.d;
    }

    @dza
    public final dl5<xu7> getAnimationSpec() {
        return this.c;
    }

    @k1b
    public final wm6<xu7, xu7, u1h> getFinishedListener() {
        return this.e;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((this.c.hashCode() * 31) + this.d.hashCode()) * 31;
        wm6<xu7, xu7, u1h> wm6Var = this.e;
        return iHashCode + (wm6Var == null ? 0 : wm6Var.hashCode());
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("animateContentSize");
        ms7Var.getProperties().set("animationSpec", this.c);
        ms7Var.getProperties().set("alignment", this.d);
        ms7Var.getProperties().set("finishedListener", this.e);
    }

    @dza
    public String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.c + ", alignment=" + this.d + ", finishedListener=" + this.e + ')';
    }

    @Override // defpackage.gha
    @dza
    public y3f create() {
        return new y3f(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza y3f y3fVar) {
        y3fVar.setAnimationSpec(this.c);
        y3fVar.setListener(this.e);
        y3fVar.setAlignment(this.d);
    }
}
