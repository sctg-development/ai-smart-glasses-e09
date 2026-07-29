package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class i11 implements wnd<BitmapDrawable> {
    public final y11 a;
    public final wnd<Bitmap> b;

    public i11(y11 y11Var, wnd<Bitmap> wndVar) {
        this.a = y11Var;
        this.b = wndVar;
    }

    @Override // defpackage.wnd
    @kya
    public ys4 getEncodeStrategy(@kya oqb oqbVar) {
        return this.b.getEncodeStrategy(oqbVar);
    }

    @Override // defpackage.ft4
    public boolean encode(@kya jnd<BitmapDrawable> jndVar, @kya File file, @kya oqb oqbVar) {
        return this.b.encode((Bitmap) new c21(jndVar.get().getBitmap(), this.a), file, oqbVar);
    }
}
