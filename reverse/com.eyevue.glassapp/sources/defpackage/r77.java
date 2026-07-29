package defpackage;

import androidx.compose.ui.e;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1855#2,2:348\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n200#1:348,2\n*E\n"})
@ddf(parameters = 0)
public final class r77 implements List<e.d>, cc8 {
    public static final int f = 8;
    public int d;

    @dza
    public Object[] a = new Object[16];

    @dza
    public long[] b = new long[16];
    public int c = -1;
    public boolean e = true;

    public final class a implements ListIterator<e.d>, cc8 {
        public int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
        public void add2(e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final int getIndex() {
            return this.a;
        }

        public final int getMaxIndex() {
            return this.c;
        }

        public final int getMinIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.a < this.c;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.a > this.b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a - this.b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.a - this.b) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
        public void set2(e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.a = i;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @dza
        public e.d next() {
            Object[] objArr = r77.this.a;
            int i = this.a;
            this.a = i + 1;
            Object obj = objArr[i];
            t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (e.d) obj;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.ListIterator
        @dza
        public e.d previous() {
            Object[] objArr = r77.this.a;
            int i = this.a - 1;
            this.a = i;
            Object obj = objArr[i];
            t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (e.d) obj;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(r77 r77Var, int i, int i2, int i3, int i4, oo3 oo3Var) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? r77Var.size() : i3);
        }
    }

    @p9f({"SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1855#2,2:348\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult$SubList\n*L\n279#1:348,2\n*E\n"})
    public final class b implements List<e.d>, cc8 {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
        public void add2(int i, e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends e.d> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof e.d) {
                return contains((e.d) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@dza Collection<? extends Object> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int getMaxIndex() {
            return this.b;
        }

        public final int getMinIndex() {
            return this.a;
        }

        public int getSize() {
            return this.b - this.a;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof e.d) {
                return indexOf((e.d) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @dza
        public Iterator<e.d> iterator() {
            r77 r77Var = r77.this;
            int i = this.a;
            return r77Var.new a(i, i, this.b);
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof e.d) {
                return lastIndexOf((e.d) obj);
            }
            return -1;
        }

        @Override // java.util.List
        @dza
        public ListIterator<e.d> listIterator() {
            r77 r77Var = r77.this;
            int i = this.a;
            return r77Var.new a(i, i, this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.List
        public e.d remove(int i) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<e.d> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
        public e.d set2(int i, e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        public void sort(Comparator<? super e.d> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @dza
        public List<e.d> subList(int i, int i2) {
            r77 r77Var = r77.this;
            int i3 = this.a;
            return r77Var.new b(i + i3, i3 + i2);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return n82.toArray(this);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i, e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends e.d> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean contains(@dza e.d dVar) {
            return indexOf((Object) dVar) != -1;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.List
        @dza
        public e.d get(int i) {
            Object obj = r77.this.a[i + this.a];
            t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (e.d) obj;
        }

        public int indexOf(@dza e.d dVar) {
            int i = this.a;
            int i2 = this.b;
            if (i > i2) {
                return -1;
            }
            while (!t08.areEqual(r77.this.a[i], dVar)) {
                if (i == i2) {
                    return -1;
                }
                i++;
            }
            return i - this.a;
        }

        public int lastIndexOf(@dza e.d dVar) {
            int i = this.b;
            int i2 = this.a;
            if (i2 > i) {
                return -1;
            }
            while (!t08.areEqual(r77.this.a[i], dVar)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - this.a;
        }

        @Override // java.util.List
        @dza
        public ListIterator<e.d> listIterator(int i) {
            r77 r77Var = r77.this;
            int i2 = this.a;
            return r77Var.new a(i + i2, i2, this.b);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ e.d remove(int i) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ e.d set(int i, e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) n82.toArray(this, tArr);
        }

        public boolean add(e.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private final void ensureContainerSize() {
        int i = this.c;
        Object[] objArr = this.a;
        if (i >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.a = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.b, length);
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: findBestHitDistance-ptXAw2c, reason: not valid java name */
    private final long m4103findBestHitDistanceptXAw2c() {
        long jDistanceAndInLayer = s77.DistanceAndInLayer(Float.POSITIVE_INFINITY, false);
        int i = this.c + 1;
        int lastIndex = t82.getLastIndex(this);
        if (i <= lastIndex) {
            while (true) {
                long jM5175constructorimpl = x94.m5175constructorimpl(this.b[i]);
                if (x94.m5174compareToS_HNhKs(jM5175constructorimpl, jDistanceAndInLayer) < 0) {
                    jDistanceAndInLayer = jM5175constructorimpl;
                }
                if (x94.m5178getDistanceimpl(jDistanceAndInLayer) < 0.0f && x94.m5180isInLayerimpl(jDistanceAndInLayer)) {
                    return jDistanceAndInLayer;
                }
                if (i != lastIndex) {
                    i++;
                }
            }
        }
        return jDistanceAndInLayer;
    }

    private final void resizeToHitDepth() {
        int i = this.c + 1;
        int lastIndex = t82.getLastIndex(this);
        if (i <= lastIndex) {
            while (true) {
                this.a[i] = null;
                if (i == lastIndex) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.d = this.c + 1;
    }

    public final void acceptHits() {
        this.c = size() - 1;
    }

    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public void add2(int i, e.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends e.d> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.c = -1;
        resizeToHitDepth();
        this.e = true;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof e.d) {
            return contains((e.d) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean getShouldSharePointerInputWithSibling() {
        return this.e;
    }

    public int getSize() {
        return this.d;
    }

    public final boolean hasHit() {
        long jM4103findBestHitDistanceptXAw2c = m4103findBestHitDistanceptXAw2c();
        return x94.m5178getDistanceimpl(jM4103findBestHitDistanceptXAw2c) < 0.0f && x94.m5180isInLayerimpl(jM4103findBestHitDistanceptXAw2c);
    }

    public final void hit(@dza e.d dVar, boolean z, @dza dm6<u1h> dm6Var) {
        hitInMinimumTouchTarget(dVar, -1.0f, z, dm6Var);
        nxa coordinator$ui_release = dVar.getCoordinator$ui_release();
        if (coordinator$ui_release == null || coordinator$ui_release.shouldSharePointerInputWithSiblings()) {
            return;
        }
        this.e = false;
    }

    public final void hitInMinimumTouchTarget(@dza e.d dVar, float f2, boolean z, @dza dm6<u1h> dm6Var) {
        int i = this.c;
        this.c = i + 1;
        ensureContainerSize();
        Object[] objArr = this.a;
        int i2 = this.c;
        objArr[i2] = dVar;
        this.b[i2] = s77.DistanceAndInLayer(f2, z);
        resizeToHitDepth();
        dm6Var.invoke();
        this.c = i;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof e.d) {
            return indexOf((e.d) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    public final boolean isHitInMinimumTouchTargetBetter(float f2, boolean z) {
        if (this.c == t82.getLastIndex(this)) {
            return true;
        }
        return x94.m5174compareToS_HNhKs(m4103findBestHitDistanceptXAw2c(), s77.DistanceAndInLayer(f2, z)) > 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<e.d> iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof e.d) {
            return lastIndexOf((e.d) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @dza
    public ListIterator<e.d> listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public e.d remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<e.d> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public e.d set2(int i, e.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setShouldSharePointerInputWithSibling(boolean z) {
        this.e = z;
    }

    public final void siblingHits(@dza dm6<u1h> dm6Var) {
        int i = this.c;
        dm6Var.invoke();
        this.c = i;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    public void sort(Comparator<? super e.d> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void speculativeHit(@dza e.d dVar, float f2, boolean z, @dza dm6<u1h> dm6Var) {
        if (this.c == t82.getLastIndex(this)) {
            hitInMinimumTouchTarget(dVar, f2, z, dm6Var);
            if (this.c + 1 == t82.getLastIndex(this)) {
                resizeToHitDepth();
                return;
            }
            return;
        }
        long jM4103findBestHitDistanceptXAw2c = m4103findBestHitDistanceptXAw2c();
        int i = this.c;
        this.c = t82.getLastIndex(this);
        hitInMinimumTouchTarget(dVar, f2, z, dm6Var);
        if (this.c + 1 < t82.getLastIndex(this) && x94.m5174compareToS_HNhKs(jM4103findBestHitDistanceptXAw2c, m4103findBestHitDistanceptXAw2c()) > 0) {
            int i2 = this.c + 1;
            int i3 = i + 1;
            Object[] objArr = this.a;
            q70.copyInto(objArr, objArr, i3, i2, size());
            long[] jArr = this.b;
            q70.copyInto(jArr, jArr, i3, i2, size());
            this.c = ((size() + i) - this.c) - 1;
        }
        resizeToHitDepth();
        this.c = i;
    }

    @Override // java.util.List
    @dza
    public List<e.d> subList(int i, int i2) {
        return new b(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, e.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends e.d> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(@dza e.d dVar) {
        return indexOf((Object) dVar) != -1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    @dza
    public e.d get(int i) {
        Object obj = this.a[i];
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (e.d) obj;
    }

    public int indexOf(@dza e.d dVar) {
        int lastIndex = t82.getLastIndex(this);
        if (lastIndex < 0) {
            return -1;
        }
        int i = 0;
        while (!t08.areEqual(this.a[i], dVar)) {
            if (i == lastIndex) {
                return -1;
            }
            i++;
        }
        return i;
    }

    public int lastIndexOf(@dza e.d dVar) {
        for (int lastIndex = t82.getLastIndex(this); -1 < lastIndex; lastIndex--) {
            if (t08.areEqual(this.a[lastIndex], dVar)) {
                return lastIndex;
            }
        }
        return -1;
    }

    @Override // java.util.List
    @dza
    public ListIterator<e.d> listIterator(int i) {
        return new a(this, i, 0, 0, 6, null);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ e.d remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ e.d set(int i, e.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) n82.toArray(this, tArr);
    }

    public boolean add(e.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
