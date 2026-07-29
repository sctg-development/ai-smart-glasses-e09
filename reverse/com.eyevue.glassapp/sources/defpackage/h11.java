package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class h11<DataType> implements rnd<DataType, BitmapDrawable> {
    public final rnd<DataType, Bitmap> a;
    public final Resources b;

    public h11(Context context, rnd<DataType, Bitmap> rndVar) {
        this(context.getResources(), rndVar);
    }

    @Override // defpackage.rnd
    public jnd<BitmapDrawable> decode(@kya DataType datatype, int i, int i2, @kya oqb oqbVar) throws IOException {
        return ok8.obtain(this.b, this.a.decode(datatype, i, i2, oqbVar));
    }

    @Override // defpackage.rnd
    public boolean handles(@kya DataType datatype, @kya oqb oqbVar) throws IOException {
        return this.a.handles(datatype, oqbVar);
    }

    @Deprecated
    public h11(Resources resources, y11 y11Var, rnd<DataType, Bitmap> rndVar) {
        this(resources, rndVar);
    }

    public h11(@kya Resources resources, @kya rnd<DataType, Bitmap> rndVar) {
        this.b = (Resources) zpc.checkNotNull(resources);
        this.a = (rnd) zpc.checkNotNull(rndVar);
    }
}
