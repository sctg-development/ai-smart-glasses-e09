package defpackage;

import java.io.IOException;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public abstract class wjf extends nm1<String> {
    @Override // defpackage.nm1
    public String parseNetworkResponse(Response response, int i) throws IOException {
        return response.body().string();
    }
}
