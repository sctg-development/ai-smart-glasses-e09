package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class js extends ou {
    public static final int n = 0;

    @dza
    public final File l;

    @k1b
    public final String m;

    public /* synthetic */ js(File file, rd6 rd6Var, int i, qd6.e eVar, oo3 oo3Var) {
        this(file, rd6Var, i, eVar);
    }

    @Override // defpackage.ou
    @k1b
    public Typeface doLoad$ui_text_release(@k1b Context context) {
        return uvg.a.createFromFile(this.l, context, getVariationSettings());
    }

    @Override // defpackage.ou
    @k1b
    public String getCacheKey() {
        return this.m;
    }

    @dza
    public final File getFile() {
        return this.l;
    }

    @dza
    public String toString() {
        return "Font(file=" + this.l + ", weight=" + getWeight() + ", style=" + ((Object) nd6.m3392toStringimpl(mo1790getStyle_LCdwA())) + ')';
    }

    public /* synthetic */ js(File file, rd6 rd6Var, int i, qd6.e eVar, int i2, oo3 oo3Var) {
        this(file, (i2 & 2) != 0 ? rd6.b.getNormal() : rd6Var, (i2 & 4) != 0 ? nd6.b.m3397getNormal_LCdwA() : i, eVar, null);
    }

    private js(File file, rd6 rd6Var, int i, qd6.e eVar) {
        super(rd6Var, i, eVar, null);
        this.l = file;
        setTypeface$ui_text_release(doLoad$ui_text_release(null));
    }
}
