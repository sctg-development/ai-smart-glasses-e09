package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class xzb implements rnd<ParcelFileDescriptor, Bitmap> {
    public static final int b = 536870912;
    public final wf4 a;

    public xzb(wf4 wf4Var) {
        this.a = wf4Var;
    }

    private boolean isSafeToTryDecoding(@kya ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !(bh9.a.a.equalsIgnoreCase(str) || bh9.a.b.equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // defpackage.rnd
    @l1b
    public jnd<Bitmap> decode(@kya ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @kya oqb oqbVar) throws IOException {
        return this.a.decode(parcelFileDescriptor, i, i2, oqbVar);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya ParcelFileDescriptor parcelFileDescriptor, @kya oqb oqbVar) {
        return isSafeToTryDecoding(parcelFileDescriptor) && this.a.handles(parcelFileDescriptor);
    }
}
