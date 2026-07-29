package androidx.compose.animation;

import defpackage.av4;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.gu7;
import defpackage.hog;
import defpackage.hx6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.qx;
import defpackage.t08;
import defpackage.ty;
import defpackage.xu7;
import defpackage.yu4;

/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends gha<av4> {

    @dza
    public h C;

    @dza
    public dm6<Boolean> F;

    @dza
    public hx6 H;

    @dza
    public final hog<yu4> c;

    @k1b
    public hog<yu4>.a<xu7, ty> d;

    @k1b
    public hog<yu4>.a<gu7, ty> e;

    @k1b
    public hog<yu4>.a<gu7, ty> f;

    @dza
    public g m;

    public EnterExitTransitionElement(@dza hog<yu4> hogVar, @k1b hog<yu4>.a<xu7, ty> aVar, @k1b hog<yu4>.a<gu7, ty> aVar2, @k1b hog<yu4>.a<gu7, ty> aVar3, @dza g gVar, @dza h hVar, @dza dm6<Boolean> dm6Var, @dza hx6 hx6Var) {
        this.c = hogVar;
        this.d = aVar;
        this.e = aVar2;
        this.f = aVar3;
        this.m = gVar;
        this.C = hVar;
        this.F = dm6Var;
        this.H = hx6Var;
    }

    @dza
    public final hog<yu4> component1() {
        return this.c;
    }

    @k1b
    public final hog<yu4>.a<xu7, ty> component2() {
        return this.d;
    }

    @k1b
    public final hog<yu4>.a<gu7, ty> component3() {
        return this.e;
    }

    @k1b
    public final hog<yu4>.a<gu7, ty> component4() {
        return this.f;
    }

    @dza
    public final g component5() {
        return this.m;
    }

    @dza
    public final h component6() {
        return this.C;
    }

    @dza
    public final dm6<Boolean> component7() {
        return this.F;
    }

    @dza
    public final hx6 component8() {
        return this.H;
    }

    @dza
    public final EnterExitTransitionElement copy(@dza hog<yu4> hogVar, @k1b hog<yu4>.a<xu7, ty> aVar, @k1b hog<yu4>.a<gu7, ty> aVar2, @k1b hog<yu4>.a<gu7, ty> aVar3, @dza g gVar, @dza h hVar, @dza dm6<Boolean> dm6Var, @dza hx6 hx6Var) {
        return new EnterExitTransitionElement(hogVar, aVar, aVar2, aVar3, gVar, hVar, dm6Var, hx6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return t08.areEqual(this.c, enterExitTransitionElement.c) && t08.areEqual(this.d, enterExitTransitionElement.d) && t08.areEqual(this.e, enterExitTransitionElement.e) && t08.areEqual(this.f, enterExitTransitionElement.f) && t08.areEqual(this.m, enterExitTransitionElement.m) && t08.areEqual(this.C, enterExitTransitionElement.C) && t08.areEqual(this.F, enterExitTransitionElement.F) && t08.areEqual(this.H, enterExitTransitionElement.H);
    }

    @dza
    public final g getEnter() {
        return this.m;
    }

    @dza
    public final h getExit() {
        return this.C;
    }

    @dza
    public final hx6 getGraphicsLayerBlock() {
        return this.H;
    }

    @k1b
    public final hog<yu4>.a<gu7, ty> getOffsetAnimation() {
        return this.e;
    }

    @k1b
    public final hog<yu4>.a<xu7, ty> getSizeAnimation() {
        return this.d;
    }

    @k1b
    public final hog<yu4>.a<gu7, ty> getSlideAnimation() {
        return this.f;
    }

    @dza
    public final hog<yu4> getTransition() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        hog<yu4>.a<xu7, ty> aVar = this.d;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        hog<yu4>.a<gu7, ty> aVar2 = this.e;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        hog<yu4>.a<gu7, ty> aVar3 = this.f;
        return ((((((((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31) + this.m.hashCode()) * 31) + this.C.hashCode()) * 31) + this.F.hashCode()) * 31) + this.H.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("enterExitTransition");
        ms7Var.getProperties().set(qx.o1, this.c);
        ms7Var.getProperties().set("sizeAnimation", this.d);
        ms7Var.getProperties().set("offsetAnimation", this.e);
        ms7Var.getProperties().set("slideAnimation", this.f);
        ms7Var.getProperties().set("enter", this.m);
        ms7Var.getProperties().set("exit", this.C);
        ms7Var.getProperties().set("graphicsLayerBlock", this.H);
    }

    @dza
    public final dm6<Boolean> isEnabled() {
        return this.F;
    }

    public final void setEnabled(@dza dm6<Boolean> dm6Var) {
        this.F = dm6Var;
    }

    public final void setEnter(@dza g gVar) {
        this.m = gVar;
    }

    public final void setExit(@dza h hVar) {
        this.C = hVar;
    }

    public final void setGraphicsLayerBlock(@dza hx6 hx6Var) {
        this.H = hx6Var;
    }

    public final void setOffsetAnimation(@k1b hog<yu4>.a<gu7, ty> aVar) {
        this.e = aVar;
    }

    public final void setSizeAnimation(@k1b hog<yu4>.a<xu7, ty> aVar) {
        this.d = aVar;
    }

    public final void setSlideAnimation(@k1b hog<yu4>.a<gu7, ty> aVar) {
        this.f = aVar;
    }

    @dza
    public String toString() {
        return "EnterExitTransitionElement(transition=" + this.c + ", sizeAnimation=" + this.d + ", offsetAnimation=" + this.e + ", slideAnimation=" + this.f + ", enter=" + this.m + ", exit=" + this.C + ", isEnabled=" + this.F + ", graphicsLayerBlock=" + this.H + ')';
    }

    @Override // defpackage.gha
    @dza
    public av4 create() {
        return new av4(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H);
    }

    @Override // defpackage.gha
    public void update(@dza av4 av4Var) {
        av4Var.setTransition(this.c);
        av4Var.setSizeAnimation(this.d);
        av4Var.setOffsetAnimation(this.e);
        av4Var.setSlideAnimation(this.f);
        av4Var.setEnter(this.m);
        av4Var.setExit(this.C);
        av4Var.setEnabled(this.F);
        av4Var.setGraphicsLayerBlock(this.H);
    }
}
