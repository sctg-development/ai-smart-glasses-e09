package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class b9e implements htb {
    public static final int m = 8;
    public final int a;

    @dza
    public final List<b9e> b;

    @k1b
    public Float c;

    @k1b
    public Float d;

    @k1b
    public p8e e;

    @k1b
    public p8e f;

    public b9e(int i, @dza List<b9e> list, @k1b Float f, @k1b Float f2, @k1b p8e p8eVar, @k1b p8e p8eVar2) {
        this.a = i;
        this.b = list;
        this.c = f;
        this.d = f2;
        this.e = p8eVar;
        this.f = p8eVar2;
    }

    @dza
    public final List<b9e> getAllScopes() {
        return this.b;
    }

    @k1b
    public final p8e getHorizontalScrollAxisRange() {
        return this.e;
    }

    @k1b
    public final Float getOldXValue() {
        return this.c;
    }

    @k1b
    public final Float getOldYValue() {
        return this.d;
    }

    public final int getSemanticsNodeId() {
        return this.a;
    }

    @k1b
    public final p8e getVerticalScrollAxisRange() {
        return this.f;
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return this.b.contains(this);
    }

    public final void setHorizontalScrollAxisRange(@k1b p8e p8eVar) {
        this.e = p8eVar;
    }

    public final void setOldXValue(@k1b Float f) {
        this.c = f;
    }

    public final void setOldYValue(@k1b Float f) {
        this.d = f;
    }

    public final void setVerticalScrollAxisRange(@k1b p8e p8eVar) {
        this.f = p8eVar;
    }
}
