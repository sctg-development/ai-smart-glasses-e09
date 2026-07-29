package defpackage;

import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public class mw6 implements nw2 {
    public final sw6 a;
    public final Path.FillType b;
    public final vw c;
    public final ww d;
    public final ax e;
    public final ax f;
    public final String g;

    @l1b
    public final uw h;

    @l1b
    public final uw i;
    public final boolean j;

    public mw6(String str, sw6 sw6Var, Path.FillType fillType, vw vwVar, ww wwVar, ax axVar, ax axVar2, uw uwVar, uw uwVar2, boolean z) {
        this.a = sw6Var;
        this.b = fillType;
        this.c = vwVar;
        this.d = wwVar;
        this.e = axVar;
        this.f = axVar2;
        this.g = str;
        this.h = uwVar;
        this.i = uwVar2;
        this.j = z;
    }

    public ax getEndPoint() {
        return this.f;
    }

    public Path.FillType getFillType() {
        return this.b;
    }

    public vw getGradientColor() {
        return this.c;
    }

    public sw6 getGradientType() {
        return this.a;
    }

    public String getName() {
        return this.g;
    }

    public ww getOpacity() {
        return this.d;
    }

    public ax getStartPoint() {
        return this.e;
    }

    public boolean isHidden() {
        return this.j;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new nw6(xa9Var, rp0Var, this);
    }
}
