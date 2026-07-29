package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1834:1\n1268#1,2:2003\n1272#1,5:2011\n1268#1,2:2042\n1272#1,5:2050\n1268#1,2:2067\n1272#1,5:2075\n1#2:1835\n1656#3,6:1836\n1810#3:1854\n1672#3:1858\n1589#3,3:1871\n1603#3:1875\n1599#3:1878\n1779#3,3:1883\n1793#3,3:1887\n1717#3:1891\n1705#3:1893\n1699#3:1894\n1712#3:1899\n1802#3:1901\n1589#3,3:1911\n1603#3:1915\n1599#3:1918\n1779#3,3:1923\n1793#3,3:1927\n1717#3:1931\n1705#3:1933\n1699#3:1934\n1712#3:1939\n1802#3:1941\n1810#3:1956\n1672#3:1960\n1810#3:1981\n1672#3:1985\n1656#3,6:2005\n1656#3,6:2016\n1589#3,3:2022\n1599#3:2025\n1603#3:2026\n1779#3,3:2027\n1793#3,3:2030\n1717#3:2033\n1705#3:2034\n1699#3:2035\n1712#3:2036\n1802#3:2037\n1666#3:2038\n1645#3:2039\n1664#3:2040\n1645#3:2041\n1656#3,6:2044\n1779#3,3:2055\n1810#3:2058\n1699#3:2059\n1669#3:2060\n1645#3:2061\n1589#3,3:2062\n1599#3:2065\n1603#3:2066\n1656#3,6:2069\n1656#3,6:2080\n1656#3,6:2086\n215#4,2:1842\n391#5,4:1844\n363#5,6:1848\n373#5,3:1855\n376#5,2:1859\n396#5,2:1861\n379#5,6:1863\n398#5:1869\n633#5:1870\n634#5:1874\n636#5,2:1876\n638#5,4:1879\n642#5:1886\n643#5:1890\n644#5:1892\n645#5,4:1895\n651#5:1900\n652#5,8:1902\n633#5:1910\n634#5:1914\n636#5,2:1916\n638#5,4:1919\n642#5:1926\n643#5:1930\n644#5:1932\n645#5,4:1935\n651#5:1940\n652#5,8:1942\n363#5,6:1950\n373#5,3:1957\n376#5,9:1961\n267#6,4:1970\n237#6,7:1974\n248#6,3:1982\n251#6,2:1986\n272#6,2:1988\n254#6,6:1990\n274#6:1996\n305#7,6:1997\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n*L\n1113#1:2003,2\n1113#1:2011,5\n1180#1:2042,2\n1180#1:2050,5\n1255#1:2067,2\n1255#1:2075,5\n848#1:1836,6\n972#1:1854\n972#1:1858\n1021#1:1871,3\n1021#1:1875\n1021#1:1878\n1021#1:1883,3\n1021#1:1887,3\n1021#1:1891\n1021#1:1893\n1021#1:1894\n1021#1:1899\n1021#1:1901\n1033#1:1911,3\n1033#1:1915\n1033#1:1918\n1033#1:1923,3\n1033#1:1927,3\n1033#1:1931\n1033#1:1933\n1033#1:1934\n1033#1:1939\n1033#1:1941\n1047#1:1956\n1047#1:1960\n1093#1:1981\n1093#1:1985\n1113#1:2005,6\n1129#1:2016,6\n1145#1:2022,3\n1146#1:2025\n1147#1:2026\n1154#1:2027,3\n1155#1:2030,3\n1156#1:2033\n1157#1:2034\n1157#1:2035\n1161#1:2036\n1164#1:2037\n1173#1:2038\n1173#1:2039\n1179#1:2040\n1179#1:2041\n1180#1:2044,6\n1195#1:2055,3\n1196#1:2058\n1198#1:2059\n1250#1:2060\n1250#1:2061\n1252#1:2062,3\n1253#1:2065\n1255#1:2066\n1255#1:2069,6\n1269#1:2080,6\n1275#1:2086,6\n963#1:1842,2\n972#1:1844,4\n972#1:1848,6\n972#1:1855,3\n972#1:1859,2\n972#1:1861,2\n972#1:1863,6\n972#1:1869\n1021#1:1870\n1021#1:1874\n1021#1:1876,2\n1021#1:1879,4\n1021#1:1886\n1021#1:1890\n1021#1:1892\n1021#1:1895,4\n1021#1:1900\n1021#1:1902,8\n1033#1:1910\n1033#1:1914\n1033#1:1916,2\n1033#1:1919,4\n1033#1:1926\n1033#1:1930\n1033#1:1932\n1033#1:1935,4\n1033#1:1940\n1033#1:1942,8\n1047#1:1950,6\n1047#1:1957,3\n1047#1:1961,9\n1093#1:1970,4\n1093#1:1974,7\n1093#1:1982,3\n1093#1:1986,2\n1093#1:1988,2\n1093#1:1990,6\n1093#1:1996\n1102#1:1997,6\n*E\n"})
public final class cqa<K, V> extends m5e<K, V> {
    public int f;

    @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1834:1\n215#2,2:1835\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper\n*L\n1574#1:1835,2\n*E\n"})
    public final class a extends m5e<K, V>.a implements Map<K, V>, ic8 {

        /* JADX INFO: renamed from: cqa$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1834:1\n1726#2,3:1835\n363#3,6:1838\n373#3,3:1845\n376#3,9:1849\n363#3,6:1858\n373#3,3:1865\n376#3,9:1869\n633#3:1878\n634#3:1882\n636#3,2:1884\n638#3,4:1887\n642#3:1894\n643#3:1898\n644#3:1900\n645#3,4:1903\n651#3:1908\n652#3,8:1910\n1810#4:1844\n1672#4:1848\n1810#4:1864\n1672#4:1868\n1589#4,3:1879\n1603#4:1883\n1599#4:1886\n1779#4,3:1891\n1793#4,3:1895\n1717#4:1899\n1705#4:1901\n1699#4:1902\n1712#4:1907\n1802#4:1909\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1\n*L\n1342#1:1835,3\n1360#1:1838,6\n1360#1:1845,3\n1360#1:1849,9\n1382#1:1858,6\n1382#1:1865,3\n1382#1:1869,9\n1397#1:1878\n1397#1:1882\n1397#1:1884,2\n1397#1:1887,4\n1397#1:1894\n1397#1:1898\n1397#1:1900\n1397#1:1903,4\n1397#1:1908\n1397#1:1910,8\n1360#1:1844\n1360#1:1848\n1382#1:1864\n1382#1:1868\n1397#1:1879,3\n1397#1:1883\n1397#1:1886\n1397#1:1891,3\n1397#1:1895,3\n1397#1:1899\n1397#1:1901\n1397#1:1902\n1397#1:1907\n1397#1:1909\n*E\n"})
        public static final class C0295a implements Set<Map.Entry<K, V>>, nc8 {
            public final /* synthetic */ cqa<K, V> a;

            /* JADX INFO: renamed from: cqa$a$a$a, reason: collision with other inner class name */
            public static final class C0296a implements Iterator<Map.Entry<K, V>>, fc8 {

                @dza
                public Iterator<? extends Map.Entry<K, V>> a;
                public int b = -1;
                public final /* synthetic */ cqa<K, V> c;

                /* JADX INFO: renamed from: cqa$a$a$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1834:1\n363#2,6:1835\n373#2,3:1842\n376#2,9:1846\n1810#3:1841\n1672#3:1845\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n*L\n1310#1:1835,6\n1310#1:1842,3\n1310#1:1846,9\n1310#1:1841\n1310#1:1845\n*E\n"})
                @si3(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1312}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
                public static final class C0297a extends jpd implements wm6<age<? super Map.Entry<K, V>>, uy2<? super u1h>, Object> {
                    public long C;
                    public int F;
                    public /* synthetic */ Object H;
                    public final /* synthetic */ cqa<K, V> L;
                    public final /* synthetic */ C0296a M;
                    public Object a;
                    public Object b;
                    public Object c;
                    public int d;
                    public int e;
                    public int f;
                    public int m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0297a(cqa<K, V> cqaVar, C0296a c0296a, uy2<? super C0297a> uy2Var) {
                        super(2, uy2Var);
                        this.L = cqaVar;
                        this.M = c0296a;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0297a c0297a = new C0297a(this.L, this.M, uy2Var);
                        c0297a.H = obj;
                        return c0297a;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza age<? super Map.Entry<K, V>> ageVar, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0297a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
                    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:14:0x0070). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a7 -> B:20:0x00aa). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ad -> B:22:0x00ae). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bf -> B:27:0x00c0). Please report as a decompilation issue!!! */
                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        */
                    @Override // defpackage.wo0
                    @defpackage.k1b
                    public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r23) {
                        /*
                            Method dump skipped, instruction units count: 201
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: cqa.a.C0295a.C0296a.C0297a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                public C0296a(cqa<K, V> cqaVar) {
                    this.c = cqaVar;
                    this.a = dge.iterator(new C0297a(cqaVar, this, null));
                }

                public final int getCurrent() {
                    return this.b;
                }

                @dza
                public final Iterator<Map.Entry<K, V>> getIterator() {
                    return this.a;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.a.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    int i = this.b;
                    if (i != -1) {
                        this.c.removeValueAt(i);
                        this.b = -1;
                    }
                }

                public final void setCurrent(int i) {
                    this.b = i;
                }

                public final void setIterator(@dza Iterator<? extends Map.Entry<K, V>> it) {
                    t08.checkNotNullParameter(it, "<set-?>");
                    this.a = it;
                }

                @Override // java.util.Iterator
                @dza
                public Map.Entry<K, V> next() {
                    return this.a.next();
                }
            }

            public C0295a(cqa<K, V> cqaVar) {
                this.a = cqaVar;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(@dza Collection<? extends Map.Entry<K, V>> collection) {
                t08.checkNotNullParameter(collection, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.a.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean contains(Object obj) {
                if (kug.isMutableMapEntry(obj)) {
                    return contains((Map.Entry) obj);
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                cqa<K, V> cqaVar = this.a;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!t08.areEqual(cqaVar.get((K) entry.getKey()), entry.getValue())) {
                        return false;
                    }
                }
                return true;
            }

            public int getSize() {
                return this.a.e;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.a.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            @dza
            public Iterator<Map.Entry<K, V>> iterator() {
                return new C0296a(this.a);
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean remove(Object obj) {
                if (kug.isMutableMapEntry(obj)) {
                    return remove((Map.Entry) obj);
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(@dza Collection<? extends Object> collection) {
                boolean z;
                int i;
                t08.checkNotNullParameter(collection, "elements");
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((255 & j) < 128) {
                                    int i6 = (i2 << 3) + i5;
                                    Iterator<? extends Object> it = collection.iterator();
                                    while (it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        if (t08.areEqual(entry.getKey(), cqaVar.b[i6]) && t08.areEqual(entry.getValue(), cqaVar.c[i6])) {
                                            cqaVar.removeValueAt(i6);
                                            z2 = true;
                                            break;
                                        }
                                    }
                                    i = 8;
                                } else {
                                    i = i3;
                                }
                                j >>= i;
                                i5++;
                                i3 = i;
                            }
                            if (i4 != i3) {
                                return z2;
                            }
                        }
                        if (i2 != length) {
                            i2++;
                        } else {
                            z = z2;
                        }
                    }
                } else {
                    z = false;
                }
                return z;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(@dza Collection<? extends Object> collection) {
                boolean z;
                int i;
                t08.checkNotNullParameter(collection, "elements");
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((255 & j) < 128) {
                                    int i6 = (i2 << 3) + i5;
                                    Iterator<? extends Object> it = collection.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            cqaVar.removeValueAt(i6);
                                            z2 = true;
                                            break;
                                        }
                                        Map.Entry entry = (Map.Entry) it.next();
                                        if (t08.areEqual(entry.getKey(), cqaVar.b[i6]) && t08.areEqual(entry.getValue(), cqaVar.c[i6])) {
                                            break;
                                        }
                                    }
                                    i = 8;
                                } else {
                                    i = i3;
                                }
                                j >>= i;
                                i5++;
                                i3 = i;
                            }
                            if (i4 != i3) {
                                return z2;
                            }
                        }
                        if (i2 != length) {
                            i2++;
                        } else {
                            z = z2;
                        }
                    }
                } else {
                    z = false;
                }
                return z;
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                return n82.toArray(this);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(@dza Map.Entry<K, V> entry) {
                t08.checkNotNullParameter(entry, "element");
                throw new UnsupportedOperationException();
            }

            public boolean contains(@dza Map.Entry<K, V> entry) {
                t08.checkNotNullParameter(entry, "element");
                return t08.areEqual(this.a.get(entry.getKey()), entry.getValue());
            }

            public boolean remove(@dza Map.Entry<K, V> entry) {
                int iNumberOfTrailingZeros;
                t08.checkNotNullParameter(entry, "element");
                cqa<K, V> cqaVar = this.a;
                K key = entry.getKey();
                int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
                int i = iHashCode ^ (iHashCode << 16);
                int i2 = i & 127;
                int i3 = cqaVar.d;
                int i4 = (i >>> 7) & i3;
                int i5 = 0;
                loop0: while (true) {
                    long[] jArr = cqaVar.a;
                    int i6 = i4 >> 3;
                    int i7 = (i4 & 7) << 3;
                    long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
                    long j2 = (((long) i2) * n5e.k) ^ j;
                    for (long j3 = (~j2) & (j2 - n5e.k) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                        if (t08.areEqual(cqaVar.b[iNumberOfTrailingZeros], key)) {
                            break loop0;
                        }
                    }
                    if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i5 += 8;
                    i4 = (i4 + i5) & i3;
                }
                if (iNumberOfTrailingZeros < 0 || !t08.areEqual(this.a.c[iNumberOfTrailingZeros], entry.getValue())) {
                    return false;
                }
                this.a.removeValueAt(iNumberOfTrailingZeros);
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                t08.checkNotNullParameter(tArr, "array");
                return (T[]) n82.toArray(this, tArr);
            }
        }

        @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1834:1\n363#2,6:1835\n373#2,3:1842\n376#2,9:1846\n363#2,6:1855\n373#2,3:1862\n376#2,9:1866\n633#2:1875\n634#2:1879\n636#2,2:1881\n638#2,4:1884\n642#2:1891\n643#2:1895\n644#2:1897\n645#2,4:1900\n651#2:1905\n652#2,8:1907\n1810#3:1841\n1672#3:1845\n1810#3:1861\n1672#3:1865\n1589#3,3:1876\n1603#3:1880\n1599#3:1883\n1779#3,3:1888\n1793#3,3:1892\n1717#3:1896\n1705#3:1898\n1699#3:1899\n1712#3:1904\n1802#3:1906\n1726#4,3:1915\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1\n*L\n1450#1:1835,6\n1450#1:1842,3\n1450#1:1846,9\n1461#1:1855,6\n1461#1:1862,3\n1461#1:1866,9\n1471#1:1875\n1471#1:1879\n1471#1:1881,2\n1471#1:1884,4\n1471#1:1891\n1471#1:1895\n1471#1:1897\n1471#1:1900,4\n1471#1:1905\n1471#1:1907,8\n1450#1:1841\n1450#1:1845\n1461#1:1861\n1461#1:1865\n1471#1:1876,3\n1471#1:1880\n1471#1:1883\n1471#1:1888,3\n1471#1:1892,3\n1471#1:1896\n1471#1:1898\n1471#1:1899\n1471#1:1904\n1471#1:1906\n1480#1:1915,3\n*E\n"})
        public static final class b implements Set<K>, nc8 {
            public final /* synthetic */ cqa<K, V> a;

            /* JADX INFO: renamed from: cqa$a$b$a, reason: collision with other inner class name */
            public static final class C0298a implements Iterator<K>, fc8 {

                @dza
                public final Iterator<Integer> a;
                public int b = -1;
                public final /* synthetic */ cqa<K, V> c;

                /* JADX INFO: renamed from: cqa$a$b$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1834:1\n363#2,6:1835\n373#2,3:1842\n376#2,9:1846\n1810#3:1841\n1672#3:1845\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1\n*L\n1414#1:1835,6\n1414#1:1842,3\n1414#1:1846,9\n1414#1:1841\n1414#1:1845\n*E\n"})
                @si3(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1415}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
                public static final class C0299a extends jpd implements wm6<age<? super Integer>, uy2<? super u1h>, Object> {
                    public /* synthetic */ Object C;
                    public final /* synthetic */ cqa<K, V> F;
                    public Object a;
                    public int b;
                    public int c;
                    public int d;
                    public int e;
                    public long f;
                    public int m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0299a(cqa<K, V> cqaVar, uy2<? super C0299a> uy2Var) {
                        super(2, uy2Var);
                        this.F = cqaVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0299a c0299a = new C0299a(this.F, uy2Var);
                        c0299a.C = obj;
                        return c0299a;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza age<? super Integer> ageVar, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0299a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:21:0x008f A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        */
                    @Override // defpackage.wo0
                    @defpackage.k1b
                    public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r21) {
                        /*
                            r20 = this;
                            r0 = r20
                            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                            int r2 = r0.m
                            r3 = 0
                            r4 = 8
                            r5 = 1
                            if (r2 == 0) goto L2e
                            if (r2 != r5) goto L26
                            int r2 = r0.e
                            int r6 = r0.d
                            long r7 = r0.f
                            int r9 = r0.c
                            int r10 = r0.b
                            java.lang.Object r11 = r0.a
                            long[] r11 = (long[]) r11
                            java.lang.Object r12 = r0.C
                            age r12 = (defpackage.age) r12
                            defpackage.opd.throwOnFailure(r21)
                            goto L8c
                        L26:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r2)
                            throw r1
                        L2e:
                            defpackage.opd.throwOnFailure(r21)
                            java.lang.Object r2 = r0.C
                            age r2 = (defpackage.age) r2
                            cqa<K, V> r6 = r0.F
                            long[] r6 = r6.a
                            int r7 = r6.length
                            int r7 = r7 + (-2)
                            if (r7 < 0) goto L9a
                            r8 = r3
                        L3f:
                            r9 = r6[r8]
                            long r11 = ~r9
                            r13 = 7
                            long r11 = r11 << r13
                            long r11 = r11 & r9
                            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                            long r11 = r11 & r13
                            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                            if (r11 == 0) goto L95
                            int r11 = r8 - r7
                            int r11 = ~r11
                            int r11 = r11 >>> 31
                            int r11 = 8 - r11
                            r12 = r2
                            r2 = r3
                            r17 = r11
                            r11 = r6
                            r6 = r17
                            r18 = r9
                            r10 = r7
                            r9 = r8
                            r7 = r18
                        L63:
                            if (r2 >= r6) goto L8f
                            r13 = 255(0xff, double:1.26E-321)
                            long r13 = r13 & r7
                            r15 = 128(0x80, double:6.3E-322)
                            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                            if (r13 >= 0) goto L8c
                            int r13 = r9 << 3
                            int r13 = r13 + r2
                            java.lang.Integer r13 = defpackage.fb1.boxInt(r13)
                            r0.C = r12
                            r0.a = r11
                            r0.b = r10
                            r0.c = r9
                            r0.f = r7
                            r0.d = r6
                            r0.e = r2
                            r0.m = r5
                            java.lang.Object r13 = r12.yield(r13, r0)
                            if (r13 != r1) goto L8c
                            return r1
                        L8c:
                            long r7 = r7 >> r4
                            int r2 = r2 + r5
                            goto L63
                        L8f:
                            if (r6 != r4) goto L9a
                            r8 = r9
                            r7 = r10
                            r6 = r11
                            r2 = r12
                        L95:
                            if (r8 == r7) goto L9a
                            int r8 = r8 + 1
                            goto L3f
                        L9a:
                            u1h r1 = defpackage.u1h.a
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: cqa.a.b.C0298a.C0299a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                public C0298a(cqa<K, V> cqaVar) {
                    this.c = cqaVar;
                    this.a = dge.iterator(new C0299a(cqaVar, null));
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.a.hasNext();
                }

                @Override // java.util.Iterator
                public K next() {
                    int iIntValue = this.a.next().intValue();
                    this.b = iIntValue;
                    return (K) this.c.b[iIntValue];
                }

                @Override // java.util.Iterator
                public void remove() {
                    int i = this.b;
                    if (i >= 0) {
                        this.c.removeValueAt(i);
                        this.b = -1;
                    }
                }
            }

            public b(cqa<K, V> cqaVar) {
                this.a = cqaVar;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(K k) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(@dza Collection<? extends K> collection) {
                t08.checkNotNullParameter(collection, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.a.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.a.containsKey(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                cqa<K, V> cqaVar = this.a;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    if (!cqaVar.containsKey((K) it.next())) {
                        return false;
                    }
                }
                return true;
            }

            public int getSize() {
                return this.a.e;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.a.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            @dza
            public Iterator<K> iterator() {
                return new C0298a(this.a);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object obj) {
                int iNumberOfTrailingZeros;
                cqa<K, V> cqaVar = this.a;
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i = iHashCode ^ (iHashCode << 16);
                int i2 = i & 127;
                int i3 = cqaVar.d;
                int i4 = (i >>> 7) & i3;
                int i5 = 0;
                loop0: while (true) {
                    long[] jArr = cqaVar.a;
                    int i6 = i4 >> 3;
                    int i7 = (i4 & 7) << 3;
                    long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
                    long j2 = (((long) i2) * n5e.k) ^ j;
                    for (long j3 = (~j2) & (j2 - n5e.k) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                        if (t08.areEqual(cqaVar.b[iNumberOfTrailingZeros], obj)) {
                            break loop0;
                        }
                    }
                    if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i5 += 8;
                    i4 = (i4 + i5) & i3;
                }
                if (iNumberOfTrailingZeros < 0) {
                    return false;
                }
                this.a.removeValueAt(iNumberOfTrailingZeros);
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                boolean z = false;
                if (length >= 0) {
                    int i = 0;
                    boolean z2 = false;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    if (d92.contains(collection, cqaVar.b[i4])) {
                                        cqaVar.removeValueAt(i4);
                                        z2 = true;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                return z2;
                            }
                        }
                        if (i != length) {
                            i++;
                        } else {
                            z = z2;
                        }
                    }
                }
                return z;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                boolean z = false;
                if (length >= 0) {
                    int i = 0;
                    boolean z2 = false;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    if (!d92.contains(collection, cqaVar.b[i4])) {
                                        cqaVar.removeValueAt(i4);
                                        z2 = true;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                return z2;
                            }
                        }
                        if (i != length) {
                            i++;
                        } else {
                            z = z2;
                        }
                    }
                }
                return z;
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                return n82.toArray(this);
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                t08.checkNotNullParameter(tArr, "array");
                return (T[]) n82.toArray(this, tArr);
            }
        }

        @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1834:1\n363#2,6:1835\n373#2,3:1842\n376#2,9:1846\n363#2,6:1855\n373#2,3:1862\n376#2,9:1866\n363#2,6:1875\n373#2,3:1882\n376#2,9:1886\n1810#3:1841\n1672#3:1845\n1810#3:1861\n1672#3:1865\n1810#3:1881\n1672#3:1885\n1726#4,3:1895\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1\n*L\n1530#1:1835,6\n1530#1:1842,3\n1530#1:1846,9\n1541#1:1855,6\n1541#1:1862,3\n1541#1:1866,9\n1551#1:1875,6\n1551#1:1882,3\n1551#1:1886,9\n1530#1:1841\n1530#1:1845\n1541#1:1861\n1541#1:1865\n1551#1:1881\n1551#1:1885\n1561#1:1895,3\n*E\n"})
        public static final class c implements Collection<V>, dc8 {
            public final /* synthetic */ cqa<K, V> a;

            /* JADX INFO: renamed from: cqa$a$c$a, reason: collision with other inner class name */
            public static final class C0300a implements Iterator<V>, fc8 {

                @dza
                public final Iterator<Integer> a;
                public int b = -1;
                public final /* synthetic */ cqa<K, V> c;

                /* JADX INFO: renamed from: cqa$a$c$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1834:1\n363#2,6:1835\n373#2,3:1842\n376#2,9:1846\n1810#3:1841\n1672#3:1845\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1\n*L\n1494#1:1835,6\n1494#1:1842,3\n1494#1:1846,9\n1494#1:1841\n1494#1:1845\n*E\n"})
                @si3(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1495}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
                public static final class C0301a extends jpd implements wm6<age<? super Integer>, uy2<? super u1h>, Object> {
                    public /* synthetic */ Object C;
                    public final /* synthetic */ cqa<K, V> F;
                    public Object a;
                    public int b;
                    public int c;
                    public int d;
                    public int e;
                    public long f;
                    public int m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0301a(cqa<K, V> cqaVar, uy2<? super C0301a> uy2Var) {
                        super(2, uy2Var);
                        this.F = cqaVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0301a c0301a = new C0301a(this.F, uy2Var);
                        c0301a.C = obj;
                        return c0301a;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza age<? super Integer> ageVar, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0301a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:21:0x008f A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        */
                    @Override // defpackage.wo0
                    @defpackage.k1b
                    public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r21) {
                        /*
                            r20 = this;
                            r0 = r20
                            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                            int r2 = r0.m
                            r3 = 0
                            r4 = 8
                            r5 = 1
                            if (r2 == 0) goto L2e
                            if (r2 != r5) goto L26
                            int r2 = r0.e
                            int r6 = r0.d
                            long r7 = r0.f
                            int r9 = r0.c
                            int r10 = r0.b
                            java.lang.Object r11 = r0.a
                            long[] r11 = (long[]) r11
                            java.lang.Object r12 = r0.C
                            age r12 = (defpackage.age) r12
                            defpackage.opd.throwOnFailure(r21)
                            goto L8c
                        L26:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r2)
                            throw r1
                        L2e:
                            defpackage.opd.throwOnFailure(r21)
                            java.lang.Object r2 = r0.C
                            age r2 = (defpackage.age) r2
                            cqa<K, V> r6 = r0.F
                            long[] r6 = r6.a
                            int r7 = r6.length
                            int r7 = r7 + (-2)
                            if (r7 < 0) goto L9a
                            r8 = r3
                        L3f:
                            r9 = r6[r8]
                            long r11 = ~r9
                            r13 = 7
                            long r11 = r11 << r13
                            long r11 = r11 & r9
                            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                            long r11 = r11 & r13
                            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                            if (r11 == 0) goto L95
                            int r11 = r8 - r7
                            int r11 = ~r11
                            int r11 = r11 >>> 31
                            int r11 = 8 - r11
                            r12 = r2
                            r2 = r3
                            r17 = r11
                            r11 = r6
                            r6 = r17
                            r18 = r9
                            r10 = r7
                            r9 = r8
                            r7 = r18
                        L63:
                            if (r2 >= r6) goto L8f
                            r13 = 255(0xff, double:1.26E-321)
                            long r13 = r13 & r7
                            r15 = 128(0x80, double:6.3E-322)
                            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                            if (r13 >= 0) goto L8c
                            int r13 = r9 << 3
                            int r13 = r13 + r2
                            java.lang.Integer r13 = defpackage.fb1.boxInt(r13)
                            r0.C = r12
                            r0.a = r11
                            r0.b = r10
                            r0.c = r9
                            r0.f = r7
                            r0.d = r6
                            r0.e = r2
                            r0.m = r5
                            java.lang.Object r13 = r12.yield(r13, r0)
                            if (r13 != r1) goto L8c
                            return r1
                        L8c:
                            long r7 = r7 >> r4
                            int r2 = r2 + r5
                            goto L63
                        L8f:
                            if (r6 != r4) goto L9a
                            r8 = r9
                            r7 = r10
                            r6 = r11
                            r2 = r12
                        L95:
                            if (r8 == r7) goto L9a
                            int r8 = r8 + 1
                            goto L3f
                        L9a:
                            u1h r1 = defpackage.u1h.a
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: cqa.a.c.C0300a.C0301a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                public C0300a(cqa<K, V> cqaVar) {
                    this.c = cqaVar;
                    this.a = dge.iterator(new C0301a(cqaVar, null));
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.a.hasNext();
                }

                @Override // java.util.Iterator
                public V next() {
                    int iIntValue = this.a.next().intValue();
                    this.b = iIntValue;
                    return (V) this.c.c[iIntValue];
                }

                @Override // java.util.Iterator
                public void remove() {
                    int i = this.b;
                    if (i >= 0) {
                        this.c.removeValueAt(i);
                        this.b = -1;
                    }
                }
            }

            public c(cqa<K, V> cqaVar) {
                this.a = cqaVar;
            }

            @Override // java.util.Collection
            public boolean add(V v) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean addAll(@dza Collection<? extends V> collection) {
                t08.checkNotNullParameter(collection, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public void clear() {
                this.a.clear();
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.a.containsValue(obj);
            }

            @Override // java.util.Collection
            public boolean containsAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                cqa<K, V> cqaVar = this.a;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    if (!cqaVar.containsValue((V) it.next())) {
                        return false;
                    }
                }
                return true;
            }

            public int getSize() {
                return this.a.e;
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.a.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            @dza
            public Iterator<V> iterator() {
                return new C0300a(this.a);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0048 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:18:0x004a A[LOOP:0: B:5:0x000b->B:18:0x004a, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:21:0x004d A[SYNTHETIC] */
            @Override // java.util.Collection
            public boolean remove(Object obj) {
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    if (t08.areEqual(cqaVar.c[i4], obj)) {
                                        cqaVar.removeValueAt(i4);
                                        return true;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                }
                return false;
            }

            @Override // java.util.Collection
            public boolean removeAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                boolean z = false;
                if (length >= 0) {
                    int i = 0;
                    boolean z2 = false;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    if (d92.contains(collection, cqaVar.c[i4])) {
                                        cqaVar.removeValueAt(i4);
                                        z2 = true;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                return z2;
                            }
                        }
                        if (i != length) {
                            i++;
                        } else {
                            z = z2;
                        }
                    }
                }
                return z;
            }

            @Override // java.util.Collection
            public boolean retainAll(@dza Collection<? extends Object> collection) {
                t08.checkNotNullParameter(collection, "elements");
                cqa<K, V> cqaVar = this.a;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                boolean z = false;
                if (length >= 0) {
                    int i = 0;
                    boolean z2 = false;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    if (!d92.contains(collection, cqaVar.c[i4])) {
                                        cqaVar.removeValueAt(i4);
                                        z2 = true;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                return z2;
                            }
                        }
                        if (i != length) {
                            i++;
                        } else {
                            z = z2;
                        }
                    }
                }
                return z;
            }

            @Override // java.util.Collection
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                return n82.toArray(this);
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                t08.checkNotNullParameter(tArr, "array");
                return (T[]) n82.toArray(this, tArr);
            }
        }

        public a() {
            super();
        }

        @Override // m5e.a, java.util.Map
        public void clear() {
            cqa.this.clear();
        }

        @Override // m5e.a
        @dza
        public Set<Map.Entry<K, V>> getEntries() {
            return new C0295a(cqa.this);
        }

        @Override // m5e.a
        @dza
        public Set<K> getKeys() {
            return new b(cqa.this);
        }

        @Override // m5e.a
        @dza
        public Collection<V> getValues() {
            return new c(cqa.this);
        }

        @Override // m5e.a, java.util.Map
        @k1b
        public V put(K k, V v) {
            return cqa.this.put(k, v);
        }

        @Override // m5e.a, java.util.Map
        public void putAll(@dza Map<? extends K, ? extends V> map) {
            t08.checkNotNullParameter(map, svg.h.c);
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        @Override // m5e.a, java.util.Map
        @k1b
        public V remove(Object obj) {
            return cqa.this.remove(obj);
        }
    }

    public cqa() {
        this(0, 1, null);
    }

    private final void adjustStorage() {
        if (this.d <= 8 || Long.compareUnsigned(iyg.m2347constructorimpl(iyg.m2347constructorimpl(this.e) * 32), iyg.m2347constructorimpl(iyg.m2347constructorimpl(this.d) * 25)) > 0) {
            resizeStorage(n5e.nextCapacity(this.d));
        } else {
            resizeStorage(n5e.nextCapacity(this.d));
        }
    }

    private final int findFirstAvailableSlot(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    private final void initializeGrowth() {
        this.f = n5e.loadedCapacity(getCapacity()) - this.e;
    }

    private final void initializeMetadata(int i) {
        long[] jArr;
        if (i == 0) {
            jArr = n5e.e;
        } else {
            jArr = new long[((i + 15) & (-8)) >> 3];
            q70.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.a = jArr;
        int i2 = i >> 3;
        long j = 255 << ((i & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        initializeGrowth();
    }

    private final void initializeStorage(int i) {
        int iMax = i > 0 ? Math.max(7, n5e.normalizeCapacity(i)) : 0;
        this.d = iMax;
        initializeMetadata(iMax);
        this.b = new Object[iMax];
        this.c = new Object[iMax];
    }

    private final void resizeStorage(int i) {
        int i2;
        long[] jArr = this.a;
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
        int i3 = this.d;
        initializeStorage(i);
        Object[] objArr3 = this.b;
        Object[] objArr4 = this.c;
        int i4 = 0;
        while (i4 < i3) {
            if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i4];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i5 = iHashCode ^ (iHashCode << 16);
                int iFindFirstAvailableSlot = findFirstAvailableSlot(i5 >>> 7);
                long j = i5 & 127;
                long[] jArr2 = this.a;
                int i6 = iFindFirstAvailableSlot >> 3;
                int i7 = (iFindFirstAvailableSlot & 7) << 3;
                i2 = i4;
                jArr2[i6] = (jArr2[i6] & (~(255 << i7))) | (j << i7);
                int i8 = this.d;
                int i9 = ((iFindFirstAvailableSlot - 7) & i8) + (i8 & 7);
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                jArr2[i10] = (jArr2[i10] & (~(255 << i11))) | (j << i11);
                objArr3[iFindFirstAvailableSlot] = obj;
                objArr4[iFindFirstAvailableSlot] = objArr2[i2];
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
        }
    }

    private final void writeMetadata(int i, long j) {
        long[] jArr = this.a;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (j << i3);
        int i4 = this.d;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (j << i7) | (jArr[i6] & (~(255 << i7)));
    }

    @dza
    public final Map<K, V> asMutableMap() {
        return new a();
    }

    public final void clear() {
        this.e = 0;
        long[] jArr = this.a;
        if (jArr != n5e.e) {
            q70.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr2 = this.a;
            int i = this.d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        q70.fill(this.c, (Object) null, 0, this.d);
        q70.fill(this.b, (Object) null, 0, this.d);
        initializeGrowth();
    }

    public final V compute(K k, @dza wm6<? super K, ? super V, ? extends V> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "computeBlock");
        int iFindInsertIndex = findInsertIndex(k);
        boolean z = iFindInsertIndex < 0;
        V vInvoke = wm6Var.invoke(k, z ? null : this.c[iFindInsertIndex]);
        if (z) {
            int i = ~iFindInsertIndex;
            this.b[i] = k;
            this.c[i] = vInvoke;
        } else {
            this.c[iFindInsertIndex] = vInvoke;
        }
        return vInvoke;
    }

    @o1d
    public final int findInsertIndex(K k) {
        int iHashCode = (k != null ? k.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.d;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = i3;
            int i9 = i3;
            long j3 = j ^ (j2 * n5e.k);
            for (long j4 = (~j3) & (j3 - n5e.k) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = (i5 + (Long.numberOfTrailingZeros(j4) >> 3)) & i4;
                if (t08.areEqual(this.b[iNumberOfTrailingZeros], k)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j) << 6) & j & (-9187201950435737472L)) != 0) {
                int iFindFirstAvailableSlot = findFirstAvailableSlot(i2);
                if (this.f == 0 && ((this.a[iFindFirstAvailableSlot >> 3] >> ((iFindFirstAvailableSlot & 7) << 3)) & 255) != 254) {
                    adjustStorage();
                    iFindFirstAvailableSlot = findFirstAvailableSlot(i2);
                }
                this.e++;
                int i10 = this.f;
                long[] jArr2 = this.a;
                int i11 = iFindFirstAvailableSlot >> 3;
                long j5 = jArr2[i11];
                int i12 = (iFindFirstAvailableSlot & 7) << 3;
                this.f = i10 - (((j5 >> i12) & 255) == 128 ? 1 : 0);
                jArr2[i11] = (j5 & (~(255 << i12))) | (j2 << i12);
                int i13 = this.d;
                int i14 = ((iFindFirstAvailableSlot - 7) & i13) + (i13 & 7);
                int i15 = i14 >> 3;
                int i16 = (i14 & 7) << 3;
                jArr2[i15] = ((~(255 << i16)) & jArr2[i15]) | (j2 << i16);
                return ~iFindFirstAvailableSlot;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i3 = i9;
        }
    }

    public final V getOrPut(K k, @dza dm6<? extends V> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        V v = get(k);
        if (v != null) {
            return v;
        }
        V vInvoke = dm6Var.invoke();
        set(k, vInvoke);
        return vInvoke;
    }

    public final void minusAssign(K k) {
        remove(k);
    }

    public final void plusAssign(@dza zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNullParameter(zvbVar, "pair");
        set(zvbVar.getFirst(), zvbVar.getSecond());
    }

    @k1b
    public final V put(K k, V v) {
        int iFindInsertIndex = findInsertIndex(k);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        Object[] objArr = this.c;
        V v2 = (V) objArr[iFindInsertIndex];
        this.b[iFindInsertIndex] = k;
        objArr[iFindInsertIndex] = v;
        return v2;
    }

    public final void putAll(@dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        for (zvb<? extends K, ? extends V> zvbVar : zvbVarArr) {
            set(zvbVar.component1(), zvbVar.component2());
        }
    }

    @k1b
    public final V remove(K k) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (k != null ? k.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * n5e.k) ^ j;
            for (long j3 = (~j2) & (j2 - n5e.k) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (t08.areEqual(this.b[iNumberOfTrailingZeros], k)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return removeValueAt(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final void removeIf(@dza wm6<? super K, ? super V, Boolean> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "predicate");
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        if (wm6Var.invoke(this.b[i4], this.c[i4]).booleanValue()) {
                            removeValueAt(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @k1b
    @o1d
    public final V removeValueAt(int i) {
        this.e--;
        long[] jArr = this.a;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (254 << i3);
        int i4 = this.d;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        this.b[i] = null;
        Object[] objArr = this.c;
        V v = (V) objArr[i];
        objArr[i] = null;
        return v;
    }

    public final void set(K k, V v) {
        int iFindInsertIndex = findInsertIndex(k);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        this.b[iFindInsertIndex] = k;
        this.c[iFindInsertIndex] = v;
    }

    public final int trim() {
        int i = this.d;
        int iNormalizeCapacity = n5e.normalizeCapacity(n5e.unloadedCapacity(this.e));
        if (iNormalizeCapacity >= i) {
            return 0;
        }
        resizeStorage(iNormalizeCapacity);
        return i - this.d;
    }

    public /* synthetic */ cqa(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public final void minusAssign(@dza K[] kArr) {
        t08.checkNotNullParameter(kArr, "keys");
        for (K k : kArr) {
            remove(k);
        }
    }

    public final void plusAssign(@dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        putAll(zvbVarArr);
    }

    public cqa(int i) {
        super(null);
        if (i >= 0) {
            initializeStorage(n5e.unloadedCapacity(i));
            return;
        }
        throw new IllegalArgumentException("Capacity must be a positive value.");
    }

    public final void plusAssign(@dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNullParameter(iterable, "pairs");
        putAll(iterable);
    }

    public final void putAll(@dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNullParameter(iterable, "pairs");
        for (zvb<? extends K, ? extends V> zvbVar : iterable) {
            set(zvbVar.component1(), zvbVar.component2());
        }
    }

    public final void minusAssign(@dza Iterable<? extends K> iterable) {
        t08.checkNotNullParameter(iterable, "keys");
        Iterator<? extends K> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void plusAssign(@dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "pairs");
        putAll(yfeVar);
    }

    public final void plusAssign(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, svg.h.c);
        putAll(map);
    }

    public final void putAll(@dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "pairs");
        for (zvb<? extends K, ? extends V> zvbVar : yfeVar) {
            set(zvbVar.component1(), zvbVar.component2());
        }
    }

    public final void minusAssign(@dza yfe<? extends K> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "keys");
        Iterator<? extends K> it = yfeVar.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void plusAssign(@dza m5e<K, V> m5eVar) {
        t08.checkNotNullParameter(m5eVar, svg.h.c);
        putAll(m5eVar);
    }

    public final void putAll(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, svg.h.c);
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            set(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(@dza o5e<K> o5eVar) {
        t08.checkNotNullParameter(o5eVar, "keys");
        Object[] objArr = o5eVar.b;
        long[] jArr = o5eVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        remove(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean remove(K k, V v) {
        int iNumberOfTrailingZeros;
        int iHashCode = (k != null ? k.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.d;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (((long) i2) * n5e.k) ^ j;
            for (long j3 = (~j2) & (j2 - n5e.k) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (t08.areEqual(this.b[iNumberOfTrailingZeros], k)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        if (iNumberOfTrailingZeros < 0 || !t08.areEqual(this.c[iNumberOfTrailingZeros], v)) {
            return false;
        }
        removeValueAt(iNumberOfTrailingZeros);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void putAll(@dza m5e<K, V> m5eVar) {
        t08.checkNotNullParameter(m5eVar, svg.h.c);
        Object[] objArr = m5eVar.b;
        Object[] objArr2 = m5eVar.c;
        long[] jArr = m5eVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        set(objArr[i4], objArr2[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(@dza i3b<K> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "keys");
        Object[] objArr = i3bVar.a;
        int i = i3bVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            remove(objArr[i2]);
        }
    }
}
