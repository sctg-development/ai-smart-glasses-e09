package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pw6 implements nw2 {
    public final String a;
    public final sw6 b;
    public final vw c;
    public final ww d;
    public final ax e;
    public final ax f;
    public final uw g;
    public final dqe.b h;
    public final dqe.c i;
    public final float j;
    public final List<uw> k;

    @l1b
    public final uw l;
    public final boolean m;

    public pw6(String str, sw6 sw6Var, vw vwVar, ww wwVar, ax axVar, ax axVar2, uw uwVar, dqe.b bVar, dqe.c cVar, float f, List<uw> list, @l1b uw uwVar2, boolean z) {
        this.a = str;
        this.b = sw6Var;
        this.c = vwVar;
        this.d = wwVar;
        this.e = axVar;
        this.f = axVar2;
        this.g = uwVar;
        this.h = bVar;
        this.i = cVar;
        this.j = f;
        this.k = list;
        this.l = uwVar2;
        this.m = z;
    }

    public dqe.b getCapType() {
        return this.h;
    }

    @l1b
    public uw getDashOffset() {
        return this.l;
    }

    public ax getEndPoint() {
        return this.f;
    }

    public vw getGradientColor() {
        return this.c;
    }

    public sw6 getGradientType() {
        return this.b;
    }

    public dqe.c getJoinType() {
        return this.i;
    }

    public List<uw> getLineDashPattern() {
        return this.k;
    }

    public float getMiterLimit() {
        return this.j;
    }

    public String getName() {
        return this.a;
    }

    public ww getOpacity() {
        return this.d;
    }

    public ax getStartPoint() {
        return this.e;
    }

    public uw getWidth() {
        return this.g;
    }

    public boolean isHidden() {
        return this.m;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new qw6(xa9Var, rp0Var, this);
    }
}
