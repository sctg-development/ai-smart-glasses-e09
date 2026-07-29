package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public class gpf implements b69 {
    public final String a;
    public volatile b69 b;
    public Boolean c;
    public Method d;
    public hy4 e;
    public Queue<ipf> f;
    public final boolean m;

    public gpf(String str, Queue<ipf> queue, boolean z) {
        this.a = str;
        this.f = queue;
        this.m = z;
    }

    private b69 getEventRecordingLogger() {
        if (this.e == null) {
            this.e = new hy4(this, this.f);
        }
        return this.e;
    }

    public b69 a() {
        if (this.b != null) {
            return this.b;
        }
        return this.m ? sra.b : getEventRecordingLogger();
    }

    @Override // defpackage.b69
    public void debug(String str) {
        a().debug(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((gpf) obj).a);
    }

    @Override // defpackage.b69
    public void error(String str) {
        a().error(str);
    }

    @Override // defpackage.b69
    public String getName() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.b69
    public void info(String str) {
        a().info(str);
    }

    @Override // defpackage.b69
    public boolean isDebugEnabled() {
        return a().isDebugEnabled();
    }

    public boolean isDelegateEventAware() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", m69.class);
            this.c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.c = Boolean.FALSE;
        }
        return this.c.booleanValue();
    }

    public boolean isDelegateNOP() {
        return this.b instanceof sra;
    }

    public boolean isDelegateNull() {
        return this.b == null;
    }

    @Override // defpackage.b69
    public boolean isErrorEnabled() {
        return a().isErrorEnabled();
    }

    @Override // defpackage.b69
    public boolean isInfoEnabled() {
        return a().isInfoEnabled();
    }

    @Override // defpackage.b69
    public boolean isTraceEnabled() {
        return a().isTraceEnabled();
    }

    @Override // defpackage.b69
    public boolean isWarnEnabled() {
        return a().isWarnEnabled();
    }

    public void log(m69 m69Var) {
        if (isDelegateEventAware()) {
            try {
                this.d.invoke(this.b, m69Var);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public void setDelegate(b69 b69Var) {
        this.b = b69Var;
    }

    @Override // defpackage.b69
    public void trace(String str) {
        a().trace(str);
    }

    @Override // defpackage.b69
    public void warn(String str) {
        a().warn(str);
    }

    @Override // defpackage.b69
    public void debug(String str, Object obj) {
        a().debug(str, obj);
    }

    @Override // defpackage.b69
    public void error(String str, Object obj) {
        a().error(str, obj);
    }

    @Override // defpackage.b69
    public void info(String str, Object obj) {
        a().info(str, obj);
    }

    @Override // defpackage.b69
    public boolean isDebugEnabled(vg9 vg9Var) {
        return a().isDebugEnabled(vg9Var);
    }

    @Override // defpackage.b69
    public boolean isErrorEnabled(vg9 vg9Var) {
        return a().isErrorEnabled(vg9Var);
    }

    @Override // defpackage.b69
    public boolean isInfoEnabled(vg9 vg9Var) {
        return a().isInfoEnabled(vg9Var);
    }

    @Override // defpackage.b69
    public boolean isTraceEnabled(vg9 vg9Var) {
        return a().isTraceEnabled(vg9Var);
    }

    @Override // defpackage.b69
    public boolean isWarnEnabled(vg9 vg9Var) {
        return a().isWarnEnabled(vg9Var);
    }

    @Override // defpackage.b69
    public void trace(String str, Object obj) {
        a().trace(str, obj);
    }

    @Override // defpackage.b69
    public void warn(String str, Object obj) {
        a().warn(str, obj);
    }

    @Override // defpackage.b69
    public void debug(String str, Object obj, Object obj2) {
        a().debug(str, obj, obj2);
    }

    @Override // defpackage.b69
    public void error(String str, Object obj, Object obj2) {
        a().error(str, obj, obj2);
    }

    @Override // defpackage.b69
    public void info(String str, Object obj, Object obj2) {
        a().info(str, obj, obj2);
    }

    @Override // defpackage.b69
    public void trace(String str, Object obj, Object obj2) {
        a().trace(str, obj, obj2);
    }

    @Override // defpackage.b69
    public void warn(String str, Object obj, Object obj2) {
        a().warn(str, obj, obj2);
    }

    @Override // defpackage.b69
    public void debug(String str, Object... objArr) {
        a().debug(str, objArr);
    }

    @Override // defpackage.b69
    public void error(String str, Object... objArr) {
        a().error(str, objArr);
    }

    @Override // defpackage.b69
    public void info(String str, Object... objArr) {
        a().info(str, objArr);
    }

    @Override // defpackage.b69
    public void trace(String str, Object... objArr) {
        a().trace(str, objArr);
    }

    @Override // defpackage.b69
    public void warn(String str, Object... objArr) {
        a().warn(str, objArr);
    }

    @Override // defpackage.b69
    public void debug(String str, Throwable th) {
        a().debug(str, th);
    }

    @Override // defpackage.b69
    public void error(String str, Throwable th) {
        a().error(str, th);
    }

    @Override // defpackage.b69
    public void info(String str, Throwable th) {
        a().info(str, th);
    }

    @Override // defpackage.b69
    public void trace(String str, Throwable th) {
        a().trace(str, th);
    }

    @Override // defpackage.b69
    public void warn(String str, Throwable th) {
        a().warn(str, th);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str) {
        a().debug(vg9Var, str);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str) {
        a().error(vg9Var, str);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str) {
        a().info(vg9Var, str);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str) {
        a().trace(vg9Var, str);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str) {
        a().warn(vg9Var, str);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Object obj) {
        a().debug(vg9Var, str, obj);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Object obj) {
        a().error(vg9Var, str, obj);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Object obj) {
        a().info(vg9Var, str, obj);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Object obj) {
        a().trace(vg9Var, str, obj);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Object obj) {
        a().warn(vg9Var, str, obj);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Object obj, Object obj2) {
        a().debug(vg9Var, str, obj, obj2);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Object obj, Object obj2) {
        a().error(vg9Var, str, obj, obj2);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Object obj, Object obj2) {
        a().info(vg9Var, str, obj, obj2);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Object obj, Object obj2) {
        a().trace(vg9Var, str, obj, obj2);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Object obj, Object obj2) {
        a().warn(vg9Var, str, obj, obj2);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Object... objArr) {
        a().debug(vg9Var, str, objArr);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Object... objArr) {
        a().error(vg9Var, str, objArr);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Object... objArr) {
        a().info(vg9Var, str, objArr);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Object... objArr) {
        a().trace(vg9Var, str, objArr);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Object... objArr) {
        a().warn(vg9Var, str, objArr);
    }

    @Override // defpackage.b69
    public void debug(vg9 vg9Var, String str, Throwable th) {
        a().debug(vg9Var, str, th);
    }

    @Override // defpackage.b69
    public void error(vg9 vg9Var, String str, Throwable th) {
        a().error(vg9Var, str, th);
    }

    @Override // defpackage.b69
    public void info(vg9 vg9Var, String str, Throwable th) {
        a().info(vg9Var, str, th);
    }

    @Override // defpackage.b69
    public void trace(vg9 vg9Var, String str, Throwable th) {
        a().trace(vg9Var, str, th);
    }

    @Override // defpackage.b69
    public void warn(vg9 vg9Var, String str, Throwable th) {
        a().warn(vg9Var, str, th);
    }
}
