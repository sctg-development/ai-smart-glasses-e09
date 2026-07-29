package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e11 extends nm1<Bitmap> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nm1
    public Bitmap parseNetworkResponse(Response response, int i) throws Exception {
        return BitmapFactory.decodeStream(response.body().byteStream());
    }
}
