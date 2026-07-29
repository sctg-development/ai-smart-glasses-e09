package defpackage;

import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: loaded from: classes5.dex */
public class de4 {
    public String a;
    public final jma b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile IOException i;

    public static class a extends de4 {
        public a(IOException iOException) {
            super(null);
            setUnknownError(iOException);
        }
    }

    public de4(@kya jma jmaVar) {
        this.b = jmaVar;
    }

    @kya
    public jma a() {
        jma jmaVar = this.b;
        if (jmaVar != null) {
            return jmaVar;
        }
        throw new IllegalArgumentException();
    }

    public IOException b() {
        return this.i;
    }

    public String c() {
        return this.a;
    }

    public void catchException(IOException iOException) {
        if (isUserCanceled()) {
            return;
        }
        if (iOException instanceof tpd) {
            setPreconditionFailed(iOException);
            return;
        }
        if (iOException instanceof fke) {
            setServerCanceled(iOException);
            return;
        }
        if (iOException == nh5.a) {
            setFileBusyAfterRun();
            return;
        }
        if (iOException instanceof goc) {
            setPreAllocateFailed(iOException);
            return;
        }
        if (iOException != uz7.a) {
            setUnknownError(iOException);
            if (iOException instanceof SocketException) {
                return;
            }
            u8h.d("DownloadCache", "catch unknown error " + iOException);
        }
    }

    public spd d() {
        return ((tpd) this.i).getResumeFailedCause();
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.c;
    }

    public boolean g() {
        return this.e;
    }

    public boolean h() {
        return this.f;
    }

    public void i(String str) {
        this.a = str;
    }

    public boolean isInterrupt() {
        return this.c || this.d || this.e || this.f || this.g || this.h;
    }

    public boolean isPreAllocateFailed() {
        return this.h;
    }

    public boolean isUserCanceled() {
        return this.d;
    }

    public void j() {
        this.d = true;
    }

    public void setFileBusyAfterRun() {
        this.g = true;
    }

    public void setPreAllocateFailed(IOException iOException) {
        this.h = true;
        this.i = iOException;
    }

    public void setPreconditionFailed(IOException iOException) {
        this.c = true;
        this.i = iOException;
    }

    public void setServerCanceled(IOException iOException) {
        this.e = true;
        this.i = iOException;
    }

    public void setUnknownError(IOException iOException) {
        this.f = true;
        this.i = iOException;
    }

    private de4() {
        this.b = null;
    }
}
