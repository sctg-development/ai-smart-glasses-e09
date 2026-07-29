package defpackage;

import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class gld {
    public static final long j = -1;
    public final long b;
    public final androidx.media3.common.a c;
    public final qk7<ps0> d;
    public final long e;
    public final List<k04> f;
    public final List<k04> g;
    public final List<k04> h;

    @l1b
    public final v6d i;

    public static class b extends gld implements qe3 {

        @mkh
        public final ube.a k;

        public b(long j, androidx.media3.common.a aVar, List<ps0> list, ube.a aVar2, @l1b List<k04> list2, List<k04> list3, List<k04> list4) {
            super(j, aVar, list, aVar2, list2, list3, list4);
            this.k = aVar2;
        }

        @Override // defpackage.qe3
        public long getAvailableSegmentCount(long j, long j2) {
            return this.k.getAvailableSegmentCount(j, j2);
        }

        @Override // defpackage.gld
        @l1b
        public String getCacheKey() {
            return null;
        }

        @Override // defpackage.qe3
        public long getDurationUs(long j, long j2) {
            return this.k.getSegmentDurationUs(j, j2);
        }

        @Override // defpackage.qe3
        public long getFirstAvailableSegmentNum(long j, long j2) {
            return this.k.getFirstAvailableSegmentNum(j, j2);
        }

        @Override // defpackage.qe3
        public long getFirstSegmentNum() {
            return this.k.getFirstSegmentNum();
        }

        @Override // defpackage.gld
        public qe3 getIndex() {
            return this;
        }

        @Override // defpackage.gld
        @l1b
        public v6d getIndexUri() {
            return null;
        }

        @Override // defpackage.qe3
        public long getNextSegmentAvailableTimeUs(long j, long j2) {
            return this.k.getNextSegmentAvailableTimeUs(j, j2);
        }

        @Override // defpackage.qe3
        public long getSegmentCount(long j) {
            return this.k.getSegmentCount(j);
        }

        @Override // defpackage.qe3
        public long getSegmentNum(long j, long j2) {
            return this.k.getSegmentNum(j, j2);
        }

        @Override // defpackage.qe3
        public v6d getSegmentUrl(long j) {
            return this.k.getSegmentUrl(this, j);
        }

        @Override // defpackage.qe3
        public long getTimeUs(long j) {
            return this.k.getSegmentTimeUs(j);
        }

        @Override // defpackage.qe3
        public boolean isExplicit() {
            return this.k.isExplicit();
        }
    }

    public static class c extends gld {
        public final Uri k;
        public final long l;

        @l1b
        public final String m;

        @l1b
        public final v6d n;

        @l1b
        public final l2f o;

        public c(long j, androidx.media3.common.a aVar, List<ps0> list, ube.e eVar, @l1b List<k04> list2, List<k04> list3, List<k04> list4, @l1b String str, long j2) {
            super(j, aVar, list, eVar, list2, list3, list4);
            this.k = Uri.parse(list.get(0).a);
            v6d index = eVar.getIndex();
            this.n = index;
            this.m = str;
            this.l = j2;
            this.o = index != null ? null : new l2f(new v6d(null, 0L, j2));
        }

        public static c newInstance(long j, androidx.media3.common.a aVar, String str, long j2, long j3, long j4, long j5, List<k04> list, @l1b String str2, long j6) {
            return new c(j, aVar, qk7.of(new ps0(str)), new ube.e(new v6d(null, j2, (j3 - j2) + 1), 1L, 0L, j4, (j5 - j4) + 1), list, qk7.of(), qk7.of(), str2, j6);
        }

        @Override // defpackage.gld
        @l1b
        public String getCacheKey() {
            return this.m;
        }

        @Override // defpackage.gld
        @l1b
        public qe3 getIndex() {
            return this.o;
        }

        @Override // defpackage.gld
        @l1b
        public v6d getIndexUri() {
            return this.n;
        }
    }

    public static gld newInstance(long j2, androidx.media3.common.a aVar, List<ps0> list, ube ubeVar) {
        return newInstance(j2, aVar, list, ubeVar, null, qk7.of(), qk7.of(), null);
    }

    @l1b
    public abstract String getCacheKey();

    @l1b
    public abstract qe3 getIndex();

    @l1b
    public abstract v6d getIndexUri();

    @l1b
    public v6d getInitializationUri() {
        return this.i;
    }

    private gld(long j2, androidx.media3.common.a aVar, List<ps0> list, ube ubeVar, @l1b List<k04> list2, List<k04> list3, List<k04> list4) {
        r80.checkArgument(!list.isEmpty());
        this.b = j2;
        this.c = aVar;
        this.d = qk7.copyOf((Collection) list);
        this.f = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.g = list3;
        this.h = list4;
        this.i = ubeVar.getInitialization(this);
        this.e = ubeVar.getPresentationTimeOffsetUs();
    }

    public static gld newInstance(long j2, androidx.media3.common.a aVar, List<ps0> list, ube ubeVar, @l1b List<k04> list2, List<k04> list3, List<k04> list4, @l1b String str) {
        if (ubeVar instanceof ube.e) {
            return new c(j2, aVar, list, (ube.e) ubeVar, list2, list3, list4, str, -1L);
        }
        if (ubeVar instanceof ube.a) {
            return new b(j2, aVar, list, (ube.a) ubeVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }
}
