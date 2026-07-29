package defpackage;

import androidx.work.ListenableWorker;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class x6c extends oxh {

    @nrf({"MinMaxConstant"})
    public static final long g = 900000;

    @nrf({"MinMaxConstant"})
    public static final long h = 300000;

    public x6c(a builder) {
        super(builder.b, builder.c, builder.d);
    }

    public static final class a extends oxh.a<a, x6c> {
        public a(@kya Class<? extends ListenableWorker> workerClass, long repeatInterval, @kya TimeUnit repeatIntervalTimeUnit) {
            super(workerClass);
            this.c.setPeriodic(repeatIntervalTimeUnit.toMillis(repeatInterval));
        }

        @Override // oxh.a
        @kya
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public x6c a() {
            if (this.a && this.c.j.requiresDeviceIdle()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (this.c.q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new x6c(this);
        }

        @Override // oxh.a
        @kya
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a b() {
            return this;
        }

        @smd(26)
        public a(@kya Class<? extends ListenableWorker> workerClass, @kya Duration repeatInterval) {
            super(workerClass);
            this.c.setPeriodic(repeatInterval.toMillis());
        }

        public a(@kya Class<? extends ListenableWorker> workerClass, long repeatInterval, @kya TimeUnit repeatIntervalTimeUnit, long flexInterval, @kya TimeUnit flexIntervalTimeUnit) {
            super(workerClass);
            this.c.setPeriodic(repeatIntervalTimeUnit.toMillis(repeatInterval), flexIntervalTimeUnit.toMillis(flexInterval));
        }

        @smd(26)
        public a(@kya Class<? extends ListenableWorker> workerClass, @kya Duration repeatInterval, @kya Duration flexInterval) {
            super(workerClass);
            this.c.setPeriodic(repeatInterval.toMillis(), flexInterval.toMillis());
        }
    }
}
