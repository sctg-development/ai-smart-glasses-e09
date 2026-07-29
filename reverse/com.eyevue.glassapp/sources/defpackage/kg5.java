package defpackage;

import com.google.auto.value.AutoValue;
import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class kg5 {
    public static final int a = -1;
    public static final int b = -1;
    public static final int c = 0;
    public static b d = b.create(0, a.a);
    public static final Comparator<kg5> e = new Comparator() { // from class: ig5
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kg5.lambda$static$0((kg5) obj, (kg5) obj2);
        }
    };

    @AutoValue
    public static abstract class a implements Comparable<a> {
        public static final a a = create(v7f.b, fb4.empty(), -1);
        public static final Comparator<doa> b = new Comparator() { // from class: jg5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return kg5.a.lambda$static$0((doa) obj, (doa) obj2);
            }
        };

        public static a create(v7f v7fVar, fb4 fb4Var, int i) {
            return new hj0(v7fVar, fb4Var, i);
        }

        public static a createSuccessor(v7f v7fVar, int i) {
            long seconds = v7fVar.getTimestamp().getSeconds();
            int nanoseconds = v7fVar.getTimestamp().getNanoseconds() + 1;
            return create(new v7f(((double) nanoseconds) == 1.0E9d ? new Timestamp(seconds + 1, 0) : new Timestamp(seconds, nanoseconds)), fb4.empty(), i);
        }

        public static a fromDocument(sa4 sa4Var) {
            return create(sa4Var.getReadTime(), sa4Var.getKey(), -1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$static$0(doa doaVar, doa doaVar2) {
            return fromDocument(doaVar).compareTo(fromDocument(doaVar2));
        }

        public abstract fb4 getDocumentKey();

        public abstract int getLargestBatchId();

        public abstract v7f getReadTime();

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            int iCompareTo = getReadTime().compareTo(aVar.getReadTime());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = getDocumentKey().compareTo(aVar.getDocumentKey());
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(getLargestBatchId(), aVar.getLargestBatchId());
        }
    }

    @AutoValue
    public static abstract class b {
        public static b create(long j, a aVar) {
            return new ij0(j, aVar);
        }

        public abstract a getOffset();

        public abstract long getSequenceNumber();

        public static b create(long j, v7f v7fVar, fb4 fb4Var, int i) {
            return create(j, a.create(v7fVar, fb4Var, i));
        }
    }

    @AutoValue
    public static abstract class c implements Comparable<c> {

        public enum a {
            ASCENDING,
            DESCENDING,
            CONTAINS
        }

        public static c create(yg5 yg5Var, a aVar) {
            return new jj0(yg5Var, aVar);
        }

        public abstract yg5 getFieldPath();

        public abstract a getKind();

        @Override // java.lang.Comparable
        public int compareTo(c cVar) {
            int iCompareTo = getFieldPath().compareTo(cVar.getFieldPath());
            return iCompareTo != 0 ? iCompareTo : getKind().compareTo(cVar.getKind());
        }
    }

    public static kg5 create(int i, String str, List<c> list, b bVar) {
        return new gj0(i, str, list, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(kg5 kg5Var, kg5 kg5Var2) {
        int iCompareTo = kg5Var.getCollectionGroup().compareTo(kg5Var2.getCollectionGroup());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Iterator<c> it = kg5Var.getSegments().iterator();
        Iterator<c> it2 = kg5Var2.getSegments().iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompareTo2 = it.next().compareTo(it2.next());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
        }
        return Boolean.compare(it.hasNext(), it2.hasNext());
    }

    @l1b
    public c getArraySegment() {
        for (c cVar : getSegments()) {
            if (cVar.getKind().equals(c.a.CONTAINS)) {
                return cVar;
            }
        }
        return null;
    }

    public abstract String getCollectionGroup();

    public List<c> getDirectionalSegments() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : getSegments()) {
            if (!cVar.getKind().equals(c.a.CONTAINS)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public abstract int getIndexId();

    public abstract b getIndexState();

    public abstract List<c> getSegments();
}
