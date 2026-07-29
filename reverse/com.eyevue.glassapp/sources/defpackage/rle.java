package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class rle implements sle {
    public static final uo8 c = new uo8(rle.class);
    public static final tx8.a<e> d = new a();
    public static final tx8.a<e> e = new b();
    public final h a;
    public final qk7<fle> b;

    public class a implements tx8.a<e> {
        public String toString() {
            return "healthy()";
        }

        @Override // tx8.a
        public void call(e listener) {
            listener.healthy();
        }
    }

    public class b implements tx8.a<e> {
        public String toString() {
            return "stopped()";
        }

        @Override // tx8.a
        public void call(e listener) {
            listener.stopped();
        }
    }

    public static final class c extends Throwable {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public static final class d extends Throwable {
        public d(fle service) {
            super(service.toString(), service.failureCause(), false, false);
        }
    }

    public static abstract class e {
        public void failure(fle service) {
        }

        public void healthy() {
        }

        public void stopped() {
        }
    }

    public static final class f extends q4 {
        private f() {
        }

        @Override // defpackage.q4
        public void c() throws Exception {
            f();
        }

        @Override // defpackage.q4
        public void d() throws Exception {
            g();
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public static final class g extends fle.a {
        public final fle a;
        public final WeakReference<h> b;

        public g(fle service, WeakReference<h> state) {
            this.a = service;
            this.b = state;
        }

        @Override // fle.a
        public void failed(fle.b from, Throwable failure) throws Exception {
            h hVar = this.b.get();
            if (hVar != null) {
                if ((!(this.a instanceof f)) & (from != fle.b.STARTING)) {
                    rle.c.a().log(Level.SEVERE, "Service " + this.a + " has failed in the " + from + " state.", failure);
                }
                hVar.n(this.a, from, fle.b.FAILED);
            }
        }

        @Override // fle.a
        public void running() throws Exception {
            h hVar = this.b.get();
            if (hVar != null) {
                hVar.n(this.a, fle.b.STARTING, fle.b.RUNNING);
            }
        }

        @Override // fle.a
        public void starting() throws Exception {
            h hVar = this.b.get();
            if (hVar != null) {
                hVar.n(this.a, fle.b.NEW, fle.b.STARTING);
                if (this.a instanceof f) {
                    return;
                }
                rle.c.a().log(Level.FINE, "Starting {0}.", this.a);
            }
        }

        @Override // fle.a
        public void stopping(fle.b from) throws Exception {
            h hVar = this.b.get();
            if (hVar != null) {
                hVar.n(this.a, from, fle.b.STOPPING);
            }
        }

        @Override // fle.a
        public void terminated(fle.b from) throws Exception {
            h hVar = this.b.get();
            if (hVar != null) {
                if (!(this.a instanceof f)) {
                    rle.c.a().log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.a, from});
                }
                hVar.n(this.a, from, fle.b.TERMINATED);
            }
        }
    }

    public static final class h {
        public final pha a = new pha();

        @h07("monitor")
        public final one<fle.b, fle> b;

        @h07("monitor")
        public final nna<fle.b> c;

        @h07("monitor")
        public final IdentityHashMap<fle, vhf> d;

        @h07("monitor")
        public boolean e;

        @h07("monitor")
        public boolean f;
        public final int g;
        public final pha.a h;
        public final pha.a i;
        public final tx8<e> j;

        public class a implements bn6<Map.Entry<fle, Long>, Long> {
            public a() {
            }

            @Override // defpackage.bn6
            public Long apply(Map.Entry<fle, Long> input) {
                return input.getValue();
            }
        }

        public class b implements tx8.a<e> {
            public final /* synthetic */ fle a;
            public final /* synthetic */ h b;

            public b(final h this$0, final fle val$service) {
                this.a = val$service;
                this.b = this$0;
            }

            public String toString() {
                return "failed({service=" + this.a + "})";
            }

            @Override // tx8.a
            public void call(e listener) {
                listener.failure(this.a);
            }
        }

        public final class c extends pha.a {
            public c() {
                super(h.this.a);
            }

            @Override // pha.a
            @h07("ServiceManagerState.this.monitor")
            public boolean isSatisfied() {
                int iCount = h.this.c.count(fle.b.RUNNING);
                h hVar = h.this;
                return iCount == hVar.g || hVar.c.contains(fle.b.STOPPING) || h.this.c.contains(fle.b.TERMINATED) || h.this.c.contains(fle.b.FAILED);
            }
        }

        public final class d extends pha.a {
            public d() {
                super(h.this.a);
            }

            @Override // pha.a
            @h07("ServiceManagerState.this.monitor")
            public boolean isSatisfied() {
                return h.this.c.count(fle.b.TERMINATED) + h.this.c.count(fle.b.FAILED) == h.this.g;
            }
        }

        public h(gk7<fle> services) {
            one<fle.b, fle> oneVarBuild = fna.enumKeys(fle.b.class).linkedHashSetValues().build();
            this.b = oneVarBuild;
            this.c = oneVarBuild.keys();
            this.d = new IdentityHashMap<>();
            this.h = new c();
            this.i = new d();
            this.j = new tx8<>();
            this.g = services.size();
            oneVarBuild.putAll(fle.b.NEW, services);
        }

        public void a(e listener, Executor executor) {
            this.j.addListener(listener, executor);
        }

        public void b() {
            this.a.enterWhenUninterruptibly(this.h);
            try {
                f();
            } finally {
                this.a.leave();
            }
        }

        public void c(long timeout, TimeUnit unit) throws TimeoutException {
            this.a.enter();
            try {
                if (this.a.waitForUninterruptibly(this.h, timeout, unit)) {
                    f();
                    this.a.leave();
                } else {
                    throw new TimeoutException("Timeout waiting for the services to become healthy. The following services have not started: " + hna.filterKeys((one) this.b, vqc.in(ml7.of(fle.b.NEW, fle.b.STARTING))));
                }
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        public void d() {
            this.a.enterWhenUninterruptibly(this.i);
            this.a.leave();
        }

        public void e(long timeout, TimeUnit unit) throws TimeoutException {
            this.a.enter();
            try {
                if (this.a.waitForUninterruptibly(this.i, timeout, unit)) {
                    this.a.leave();
                    return;
                }
                throw new TimeoutException("Timeout waiting for the services to stop. The following services have not stopped: " + hna.filterKeys((one) this.b, vqc.not(vqc.in(EnumSet.of(fle.b.TERMINATED, fle.b.FAILED)))));
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        @h07("monitor")
        public void f() {
            nna<fle.b> nnaVar = this.c;
            fle.b bVar = fle.b.RUNNING;
            if (nnaVar.count(bVar) != this.g) {
                IllegalStateException illegalStateException = new IllegalStateException("Expected to be healthy after starting. The following services are not running: " + hna.filterKeys((one) this.b, vqc.not(vqc.equalTo(bVar))));
                Iterator<fle> it = this.b.get(fle.b.FAILED).iterator();
                while (it.hasNext()) {
                    illegalStateException.addSuppressed(new d(it.next()));
                }
                throw illegalStateException;
            }
        }

        public void g() throws Exception {
            bqc.checkState(!this.a.isOccupiedByCurrentThread(), "It is incorrect to execute listeners with the monitor held.");
            this.j.dispatch();
        }

        public void h(final fle service) {
            this.j.enqueue(new b(this, service));
        }

        public void i() {
            this.j.enqueue(rle.d);
        }

        public void j() {
            this.j.enqueue(rle.e);
        }

        public void k() {
            this.a.enter();
            try {
                if (!this.f) {
                    this.e = true;
                    this.a.leave();
                    return;
                }
                ArrayList arrayListNewArrayList = dy8.newArrayList();
                i3h<fle> it = l().values().iterator();
                while (it.hasNext()) {
                    fle next = it.next();
                    if (next.state() != fle.b.NEW) {
                        arrayListNewArrayList.add(next);
                    }
                }
                throw new IllegalArgumentException("Services started transitioning asynchronously before the ServiceManager was constructed: " + arrayListNewArrayList);
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        public pl7<fle.b, fle> l() {
            pl7.a aVarBuilder = pl7.builder();
            this.a.enter();
            try {
                for (Map.Entry<fle.b, fle> entry : this.b.entries()) {
                    if (!(entry.getValue() instanceof f)) {
                        aVarBuilder.put((Map.Entry) entry);
                    }
                }
                this.a.leave();
                return aVarBuilder.build();
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        public uk7<fle, Long> m() {
            this.a.enter();
            try {
                ArrayList arrayListNewArrayListWithCapacity = dy8.newArrayListWithCapacity(this.d.size());
                for (Map.Entry<fle, vhf> entry : this.d.entrySet()) {
                    fle key = entry.getKey();
                    vhf value = entry.getValue();
                    if (!value.isRunning() && !(key instanceof f)) {
                        arrayListNewArrayListWithCapacity.add(lg9.immutableEntry(key, Long.valueOf(value.elapsed(TimeUnit.MILLISECONDS))));
                    }
                }
                this.a.leave();
                Collections.sort(arrayListNewArrayListWithCapacity, wqb.natural().onResultOf(new a()));
                return uk7.copyOf(arrayListNewArrayListWithCapacity);
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        public void n(final fle service, fle.b from, fle.b to) throws Exception {
            bqc.checkNotNull(service);
            bqc.checkArgument(from != to);
            this.a.enter();
            try {
                this.f = true;
                if (this.e) {
                    bqc.checkState(this.b.remove(from, service), "Service %s not at the expected location in the state map %s", service, from);
                    bqc.checkState(this.b.put(to, service), "Service %s in the state map unexpectedly at %s", service, to);
                    vhf vhfVarCreateStarted = this.d.get(service);
                    if (vhfVarCreateStarted == null) {
                        vhfVarCreateStarted = vhf.createStarted();
                        this.d.put(service, vhfVarCreateStarted);
                    }
                    fle.b bVar = fle.b.RUNNING;
                    if (to.compareTo(bVar) >= 0 && vhfVarCreateStarted.isRunning()) {
                        vhfVarCreateStarted.stop();
                        if (!(service instanceof f)) {
                            rle.c.a().log(Level.FINE, "Started {0} in {1}.", new Object[]{service, vhfVarCreateStarted});
                        }
                    }
                    fle.b bVar2 = fle.b.FAILED;
                    if (to == bVar2) {
                        h(service);
                    }
                    if (this.c.count(bVar) == this.g) {
                        i();
                    } else if (this.c.count(fle.b.TERMINATED) + this.c.count(bVar2) == this.g) {
                        j();
                    }
                }
            } finally {
                this.a.leave();
                g();
            }
        }

        public void o(fle service) {
            this.a.enter();
            try {
                if (this.d.get(service) == null) {
                    this.d.put(service, vhf.createStarted());
                }
            } finally {
                this.a.leave();
            }
        }
    }

    public rle(Iterable<? extends fle> services) {
        qk7<fle> qk7VarCopyOf = qk7.copyOf(services);
        if (qk7VarCopyOf.isEmpty()) {
            a aVar = null;
            c.a().log(Level.WARNING, "ServiceManager configured with no services.  Is your application configured properly?", (Throwable) new c(aVar));
            qk7VarCopyOf = qk7.of(new f(aVar));
        }
        h hVar = new h(qk7VarCopyOf);
        this.a = hVar;
        this.b = qk7VarCopyOf;
        WeakReference weakReference = new WeakReference(hVar);
        i3h<fle> it = qk7VarCopyOf.iterator();
        while (it.hasNext()) {
            fle next = it.next();
            next.addListener(new g(next, weakReference), sia.directExecutor());
            bqc.checkArgument(next.state() == fle.b.NEW, "Can only manage NEW services, %s", next);
        }
        this.a.k();
    }

    public void addListener(e listener, Executor executor) {
        this.a.a(listener, executor);
    }

    public void awaitHealthy() {
        this.a.b();
    }

    public void awaitStopped() {
        this.a.d();
    }

    public boolean isHealthy() {
        i3h<fle> it = this.b.iterator();
        while (it.hasNext()) {
            if (!it.next().isRunning()) {
                return false;
            }
        }
        return true;
    }

    @vn1
    public rle startAsync() {
        i3h<fle> it = this.b.iterator();
        while (it.hasNext()) {
            bqc.checkState(it.next().state() == fle.b.NEW, "Not all services are NEW, cannot start %s", this);
        }
        i3h<fle> it2 = this.b.iterator();
        while (it2.hasNext()) {
            fle next = it2.next();
            try {
                this.a.o(next);
                next.startAsync();
            } catch (IllegalStateException e2) {
                c.a().log(Level.WARNING, "Unable to start Service " + next, (Throwable) e2);
            }
        }
        return this;
    }

    public uk7<fle, Long> startupTimes() {
        return this.a.m();
    }

    @vn1
    public rle stopAsync() {
        i3h<fle> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().stopAsync();
        }
        return this;
    }

    public String toString() {
        return tia.toStringHelper((Class<?>) rle.class).add("services", p82.filter(this.b, vqc.not(vqc.instanceOf(f.class)))).toString();
    }

    public void awaitHealthy(long timeout, TimeUnit unit) throws TimeoutException {
        this.a.c(timeout, unit);
    }

    public void awaitStopped(long timeout, TimeUnit unit) throws TimeoutException {
        this.a.e(timeout, unit);
    }

    @Override // defpackage.sle
    public pl7<fle.b, fle> servicesByState() {
        return this.a.l();
    }
}
