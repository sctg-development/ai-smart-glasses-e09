package defpackage;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes6.dex */
public final class ps1 extends os1 {
    public final vs1 a;
    public final jbg b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[os1.a.values().length];
            a = iArr;
            try {
                iArr[os1.a.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[os1.a.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[os1.a.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ps1(vs1 vs1Var, jbg jbgVar) {
        this.a = (vs1) bqc.checkNotNull(vs1Var, "tracer");
        this.b = (jbg) bqc.checkNotNull(jbgVar, androidx.appcompat.widget.a.s);
    }

    public static void a(jy7 jy7Var, os1.a aVar, String str) {
        Level javaLogLevel = toJavaLogLevel(aVar);
        if (vs1.f.isLoggable(javaLogLevel)) {
            vs1.d(jy7Var, javaLogLevel, str);
        }
    }

    public static void b(jy7 jy7Var, os1.a aVar, String str, Object... objArr) {
        Level javaLogLevel = toJavaLogLevel(aVar);
        if (vs1.f.isLoggable(javaLogLevel)) {
            vs1.d(jy7Var, javaLogLevel, MessageFormat.format(str, objArr));
        }
    }

    private boolean isTraceable(os1.a aVar) {
        return aVar != os1.a.DEBUG && this.a.c();
    }

    private static Level toJavaLogLevel(os1.a aVar) {
        int i = a.a[aVar.ordinal()];
        if (i == 1 || i == 2) {
            return Level.FINE;
        }
        return i != 3 ? Level.FINEST : Level.FINER;
    }

    private static kx7.c.b.EnumC0479b toTracerSeverity(os1.a aVar) {
        int i = a.a[aVar.ordinal()];
        if (i != 1) {
            return i != 2 ? kx7.c.b.EnumC0479b.CT_INFO : kx7.c.b.EnumC0479b.CT_WARNING;
        }
        return kx7.c.b.EnumC0479b.CT_ERROR;
    }

    private void trace(os1.a aVar, String str) {
        if (aVar == os1.a.DEBUG) {
            return;
        }
        this.a.f(new kx7.c.b.a().setDescription(str).setSeverity(toTracerSeverity(aVar)).setTimestampNanos(this.b.currentTimeNanos()).build());
    }

    @Override // defpackage.os1
    public void log(os1.a aVar, String str) {
        a(this.a.b(), aVar, str);
        if (isTraceable(aVar)) {
            trace(aVar, str);
        }
    }

    @Override // defpackage.os1
    public void log(os1.a aVar, String str, Object... objArr) {
        log(aVar, (isTraceable(aVar) || vs1.f.isLoggable(toJavaLogLevel(aVar))) ? MessageFormat.format(str, objArr) : null);
    }
}
