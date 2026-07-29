package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n1#1,606:1\n256#1,6:607\n256#1,6:613\n328#1,18:619\n328#1,18:637\n328#1,18:655\n328#1,18:673\n328#1,18:691\n328#1,18:709\n328#1,18:727\n328#1,18:745\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n243#1:607,6\n248#1:613,6\n360#1:619,18\n410#1:637,18\n425#1:655,18\n437#1:673,18\n451#1:691,18\n459#1:709,18\n467#1:727,18\n505#1:745,18\n*E\n"})
public final class s89 {

    @dza
    public static final Object a = new Object();

    public static final class a extends x79 {
        public int a;
        public final /* synthetic */ q89<T> b;

        public a(q89<T> q89Var) {
            this.b = q89Var;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.x79
        public long nextLong() {
            q89<T> q89Var = this.b;
            int i = this.a;
            this.a = i + 1;
            return q89Var.keyAt(i);
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements Iterator<T>, cc8 {
        public int a;
        public final /* synthetic */ q89<T> b;

        public b(q89<T> q89Var) {
            this.b = q89Var;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        @Override // java.util.Iterator
        public T next() {
            q89<T> q89Var = this.b;
            int i = this.a;
            this.a = i + 1;
            return q89Var.valueAt(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    public static final <E> void commonAppend(@dza q89<E> q89Var, long j, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int i = q89Var.d;
        if (i != 0 && j <= q89Var.b[i - 1]) {
            q89Var.put(j, e);
            return;
        }
        if (q89Var.a) {
            long[] jArr = q89Var.b;
            if (i >= jArr.length) {
                Object[] objArr = q89Var.c;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj = objArr[i3];
                    if (obj != a) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                q89Var.a = false;
                q89Var.d = i2;
            }
        }
        int i4 = q89Var.d;
        if (i4 >= q89Var.b.length) {
            int iIdealLongArraySize = bv2.idealLongArraySize(i4 + 1);
            long[] jArrCopyOf = Arrays.copyOf(q89Var.b, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            q89Var.b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(q89Var.c, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            q89Var.c = objArrCopyOf;
        }
        q89Var.b[i4] = j;
        q89Var.c[i4] = e;
        q89Var.d = i4 + 1;
    }

    public static final <E> void commonClear(@dza q89<E> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int i = q89Var.d;
        Object[] objArr = q89Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        q89Var.d = 0;
        q89Var.a = false;
    }

    public static final <E> boolean commonContainsKey(@dza q89<E> q89Var, long j) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.indexOfKey(j) >= 0;
    }

    public static final <E> boolean commonContainsValue(@dza q89<E> q89Var, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.indexOfValue(e) >= 0;
    }

    public static final <E> void commonGc(@dza q89<E> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int i = q89Var.d;
        long[] jArr = q89Var.b;
        Object[] objArr = q89Var.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        q89Var.a = false;
        q89Var.d = i2;
    }

    @k1b
    public static final <E> E commonGet(@dza q89<E> q89Var, long j) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iBinarySearch = bv2.binarySearch(q89Var.b, q89Var.d, j);
        if (iBinarySearch < 0 || q89Var.c[iBinarySearch] == a) {
            return null;
        }
        return (E) q89Var.c[iBinarySearch];
    }

    public static final <T extends E, E> T commonGetInternal(@dza q89<E> q89Var, long j, T t) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iBinarySearch = bv2.binarySearch(q89Var.b, q89Var.d, j);
        return (iBinarySearch < 0 || q89Var.c[iBinarySearch] == a) ? t : (T) q89Var.c[iBinarySearch];
    }

    public static final <E> int commonIndexOfKey(@dza q89<E> q89Var, long j) {
        t08.checkNotNullParameter(q89Var, "<this>");
        if (q89Var.a) {
            int i = q89Var.d;
            long[] jArr = q89Var.b;
            Object[] objArr = q89Var.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            q89Var.a = false;
            q89Var.d = i2;
        }
        return bv2.binarySearch(q89Var.b, q89Var.d, j);
    }

    public static final <E> int commonIndexOfValue(@dza q89<E> q89Var, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        if (q89Var.a) {
            int i = q89Var.d;
            long[] jArr = q89Var.b;
            Object[] objArr = q89Var.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            q89Var.a = false;
            q89Var.d = i2;
        }
        int i4 = q89Var.d;
        for (int i5 = 0; i5 < i4; i5++) {
            if (q89Var.c[i5] == e) {
                return i5;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@dza q89<E> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.size() == 0;
    }

    public static final <E> long commonKeyAt(@dza q89<E> q89Var, int i) {
        int i2;
        t08.checkNotNullParameter(q89Var, "<this>");
        if (i < 0 || i >= (i2 = q89Var.d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (q89Var.a) {
            long[] jArr = q89Var.b;
            Object[] objArr = q89Var.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            q89Var.a = false;
            q89Var.d = i3;
        }
        return q89Var.b[i];
    }

    public static final <E> void commonPut(@dza q89<E> q89Var, long j, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iBinarySearch = bv2.binarySearch(q89Var.b, q89Var.d, j);
        if (iBinarySearch >= 0) {
            q89Var.c[iBinarySearch] = e;
            return;
        }
        int i = ~iBinarySearch;
        if (i < q89Var.d && q89Var.c[i] == a) {
            q89Var.b[i] = j;
            q89Var.c[i] = e;
            return;
        }
        if (q89Var.a) {
            int i2 = q89Var.d;
            long[] jArr = q89Var.b;
            if (i2 >= jArr.length) {
                Object[] objArr = q89Var.c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != a) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                q89Var.a = false;
                q89Var.d = i3;
                i = ~bv2.binarySearch(q89Var.b, i3, j);
            }
        }
        int i5 = q89Var.d;
        if (i5 >= q89Var.b.length) {
            int iIdealLongArraySize = bv2.idealLongArraySize(i5 + 1);
            long[] jArrCopyOf = Arrays.copyOf(q89Var.b, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            q89Var.b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(q89Var.c, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            q89Var.c = objArrCopyOf;
        }
        int i6 = q89Var.d;
        if (i6 - i != 0) {
            long[] jArr2 = q89Var.b;
            int i7 = i + 1;
            q70.copyInto(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = q89Var.c;
            q70.copyInto(objArr2, objArr2, i7, i, q89Var.d);
        }
        q89Var.b[i] = j;
        q89Var.c[i] = e;
        q89Var.d++;
    }

    public static final <E> void commonPutAll(@dza q89<E> q89Var, @dza q89<? extends E> q89Var2) {
        t08.checkNotNullParameter(q89Var, "<this>");
        t08.checkNotNullParameter(q89Var2, "other");
        int size = q89Var2.size();
        for (int i = 0; i < size; i++) {
            q89Var.put(q89Var2.keyAt(i), q89Var2.valueAt(i));
        }
    }

    @k1b
    public static final <E> E commonPutIfAbsent(@dza q89<E> q89Var, long j, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        E e2 = q89Var.get(j);
        if (e2 == null) {
            q89Var.put(j, e);
        }
        return e2;
    }

    public static final <E> void commonRemove(@dza q89<E> q89Var, long j) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iBinarySearch = bv2.binarySearch(q89Var.b, q89Var.d, j);
        if (iBinarySearch < 0 || q89Var.c[iBinarySearch] == a) {
            return;
        }
        q89Var.c[iBinarySearch] = a;
        q89Var.a = true;
    }

    public static final <E> void commonRemoveAt(@dza q89<E> q89Var, int i) {
        t08.checkNotNullParameter(q89Var, "<this>");
        if (q89Var.c[i] != a) {
            q89Var.c[i] = a;
            q89Var.a = true;
        }
    }

    @k1b
    public static final <E> E commonReplace(@dza q89<E> q89Var, long j, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iIndexOfKey = q89Var.indexOfKey(j);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = q89Var.c;
        E e2 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e;
        return e2;
    }

    public static final <E> void commonSetValueAt(@dza q89<E> q89Var, int i, E e) {
        int i2;
        t08.checkNotNullParameter(q89Var, "<this>");
        if (i < 0 || i >= (i2 = q89Var.d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (q89Var.a) {
            long[] jArr = q89Var.b;
            Object[] objArr = q89Var.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            q89Var.a = false;
            q89Var.d = i3;
        }
        q89Var.c[i] = e;
    }

    public static final <E> int commonSize(@dza q89<E> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        if (q89Var.a) {
            int i = q89Var.d;
            long[] jArr = q89Var.b;
            Object[] objArr = q89Var.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            q89Var.a = false;
            q89Var.d = i2;
        }
        return q89Var.d;
    }

    @dza
    public static final <E> String commonToString(@dza q89<E> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        if (q89Var.size() <= 0) {
            return eca.c;
        }
        StringBuilder sb = new StringBuilder(q89Var.d * 28);
        sb.append('{');
        int i = q89Var.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(q89Var.keyAt(i2));
            sb.append('=');
            E eValueAt = q89Var.valueAt(i2);
            if (eValueAt != sb) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> E commonValueAt(@dza q89<E> q89Var, int i) {
        int i2;
        t08.checkNotNullParameter(q89Var, "<this>");
        if (i < 0 || i >= (i2 = q89Var.d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (q89Var.a) {
            long[] jArr = q89Var.b;
            Object[] objArr = q89Var.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            q89Var.a = false;
            q89Var.d = i3;
        }
        return (E) q89Var.c[i];
    }

    public static final <T> boolean contains(@dza q89<T> q89Var, long j) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.containsKey(j);
    }

    public static final <T> void forEach(@dza q89<T> q89Var, @dza wm6<? super Long, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int size = q89Var.size();
        for (int i = 0; i < size; i++) {
            wm6Var.invoke(Long.valueOf(q89Var.keyAt(i)), q89Var.valueAt(i));
        }
    }

    public static final <T> T getOrDefault(@dza q89<T> q89Var, long j, T t) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.get(j, t);
    }

    public static final <T> T getOrElse(@dza q89<T> q89Var, long j, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        T t = q89Var.get(j);
        return t == null ? dm6Var.invoke() : t;
    }

    public static final <T> int getSize(@dza q89<T> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.size();
    }

    public static /* synthetic */ void getSize$annotations(q89 q89Var) {
    }

    public static final <T> boolean isNotEmpty(@dza q89<T> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return !q89Var.isEmpty();
    }

    @dza
    public static final <T> x79 keyIterator(@dza q89<T> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return new a(q89Var);
    }

    @dza
    public static final <T> q89<T> plus(@dza q89<T> q89Var, @dza q89<T> q89Var2) {
        t08.checkNotNullParameter(q89Var, "<this>");
        t08.checkNotNullParameter(q89Var2, "other");
        q89<T> q89Var3 = new q89<>(q89Var.size() + q89Var2.size());
        q89Var3.putAll(q89Var);
        q89Var3.putAll(q89Var2);
        return q89Var3;
    }

    @qz3(level = uz3.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(q89 q89Var, long j, Object obj) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return q89Var.remove(j, obj);
    }

    public static final <T> void set(@dza q89<T> q89Var, long j, T t) {
        t08.checkNotNullParameter(q89Var, "<this>");
        q89Var.put(j, t);
    }

    @dza
    public static final <T> Iterator<T> valueIterator(@dza q89<T> q89Var) {
        t08.checkNotNullParameter(q89Var, "<this>");
        return new b(q89Var);
    }

    public static final <E> E commonGet(@dza q89<E> q89Var, long j, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iBinarySearch = bv2.binarySearch(q89Var.b, q89Var.d, j);
        return (iBinarySearch < 0 || q89Var.c[iBinarySearch] == a) ? e : (E) q89Var.c[iBinarySearch];
    }

    public static final <E> boolean commonReplace(@dza q89<E> q89Var, long j, E e, E e2) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iIndexOfKey = q89Var.indexOfKey(j);
        if (iIndexOfKey < 0 || !t08.areEqual(q89Var.c[iIndexOfKey], e)) {
            return false;
        }
        q89Var.c[iIndexOfKey] = e2;
        return true;
    }

    public static final <E> boolean commonRemove(@dza q89<E> q89Var, long j, E e) {
        t08.checkNotNullParameter(q89Var, "<this>");
        int iIndexOfKey = q89Var.indexOfKey(j);
        if (iIndexOfKey < 0 || !t08.areEqual(e, q89Var.valueAt(iIndexOfKey))) {
            return false;
        }
        q89Var.removeAt(iIndexOfKey);
        return true;
    }
}
