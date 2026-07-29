package okhttp3.internal.http2;

import defpackage.cb8;
import defpackage.dza;
import defpackage.t08;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class StreamResetException extends IOException {

    @dza
    @cb8
    public final ErrorCode errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamResetException(@dza ErrorCode errorCode) {
        super(t08.stringPlus("stream was reset: ", errorCode));
        t08.checkNotNullParameter(errorCode, "errorCode");
        this.errorCode = errorCode;
    }
}
