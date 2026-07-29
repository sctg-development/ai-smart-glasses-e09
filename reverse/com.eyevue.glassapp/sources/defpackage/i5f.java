package defpackage;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class i5f implements ada.a {
    public final List<a> a;

    public static final class a {
        public static final Comparator<a> d = new Comparator() { // from class: h5f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return i5f.a.lambda$static$0((i5f.a) obj, (i5f.a) obj2);
            }
        };
        public final long a;
        public final long b;
        public final int c;

        public a(long j, long j2, int i) {
            r80.checkArgument(j < j2);
            this.a = j;
            this.b = j2;
            this.c = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$static$0(a aVar, a aVar2) {
            return ld2.start().compare(aVar.a, aVar2.a).compare(aVar.b, aVar2.b).compare(aVar.c, aVar2.c).result();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
        }

        public String toString() {
            return x8h.formatInvariant("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
        }
    }

    public i5f(List<a> list) {
        this.a = list;
        r80.checkArgument(!doSegmentsOverlap(list));
    }

    private static boolean doSegmentsOverlap(List<a> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = list.get(0).b;
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).a < j) {
                return true;
            }
            j = list.get(i).b;
        }
        return false;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i5f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((i5f) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}
