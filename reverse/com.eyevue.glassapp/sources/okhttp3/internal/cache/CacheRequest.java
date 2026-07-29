package okhttp3.internal.cache;

import defpackage.dza;
import java.io.IOException;
import okio.Sink;

/* JADX INFO: loaded from: classes7.dex */
public interface CacheRequest {
    void abort();

    @dza
    Sink body() throws IOException;
}
