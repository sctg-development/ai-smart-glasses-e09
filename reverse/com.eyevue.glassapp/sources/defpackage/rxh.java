package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@ev4(indices = {@en7({"schedule_requested_at"}), @en7({"period_start_time"})})
@fpd({fpd.a.LIBRARY_GROUP})
public final class rxh {
    public static final long t = -1;

    @kya
    @jtc
    @fb2(name = "id")
    public String a;

    @kya
    @fb2(name = androidx.media3.exoplayer.offline.a.n)
    public wwh.a b;

    @kya
    @fb2(name = "worker_class_name")
    public String c;

    @fb2(name = "input_merger_class_name")
    public String d;

    @kya
    @fb2(name = "input")
    public androidx.work.b e;

    @kya
    @fb2(name = "output")
    public androidx.work.b f;

    @fb2(name = "initial_delay")
    public long g;

    @fb2(name = "interval_duration")
    public long h;

    @fb2(name = "flex_duration")
    public long i;

    @kya
    @hq4
    public lu2 j;

    @nu7(from = 0)
    @fb2(name = "run_attempt_count")
    public int k;

    @kya
    @fb2(name = "backoff_policy")
    public tm0 l;

    @fb2(name = "backoff_delay_duration")
    public long m;

    @fb2(name = "period_start_time")
    public long n;

    @fb2(name = "minimum_retention_duration")
    public long o;

    @fb2(name = "schedule_requested_at")
    public long p;

    @fb2(name = "run_in_foreground")
    public boolean q;

    @kya
    @fb2(name = "out_of_quota_policy")
    public prb r;
    public static final String s = u59.tagWithPrefix("WorkSpec");
    public static final vn6<List<c>, List<wwh>> u = new a();

    public class a implements vn6<List<c>, List<wwh>> {
        @Override // defpackage.vn6
        public List<wwh> apply(List<c> input) {
            if (input == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(input.size());
            Iterator<c> it = input.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toWorkInfo());
            }
            return arrayList;
        }
    }

    public static class b {

        @fb2(name = "id")
        public String a;

        @fb2(name = androidx.media3.exoplayer.offline.a.n)
        public wwh.a b;

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof b)) {
                return false;
            }
            b bVar = (b) o;
            if (this.b != bVar.b) {
                return false;
            }
            return this.a.equals(bVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }

    public static class c {

        @fb2(name = "id")
        public String a;

        @fb2(name = androidx.media3.exoplayer.offline.a.n)
        public wwh.a b;

        @fb2(name = "output")
        public androidx.work.b c;

        @fb2(name = "run_attempt_count")
        public int d;

        @rfd(entity = uxh.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {"tag"})
        public List<String> e;

        @rfd(entity = hxh.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {"progress"})
        public List<androidx.work.b> f;

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof c)) {
                return false;
            }
            c cVar = (c) o;
            if (this.d != cVar.d) {
                return false;
            }
            String str = this.a;
            if (str == null ? cVar.a != null : !str.equals(cVar.a)) {
                return false;
            }
            if (this.b != cVar.b) {
                return false;
            }
            androidx.work.b bVar = this.c;
            if (bVar == null ? cVar.c != null : !bVar.equals(cVar.c)) {
                return false;
            }
            List<String> list = this.e;
            if (list == null ? cVar.e != null : !list.equals(cVar.e)) {
                return false;
            }
            List<androidx.work.b> list2 = this.f;
            List<androidx.work.b> list3 = cVar.f;
            if (list2 != null) {
                return list2.equals(list3);
            }
            return list3 == null;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            wwh.a aVar = this.b;
            int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
            androidx.work.b bVar = this.c;
            int iHashCode3 = (((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.d) * 31;
            List<String> list = this.e;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<androidx.work.b> list2 = this.f;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        @kya
        public wwh toWorkInfo() {
            List<androidx.work.b> list = this.f;
            return new wwh(UUID.fromString(this.a), this.b, this.c, this.e, (list == null || list.isEmpty()) ? androidx.work.b.c : this.f.get(0), this.d);
        }
    }

    public rxh(@kya String id, @kya String workerClassName) {
        this.b = wwh.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.c;
        this.e = bVar;
        this.f = bVar;
        this.j = lu2.i;
        this.l = tm0.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = prb.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = id;
        this.c = workerClassName;
    }

    public long calculateNextRunTime() {
        if (isBackedOff()) {
            return this.n + Math.min(oxh.e, this.l == tm0.LINEAR ? this.m * ((long) this.k) : (long) Math.scalb(this.m, this.k - 1));
        }
        if (!isPeriodic()) {
            long jCurrentTimeMillis = this.n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j = this.n;
        long j2 = j == 0 ? jCurrentTimeMillis2 + this.g : j;
        long j3 = this.i;
        long j4 = this.h;
        if (j3 != j4) {
            return j2 + j4 + (j == 0 ? j3 * (-1) : 0L);
        }
        return j2 + (j != 0 ? j4 : 0L);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || rxh.class != o.getClass()) {
            return false;
        }
        rxh rxhVar = (rxh) o;
        if (this.g != rxhVar.g || this.h != rxhVar.h || this.i != rxhVar.i || this.k != rxhVar.k || this.m != rxhVar.m || this.n != rxhVar.n || this.o != rxhVar.o || this.p != rxhVar.p || this.q != rxhVar.q || !this.a.equals(rxhVar.a) || this.b != rxhVar.b || !this.c.equals(rxhVar.c)) {
            return false;
        }
        String str = this.d;
        if (str == null ? rxhVar.d == null : str.equals(rxhVar.d)) {
            return this.e.equals(rxhVar.e) && this.f.equals(rxhVar.f) && this.j.equals(rxhVar.j) && this.l == rxhVar.l && this.r == rxhVar.r;
        }
        return false;
    }

    public boolean hasConstraints() {
        return !lu2.i.equals(this.j);
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        long j = this.g;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.h;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.i;
        int iHashCode3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31;
        long j4 = this.m;
        int i3 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.n;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.o;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.p;
        return ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31) + this.r.hashCode();
    }

    public boolean isBackedOff() {
        return this.b == wwh.a.ENQUEUED && this.k > 0;
    }

    public boolean isPeriodic() {
        return this.h != 0;
    }

    public void setBackoffDelayDuration(long backoffDelayDuration) {
        if (backoffDelayDuration > oxh.e) {
            u59.get().warning(s, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            backoffDelayDuration = 18000000;
        }
        if (backoffDelayDuration < 10000) {
            u59.get().warning(s, "Backoff delay duration less than minimum value", new Throwable[0]);
            backoffDelayDuration = 10000;
        }
        this.m = backoffDelayDuration;
    }

    public void setPeriodic(long intervalDuration) {
        if (intervalDuration < x6c.g) {
            u59.get().warning(s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf(x6c.g)), new Throwable[0]);
            intervalDuration = 900000;
        }
        setPeriodic(intervalDuration, intervalDuration);
    }

    @kya
    public String toString() {
        return "{WorkSpec: " + this.a + qqh.e;
    }

    public void setPeriodic(long intervalDuration, long flexDuration) {
        if (intervalDuration < x6c.g) {
            u59.get().warning(s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf(x6c.g)), new Throwable[0]);
            intervalDuration = 900000;
        }
        if (flexDuration < 300000) {
            u59.get().warning(s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
            flexDuration = 300000;
        }
        if (flexDuration > intervalDuration) {
            u59.get().warning(s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(intervalDuration)), new Throwable[0]);
            flexDuration = intervalDuration;
        }
        this.h = intervalDuration;
        this.i = flexDuration;
    }

    public rxh(@kya rxh other) {
        this.b = wwh.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.c;
        this.e = bVar;
        this.f = bVar;
        this.j = lu2.i;
        this.l = tm0.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = prb.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = other.a;
        this.c = other.c;
        this.b = other.b;
        this.d = other.d;
        this.e = new androidx.work.b(other.e);
        this.f = new androidx.work.b(other.f);
        this.g = other.g;
        this.h = other.h;
        this.i = other.i;
        this.j = new lu2(other.j);
        this.k = other.k;
        this.l = other.l;
        this.m = other.m;
        this.n = other.n;
        this.o = other.o;
        this.p = other.p;
        this.q = other.q;
        this.r = other.r;
    }
}
