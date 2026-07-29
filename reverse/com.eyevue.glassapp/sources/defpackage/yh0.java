package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class yh0 extends k43 {
    public final t33 a;
    public final String b;
    public final File c;

    public yh0(t33 t33Var, String str, File file) {
        if (t33Var == null) {
            throw new NullPointerException("Null report");
        }
        this.a = t33Var;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.c = file;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k43)) {
            return false;
        }
        k43 k43Var = (k43) obj;
        return this.a.equals(k43Var.getReport()) && this.b.equals(k43Var.getSessionId()) && this.c.equals(k43Var.getReportFile());
    }

    @Override // defpackage.k43
    public t33 getReport() {
        return this.a;
    }

    @Override // defpackage.k43
    public File getReportFile() {
        return this.c;
    }

    @Override // defpackage.k43
    public String getSessionId() {
        return this.b;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + qqh.e;
    }
}
