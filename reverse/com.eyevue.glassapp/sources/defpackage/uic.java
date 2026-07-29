package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class uic {
    public static final uic d = new uic("");
    public final String a;

    @l1b
    public final a b;

    @l1b
    public final Object c;

    @smd(31)
    public static final class a {
        public LogSessionId a = LogSessionId.LOG_SESSION_ID_NONE;

        public void setLogSessionId(LogSessionId logSessionId) {
            r80.checkState(this.a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.a = logSessionId;
        }
    }

    public uic(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new a() : null;
        this.c = new Object();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uic)) {
            return false;
        }
        uic uicVar = (uic) obj;
        return Objects.equals(this.a, uicVar.a) && Objects.equals(this.b, uicVar.b) && Objects.equals(this.c, uicVar.c);
    }

    @smd(31)
    public synchronized LogSessionId getLogSessionId() {
        return ((a) r80.checkNotNull(this.b)).a;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    @smd(31)
    public synchronized void setLogSessionId(LogSessionId logSessionId) {
        ((a) r80.checkNotNull(this.b)).setLogSessionId(logSessionId);
    }
}
