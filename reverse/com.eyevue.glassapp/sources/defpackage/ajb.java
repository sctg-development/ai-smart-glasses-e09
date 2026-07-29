package defpackage;

import android.content.Context;
import com.liulishuo.okdownload.OkDownloadProvider;

/* JADX INFO: loaded from: classes5.dex */
public class ajb {

    @nrf({"StaticFieldLeak"})
    public static volatile ajb j;
    public final ke4 a;
    public final qm1 b;
    public final pb1 c;
    public final ge4.b d;
    public final if4.a e;
    public final fvc f;
    public final qf4 g;
    public final Context h;

    @l1b
    public ef4 i;

    public static class a {
        public ke4 a;
        public qm1 b;
        public pf4 c;
        public ge4.b d;
        public fvc e;
        public qf4 f;
        public if4.a g;
        public ef4 h;
        public final Context i;

        public a(@kya Context context) {
            this.i = context.getApplicationContext();
        }

        public ajb build() {
            if (this.a == null) {
                this.a = new ke4();
            }
            if (this.b == null) {
                this.b = new qm1();
            }
            if (this.c == null) {
                this.c = u8h.createDefaultDatabase(this.i);
            }
            if (this.d == null) {
                this.d = u8h.createDefaultConnectionFactory();
            }
            if (this.g == null) {
                this.g = new sf4.a();
            }
            if (this.e == null) {
                this.e = new fvc();
            }
            if (this.f == null) {
                this.f = new qf4();
            }
            ajb ajbVar = new ajb(this.i, this.a, this.b, this.c, this.d, this.g, this.e, this.f);
            ajbVar.setMonitor(this.h);
            u8h.d("OkDownload", "downloadStore[" + this.c + "] connectionFactory[" + this.d);
            return ajbVar;
        }

        public a callbackDispatcher(qm1 qm1Var) {
            this.b = qm1Var;
            return this;
        }

        public a connectionFactory(ge4.b bVar) {
            this.d = bVar;
            return this;
        }

        public a downloadDispatcher(ke4 ke4Var) {
            this.a = ke4Var;
            return this;
        }

        public a downloadStore(pf4 pf4Var) {
            this.c = pf4Var;
            return this;
        }

        public a downloadStrategy(qf4 qf4Var) {
            this.f = qf4Var;
            return this;
        }

        public a monitor(ef4 ef4Var) {
            this.h = ef4Var;
            return this;
        }

        public a outputStreamFactory(if4.a aVar) {
            this.g = aVar;
            return this;
        }

        public a processFileStrategy(fvc fvcVar) {
            this.e = fvcVar;
            return this;
        }
    }

    public ajb(Context context, ke4 ke4Var, qm1 qm1Var, pf4 pf4Var, ge4.b bVar, if4.a aVar, fvc fvcVar, qf4 qf4Var) {
        this.h = context;
        this.a = ke4Var;
        this.b = qm1Var;
        this.c = pf4Var;
        this.d = bVar;
        this.e = aVar;
        this.f = fvcVar;
        this.g = qf4Var;
        ke4Var.setDownloadStore(u8h.createRemitDatabase(pf4Var));
    }

    public static void setSingletonInstance(@kya ajb ajbVar) {
        if (j != null) {
            throw new IllegalArgumentException("OkDownload must be null.");
        }
        synchronized (ajb.class) {
            try {
                if (j != null) {
                    throw new IllegalArgumentException("OkDownload must be null.");
                }
                j = ajbVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ajb with() {
        if (j == null) {
            synchronized (ajb.class) {
                try {
                    if (j == null) {
                        Context context = OkDownloadProvider.a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        j = new a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public pb1 breakpointStore() {
        return this.c;
    }

    public qm1 callbackDispatcher() {
        return this.b;
    }

    public ge4.b connectionFactory() {
        return this.d;
    }

    public Context context() {
        return this.h;
    }

    public ke4 downloadDispatcher() {
        return this.a;
    }

    public qf4 downloadStrategy() {
        return this.g;
    }

    @l1b
    public ef4 getMonitor() {
        return this.i;
    }

    public if4.a outputStreamFactory() {
        return this.e;
    }

    public fvc processFileStrategy() {
        return this.f;
    }

    public void setMonitor(@l1b ef4 ef4Var) {
        this.i = ef4Var;
    }
}
