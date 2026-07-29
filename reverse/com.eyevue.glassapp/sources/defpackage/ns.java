package defpackage;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@fb8(name = "AndroidFontKt")
public final class ns {
    @dza
    @edf
    /* JADX INFO: renamed from: Font-Ej4NQ78, reason: not valid java name */
    public static final fc6 m3474FontEj4NQ78(@dza File file, @dza rd6 rd6Var, int i, @dza qd6.e eVar) {
        return new js(file, rd6Var, i, eVar, null);
    }

    /* JADX INFO: renamed from: Font-Ej4NQ78$default, reason: not valid java name */
    public static /* synthetic */ fc6 m3476FontEj4NQ78$default(File file, rd6 rd6Var, int i, qd6.e eVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i2 & 4) != 0) {
            i = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i2 & 8) != 0) {
            eVar = qd6.a.m3947Settings6EWAqTQ(rd6Var, i, new qd6.a[0]);
        }
        return m3474FontEj4NQ78(file, rd6Var, i, eVar);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: Font-MuC2MFs, reason: not valid java name */
    public static final fc6 m3477FontMuC2MFs(@dza String str, @dza AssetManager assetManager, @dza rd6 rd6Var, int i, @dza qd6.e eVar) {
        return new oo(assetManager, str, rd6Var, i, eVar, null);
    }

    /* JADX INFO: renamed from: Font-MuC2MFs$default, reason: not valid java name */
    public static /* synthetic */ fc6 m3478FontMuC2MFs$default(String str, AssetManager assetManager, rd6 rd6Var, int i, qd6.e eVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i2 & 8) != 0) {
            i = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i2 & 16) != 0) {
            eVar = qd6.a.m3947Settings6EWAqTQ(rd6Var, i, new qd6.a[0]);
        }
        return m3477FontMuC2MFs(str, assetManager, rd6Var, i, eVar);
    }

    private static final void generateAndroidFontKtForApiCompatibility() {
    }

    @smd(26)
    @dza
    @edf
    /* JADX INFO: renamed from: Font-Ej4NQ78, reason: not valid java name */
    public static final fc6 m3473FontEj4NQ78(@dza ParcelFileDescriptor parcelFileDescriptor, @dza rd6 rd6Var, int i, @dza qd6.e eVar) {
        return new is(parcelFileDescriptor, rd6Var, i, eVar, null);
    }

    /* JADX INFO: renamed from: Font-Ej4NQ78$default, reason: not valid java name */
    public static /* synthetic */ fc6 m3475FontEj4NQ78$default(ParcelFileDescriptor parcelFileDescriptor, rd6 rd6Var, int i, qd6.e eVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i2 & 4) != 0) {
            i = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i2 & 8) != 0) {
            eVar = qd6.a.m3947Settings6EWAqTQ(rd6Var, i, new qd6.a[0]);
        }
        return m3473FontEj4NQ78(parcelFileDescriptor, rd6Var, i, eVar);
    }
}
