package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class ou extends ms {
    public static final int k = 0;

    @dza
    public final rd6 g;
    public final int h;
    public boolean i;

    @k1b
    public Typeface j;

    public /* synthetic */ ou(rd6 rd6Var, int i, qd6.e eVar, oo3 oo3Var) {
        this(rd6Var, i, eVar);
    }

    @k1b
    public abstract Typeface doLoad$ui_text_release(@k1b Context context);

    @k1b
    public abstract String getCacheKey();

    @Override // defpackage.fc6
    /* JADX INFO: renamed from: getStyle-_-LCdwA */
    public final int mo1790getStyle_LCdwA() {
        return this.h;
    }

    @k1b
    public final Typeface getTypeface$ui_text_release() {
        return this.j;
    }

    @Override // defpackage.fc6
    @dza
    public final rd6 getWeight() {
        return this.g;
    }

    @k1b
    public final Typeface loadCached$ui_text_release(@dza Context context) {
        if (!this.i && this.j == null) {
            this.j = doLoad$ui_text_release(context);
        }
        this.i = true;
        return this.j;
    }

    public final void setTypeface$ui_text_release(@k1b Typeface typeface) {
        this.j = typeface;
    }

    private ou(rd6 rd6Var, int i, qd6.e eVar) {
        super(wc6.b.m5022getBlockingPKNRLFQ(), pu.a, eVar, null);
        this.g = rd6Var;
        this.h = i;
    }
}
