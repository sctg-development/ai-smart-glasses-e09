package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class rga {
    public static final int d = 8;

    @dza
    public final e a;

    @dza
    public final ri8 b;

    @k1b
    public final Object c;

    public rga(@dza e eVar, @dza ri8 ri8Var, @k1b Object obj) {
        this.a = eVar;
        this.b = ri8Var;
        this.c = obj;
    }

    @dza
    public final ri8 getCoordinates() {
        return this.b;
    }

    @k1b
    public final Object getExtra() {
        return this.c;
    }

    @dza
    public final e getModifier() {
        return this.a;
    }

    @dza
    public String toString() {
        return "ModifierInfo(" + this.a + ", " + this.b + ", " + this.c + ')';
    }

    public /* synthetic */ rga(e eVar, ri8 ri8Var, Object obj, int i, oo3 oo3Var) {
        this(eVar, ri8Var, (i & 4) != 0 ? null : obj);
    }
}
