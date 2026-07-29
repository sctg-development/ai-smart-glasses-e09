package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class xof extends AtomicInteger implements vof {
    private static final long serialVersionUID = -2189523197179400958L;
    public boolean C;
    public vof a;
    public long b;
    public final AtomicReference<vof> c = new AtomicReference<>();
    public final AtomicLong d = new AtomicLong();
    public final AtomicLong e = new AtomicLong();
    public final boolean f;
    public volatile boolean m;

    public xof(boolean z) {
        this.f = z;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        b();
    }

    public final void b() {
        int iAddAndGet = 1;
        long jAddCap = 0;
        vof vofVar = null;
        do {
            vof andSet = this.c.get();
            if (andSet != null) {
                andSet = this.c.getAndSet(null);
            }
            long andSet2 = this.d.get();
            if (andSet2 != 0) {
                andSet2 = this.d.getAndSet(0L);
            }
            long andSet3 = this.e.get();
            if (andSet3 != 0) {
                andSet3 = this.e.getAndSet(0L);
            }
            vof vofVar2 = this.a;
            if (this.m) {
                if (vofVar2 != null) {
                    vofVar2.cancel();
                    this.a = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jAddCap2 = this.b;
                if (jAddCap2 != Long.MAX_VALUE) {
                    jAddCap2 = xm0.addCap(jAddCap2, andSet2);
                    if (jAddCap2 != Long.MAX_VALUE) {
                        jAddCap2 -= andSet3;
                        if (jAddCap2 < 0) {
                            cpf.reportMoreProduced(jAddCap2);
                            jAddCap2 = 0;
                        }
                    }
                    this.b = jAddCap2;
                }
                if (andSet != null) {
                    if (vofVar2 != null && this.f) {
                        vofVar2.cancel();
                    }
                    this.a = andSet;
                    if (jAddCap2 != 0) {
                        jAddCap = xm0.addCap(jAddCap, jAddCap2);
                        vofVar = andSet;
                    }
                } else if (vofVar2 != null && andSet2 != 0) {
                    jAddCap = xm0.addCap(jAddCap, andSet2);
                    vofVar = vofVar2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jAddCap != 0) {
            vofVar.request(jAddCap);
        }
    }

    public void cancel() {
        if (this.m) {
            return;
        }
        this.m = true;
        a();
    }

    public final boolean isCancelled() {
        return this.m;
    }

    public final boolean isUnbounded() {
        return this.C;
    }

    public final void produced(long j) {
        if (this.C) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            xm0.add(this.e, j);
            a();
            return;
        }
        long j2 = this.b;
        if (j2 != Long.MAX_VALUE) {
            long j3 = j2 - j;
            if (j3 < 0) {
                cpf.reportMoreProduced(j3);
                j3 = 0;
            }
            this.b = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        b();
    }

    @Override // defpackage.vof
    public final void request(long j) {
        if (!cpf.validate(j) || this.C) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            xm0.add(this.d, j);
            a();
            return;
        }
        long j2 = this.b;
        if (j2 != Long.MAX_VALUE) {
            long jAddCap = xm0.addCap(j2, j);
            this.b = jAddCap;
            if (jAddCap == Long.MAX_VALUE) {
                this.C = true;
            }
        }
        vof vofVar = this.a;
        if (decrementAndGet() != 0) {
            b();
        }
        if (vofVar != null) {
            vofVar.request(j);
        }
    }

    public final void setSubscription(vof vofVar) {
        if (this.m) {
            vofVar.cancel();
            return;
        }
        d3b.requireNonNull(vofVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            vof andSet = this.c.getAndSet(vofVar);
            if (andSet != null && this.f) {
                andSet.cancel();
            }
            a();
            return;
        }
        vof vofVar2 = this.a;
        if (vofVar2 != null && this.f) {
            vofVar2.cancel();
        }
        this.a = vofVar;
        long j = this.b;
        if (decrementAndGet() != 0) {
            b();
        }
        if (j != 0) {
            vofVar.request(j);
        }
    }
}
