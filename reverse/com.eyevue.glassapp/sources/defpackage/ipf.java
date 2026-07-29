package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ipf implements m69 {
    public or8 a;
    public vg9 b;
    public String c;
    public gpf d;
    public String e;
    public String f;
    public Object[] g;
    public long h;
    public Throwable i;

    @Override // defpackage.m69
    public Object[] getArgumentArray() {
        return this.g;
    }

    @Override // defpackage.m69
    public or8 getLevel() {
        return this.a;
    }

    public gpf getLogger() {
        return this.d;
    }

    @Override // defpackage.m69
    public String getLoggerName() {
        return this.c;
    }

    @Override // defpackage.m69
    public vg9 getMarker() {
        return this.b;
    }

    @Override // defpackage.m69
    public String getMessage() {
        return this.f;
    }

    @Override // defpackage.m69
    public String getThreadName() {
        return this.e;
    }

    @Override // defpackage.m69
    public Throwable getThrowable() {
        return this.i;
    }

    @Override // defpackage.m69
    public long getTimeStamp() {
        return this.h;
    }

    public void setArgumentArray(Object[] objArr) {
        this.g = objArr;
    }

    public void setLevel(or8 or8Var) {
        this.a = or8Var;
    }

    public void setLogger(gpf gpfVar) {
        this.d = gpfVar;
    }

    public void setLoggerName(String str) {
        this.c = str;
    }

    public void setMarker(vg9 vg9Var) {
        this.b = vg9Var;
    }

    public void setMessage(String str) {
        this.f = str;
    }

    public void setThreadName(String str) {
        this.e = str;
    }

    public void setThrowable(Throwable th) {
        this.i = th;
    }

    public void setTimeStamp(long j) {
        this.h = j;
    }
}
