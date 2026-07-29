package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class oo extends ou {
    public static final int o = 0;

    @dza
    public final AssetManager l;

    @dza
    public final String m;

    @dza
    public final String n;

    public /* synthetic */ oo(AssetManager assetManager, String str, rd6 rd6Var, int i, qd6.e eVar, oo3 oo3Var) {
        this(assetManager, str, rd6Var, i, eVar);
    }

    @Override // defpackage.ou
    @k1b
    public Typeface doLoad$ui_text_release(@k1b Context context) {
        return uvg.a.createFromAssets(this.l, this.m, context, getVariationSettings());
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo)) {
            return false;
        }
        oo ooVar = (oo) obj;
        return t08.areEqual(this.m, ooVar.m) && t08.areEqual(getVariationSettings(), ooVar.getVariationSettings());
    }

    @dza
    public final AssetManager getAssetManager() {
        return this.l;
    }

    @Override // defpackage.ou
    @dza
    public String getCacheKey() {
        return this.n;
    }

    @dza
    public final String getPath() {
        return this.m;
    }

    public int hashCode() {
        return (this.m.hashCode() * 31) + getVariationSettings().hashCode();
    }

    @dza
    public String toString() {
        return "Font(assetManager, path=" + this.m + ", weight=" + getWeight() + ", style=" + ((Object) nd6.m3392toStringimpl(mo1790getStyle_LCdwA())) + ')';
    }

    public /* synthetic */ oo(AssetManager assetManager, String str, rd6 rd6Var, int i, qd6.e eVar, int i2, oo3 oo3Var) {
        this(assetManager, str, (i2 & 4) != 0 ? rd6.b.getNormal() : rd6Var, (i2 & 8) != 0 ? nd6.b.m3397getNormal_LCdwA() : i, eVar, null);
    }

    private oo(AssetManager assetManager, String str, rd6 rd6Var, int i, qd6.e eVar) {
        super(rd6Var, i, eVar, null);
        this.l = assetManager;
        this.m = str;
        setTypeface$ui_text_release(doLoad$ui_text_release(null));
        this.n = "asset:" + str;
    }
}
