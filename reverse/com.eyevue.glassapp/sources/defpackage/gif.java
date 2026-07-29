package defpackage;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class gif extends u80<InputStream> {
    public gif(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // defpackage.u80
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // defpackage.u80
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream b(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }

    @Override // defpackage.lf3
    @kya
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }
}
