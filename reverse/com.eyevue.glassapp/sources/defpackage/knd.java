package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public class knd implements rnd<Uri, Bitmap> {
    public final vnd a;
    public final y11 b;

    public knd(vnd vndVar, y11 y11Var) {
        this.a = vndVar;
        this.b = y11Var;
    }

    @Override // defpackage.rnd
    @l1b
    public jnd<Bitmap> decode(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        jnd<Drawable> jndVarDecode = this.a.decode(uri, i, i2, oqbVar);
        if (jndVarDecode == null) {
            return null;
        }
        return xi4.a(this.b, jndVarDecode.get(), i, i2);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya Uri uri, @kya oqb oqbVar) {
        return ro3.t.equals(uri.getScheme());
    }
}
