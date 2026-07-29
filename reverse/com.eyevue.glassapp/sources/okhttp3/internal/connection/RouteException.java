package okhttp3.internal.connection;

import defpackage.dza;
import defpackage.rz4;
import defpackage.t08;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public final class RouteException extends RuntimeException {

    @dza
    private final IOException firstConnectException;

    @dza
    private IOException lastConnectException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteException(@dza IOException iOException) {
        super(iOException);
        t08.checkNotNullParameter(iOException, "firstConnectException");
        this.firstConnectException = iOException;
        this.lastConnectException = iOException;
    }

    public final void addConnectException(@dza IOException iOException) throws IllegalAccessException, InvocationTargetException {
        t08.checkNotNullParameter(iOException, "e");
        rz4.addSuppressed(this.firstConnectException, iOException);
        this.lastConnectException = iOException;
    }

    @dza
    public final IOException getFirstConnectException() {
        return this.firstConnectException;
    }

    @dza
    public final IOException getLastConnectException() {
        return this.lastConnectException;
    }
}
