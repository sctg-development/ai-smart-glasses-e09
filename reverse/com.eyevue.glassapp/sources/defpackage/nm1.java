package defpackage;

import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public abstract class nm1<T> {
    public static nm1 a = new a();

    public static class a extends nm1 {
        @Override // defpackage.nm1
        public void onError(Call call, Exception exc, int i) {
        }

        @Override // defpackage.nm1
        public void onResponse(Object obj, int i) {
        }

        @Override // defpackage.nm1
        public Object parseNetworkResponse(Response response, int i) throws Exception {
            return null;
        }
    }

    public void inProgress(float f, long j, int i) {
    }

    public void onAfter(int i) {
    }

    public void onBefore(Request request, int i) {
    }

    public abstract void onError(Call call, Exception exc, int i);

    public abstract void onResponse(T t, int i);

    public abstract T parseNetworkResponse(Response response, int i) throws Exception;

    public boolean validateReponse(Response response, int i) {
        return response.isSuccessful();
    }
}
