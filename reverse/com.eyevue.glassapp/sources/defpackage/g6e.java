package defpackage;

import android.app.job.JobInfo;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class g6e {
    public static final long a = 86400000;
    public static final long b = 30000;
    public static final long c = 1000;
    public static final long d = 10000;

    public static class a {
        public t22 a;
        public Map<guc, b> b = new HashMap();

        public a addConfig(guc gucVar, b bVar) {
            this.b.put(gucVar, bVar);
            return this;
        }

        public g6e build() {
            if (this.a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.b.keySet().size() < guc.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<guc, b> map = this.b;
            this.b = new HashMap();
            return g6e.a(this.a, map);
        }

        public a setClock(t22 t22Var) {
            this.a = t22Var;
            return this;
        }
    }

    @AutoValue
    public static abstract class b {

        @AutoValue.Builder
        public static abstract class a {
            public abstract b build();

            public abstract a setDelta(long j);

            public abstract a setFlags(Set<c> set);

            public abstract a setMaxAllowedDelay(long j);
        }

        public static a builder() {
            return new ck0.b().setFlags(Collections.emptySet());
        }

        public abstract long a();

        public abstract Set<c> b();

        public abstract long c();
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static g6e a(t22 t22Var, Map<guc, b> map) {
        return new bk0(t22Var, map);
    }

    private long adjustedExponentialBackoff(int i, long j) {
        int i2 = i - 1;
        return (long) (Math.pow(3.0d, i2) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) i2))));
    }

    public static a builder() {
        return new a();
    }

    public static g6e getDefault(t22 t22Var) {
        return builder().addConfig(guc.DEFAULT, b.builder().setDelta(30000L).setMaxAllowedDelay(86400000L).build()).addConfig(guc.HIGHEST, b.builder().setDelta(1000L).setMaxAllowedDelay(86400000L).build()).addConfig(guc.VERY_LOW, b.builder().setDelta(86400000L).setMaxAllowedDelay(86400000L).setFlags(immutableSetOf(c.DEVICE_IDLE)).build()).setClock(t22Var).build();
    }

    private static <T> Set<T> immutableSetOf(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    @smd(api = 21)
    private void populateFlags(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public abstract t22 b();

    public abstract Map<guc, b> c();

    @smd(api = 21)
    public JobInfo.Builder configureJob(JobInfo.Builder builder, guc gucVar, long j, int i) {
        builder.setMinimumLatency(getScheduleDelay(gucVar, j, i));
        populateFlags(builder, c().get(gucVar).b());
        return builder;
    }

    public Set<c> getFlags(guc gucVar) {
        return c().get(gucVar).b();
    }

    public long getScheduleDelay(guc gucVar, long j, int i) {
        long time = j - b().getTime();
        b bVar = c().get(gucVar);
        return Math.min(Math.max(adjustedExponentialBackoff(i, bVar.a()), time), bVar.c());
    }
}
