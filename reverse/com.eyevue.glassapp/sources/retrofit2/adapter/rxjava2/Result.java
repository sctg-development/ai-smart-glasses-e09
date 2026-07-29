package retrofit2.adapter.rxjava2;

import defpackage.i1b;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class Result<T> {

    @i1b
    private final Throwable error;

    @i1b
    private final Response<T> response;

    private Result(@i1b Response<T> response, @i1b Throwable th) {
        this.response = response;
        this.error = th;
    }

    public static <T> Result<T> error(Throwable th) {
        if (th != null) {
            return new Result<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> Result<T> response(Response<T> response) {
        if (response != null) {
            return new Result<>(response, null);
        }
        throw new NullPointerException("response == null");
    }

    public boolean isError() {
        return this.error != null;
    }

    @i1b
    public Throwable error() {
        return this.error;
    }

    @i1b
    public Response<T> response() {
        return this.response;
    }
}
