package defpackage;

import java.io.IOException;
import okhttp3.Request;

/* JADX INFO: loaded from: classes5.dex */
public abstract class npd {
    public abstract void onError(Request request, Exception exc);

    public abstract void onResponse(String str) throws IOException;
}
