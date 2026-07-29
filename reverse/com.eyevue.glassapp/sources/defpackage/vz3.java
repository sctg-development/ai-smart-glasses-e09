package defpackage;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDepthSortedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,191:1\n102#1:227\n42#2,7:192\n42#2,7:199\n42#2,7:206\n42#2,7:213\n42#2,7:220\n*S KotlinDebug\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n*L\n93#1:227\n54#1:192,7\n62#1:199,7\n68#1:206,7\n75#1:213,7\n79#1:220,7\n*E\n"})
public final class vz3 {
    public static final int e = 8;
    public final boolean a;

    @dza
    public final kk8 b = mm8.lazy(mq8.NONE, (dm6) b.a);

    @dza
    public final Comparator<qj8> c;

    @dza
    public final rrg<qj8> d;

    public static final class a implements Comparator<qj8> {
        @Override // java.util.Comparator
        public int compare(@dza qj8 qj8Var, @dza qj8 qj8Var2) {
            int iCompare = t08.compare(qj8Var.getDepth$ui_release(), qj8Var2.getDepth$ui_release());
            return iCompare != 0 ? iCompare : t08.compare(qj8Var.hashCode(), qj8Var2.hashCode());
        }
    }

    public static final class b extends ah8 implements dm6<Map<qj8, Integer>> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final Map<qj8, Integer> invoke() {
            return new LinkedHashMap();
        }
    }

    public vz3(boolean z) {
        this.a = z;
        a aVar = new a();
        this.c = aVar;
        this.d = new rrg<>(aVar);
    }

    private final Map<qj8, Integer> getMapOfOriginalDepth() {
        return (Map) this.b.getValue();
    }

    public final void add(@dza qj8 qj8Var) {
        if (!qj8Var.isAttached()) {
            op7.throwIllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        if (this.a) {
            Integer num = getMapOfOriginalDepth().get(qj8Var);
            if (num == null) {
                getMapOfOriginalDepth().put(qj8Var, Integer.valueOf(qj8Var.getDepth$ui_release()));
            } else {
                if (!(num.intValue() == qj8Var.getDepth$ui_release())) {
                    op7.throwIllegalStateException("invalid node depth");
                }
            }
        }
        this.d.add(qj8Var);
    }

    public final boolean contains(@dza qj8 qj8Var) {
        boolean zContains = this.d.contains(qj8Var);
        if (this.a) {
            if (!(zContains == getMapOfOriginalDepth().containsKey(qj8Var))) {
                op7.throwIllegalStateException("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    @dza
    public final qj8 pop() {
        qj8 qj8VarFirst = this.d.first();
        remove(qj8VarFirst);
        return qj8VarFirst;
    }

    public final void popEach(@dza gm6<? super qj8, u1h> gm6Var) {
        while (!isEmpty()) {
            gm6Var.invoke(pop());
        }
    }

    public final boolean remove(@dza qj8 qj8Var) {
        if (!qj8Var.isAttached()) {
            op7.throwIllegalStateException("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.d.remove(qj8Var);
        if (this.a) {
            if (!t08.areEqual(getMapOfOriginalDepth().remove(qj8Var), zRemove ? Integer.valueOf(qj8Var.getDepth$ui_release()) : null)) {
                op7.throwIllegalStateException("invalid node depth");
            }
        }
        return zRemove;
    }

    @dza
    public String toString() {
        return this.d.toString();
    }
}
