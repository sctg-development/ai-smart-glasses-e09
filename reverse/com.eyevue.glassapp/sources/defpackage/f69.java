package defpackage;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class f69 implements z59 {
    public z59 a;
    public boolean b = true;

    public f69(z59 z59Var) {
        this.a = z59Var;
    }

    public z59 getLogger() {
        return this.a;
    }

    public boolean isEnable() {
        return this.b;
    }

    @Override // defpackage.z59
    public void log(Level level, String str) {
        if (this.b) {
            this.a.log(level, str);
        }
    }

    public void setEnable(boolean z) {
        this.b = z;
    }

    public void setLogger(z59 z59Var) {
        this.a = z59Var;
    }

    @Override // defpackage.z59
    public void log(Level level, String str, Throwable th) {
        if (this.b) {
            this.a.log(level, str, th);
        }
    }
}
