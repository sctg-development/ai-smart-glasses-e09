package defpackage;

import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes7.dex */
public class he5 implements Serializable {
    private static final long serialVersionUID = 1;
    public final j04 a;
    public final Throwable b;

    public he5(j04 j04Var, Throwable th) {
        this.b = th;
        this.a = j04Var;
    }

    public j04 getDescription() {
        return this.a;
    }

    public Throwable getException() {
        return this.b;
    }

    public String getMessage() {
        return getException().getMessage();
    }

    public String getTestHeader() {
        return this.a.getDisplayName();
    }

    public String getTrace() {
        StringWriter stringWriter = new StringWriter();
        getException().printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public String toString() {
        return getTestHeader() + ": " + this.b.getMessage();
    }
}
