package defpackage;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public class lx4 {
    public static final Logger f = Logger.getLogger(lx4.class.getName());
    public final String a;
    public final Executor b;
    public final rof c;
    public final sof d;
    public final d84 e;

    public static final class a implements rof {
        public static final a a = new a();

        private static Logger logger(qof context) {
            return Logger.getLogger(lx4.class.getName() + "." + context.getEventBus().identifier());
        }

        private static String message(qof context) {
            Method subscriberMethod = context.getSubscriberMethod();
            return "Exception thrown by subscriber method " + subscriberMethod.getName() + '(' + subscriberMethod.getParameterTypes()[0].getName() + ") on subscriber " + context.getSubscriber() + " when dispatching event: " + context.getEvent();
        }

        @Override // defpackage.rof
        public void handleException(Throwable exception, qof context) {
            Logger logger = logger(context);
            Level level = Level.SEVERE;
            if (logger.isLoggable(level)) {
                logger.log(level, message(context), exception);
            }
        }
    }

    public lx4() {
        this("default");
    }

    public final Executor a() {
        return this.b;
    }

    public void b(Throwable e, qof context) {
        bqc.checkNotNull(e);
        bqc.checkNotNull(context);
        try {
            this.c.handleException(e, context);
        } catch (Throwable th) {
            f.log(Level.SEVERE, String.format(Locale.ROOT, "Exception %s thrown while handling exception: %s", th, e), th);
        }
    }

    public final String identifier() {
        return this.a;
    }

    public void post(Object event) {
        Iterator<lof> itC = this.d.c(event);
        if (itC.hasNext()) {
            this.e.a(event, itC);
        } else {
            if (event instanceof gi3) {
                return;
            }
            post(new gi3(this, event));
        }
    }

    public void register(Object object) {
        this.d.e(object);
    }

    public String toString() {
        return tia.toStringHelper(this).addValue(this.a).toString();
    }

    public void unregister(Object object) {
        this.d.f(object);
    }

    public lx4(String identifier) {
        this(identifier, sia.directExecutor(), d84.d(), a.a);
    }

    public lx4(rof exceptionHandler) {
        this("default", sia.directExecutor(), d84.d(), exceptionHandler);
    }

    public lx4(String identifier, Executor executor, d84 dispatcher, rof exceptionHandler) {
        this.d = new sof(this);
        this.a = (String) bqc.checkNotNull(identifier);
        this.b = (Executor) bqc.checkNotNull(executor);
        this.e = (d84) bqc.checkNotNull(dispatcher);
        this.c = (rof) bqc.checkNotNull(exceptionHandler);
    }
}
