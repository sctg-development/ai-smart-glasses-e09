package defpackage;

import androidx.work.ListenableWorker;
import androidx.work.b;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class oxh {
    public static final long d = 30000;

    @nrf({"MinMaxConstant"})
    public static final long e = 18000000;

    @nrf({"MinMaxConstant"})
    public static final long f = 10000;

    @kya
    public UUID a;

    @kya
    public rxh b;

    @kya
    public Set<String> c;

    @fpd({fpd.a.LIBRARY_GROUP})
    public oxh(@kya UUID id, @kya rxh workSpec, @kya Set<String> tags) {
        this.a = id;
        this.b = workSpec;
        this.c = tags;
    }

    @kya
    public UUID getId() {
        return this.a;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public String getStringId() {
        return this.a.toString();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public Set<String> getTags() {
        return this.c;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public rxh getWorkSpec() {
        return this.b;
    }

    public static abstract class a<B extends a<?, ?>, W extends oxh> {
        public rxh c;
        public Class<? extends ListenableWorker> e;
        public boolean a = false;
        public Set<String> d = new HashSet();
        public UUID b = UUID.randomUUID();

        public a(@kya Class<? extends ListenableWorker> workerClass) {
            this.e = workerClass;
            this.c = new rxh(this.b.toString(), workerClass.getName());
            addTag(workerClass.getName());
        }

        @kya
        public abstract W a();

        @kya
        public final B addTag(@kya String str) {
            this.d.add(str);
            return (B) b();
        }

        @kya
        public abstract B b();

        @kya
        public final W build() {
            W w = (W) a();
            lu2 lu2Var = this.c.j;
            boolean z = lu2Var.hasContentUriTriggers() || lu2Var.requiresBatteryNotLow() || lu2Var.requiresCharging() || lu2Var.requiresDeviceIdle();
            rxh rxhVar = this.c;
            if (rxhVar.q) {
                if (z) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (rxhVar.g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.b = UUID.randomUUID();
            rxh rxhVar2 = new rxh(this.c);
            this.c = rxhVar2;
            rxhVar2.a = this.b.toString();
            return w;
        }

        @kya
        public final B keepResultsForAtLeast(long j, @kya TimeUnit timeUnit) {
            this.c.o = timeUnit.toMillis(j);
            return (B) b();
        }

        @kya
        public final B setBackoffCriteria(@kya tm0 tm0Var, long j, @kya TimeUnit timeUnit) {
            this.a = true;
            rxh rxhVar = this.c;
            rxhVar.l = tm0Var;
            rxhVar.setBackoffDelayDuration(timeUnit.toMillis(j));
            return (B) b();
        }

        @kya
        public final B setConstraints(@kya lu2 lu2Var) {
            this.c.j = lu2Var;
            return (B) b();
        }

        @kya
        @nrf({"MissingGetterMatchingBuilder"})
        public B setExpedited(@kya prb prbVar) {
            rxh rxhVar = this.c;
            rxhVar.q = true;
            rxhVar.r = prbVar;
            return (B) b();
        }

        @kya
        public B setInitialDelay(long j, @kya TimeUnit timeUnit) {
            this.c.g = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.c.g) {
                return (B) b();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @kya
        @mkh
        public final B setInitialRunAttemptCount(int i) {
            this.c.k = i;
            return (B) b();
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @kya
        @mkh
        public final B setInitialState(@kya wwh.a aVar) {
            this.c.b = aVar;
            return (B) b();
        }

        @kya
        public final B setInputData(@kya b bVar) {
            this.c.e = bVar;
            return (B) b();
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @kya
        @mkh
        public final B setPeriodStartTime(long j, @kya TimeUnit timeUnit) {
            this.c.n = timeUnit.toMillis(j);
            return (B) b();
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @kya
        @mkh
        public final B setScheduleRequestedAt(long j, @kya TimeUnit timeUnit) {
            this.c.p = timeUnit.toMillis(j);
            return (B) b();
        }

        @kya
        @smd(26)
        public final B keepResultsForAtLeast(@kya Duration duration) {
            this.c.o = duration.toMillis();
            return (B) b();
        }

        @kya
        @smd(26)
        public final B setBackoffCriteria(@kya tm0 tm0Var, @kya Duration duration) {
            this.a = true;
            rxh rxhVar = this.c;
            rxhVar.l = tm0Var;
            rxhVar.setBackoffDelayDuration(duration.toMillis());
            return (B) b();
        }

        @kya
        @smd(26)
        public B setInitialDelay(@kya Duration duration) {
            this.c.g = duration.toMillis();
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.c.g) {
                return (B) b();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }
    }
}
