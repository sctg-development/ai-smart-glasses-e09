package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class vs1 {
    public static final Logger f = Logger.getLogger(os1.class.getName());
    public final Object a = new Object();
    public final jy7 b;

    @i07("lock")
    @i1b
    public final Collection<kx7.c.b> c;
    public final long d;

    @i07("lock")
    public int e;

    public class a extends ArrayDeque<kx7.c.b> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
        @i07("lock")
        public boolean add(kx7.c.b bVar) {
            if (size() == this.a) {
                removeFirst();
            }
            vs1.a(vs1.this);
            return super.add(bVar);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kx7.c.b.EnumC0479b.values().length];
            a = iArr;
            try {
                iArr[kx7.c.b.EnumC0479b.CT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[kx7.c.b.EnumC0479b.CT_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public vs1(jy7 jy7Var, int i, long j, String str) {
        bqc.checkNotNull(str, "description");
        this.b = (jy7) bqc.checkNotNull(jy7Var, "logId");
        if (i > 0) {
            this.c = new a(i);
        } else {
            this.c = null;
        }
        this.d = j;
        e(new kx7.c.b.a().setDescription(str + " created").setSeverity(kx7.c.b.EnumC0479b.CT_INFO).setTimestampNanos(j).build());
    }

    public static /* synthetic */ int a(vs1 vs1Var) {
        int i = vs1Var.e;
        vs1Var.e = i + 1;
        return i;
    }

    public static void d(jy7 jy7Var, Level level, String str) {
        Logger logger = f;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + jy7Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public jy7 b() {
        return this.b;
    }

    public boolean c() {
        boolean z;
        synchronized (this.a) {
            z = this.c != null;
        }
        return z;
    }

    public void e(kx7.c.b bVar) {
        Level level;
        int i = b.a[bVar.b.ordinal()];
        if (i != 1) {
            level = i != 2 ? Level.FINEST : Level.FINER;
        } else {
            level = Level.FINE;
        }
        f(bVar);
        d(this.b, level, bVar.a);
    }

    public void f(kx7.c.b bVar) {
        synchronized (this.a) {
            try {
                Collection<kx7.c.b> collection = this.c;
                if (collection != null) {
                    collection.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(kx7.b.a aVar) {
        synchronized (this.a) {
            try {
                if (this.c == null) {
                    return;
                }
                aVar.setChannelTrace(new kx7.c.a().setNumEventsLogged(this.e).setCreationTimeNanos(this.d).setEvents(new ArrayList(this.c)).build());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
