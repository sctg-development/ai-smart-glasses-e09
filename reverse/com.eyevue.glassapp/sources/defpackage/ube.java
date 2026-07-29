package defpackage;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class ube {

    @l1b
    public final v6d a;
    public final long b;
    public final long c;

    public static abstract class a extends ube {
        public final long d;
        public final long e;

        @l1b
        public final List<d> f;
        public final long g;
        public final long h;

        @mkh
        public final long i;

        public a(@l1b v6d v6dVar, long j, long j2, long j3, long j4, @l1b List<d> list, long j5, long j6, long j7) {
            super(v6dVar, j, j2);
            this.d = j3;
            this.e = j4;
            this.f = list;
            this.i = j5;
            this.g = j6;
            this.h = j7;
        }

        public long getAvailableSegmentCount(long j, long j2) {
            long segmentCount = getSegmentCount(j);
            return segmentCount != -1 ? segmentCount : (int) (getSegmentNum((j2 - this.h) + this.i, j) - getFirstAvailableSegmentNum(j, j2));
        }

        public long getFirstAvailableSegmentNum(long j, long j2) {
            if (getSegmentCount(j) == -1) {
                long j3 = this.g;
                if (j3 != ij1.b) {
                    return Math.max(getFirstSegmentNum(), getSegmentNum((j2 - this.h) - j3, j));
                }
            }
            return getFirstSegmentNum();
        }

        public long getFirstSegmentNum() {
            return this.d;
        }

        public long getNextSegmentAvailableTimeUs(long j, long j2) {
            if (this.f != null) {
                return ij1.b;
            }
            long firstAvailableSegmentNum = getFirstAvailableSegmentNum(j, j2) + getAvailableSegmentCount(j, j2);
            return (getSegmentTimeUs(firstAvailableSegmentNum) + getSegmentDurationUs(firstAvailableSegmentNum, j)) - this.i;
        }

        public abstract long getSegmentCount(long j);

        public final long getSegmentDurationUs(long j, long j2) {
            List<d> list = this.f;
            if (list != null) {
                return (list.get((int) (j - this.d)).b * 1000000) / this.b;
            }
            long segmentCount = getSegmentCount(j2);
            return (segmentCount == -1 || j != (getFirstSegmentNum() + segmentCount) - 1) ? (this.e * 1000000) / this.b : j2 - getSegmentTimeUs(j);
        }

        public long getSegmentNum(long j, long j2) {
            long firstSegmentNum = getFirstSegmentNum();
            long segmentCount = getSegmentCount(j2);
            if (segmentCount == 0) {
                return firstSegmentNum;
            }
            if (this.f == null) {
                long j3 = this.d + (j / ((this.e * 1000000) / this.b));
                if (j3 < firstSegmentNum) {
                    return firstSegmentNum;
                }
                return segmentCount == -1 ? j3 : Math.min(j3, (firstSegmentNum + segmentCount) - 1);
            }
            long j4 = (segmentCount + firstSegmentNum) - 1;
            long j5 = firstSegmentNum;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                long segmentTimeUs = getSegmentTimeUs(j6);
                if (segmentTimeUs < j) {
                    j5 = j6 + 1;
                } else {
                    if (segmentTimeUs <= j) {
                        return j6;
                    }
                    j4 = j6 - 1;
                }
            }
            return j5 == firstSegmentNum ? j5 : j4;
        }

        public final long getSegmentTimeUs(long j) {
            List<d> list = this.f;
            return x8h.scaleLargeTimestamp(list != null ? list.get((int) (j - this.d)).a - this.c : (j - this.d) * this.e, 1000000L, this.b);
        }

        public abstract v6d getSegmentUrl(gld gldVar, long j);

        public boolean isExplicit() {
            return this.f != null;
        }
    }

    public static final class b extends a {

        @l1b
        public final List<v6d> j;

        public b(v6d v6dVar, long j, long j2, long j3, long j4, @l1b List<d> list, long j5, @l1b List<v6d> list2, long j6, long j7) {
            super(v6dVar, j, j2, j3, j4, list, j5, j6, j7);
            this.j = list2;
        }

        @Override // ube.a
        public long getSegmentCount(long j) {
            return this.j.size();
        }

        @Override // ube.a
        public v6d getSegmentUrl(gld gldVar, long j) {
            return this.j.get((int) (j - this.d));
        }

        @Override // ube.a
        public boolean isExplicit() {
            return true;
        }
    }

    public static final class c extends a {

        @l1b
        public final q6h j;

        @l1b
        public final q6h k;
        public final long l;

        public c(v6d v6dVar, long j, long j2, long j3, long j4, long j5, @l1b List<d> list, long j6, @l1b q6h q6hVar, @l1b q6h q6hVar2, long j7, long j8) {
            super(v6dVar, j, j2, j3, j5, list, j6, j7, j8);
            this.j = q6hVar;
            this.k = q6hVar2;
            this.l = j4;
        }

        @Override // defpackage.ube
        @l1b
        public v6d getInitialization(gld gldVar) {
            q6h q6hVar = this.j;
            if (q6hVar == null) {
                return super.getInitialization(gldVar);
            }
            androidx.media3.common.a aVar = gldVar.c;
            return new v6d(q6hVar.buildUri(aVar.a, 0L, aVar.j, 0L), 0L, -1L);
        }

        @Override // ube.a
        public long getSegmentCount(long j) {
            List<d> list = this.f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.l;
            if (j2 != -1) {
                return (j2 - this.d) + 1;
            }
            if (j != ij1.b) {
                return oz0.divide(BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b)), BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // ube.a
        public v6d getSegmentUrl(gld gldVar, long j) {
            List<d> list = this.f;
            long j2 = list != null ? list.get((int) (j - this.d)).a : (j - this.d) * this.e;
            q6h q6hVar = this.k;
            androidx.media3.common.a aVar = gldVar.c;
            return new v6d(q6hVar.buildUri(aVar.a, j, aVar.j, j2), 0L, -1L);
        }
    }

    public static final class d {
        public final long a;
        public final long b;

        public d(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.a == dVar.a && this.b == dVar.b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public ube(@l1b v6d v6dVar, long j, long j2) {
        this.a = v6dVar;
        this.b = j;
        this.c = j2;
    }

    @l1b
    public v6d getInitialization(gld gldVar) {
        return this.a;
    }

    public long getPresentationTimeOffsetUs() {
        return x8h.scaleLargeTimestamp(this.c, 1000000L, this.b);
    }

    public static class e extends ube {
        public final long d;
        public final long e;

        public e(@l1b v6d v6dVar, long j, long j2, long j3, long j4) {
            super(v6dVar, j, j2);
            this.d = j3;
            this.e = j4;
        }

        @l1b
        public v6d getIndex() {
            long j = this.e;
            if (j <= 0) {
                return null;
            }
            return new v6d(null, this.d, j);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
