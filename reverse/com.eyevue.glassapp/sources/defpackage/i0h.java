package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class i0h extends RuntimeException {
    public i0h(IOException iOException) {
        super(iOException);
    }

    public IOException ioException() {
        return (IOException) getCause();
    }
}
