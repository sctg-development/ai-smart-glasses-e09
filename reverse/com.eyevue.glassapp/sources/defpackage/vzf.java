package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes7.dex */
public class vzf {
    public ozf a;
    public Throwable b;

    public vzf(ozf ozfVar, Throwable th) {
        this.a = ozfVar;
        this.b = th;
    }

    public String exceptionMessage() {
        return thrownException().getMessage();
    }

    public ozf failedTest() {
        return this.a;
    }

    public boolean isFailure() {
        return thrownException() instanceof q80;
    }

    public Throwable thrownException() {
        return this.b;
    }

    public String toString() {
        return this.a + ": " + this.b.getMessage();
    }

    public String trace() {
        StringWriter stringWriter = new StringWriter();
        thrownException().printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
