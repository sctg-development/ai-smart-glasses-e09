package defpackage;

import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public class hy4 implements b69 {
    public String a;
    public gpf b;
    public Queue<ipf> c;

    public hy4(gpf gpfVar, Queue<ipf> queue) {
        this.b = gpfVar;
        this.a = gpfVar.getName();
        this.c = queue;
    }

    private void recordEvent(or8 or8Var, String str, Object[] objArr, Throwable th) {
        recordEvent(or8Var, null, str, objArr, th);
    }

    @Override // defpackage.b69
    public void debug(String str) {
        recordEvent(or8.TRACE, str, null, null);
    }

    @Override // defpackage.b69
    public void error(String str) {
        recordEvent(or8.ERROR, str, null, null);
    }

    @Override // defpackage.b69
    public String getName() {
        return this.a;
    }

    @Override // defpackage.b69
    public void info(String str) {
        recordEvent(or8.INFO, str, null, null);
    }

    @Override // defpackage.b69
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // defpackage.b69
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // defpackage.b69
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // defpackage.b69
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // defpackage.b69
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // defpackage.b69
    public void trace(String str) {
        recordEvent(or8.TRACE, str, null, null);
    }

    @Override // defpackage.b69
    public void warn(String str) {
        recordEvent(or8.WARN, str, null, null);
    }

    private void recordEvent(or8 or8Var, vg9 vg9Var, String str, Object[] objArr, Throwable th) {
        ipf ipfVar = new ipf();
        ipfVar.setTimeStamp(System.currentTimeMillis());
        ipfVar.setLevel(or8Var);
        ipfVar.setLogger(this.b);
        ipfVar.setLoggerName(this.a);
        ipfVar.setMarker(vg9Var);
        ipfVar.setMessage(str);
        ipfVar.setArgumentArray(objArr);
        ipfVar.setThrowable(th);
        ipfVar.setThreadName(Thread.currentThread().getName());
        this.c.add(ipfVar);
    }

    @Override // defpackage.b69
    public void debug(String str, Object obj) {
        recordEvent(or8.DEBUG, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void error(String str, Object obj) {
        recordEvent(or8.ERROR, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void info(String str, Object obj) {
        recordEvent(or8.INFO, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public boolean isDebugEnabled(vg9 vg9Var) {
        return true;
    }

    @Override // defpackage.b69
    public boolean isErrorEnabled(vg9 vg9Var) {
        return true;
    }

    @Override // defpackage.b69
    public boolean isInfoEnabled(vg9 vg9Var) {
        return true;
    }

    @Override // defpackage.b69
    public boolean isTraceEnabled(vg9 vg9Var) {
        return true;
    }

    @Override // defpackage.b69
    public boolean isWarnEnabled(vg9 vg9Var) {
        return true;
    }

    @Override // defpackage.b69
    public void trace(String str, Object obj) {
        recordEvent(or8.TRACE, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void warn(String str, Object obj) {
        recordEvent(or8.WARN, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void debug(String str, Object obj, Object obj2) {
        recordEvent(or8.DEBUG, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void error(String str, Object obj, Object obj2) {
        recordEvent(or8.ERROR, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void info(String str, Object obj, Object obj2) {
        recordEvent(or8.INFO, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void trace(String str, Object obj, Object obj2) {
        recordEvent(or8.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void warn(String str, Object obj, Object obj2) {
        recordEvent(or8.WARN, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void debug(String str, Object... objArr) {
        recordEvent(or8.DEBUG, str, objArr, null);
    }

    @Override // defpackage.b69
    public void error(String str, Object... objArr) {
        recordEvent(or8.ERROR, str, objArr, null);
    }

    @Override // defpackage.b69
    public void info(String str, Object... objArr) {
        recordEvent(or8.INFO, str, objArr, null);
    }

    @Override // defpackage.b69
    public void trace(String str, Object... objArr) {
        recordEvent(or8.TRACE, str, objArr, null);
    }

    @Override // defpackage.b69
    public void warn(String str, Object... objArr) {
        recordEvent(or8.WARN, str, objArr, null);
    }

    @Override // defpackage.b69
    public void debug(String str, Throwable th) {
        recordEvent(or8.DEBUG, str, null, th);
    }

    @Override // defpackage.b69
    public void error(String str, Throwable th) {
        recordEvent(or8.ERROR, str, null, th);
    }

    @Override // defpackage.b69
    public void info(String str, Throwable th) {
        recordEvent(or8.INFO, str, null, th);
    }

    @Override // defpackage.b69
    public void trace(String str, Throwable th) {
        recordEvent(or8.TRACE, str, null, th);
    }

    @Override // defpackage.b69
    public void warn(String str, Throwable th) {
        recordEvent(or8.WARN, str, null, th);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str) {
        recordEvent(or8.DEBUG, vg9Var, str, null, null);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str) {
        recordEvent(or8.ERROR, vg9Var, str, null, null);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str) {
        recordEvent(or8.INFO, vg9Var, str, null, null);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str) {
        recordEvent(or8.TRACE, vg9Var, str, null, null);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str) {
        recordEvent(or8.WARN, str, null, null);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Object obj) {
        recordEvent(or8.DEBUG, vg9Var, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Object obj) {
        recordEvent(or8.ERROR, vg9Var, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Object obj) {
        recordEvent(or8.INFO, vg9Var, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Object obj) {
        recordEvent(or8.TRACE, vg9Var, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Object obj) {
        recordEvent(or8.WARN, str, new Object[]{obj}, null);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Object obj, Object obj2) {
        recordEvent(or8.DEBUG, vg9Var, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Object obj, Object obj2) {
        recordEvent(or8.ERROR, vg9Var, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Object obj, Object obj2) {
        recordEvent(or8.INFO, vg9Var, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Object obj, Object obj2) {
        recordEvent(or8.TRACE, vg9Var, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Object obj, Object obj2) {
        recordEvent(or8.WARN, vg9Var, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Object... objArr) {
        recordEvent(or8.DEBUG, vg9Var, str, objArr, null);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Object... objArr) {
        recordEvent(or8.ERROR, vg9Var, str, objArr, null);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Object... objArr) {
        recordEvent(or8.INFO, vg9Var, str, objArr, null);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Object... objArr) {
        recordEvent(or8.TRACE, vg9Var, str, objArr, null);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Object... objArr) {
        recordEvent(or8.WARN, vg9Var, str, objArr, null);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Throwable th) {
        recordEvent(or8.DEBUG, vg9Var, str, null, th);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Throwable th) {
        recordEvent(or8.ERROR, vg9Var, str, null, th);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Throwable th) {
        recordEvent(or8.INFO, vg9Var, str, null, th);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Throwable th) {
        recordEvent(or8.TRACE, vg9Var, str, null, th);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Throwable th) {
        recordEvent(or8.WARN, vg9Var, str, null, th);
    }
}
