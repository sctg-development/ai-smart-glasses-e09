package defpackage;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class kke extends xje<kke> {
    public static final Logger u = Logger.getLogger(kke.class.getName());
    public static final m3b<? extends Executor> v = ere.forResource(b07.K);
    public static final e27 w = new c();
    public static final gk3 x = gk3.getDefaultInstance();
    public static final no2 y = no2.getDefaultInstance();
    public static final long z = TimeUnit.SECONDS.toMillis(120);
    public final b e;

    @i1b
    public zz0 q;

    @i1b
    public zje t;
    public final cy7.b a = new cy7.b();
    public final List<cle> b = new ArrayList();
    public final List<lke> c = new ArrayList();
    public final List<xke.a> d = new ArrayList();
    public e27 f = w;
    public m3b<? extends Executor> g = v;
    public gk3 h = x;
    public no2 i = y;
    public long j = z;
    public ii3.c k = ii3.getSystemTicker();
    public boolean l = true;
    public boolean m = true;
    public boolean n = true;
    public boolean o = false;
    public boolean p = true;
    public kx7 r = kx7.instance();
    public fm1.b s = fm1.getDefaultFactory();

    public interface b {
        vy7 buildClientTransportServers(List<? extends xke.a> list);
    }

    public static final class c extends e27 {
        private c() {
        }

        @Override // defpackage.e27
        public List<rke> getServices() {
            return Collections.emptyList();
        }

        @Override // defpackage.e27
        @i1b
        public oke<?, ?> lookupMethod(String str, @i1b String str2) {
            return null;
        }
    }

    public kke(b bVar) {
        this.e = (b) bqc.checkNotNull(bVar, "clientTransportServersBuilder");
    }

    @ka4("ClientTransportServersBuilder is required, use a constructor")
    public static xje<?> forPort(int i) {
        throw new UnsupportedOperationException("ClientTransportServersBuilder is required, use a constructor");
    }

    @nkh
    public List<? extends xke.a> a() {
        boolean z2;
        xke.a aVar;
        ArrayList arrayList = new ArrayList();
        List<lke> serverInterceptors = by7.getServerInterceptors();
        List<xke.a> serverStreamTracerFactories = by7.getServerStreamTracerFactories();
        if (serverInterceptors != null) {
            arrayList.addAll(serverStreamTracerFactories);
            this.c.addAll(serverInterceptors);
            z2 = true;
        } else {
            z2 = false;
        }
        xke.a aVar2 = null;
        if (!z2 && this.l) {
            try {
                Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
                Class cls2 = Boolean.TYPE;
                aVar = (xke.a) cls.getDeclaredMethod("getServerStreamTracerFactory", cls2, cls2, cls2).invoke(null, Boolean.valueOf(this.m), Boolean.valueOf(this.n), Boolean.valueOf(this.o));
            } catch (ClassNotFoundException e) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
                aVar = null;
            } catch (IllegalAccessException e2) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
                aVar = null;
            } catch (NoSuchMethodException e3) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
                aVar = null;
            } catch (InvocationTargetException e4) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
                aVar = null;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        if (!z2 && this.p) {
            try {
                aVar2 = (xke.a) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getServerStreamTracerFactory", null).invoke(null, null);
            } catch (ClassNotFoundException e5) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (IllegalAccessException e6) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            } catch (NoSuchMethodException e7) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
            } catch (InvocationTargetException e8) {
                u.log(Level.FINE, "Unable to apply census stats", (Throwable) e8);
            }
            if (aVar2 != null) {
                arrayList.add(aVar2);
            }
        }
        arrayList.addAll(this.d);
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }

    @Override // defpackage.xje
    public wje build() {
        return new jke(this, this.e.buildClientTransportServers(a()), ax2.f);
    }

    public kx7 getChannelz() {
        return this.r;
    }

    public m3b<? extends Executor> getExecutorPool() {
        return this.g;
    }

    public void setDeadlineTicker(ii3.c cVar) {
        this.k = (ii3.c) bqc.checkNotNull(cVar, "ticker");
    }

    public void setStatsEnabled(boolean z2) {
        this.l = z2;
    }

    public void setStatsRecordFinishedRpcs(boolean z2) {
        this.n = z2;
    }

    public void setStatsRecordRealTimeMetrics(boolean z2) {
        this.o = z2;
    }

    public void setStatsRecordStartedRpcs(boolean z2) {
        this.m = z2;
    }

    public void setTracingEnabled(boolean z2) {
        this.p = z2;
    }

    @Override // defpackage.xje
    public kke addStreamTracerFactory(xke.a aVar) {
        this.d.add((xke.a) bqc.checkNotNull(aVar, "factory"));
        return this;
    }

    @Override // defpackage.xje
    public kke addTransportFilter(cle cleVar) {
        this.b.add((cle) bqc.checkNotNull(cleVar, "filter"));
        return this;
    }

    @Override // defpackage.xje
    public kke callExecutor(zje zjeVar) {
        this.t = (zje) bqc.checkNotNull(zjeVar);
        return this;
    }

    @Override // defpackage.xje
    public kke compressorRegistry(@i1b no2 no2Var) {
        if (no2Var == null) {
            no2Var = y;
        }
        this.i = no2Var;
        return this;
    }

    @Override // defpackage.xje
    public kke decompressorRegistry(@i1b gk3 gk3Var) {
        if (gk3Var == null) {
            gk3Var = x;
        }
        this.h = gk3Var;
        return this;
    }

    @Override // defpackage.xje
    public kke directExecutor() {
        return executor(sia.directExecutor());
    }

    @Override // defpackage.xje
    public kke executor(@i1b Executor executor) {
        this.g = executor != null ? new zq5<>(executor) : v;
        return this;
    }

    @Override // defpackage.xje
    public kke fallbackHandlerRegistry(@i1b e27 e27Var) {
        if (e27Var == null) {
            e27Var = w;
        }
        this.f = e27Var;
        return this;
    }

    @Override // defpackage.xje
    public kke handshakeTimeout(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "handshake timeout is %s, but must be positive", j);
        this.j = ((TimeUnit) bqc.checkNotNull(timeUnit, "unit")).toMillis(j);
        return this;
    }

    @Override // defpackage.xje
    public kke intercept(lke lkeVar) {
        this.c.add((lke) bqc.checkNotNull(lkeVar, "interceptor"));
        return this;
    }

    @Override // defpackage.xje
    public kke setBinaryLog(@i1b zz0 zz0Var) {
        this.q = zz0Var;
        return this;
    }

    @Override // defpackage.xje
    public kke useTransportSecurity(File file, File file2) {
        throw new UnsupportedOperationException("TLS not supported in ServerImplBuilder");
    }

    @Override // defpackage.xje
    public kke addService(rke rkeVar) {
        this.a.a((rke) bqc.checkNotNull(rkeVar, "service"));
        return this;
    }

    @Override // defpackage.xje
    public kke addService(j01 j01Var) {
        return addService(((j01) bqc.checkNotNull(j01Var, "bindableService")).bindService());
    }
}
