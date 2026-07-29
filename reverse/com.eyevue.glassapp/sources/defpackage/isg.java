package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class isg implements ev2, pp0.b {
    public final String a;
    public final boolean b;
    public final List<pp0.b> c = new ArrayList();
    public final fqe.a d;
    public final pp0<?, Float> e;
    public final pp0<?, Float> f;
    public final pp0<?, Float> g;

    public isg(rp0 rp0Var, fqe fqeVar) {
        this.a = fqeVar.getName();
        this.b = fqeVar.isHidden();
        this.d = fqeVar.getType();
        pp0<Float, Float> pp0VarCreateAnimation = fqeVar.getStart().createAnimation();
        this.e = pp0VarCreateAnimation;
        pp0<Float, Float> pp0VarCreateAnimation2 = fqeVar.getEnd().createAnimation();
        this.f = pp0VarCreateAnimation2;
        pp0<Float, Float> pp0VarCreateAnimation3 = fqeVar.getOffset().createAnimation();
        this.g = pp0VarCreateAnimation3;
        rp0Var.addAnimation(pp0VarCreateAnimation);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
        pp0VarCreateAnimation.addUpdateListener(this);
        pp0VarCreateAnimation2.addUpdateListener(this);
        pp0VarCreateAnimation3.addUpdateListener(this);
    }

    public void a(pp0.b bVar) {
        this.c.add(bVar);
    }

    public fqe.a b() {
        return this.d;
    }

    public pp0<?, Float> getEnd() {
        return this.f;
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.a;
    }

    public pp0<?, Float> getOffset() {
        return this.g;
    }

    public pp0<?, Float> getStart() {
        return this.e;
    }

    public boolean isHidden() {
        return this.b;
    }

    @Override // pp0.b
    public void onValueChanged() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).onValueChanged();
        }
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
    }
}
