package defpackage;

import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public class spe implements nw2 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;

    @l1b
    public final tw d;

    @l1b
    public final ww e;
    public final boolean f;

    public spe(String str, boolean z, Path.FillType fillType, @l1b tw twVar, @l1b ww wwVar, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = twVar;
        this.e = wwVar;
        this.f = z2;
    }

    @l1b
    public tw getColor() {
        return this.d;
    }

    public Path.FillType getFillType() {
        return this.b;
    }

    public String getName() {
        return this.c;
    }

    @l1b
    public ww getOpacity() {
        return this.e;
    }

    public boolean isHidden() {
        return this.f;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new pj5(xa9Var, rp0Var, this);
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
