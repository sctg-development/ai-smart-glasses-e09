package defpackage;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public class kqd implements Interceptor {
    public int a;
    public int b;

    public kqd() {
        this(3);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response responseProceed;
        Request request = chain.request();
        try {
            responseProceed = chain.proceed(request);
        } catch (IOException unused) {
            while (true) {
                int i = this.b;
                if (i >= this.a) {
                    responseProceed = null;
                    break;
                }
                int i2 = i + 1;
                this.b = i2;
                try {
                    Thread.sleep(((long) i2) * 500);
                    responseProceed = chain.proceed(request);
                    break;
                } catch (IOException e) {
                    if (this.b == this.a) {
                        throw e;
                    }
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Thread interrupted during retry", e2);
                }
            }
        }
        this.b = 0;
        if (responseProceed != null) {
            return responseProceed;
        }
        throw new IOException("Max retries exceeded");
    }

    public kqd(int i) {
        this.b = 0;
        this.a = i;
    }
}
