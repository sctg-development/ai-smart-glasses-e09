package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 8 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 12 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 13 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 14 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 15 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 16 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 17 Trace.kt\nandroidx/compose/runtime/TraceKt\n+ 18 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1504:1\n1055#1,2:1525\n1225#1,3:1527\n1045#1,6:1531\n1228#1,7:1537\n1057#1,4:1544\n1055#1,2:2056\n1225#1,3:2058\n1045#1,6:2061\n1228#1,7:2067\n1057#1,4:2074\n1055#1,2:2087\n1225#1,10:2089\n1057#1,4:2099\n1055#1,2:2196\n1225#1,10:2198\n1057#1,4:2208\n1055#1,2:2213\n1225#1,10:2215\n1057#1,4:2225\n1055#1,2:2230\n1225#1,10:2232\n1057#1,4:2242\n1225#1,10:2246\n89#2:1505\n89#2:1513\n89#2:1514\n89#2:1530\n89#2:1548\n89#2:1565\n89#2:1566\n89#2:2018\n89#2:2055\n89#2:2195\n89#2:2212\n89#2:2229\n89#2:2256\n89#2:2259\n89#2:2260\n89#2:2261\n89#2:2332\n50#3,7:1506\n50#3,7:1549\n50#3,7:2324\n93#4,2:1515\n33#4,4:1517\n95#4,2:1521\n38#4:1523\n97#4:1524\n110#4,2:2078\n33#4,6:2080\n112#4:2086\n33#4,4:2320\n38#4:2331\n174#5,5:1556\n180#5,3:1562\n174#5,5:2103\n180#5,3:2109\n174#5,5:2115\n180#5,3:2121\n174#5,5:2336\n180#5,3:2342\n1#6:1561\n1#6:2108\n1#6:2120\n1#6:2317\n1#6:2341\n48#7,3:1567\n53#7:1597\n55#7:1600\n48#7,3:1637\n53#7:1703\n55#7:1733\n267#8,4:1570\n237#8,7:1574\n248#8,3:1582\n251#8,2:1586\n272#8,2:1588\n254#8,6:1590\n274#8:1596\n267#8,4:1606\n237#8,7:1610\n248#8,3:1618\n251#8,2:1622\n272#8,2:1624\n254#8,6:1626\n274#8:1632\n267#8,4:1640\n237#8,7:1644\n248#8,3:1652\n251#8,2:1656\n272#8:1658\n267#8,4:1664\n237#8,7:1668\n248#8,3:1676\n251#8,2:1680\n272#8,2:1682\n254#8,6:1684\n274#8:1690\n273#8:1695\n254#8,6:1696\n274#8:1702\n267#8,4:1705\n237#8,7:1709\n248#8,3:1717\n251#8,2:1721\n272#8,2:1723\n254#8,6:1725\n274#8:1731\n237#8,7:1757\n248#8,3:1765\n251#8,2:1769\n254#8,6:1775\n237#8,7:1821\n248#8,3:1829\n251#8,2:1833\n254#8,6:1839\n237#8,16:1885\n254#8,6:1905\n237#8,7:1930\n248#8,3:1938\n251#8,2:1942\n254#8,6:1948\n267#8,4:1987\n237#8,7:1991\n248#8,3:1999\n251#8,2:2003\n272#8,2:2005\n254#8,6:2007\n274#8:2013\n267#8,4:2024\n237#8,7:2028\n248#8,3:2036\n251#8,2:2040\n272#8,2:2042\n254#8,6:2044\n274#8:2050\n237#8,16:2151\n254#8,6:2171\n267#8,4:2268\n237#8,7:2272\n248#8,3:2280\n251#8,2:2284\n272#8:2286\n273#8:2289\n254#8,6:2290\n274#8:2296\n1810#9:1581\n1672#9:1585\n1810#9:1617\n1672#9:1621\n1810#9:1651\n1672#9:1655\n1810#9:1675\n1672#9:1679\n1810#9:1716\n1672#9:1720\n1810#9:1742\n1672#9:1746\n1810#9:1764\n1672#9:1768\n1810#9:1806\n1672#9:1810\n1810#9:1828\n1672#9:1832\n1810#9:1870\n1672#9:1874\n1810#9:1937\n1672#9:1941\n1810#9:1965\n1672#9:1969\n1810#9:1998\n1672#9:2002\n1810#9:2035\n1672#9:2039\n1810#9:2136\n1672#9:2140\n1810#9:2279\n1672#9:2283\n1855#10,2:1598\n1855#10:1704\n1856#10:1732\n77#11,5:1601\n85#11,4:1633\n77#11,5:1659\n85#11,4:1691\n138#11:1734\n139#11,5:1750\n144#11,5:1782\n152#11:1797\n138#11:1798\n139#11,5:1814\n144#11,5:1846\n152#11:1861\n138#11:1862\n139#11,5:1878\n144#11,5:1912\n152#11:1927\n77#11,5:1982\n85#11,4:2014\n77#11,5:2019\n85#11,4:2051\n138#11:2128\n139#11,5:2144\n144#11,5:2178\n152#11:2193\n91#11:2262\n77#11,5:2263\n92#11,2:2287\n85#11,10:2297\n1047#12:1735\n1049#12:1749\n1050#12,3:1787\n1053#12:1796\n1047#12:1799\n1049#12:1813\n1050#12,3:1851\n1053#12:1860\n1047#12:1863\n1049#12:1877\n1050#12,3:1917\n1053#12:1926\n1047#12:2129\n1049#12:2143\n1050#12,3:2183\n1053#12:2192\n363#13,6:1736\n373#13,3:1743\n376#13,2:1747\n379#13,6:1790\n363#13,6:1800\n373#13,3:1807\n376#13,2:1811\n379#13,6:1854\n363#13,6:1864\n373#13,3:1871\n376#13,2:1875\n379#13,6:1920\n363#13,6:2130\n373#13,3:2137\n376#13,2:2141\n379#13,6:2186\n842#14,2:1755\n845#14,4:1771\n849#14:1781\n842#14,2:1819\n845#14,4:1835\n849#14:1845\n842#14,2:1883\n845#14,4:1901\n849#14:1911\n842#14,2:1928\n845#14,4:1944\n849#14:1954\n842#14,2:2149\n845#14,4:2167\n849#14:2177\n50#15:1955\n50#15:1973\n415#16,3:1956\n373#16,6:1959\n383#16,3:1966\n386#16,2:1970\n419#16:1972\n420#16:1974\n389#16,6:1975\n421#16:1981\n46#17,3:2112\n50#17:2124\n46#17,3:2125\n50#17:2194\n46#17,3:2333\n50#17:2345\n13579#18,2:2257\n11653#18,9:2307\n13579#18:2316\n13580#18:2318\n11662#18:2319\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n*L\n731#1:1525,2\n731#1:1527,3\n734#1:1531,6\n731#1:1537,7\n731#1:1544,4\n940#1:2056,2\n940#1:2058,3\n941#1:2061,6\n940#1:2067,7\n940#1:2074,4\n961#1:2087,2\n961#1:2089,10\n961#1:2099,4\n1012#1:2196,2\n1012#1:2198,10\n1012#1:2208,4\n1021#1:2213,2\n1021#1:2215,10\n1021#1:2225,4\n1031#1:2230,2\n1031#1:2232,10\n1031#1:2242,4\n1056#1:2246,10\n632#1:1505\n654#1:1513\n671#1:1514\n732#1:1530\n751#1:1548\n797#1:1565\n818#1:1566\n928#1:2018\n938#1:2055\n1011#1:2195\n1020#1:2212\n1030#1:2229\n1073#1:2256\n1079#1:2259\n1114#1:2260\n1141#1:2261\n1253#1:2332\n647#1:1506,7\n752#1:1549,7\n1215#1:2324,7\n678#1:1515,2\n678#1:1517,4\n678#1:1521,2\n678#1:1523\n678#1:1524\n960#1:2078,2\n960#1:2080,6\n960#1:2086\n1213#1:2320,4\n1213#1:2331\n782#1:1556,5\n782#1:1562,3\n969#1:2103,5\n969#1:2109,3\n983#1:2115,5\n983#1:2121,3\n1260#1:2336,5\n1260#1:2342,3\n782#1:1561\n969#1:2108\n983#1:2120\n1212#1:2317\n1260#1:2341\n828#1:1567,3\n828#1:1597\n828#1:1600\n855#1:1637,3\n855#1:1703\n855#1:1733\n828#1:1570,4\n828#1:1574,7\n828#1:1582,3\n828#1:1586,2\n828#1:1588,2\n828#1:1590,6\n828#1:1596\n840#1:1606,4\n840#1:1610,7\n840#1:1618,3\n840#1:1622,2\n840#1:1624,2\n840#1:1626,6\n840#1:1632\n855#1:1640,4\n855#1:1644,7\n855#1:1652,3\n855#1:1656,2\n855#1:1658\n860#1:1664,4\n860#1:1668,7\n860#1:1676,3\n860#1:1680,2\n860#1:1682,2\n860#1:1684,6\n860#1:1690\n855#1:1695\n855#1:1696,6\n855#1:1702\n860#1:1705,4\n860#1:1709,7\n860#1:1717,3\n860#1:1721,2\n860#1:1723,2\n860#1:1725,6\n860#1:1731\n869#1:1757,7\n869#1:1765,3\n869#1:1769,2\n869#1:1775,6\n875#1:1821,7\n875#1:1829,3\n875#1:1833,2\n875#1:1839,6\n882#1:1885,16\n882#1:1905,6\n884#1:1930,7\n884#1:1938,3\n884#1:1942,2\n884#1:1948,6\n920#1:1987,4\n920#1:1991,7\n920#1:1999,3\n920#1:2003,2\n920#1:2005,2\n920#1:2007,6\n920#1:2013\n933#1:2024,4\n933#1:2028,7\n933#1:2036,3\n933#1:2040,2\n933#1:2042,2\n933#1:2044,6\n933#1:2050\n998#1:2151,16\n998#1:2171,6\n1170#1:2268,4\n1170#1:2272,7\n1170#1:2280,3\n1170#1:2284,2\n1170#1:2286\n1170#1:2289\n1170#1:2290,6\n1170#1:2296\n828#1:1581\n828#1:1585\n840#1:1617\n840#1:1621\n855#1:1651\n855#1:1655\n860#1:1675\n860#1:1679\n860#1:1716\n860#1:1720\n869#1:1742\n869#1:1746\n869#1:1764\n869#1:1768\n875#1:1806\n875#1:1810\n875#1:1828\n875#1:1832\n882#1:1870\n882#1:1874\n884#1:1937\n884#1:1941\n905#1:1965\n905#1:1969\n920#1:1998\n920#1:2002\n933#1:2035\n933#1:2039\n998#1:2136\n998#1:2140\n1170#1:2279\n1170#1:2283\n828#1:1598,2\n855#1:1704\n855#1:1732\n840#1:1601,5\n840#1:1633,4\n860#1:1659,5\n860#1:1691,4\n869#1:1734\n869#1:1750,5\n869#1:1782,5\n869#1:1797\n875#1:1798\n875#1:1814,5\n875#1:1846,5\n875#1:1861\n882#1:1862\n882#1:1878,5\n882#1:1912,5\n882#1:1927\n920#1:1982,5\n920#1:2014,4\n933#1:2019,5\n933#1:2051,4\n998#1:2128\n998#1:2144,5\n998#1:2178,5\n998#1:2193\n1170#1:2262\n1170#1:2263,5\n1170#1:2287,2\n1170#1:2297,10\n869#1:1735\n869#1:1749\n869#1:1787,3\n869#1:1796\n875#1:1799\n875#1:1813\n875#1:1851,3\n875#1:1860\n882#1:1863\n882#1:1877\n882#1:1917,3\n882#1:1926\n998#1:2129\n998#1:2143\n998#1:2183,3\n998#1:2192\n869#1:1736,6\n869#1:1743,3\n869#1:1747,2\n869#1:1790,6\n875#1:1800,6\n875#1:1807,3\n875#1:1811,2\n875#1:1854,6\n882#1:1864,6\n882#1:1871,3\n882#1:1875,2\n882#1:1920,6\n998#1:2130,6\n998#1:2137,3\n998#1:2141,2\n998#1:2186,6\n869#1:1755,2\n869#1:1771,4\n869#1:1781\n875#1:1819,2\n875#1:1835,4\n875#1:1845\n882#1:1883,2\n882#1:1901,4\n882#1:1911\n884#1:1928,2\n884#1:1944,4\n884#1:1954\n998#1:2149,2\n998#1:2167,4\n998#1:2177\n896#1:1955\n907#1:1973\n905#1:1956,3\n905#1:1959,6\n905#1:1966,3\n905#1:1970,2\n905#1:1972\n905#1:1974\n905#1:1975,6\n905#1:1981\n979#1:2112,3\n979#1:2124\n996#1:2125,3\n996#1:2194\n1256#1:2333,3\n1256#1:2345\n1074#1:2257,2\n1212#1:2307,9\n1212#1:2316\n1212#1:2318\n1212#1:2319\n*E\n"})
public final class nn2 implements nz2, yqd, qad, fo2 {
    public static final int m1 = 8;

    @dza
    public final eqa<nad> C;

    @dza
    public final eqa<nad> F;

    @dza
    public final e8e<Object, zz3<?>> H;

    @dza
    public final vr1 L;

    @dza
    public final vr1 M;

    @dza
    public final e8e<Object, nad> N;

    @dza
    public e8e<nad, Object> Q;
    public boolean X;

    @k1b
    public nn2 Y;
    public int Z;

    @dza
    public final jn2 a;

    @dza
    public final l40<?> b;

    @dza
    public final AtomicReference<Object> c;

    @dza
    public final Object d;

    @dza
    public final Set<cgd> e;

    @dza
    public final d5f f;

    @dza
    public final bo2 g1;

    @dza
    public final om2 h1;

    @k1b
    public final y03 i1;
    public final boolean j1;
    public boolean k1;

    @dza
    public wm6<? super jm2, ? super Integer, u1h> l1;

    @dza
    public final e8e<Object, nad> m;

    @p9f({"SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$RememberEventDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Trace.kt\nandroidx/compose/runtime/TraceKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,1504:1\n1#2:1505\n46#3,5:1506\n46#3,3:1511\n50#3:1520\n46#3,3:1521\n50#3:1530\n46#3,5:1531\n33#4,6:1514\n33#4,6:1524\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$RememberEventDispatcher\n*L\n1339#1:1506,5\n1361#1:1511,3\n1361#1:1520\n1372#1:1521,3\n1372#1:1530\n1383#1:1531,5\n1362#1:1514,6\n1373#1:1524,6\n*E\n"})
    public static final class a implements bgd {

        @dza
        public final Set<cgd> a;

        @k1b
        public eqa<zl2> e;

        @dza
        public final qoa g;

        @dza
        public final qoa h;

        @dza
        public final List<cgd> b = new ArrayList();

        @dza
        public final List<Object> c = new ArrayList();

        @dza
        public final List<dm6<u1h>> d = new ArrayList();

        @dza
        public final List<Object> f = new ArrayList();

        public a(@dza Set<cgd> set) {
            this.a = set;
            int i = 0;
            int i2 = 1;
            oo3 oo3Var = null;
            this.g = new qoa(i, i2, oo3Var);
            this.h = new qoa(i, i2, oo3Var);
        }

        private final void processPendingLeaving(int i) {
            if (this.f.isEmpty()) {
                return;
            }
            int i2 = 0;
            oo3 oo3Var = null;
            int i3 = 0;
            List listMutableListOf = null;
            qoa qoaVar = null;
            qoa qoaVar2 = null;
            while (true) {
                int i4 = 1;
                if (i3 >= this.h.getSize()) {
                    break;
                }
                if (i <= this.h.get(i3)) {
                    Object objRemove = this.f.remove(i3);
                    int iRemoveAt = this.h.removeAt(i3);
                    int iRemoveAt2 = this.g.removeAt(i3);
                    if (listMutableListOf == null) {
                        listMutableListOf = t82.mutableListOf(objRemove);
                        qoaVar2 = new qoa(i2, i4, oo3Var);
                        qoaVar2.add(iRemoveAt);
                        qoaVar = new qoa(i2, i4, oo3Var);
                        qoaVar.add(iRemoveAt2);
                    } else {
                        t08.checkNotNull(qoaVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        t08.checkNotNull(qoaVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        listMutableListOf.add(objRemove);
                        qoaVar2.add(iRemoveAt);
                        qoaVar.add(iRemoveAt2);
                    }
                } else {
                    i3++;
                }
            }
            if (listMutableListOf != null) {
                t08.checkNotNull(qoaVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                t08.checkNotNull(qoaVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = listMutableListOf.size() - 1;
                while (i2 < size) {
                    int i5 = i2 + 1;
                    int size2 = listMutableListOf.size();
                    for (int i6 = i5; i6 < size2; i6++) {
                        int i7 = qoaVar2.get(i2);
                        int i8 = qoaVar2.get(i6);
                        if (i7 < i8 || (i8 == i7 && qoaVar.get(i2) < qoaVar.get(i6))) {
                            on2.swap(listMutableListOf, i2, i6);
                            on2.swap(qoaVar, i2, i6);
                            on2.swap(qoaVar2, i2, i6);
                        }
                    }
                    i2 = i5;
                }
                this.c.addAll(listMutableListOf);
            }
        }

        private final void recordLeaving(Object obj, int i, int i2, int i3) {
            processPendingLeaving(i);
            if (i3 < 0 || i3 >= i) {
                this.c.add(obj);
                return;
            }
            this.f.add(obj);
            this.g.add(i2);
            this.h.add(i3);
        }

        @Override // defpackage.bgd
        public void deactivating(@dza zl2 zl2Var, int i, int i2, int i3) {
            recordLeaving(zl2Var, i, i2, i3);
        }

        public final void dispatchAbandons() {
            if (this.a.isEmpty()) {
                return;
            }
            Object objBeginSection = agg.a.beginSection("Compose:abandons");
            try {
                Iterator<cgd> it = this.a.iterator();
                while (it.hasNext()) {
                    cgd next = it.next();
                    it.remove();
                    next.onAbandoned();
                }
                u1h u1hVar = u1h.a;
            } finally {
                agg.a.endSection(objBeginSection);
            }
        }

        public final void dispatchRememberObservers() {
            processPendingLeaving(Integer.MIN_VALUE);
            if (!this.c.isEmpty()) {
                Object objBeginSection = agg.a.beginSection("Compose:onForgotten");
                try {
                    eqa<zl2> eqaVar = this.e;
                    for (int size = this.c.size() - 1; -1 < size; size--) {
                        Object obj = this.c.get(size);
                        if (obj instanceof cgd) {
                            this.a.remove(obj);
                            ((cgd) obj).onForgotten();
                        }
                        if (obj instanceof zl2) {
                            if (eqaVar == null || !eqaVar.contains((zl2) obj)) {
                                ((zl2) obj).onDeactivate();
                            } else {
                                ((zl2) obj).onRelease();
                            }
                        }
                    }
                    u1h u1hVar = u1h.a;
                    agg.a.endSection(objBeginSection);
                } catch (Throwable th) {
                    agg.a.endSection(objBeginSection);
                    throw th;
                }
            }
            if (this.b.isEmpty()) {
                return;
            }
            Object objBeginSection2 = agg.a.beginSection("Compose:onRemembered");
            try {
                List<cgd> list = this.b;
                int size2 = list.size();
                for (int i = 0; i < size2; i++) {
                    cgd cgdVar = list.get(i);
                    this.a.remove(cgdVar);
                    cgdVar.onRemembered();
                }
                u1h u1hVar2 = u1h.a;
            } finally {
                agg.a.endSection(objBeginSection2);
            }
        }

        public final void dispatchSideEffects() {
            if (this.d.isEmpty()) {
                return;
            }
            Object objBeginSection = agg.a.beginSection("Compose:sideeffects");
            try {
                List<dm6<u1h>> list = this.d;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).invoke();
                }
                this.d.clear();
                u1h u1hVar = u1h.a;
            } finally {
                agg.a.endSection(objBeginSection);
            }
        }

        @Override // defpackage.bgd
        public void forgetting(@dza cgd cgdVar, int i, int i2, int i3) {
            recordLeaving(cgdVar, i, i2, i3);
        }

        @Override // defpackage.bgd
        public void releasing(@dza zl2 zl2Var, int i, int i2, int i3) {
            eqa<zl2> eqaVarMutableScatterSetOf = this.e;
            if (eqaVarMutableScatterSetOf == null) {
                eqaVarMutableScatterSetOf = p5e.mutableScatterSetOf();
                this.e = eqaVarMutableScatterSetOf;
            }
            eqaVarMutableScatterSetOf.plusAssign(zl2Var);
            recordLeaving(zl2Var, i, i2, i3);
        }

        @Override // defpackage.bgd
        public void remembering(@dza cgd cgdVar) {
            this.b.add(cgdVar);
        }

        @Override // defpackage.bgd
        public void sideEffect(@dza dm6<u1h> dm6Var) {
            this.d.add(dm6Var);
        }
    }

    @p9f({"SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$observe$2\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,1504:1\n89#2:1505\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$observe$2\n*L\n660#1:1505\n*E\n"})
    public static final class b implements ao2 {
        public final /* synthetic */ zn2 b;

        public b(zn2 zn2Var) {
            this.b = zn2Var;
        }

        @Override // defpackage.ao2
        public void dispose() {
            Object obj = nn2.this.d;
            nn2 nn2Var = nn2.this;
            zn2 zn2Var = this.b;
            synchronized (obj) {
                try {
                    if (t08.areEqual(nn2Var.getObserverHolder$runtime_release().getObserver(), zn2Var)) {
                        nn2Var.getObserverHolder$runtime_release().setObserver(null);
                        nn2Var.getObserverHolder$runtime_release().setRoot(false);
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public nn2(@dza jn2 jn2Var, @dza l40<?> l40Var, @k1b y03 y03Var) {
        this.a = jn2Var;
        this.b = l40Var;
        oo3 oo3Var = null;
        this.c = new AtomicReference<>(null);
        this.d = new Object();
        int i = 0;
        int i2 = 1;
        Set<cgd> setAsMutableSet = new eqa(i, i2, oo3Var).asMutableSet();
        this.e = setAsMutableSet;
        d5f d5fVar = new d5f();
        if (jn2Var.getCollectingCallByInformation$runtime_release()) {
            d5fVar.collectCalledByInformation();
        }
        if (jn2Var.getCollectingSourceInformation$runtime_release()) {
            d5fVar.collectSourceInformation();
        }
        this.f = d5fVar;
        this.m = new e8e<>();
        this.C = new eqa<>(i, i2, oo3Var);
        this.F = new eqa<>(i, i2, oo3Var);
        this.H = new e8e<>();
        vr1 vr1Var = new vr1();
        this.L = vr1Var;
        vr1 vr1Var2 = new vr1();
        this.M = vr1Var2;
        this.N = new e8e<>();
        this.Q = new e8e<>();
        this.g1 = new bo2(null, false, 3, null);
        om2 om2Var = new om2(l40Var, jn2Var, d5fVar, setAsMutableSet, vr1Var, vr1Var2, this);
        jn2Var.registerComposer$runtime_release(om2Var);
        this.h1 = om2Var;
        this.i1 = y03Var;
        this.j1 = jn2Var instanceof rad;
        this.l1 = gl2.a.m1964getLambda1$runtime_release();
    }

    private final void addPendingInvalidationsLocked(Object obj, boolean z) {
        Object obj2 = this.m.getMap().get(obj);
        if (obj2 == null) {
            return;
        }
        if (!(obj2 instanceof eqa)) {
            nad nadVar = (nad) obj2;
            if (this.N.remove(obj, nadVar) || nadVar.invalidateForResult(obj) == q18.IGNORED) {
                return;
            }
            if (!nadVar.isConditional() || z) {
                this.C.add(nadVar);
                return;
            } else {
                this.F.add(nadVar);
                return;
            }
        }
        eqa eqaVar = (eqa) obj2;
        Object[] objArr = eqaVar.b;
        long[] jArr = eqaVar.a;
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
                        nad nadVar2 = (nad) objArr[(i << 3) + i3];
                        if (!this.N.remove(obj, nadVar2) && nadVar2.invalidateForResult(obj) != q18.IGNORED) {
                            if (!nadVar2.isConditional() || z) {
                                this.C.add(nadVar2);
                            } else {
                                this.F.add(nadVar2);
                            }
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

    /* JADX WARN: Code duplicated, block: B:101:0x01dc  */
    private final void applyChangesInLocked(vr1 vr1Var) throws Throwable {
        a aVar;
        long[] jArr;
        int i;
        a aVar2;
        long[] jArr2;
        int i2;
        int i3;
        char c;
        long j;
        int i4;
        boolean zIsEmpty;
        long[] jArr3;
        long[] jArr4;
        nn2 nn2Var = this;
        a aVar3 = new a(nn2Var.e);
        try {
            if (vr1Var.isEmpty()) {
                if (nn2Var.M.isEmpty()) {
                    aVar3.dispatchAbandons();
                    return;
                }
                return;
            }
            agg aggVar = agg.a;
            Object objBeginSection = aggVar.beginSection("Compose:applyChanges");
            nn2Var.b.onBeginChanges();
            g5f g5fVarOpenWriter = nn2Var.f.openWriter();
            int i5 = 0;
            try {
                vr1Var.executeAndFlushAllPendingChanges(nn2Var.b, g5fVarOpenWriter, aVar3);
                u1h u1hVar = u1h.a;
                g5fVarOpenWriter.close(true);
                nn2Var.b.onEndChanges();
                aggVar.endSection(objBeginSection);
                aVar3.dispatchRememberObservers();
                aVar3.dispatchSideEffects();
                if (nn2Var.X) {
                    try {
                        try {
                            Object objBeginSection2 = aggVar.beginSection("Compose:unobserve");
                            try {
                                nn2Var.X = false;
                                cqa<Object, Object> map = nn2Var.m.getMap();
                                long[] jArr5 = map.a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i6 = 0;
                                    while (true) {
                                        long j2 = jArr5[i6];
                                        char c2 = 7;
                                        long j3 = -9187201950435737472L;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i7 = 8;
                                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                                            int i9 = i5;
                                            while (i9 < i8) {
                                                if ((j2 & 255) < 128) {
                                                    int i10 = (i6 << 3) + i9;
                                                    Object obj = map.b[i10];
                                                    Object obj2 = map.c[i10];
                                                    if (obj2 instanceof eqa) {
                                                        t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        eqa eqaVar = (eqa) obj2;
                                                        Object[] objArr = eqaVar.b;
                                                        long[] jArr6 = eqaVar.a;
                                                        int length2 = jArr6.length - 2;
                                                        aVar2 = aVar3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i11 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j4 = jArr6[i11];
                                                                    i2 = length;
                                                                    i3 = i6;
                                                                    c = 7;
                                                                    j = -9187201950435737472L;
                                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                                        int i13 = 0;
                                                                        while (i13 < i12) {
                                                                            if ((j4 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i14 = (i11 << 3) + i13;
                                                                                if (!((nad) objArr[i14]).getValid()) {
                                                                                    eqaVar.removeElementAt(i14);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j4 >>= 8;
                                                                            i13++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        if (i12 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                    }
                                                                    if (i11 == length2) {
                                                                        break;
                                                                    }
                                                                    i11++;
                                                                    length = i2;
                                                                    i6 = i3;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    agg.a.endSection(objBeginSection2);
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i2 = length;
                                                            i3 = i6;
                                                            j = -9187201950435737472L;
                                                            c = 7;
                                                        }
                                                        zIsEmpty = eqaVar.isEmpty();
                                                    } else {
                                                        aVar2 = aVar3;
                                                        jArr2 = jArr5;
                                                        i2 = length;
                                                        i3 = i6;
                                                        c = c2;
                                                        j = -9187201950435737472L;
                                                        t08.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zIsEmpty = !((nad) obj2).getValid();
                                                    }
                                                    if (zIsEmpty) {
                                                        map.removeValueAt(i10);
                                                    }
                                                    i4 = 8;
                                                } else {
                                                    aVar2 = aVar3;
                                                    jArr2 = jArr5;
                                                    i2 = length;
                                                    i3 = i6;
                                                    c = c2;
                                                    j = j3;
                                                    i4 = i7;
                                                }
                                                j2 >>= i4;
                                                i9++;
                                                i7 = i4;
                                                j3 = j;
                                                c2 = c;
                                                jArr5 = jArr2;
                                                aVar3 = aVar2;
                                                length = i2;
                                                i6 = i3;
                                            }
                                            aVar = aVar3;
                                            jArr = jArr5;
                                            int i15 = length;
                                            int i16 = i6;
                                            if (i8 != i7) {
                                                break;
                                            }
                                            length = i15;
                                            i = i16;
                                        } else {
                                            aVar = aVar3;
                                            jArr = jArr5;
                                            i = i6;
                                        }
                                        if (i == length) {
                                            break;
                                        }
                                        i6 = i + 1;
                                        jArr5 = jArr;
                                        aVar3 = aVar;
                                        i5 = 0;
                                    }
                                } else {
                                    aVar = aVar3;
                                }
                                cleanUpDerivedStateObservations();
                                u1h u1hVar2 = u1h.a;
                                agg.a.endSection(objBeginSection2);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            aVar3 = aVar3;
                            nn2Var = this;
                            if (nn2Var.M.isEmpty()) {
                                aVar3.dispatchAbandons();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        nn2Var = this;
                        if (nn2Var.M.isEmpty()) {
                            aVar3.dispatchAbandons();
                        }
                        throw th;
                    }
                } else {
                    aVar = aVar3;
                }
                if (this.M.isEmpty()) {
                    aVar.dispatchAbandons();
                    return;
                }
                return;
            } catch (Throwable th5) {
                try {
                    g5fVarOpenWriter.close(false);
                    throw th5;
                } catch (Throwable th6) {
                    th = th6;
                    try {
                        agg.a.endSection(objBeginSection);
                        throw th;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            }
        } catch (Throwable th8) {
            th = th8;
            aVar3 = aVar3;
        }
        if (nn2Var.M.isEmpty()) {
            aVar3.dispatchAbandons();
        }
        throw th;
    }

    private final void cleanUpDerivedStateObservations() {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        int i4;
        boolean zIsEmpty;
        Object[] objArr;
        long[] jArr3;
        long[] jArr4;
        cqa<Object, Object> map = this.H.getMap();
        long[] jArr5 = map.a;
        int length = jArr5.length - 2;
        char c = 7;
        long j = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j2 = jArr5[i6];
                if ((((~j2) << c) & j2 & j) != j) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j2 & 255) < 128) {
                            int i9 = (i6 << 3) + i8;
                            Object obj = map.b[i9];
                            Object obj2 = map.c[i9];
                            if (obj2 instanceof eqa) {
                                t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                eqa eqaVar = (eqa) obj2;
                                Object[] objArr2 = eqaVar.b;
                                long[] jArr6 = eqaVar.a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i2 = length;
                                if (length2 >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j3 = jArr6[i10];
                                        i3 = i6;
                                        Object[] objArr3 = objArr2;
                                        if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                int i13 = i12;
                                                Object[] objArr4 = objArr3;
                                                if ((j3 & 255) < 128) {
                                                    int i14 = (i10 << 3) + i13;
                                                    jArr4 = jArr6;
                                                    if (!this.m.contains((zz3) objArr4[i14])) {
                                                        eqaVar.removeElementAt(i14);
                                                    }
                                                } else {
                                                    jArr4 = jArr6;
                                                }
                                                j3 >>= 8;
                                                i12 = i13 + 1;
                                                jArr6 = jArr4;
                                                objArr3 = objArr4;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        jArr6 = jArr3;
                                        objArr2 = objArr;
                                        i6 = i3;
                                        c = 7;
                                    }
                                } else {
                                    i3 = i6;
                                }
                                zIsEmpty = eqaVar.isEmpty();
                            } else {
                                jArr2 = jArr5;
                                i2 = length;
                                i3 = i6;
                                t08.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zIsEmpty = !this.m.contains((zz3) obj2);
                            }
                            if (zIsEmpty) {
                                map.removeValueAt(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr5;
                            i2 = length;
                            i3 = i6;
                            i4 = i5;
                        }
                        j2 >>= i4;
                        i8++;
                        i5 = i4;
                        jArr5 = jArr2;
                        length = i2;
                        i6 = i3;
                        c = 7;
                    }
                    jArr = jArr5;
                    int i15 = length;
                    int i16 = i6;
                    if (i7 != i5) {
                        break;
                    }
                    length = i15;
                    i = i16;
                } else {
                    jArr = jArr5;
                    i = i6;
                }
                if (i == length) {
                    break;
                }
                i6 = i + 1;
                jArr5 = jArr;
                c = 7;
                j = -9187201950435737472L;
                i5 = 8;
            }
        }
        if (!this.F.isNotEmpty()) {
            return;
        }
        eqa<nad> eqaVar2 = this.F;
        Object[] objArr5 = eqaVar2.b;
        long[] jArr7 = eqaVar2.a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j4 = jArr7[i17];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j4 & 255) < 128) {
                        int i20 = (i17 << 3) + i19;
                        if (!((nad) objArr5[i20]).isConditional()) {
                            eqaVar2.removeElementAt(i20);
                        }
                    }
                    j4 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    private final void composeInitial(wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        if (this.k1) {
            gqc.throwIllegalStateException("The composition is disposed");
        }
        this.l1 = wm6Var;
        this.a.composeInitial$runtime_release(this, wm6Var);
    }

    private final void drainPendingModificationsForCompositionLocked() {
        Object andSet = this.c.getAndSet(on2.a);
        if (andSet != null) {
            if (t08.areEqual(andSet, on2.a)) {
                qm2.composeRuntimeError("pending composition has not been applied");
                throw new bg8();
            }
            if (andSet instanceof Set) {
                addPendingInvalidationsLocked((Set<? extends Object>) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                qm2.composeRuntimeError("corrupt pendingModifications drain: " + this.c);
                throw new bg8();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                addPendingInvalidationsLocked(set, true);
            }
        }
    }

    private final void drainPendingModificationsLocked() {
        Object andSet = this.c.getAndSet(null);
        if (t08.areEqual(andSet, on2.a)) {
            return;
        }
        if (andSet instanceof Set) {
            addPendingInvalidationsLocked((Set<? extends Object>) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                addPendingInvalidationsLocked(set, false);
            }
            return;
        }
        if (andSet == null) {
            qm2.composeRuntimeError("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new bg8();
        }
        qm2.composeRuntimeError("corrupt pendingModifications drain: " + this.c);
        throw new bg8();
    }

    private static /* synthetic */ void getAbandonSet$annotations() {
    }

    private final boolean getAreChildrenComposing() {
        return this.h1.getAreChildrenComposing$runtime_release();
    }

    public static /* synthetic */ void getPendingInvalidScopes$runtime_release$annotations() {
    }

    public static /* synthetic */ void getSlotTable$runtime_release$annotations() {
    }

    private final <T> T guardChanges(dm6<? extends T> dm6Var) throws Exception {
        try {
            try {
                T tInvoke = dm6Var.invoke();
                wp7.finallyStart(1);
                return tInvoke;
            } finally {
                wp7.finallyStart(1);
                if (!this.e.isEmpty()) {
                    new a(this.e).dispatchAbandons();
                }
                wp7.finallyEnd(1);
            }
        } catch (Exception e) {
            abandonChanges();
            throw e;
        }
    }

    private final <T> T guardInvalidationsLocked(gm6<? super e8e<nad, Object>, ? extends T> gm6Var) throws Exception {
        e8e<nad, Object> e8eVarTakeInvalidations = takeInvalidations();
        try {
            return gm6Var.invoke(e8eVarTakeInvalidations);
        } catch (Exception e) {
            this.Q = e8eVarTakeInvalidations;
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6 A[Catch: all -> 0x001e, LOOP:0: B:33:0x0067->B:48:0x00a6, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0033, B:23:0x003e, B:25:0x0042, B:26:0x004b, B:28:0x0057, B:30:0x005b, B:33:0x0067, B:35:0x0077, B:37:0x0083, B:39:0x008d, B:44:0x009c, B:48:0x00a6, B:49:0x00a9, B:52:0x00ae), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae A[Catch: all -> 0x001e, EDGE_INSN: B:52:0x00ae->B:53:0x00b3 BREAK  A[LOOP:0: B:33:0x0067->B:48:0x00a6], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0033, B:23:0x003e, B:25:0x0042, B:26:0x004b, B:28:0x0057, B:30:0x005b, B:33:0x0067, B:35:0x0077, B:37:0x0083, B:39:0x008d, B:44:0x009c, B:48:0x00a6, B:49:0x00a9, B:52:0x00ae), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae A[SYNTHETIC] */
    private final q18 invalidateChecked(nad nadVar, ao aoVar, Object obj) {
        int i;
        synchronized (this.d) {
            try {
                nn2 nn2Var = this.Y;
                nn2 nn2Var2 = null;
                if (nn2Var != null) {
                    if (!this.f.groupContainsAnchor(this.Z, aoVar)) {
                        nn2Var = null;
                    }
                    nn2Var2 = nn2Var;
                }
                if (nn2Var2 == null) {
                    if (tryImminentInvalidation(nadVar, obj)) {
                        return q18.IMMINENT;
                    }
                    zn2 zn2VarObserver = observer();
                    if (obj == null) {
                        this.Q.set(nadVar, d8e.a);
                    } else if (zn2VarObserver != null || (obj instanceof zz3)) {
                        Object obj2 = this.Q.getMap().get(nadVar);
                        if (obj2 != null) {
                            if (!(obj2 instanceof eqa)) {
                                if (obj2 != d8e.a) {
                                    this.Q.add(nadVar, obj);
                                    break;
                                }
                            } else {
                                eqa eqaVar = (eqa) obj2;
                                Object[] objArr = eqaVar.b;
                                long[] jArr = eqaVar.a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    this.Q.add(nadVar, obj);
                                    break;
                                }
                                int i2 = 0;
                                loop0: while (true) {
                                    long j = jArr[i2];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i2 == length) {
                                            this.Q.add(nadVar, obj);
                                            break;
                                        }
                                        i2++;
                                    } else {
                                        int i3 = 8;
                                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                                        int i5 = 0;
                                        while (i5 < i4) {
                                            if ((j & 255) >= 128) {
                                                i = i3;
                                            } else {
                                                if (objArr[(i2 << 3) + i5] == d8e.a) {
                                                    break loop0;
                                                }
                                                i = 8;
                                            }
                                            j >>= i;
                                            i5++;
                                            i3 = i;
                                        }
                                        if (i4 == i3) {
                                            if (i2 == length) {
                                                i2++;
                                            }
                                        }
                                        this.Q.add(nadVar, obj);
                                        break;
                                    }
                                }
                            }
                        } else {
                            this.Q.add(nadVar, obj);
                            break;
                        }
                    } else {
                        this.Q.set(nadVar, d8e.a);
                    }
                }
                if (nn2Var2 != null) {
                    return nn2Var2.invalidateChecked(nadVar, aoVar, obj);
                }
                this.a.invalidate$runtime_release(this);
                return isComposing() ? q18.DEFERRED : q18.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void invalidateScopeOfLocked(Object obj) {
        Object obj2 = this.m.getMap().get(obj);
        if (obj2 == null) {
            return;
        }
        if (!(obj2 instanceof eqa)) {
            nad nadVar = (nad) obj2;
            if (nadVar.invalidateForResult(obj) == q18.IMMINENT) {
                this.N.add(obj, nadVar);
                return;
            }
            return;
        }
        eqa eqaVar = (eqa) obj2;
        Object[] objArr = eqaVar.b;
        long[] jArr = eqaVar.a;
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
                        nad nadVar2 = (nad) objArr[(i << 3) + i3];
                        if (nadVar2.invalidateForResult(obj) == q18.IMMINENT) {
                            this.N.add(obj, nadVar2);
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

    private final zn2 observer() {
        bo2 bo2Var = this.g1;
        if (bo2Var.getRoot()) {
            return bo2Var.getObserver();
        }
        bo2 observerHolder$runtime_release = this.a.getObserverHolder$runtime_release();
        zn2 observer = observerHolder$runtime_release != null ? observerHolder$runtime_release.getObserver() : null;
        if (!t08.areEqual(observer, bo2Var.getObserver())) {
            bo2Var.setObserver(observer);
        }
        return observer;
    }

    private final e8e<nad, Object> takeInvalidations() {
        e8e<nad, Object> e8eVar = this.Q;
        this.Q = new e8e<>();
        return e8eVar;
    }

    private final <T> T trackAbandonedValues(dm6<? extends T> dm6Var) {
        try {
            T tInvoke = dm6Var.invoke();
            wp7.finallyStart(1);
            return tInvoke;
        } finally {
            wp7.finallyStart(1);
            if (!this.e.isEmpty()) {
                new a(this.e).dispatchAbandons();
            }
            wp7.finallyEnd(1);
        }
    }

    private final boolean tryImminentInvalidation(nad nadVar, Object obj) {
        return isComposing() && this.h1.tryImminentInvalidation$runtime_release(nadVar, obj);
    }

    private final void validateRecomposeScopeAnchors(d5f d5fVar) {
        Object[] slots = d5fVar.getSlots();
        ArrayList arrayList = new ArrayList();
        for (Object obj : slots) {
            nad nadVar = obj instanceof nad ? (nad) obj : null;
            if (nadVar != null) {
                arrayList.add(nadVar);
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            nad nadVar2 = (nad) arrayList.get(i);
            ao anchor = nadVar2.getAnchor();
            if (anchor != null && !d5fVar.slotsOf$runtime_release(anchor.toIndexFor(d5fVar)).contains(nadVar2)) {
                gqc.throwIllegalStateException("Misaligned anchor " + anchor + " in scope " + nadVar2 + " encountered, scope found at " + a80.indexOf((nad[]) d5fVar.getSlots(), nadVar2));
            }
        }
    }

    @Override // defpackage.nz2
    public void abandonChanges() {
        this.c.set(null);
        this.L.clear();
        this.M.clear();
        if (this.e.isEmpty()) {
            return;
        }
        new a(this.e).dispatchAbandons();
    }

    @Override // defpackage.nz2
    public void applyChanges() {
        synchronized (this.d) {
            try {
                applyChangesInLocked(this.L);
                drainPendingModificationsLocked();
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.e.isEmpty()) {
                            new a(this.e).dispatchAbandons();
                        }
                        throw th;
                    } catch (Exception e) {
                        abandonChanges();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // defpackage.nz2
    public void applyLateChanges() {
        synchronized (this.d) {
            try {
                if (this.M.isNotEmpty()) {
                    applyChangesInLocked(this.M);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.e.isEmpty()) {
                            new a(this.e).dispatchAbandons();
                        }
                        throw th;
                    } catch (Exception e) {
                        abandonChanges();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // defpackage.nz2
    public void changesApplied() {
        synchronized (this.d) {
            try {
                this.h1.changesApplied$runtime_release();
                if (!this.e.isEmpty()) {
                    new a(this.e).dispatchAbandons();
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.e.isEmpty()) {
                            new a(this.e).dispatchAbandons();
                        }
                        throw th;
                    } catch (Exception e) {
                        abandonChanges();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // defpackage.nz2
    public void composeContent(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) throws Exception {
        try {
            synchronized (this.d) {
                try {
                    drainPendingModificationsForCompositionLocked();
                    e8e<nad, Object> e8eVarTakeInvalidations = takeInvalidations();
                    try {
                        zn2 zn2VarObserver = observer();
                        if (zn2VarObserver != null) {
                            Map<nad, Set<Object>> mapAsMap = e8eVarTakeInvalidations.asMap();
                            t08.checkNotNull(mapAsMap, "null cannot be cast to non-null type kotlin.collections.Map<androidx.compose.runtime.RecomposeScope, kotlin.collections.Set<kotlin.Any>?>");
                            zn2VarObserver.onBeginComposition(this, mapAsMap);
                        }
                        this.h1.composeContent$runtime_release(e8eVarTakeInvalidations, wm6Var);
                        if (zn2VarObserver != null) {
                            zn2VarObserver.onEndComposition(this);
                            u1h u1hVar = u1h.a;
                        }
                    } catch (Exception e) {
                        this.Q = e8eVarTakeInvalidations;
                        throw e;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.e.isEmpty()) {
                    new a(this.e).dispatchAbandons();
                }
                throw th2;
            } catch (Exception e2) {
                abandonChanges();
                throw e2;
            }
        }
    }

    public final int composerStacksSizes$runtime_release() {
        return this.h1.stacksSize$runtime_release();
    }

    @Override // defpackage.yqd
    public void deactivate() {
        synchronized (this.d) {
            try {
                boolean z = this.f.getGroupsSize() > 0;
                if (z || !this.e.isEmpty()) {
                    agg aggVar = agg.a;
                    Object objBeginSection = aggVar.beginSection("Compose:deactivate");
                    try {
                        a aVar = new a(this.e);
                        if (z) {
                            this.b.onBeginChanges();
                            g5f g5fVarOpenWriter = this.f.openWriter();
                            try {
                                qm2.deactivateCurrentGroup(g5fVarOpenWriter, aVar);
                                u1h u1hVar = u1h.a;
                                g5fVarOpenWriter.close(true);
                                this.b.onEndChanges();
                                aVar.dispatchRememberObservers();
                            } catch (Throwable th) {
                                g5fVarOpenWriter.close(false);
                                throw th;
                            }
                        }
                        aVar.dispatchAbandons();
                        u1h u1hVar2 = u1h.a;
                        aggVar.endSection(objBeginSection);
                    } catch (Throwable th2) {
                        agg.a.endSection(objBeginSection);
                        throw th2;
                    }
                }
                this.m.clear();
                this.H.clear();
                this.Q.clear();
                this.L.clear();
                this.M.clear();
                this.h1.deactivate$runtime_release();
                u1h u1hVar3 = u1h.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // defpackage.nz2
    public <R> R delegateInvalidations(@k1b nz2 nz2Var, int i, @dza dm6<? extends R> dm6Var) {
        if (nz2Var == null || t08.areEqual(nz2Var, this) || i < 0) {
            return dm6Var.invoke();
        }
        this.Y = (nn2) nz2Var;
        this.Z = i;
        try {
            return dm6Var.invoke();
        } finally {
            this.Y = null;
            this.Z = 0;
        }
    }

    @Override // defpackage.in2
    public void dispose() {
        synchronized (this.d) {
            try {
                if (this.h1.isComposing$runtime_release()) {
                    gqc.throwIllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.k1) {
                    this.k1 = true;
                    this.l1 = gl2.a.m1965getLambda2$runtime_release();
                    vr1 deferredChanges$runtime_release = this.h1.getDeferredChanges$runtime_release();
                    if (deferredChanges$runtime_release != null) {
                        applyChangesInLocked(deferredChanges$runtime_release);
                    }
                    boolean z = this.f.getGroupsSize() > 0;
                    if (z || !this.e.isEmpty()) {
                        a aVar = new a(this.e);
                        if (z) {
                            this.b.onBeginChanges();
                            g5f g5fVarOpenWriter = this.f.openWriter();
                            try {
                                qm2.removeCurrentGroup(g5fVarOpenWriter, aVar);
                                u1h u1hVar = u1h.a;
                                g5fVarOpenWriter.close(true);
                                this.b.clear();
                                this.b.onEndChanges();
                                aVar.dispatchRememberObservers();
                            } catch (Throwable th) {
                                g5fVarOpenWriter.close(false);
                                throw th;
                            }
                        }
                        aVar.dispatchAbandons();
                    }
                    this.h1.dispose$runtime_release();
                }
                u1h u1hVar2 = u1h.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.a.unregisterComposition$runtime_release(this);
    }

    @Override // defpackage.nz2
    public void disposeUnusedMovableContent(@dza bka bkaVar) {
        a aVar = new a(this.e);
        g5f g5fVarOpenWriter = bkaVar.getSlotTable$runtime_release().openWriter();
        try {
            qm2.removeCurrentGroup(g5fVarOpenWriter, aVar);
            u1h u1hVar = u1h.a;
            g5fVarOpenWriter.close(true);
            aVar.dispatchRememberObservers();
        } catch (Throwable th) {
            g5fVarOpenWriter.close(false);
            throw th;
        }
    }

    @dza
    public final wm6<jm2, Integer, u1h> getComposable() {
        return this.l1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fo2
    @k1b
    public <T> T getCompositionService(@dza eo2<T> eo2Var) {
        if (t08.areEqual(eo2Var, on2.getCompositionImplServiceKey())) {
            return this;
        }
        return null;
    }

    @c0g
    @dza
    public final List<nad> getConditionalScopes$runtime_release() {
        return d92.toList(this.F.asSet());
    }

    @c0g
    @dza
    public final Set<Object> getDerivedStateDependencies$runtime_release() {
        return this.H.getMap().asMap().keySet();
    }

    @Override // defpackage.in2
    public boolean getHasInvalidations() {
        boolean z;
        synchronized (this.d) {
            z = this.Q.getSize() > 0;
        }
        return z;
    }

    @Override // defpackage.nz2
    public boolean getHasPendingChanges() {
        boolean hasPendingChanges$runtime_release;
        synchronized (this.d) {
            hasPendingChanges$runtime_release = this.h1.getHasPendingChanges$runtime_release();
        }
        return hasPendingChanges$runtime_release;
    }

    @c0g
    @dza
    public final Set<Object> getObservedObjects$runtime_release() {
        return this.m.getMap().asMap().keySet();
    }

    @dza
    public final bo2 getObserverHolder$runtime_release() {
        return this.g1;
    }

    public final boolean getPendingInvalidScopes$runtime_release() {
        return this.X;
    }

    @dza
    public final y03 getRecomposeContext() {
        y03 y03Var = this.i1;
        return y03Var == null ? this.a.getRecomposeCoroutineContext$runtime_release() : y03Var;
    }

    @dza
    public final d5f getSlotTable$runtime_release() {
        return this.f;
    }

    @Override // defpackage.nz2
    public void insertMovableContent(@dza List<zvb<cka, cka>> list) throws Exception {
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!t08.areEqual(list.get(i).getFirst().getComposition$runtime_release(), this)) {
                break;
            } else {
                i++;
            }
        }
        qm2.runtimeCheck(z);
        try {
            this.h1.insertMovableContentReferences(list);
            u1h u1hVar = u1h.a;
        } catch (Throwable th) {
            try {
                if (!this.e.isEmpty()) {
                    new a(this.e).dispatchAbandons();
                }
                throw th;
            } catch (Exception e) {
                abandonChanges();
                throw e;
            }
        }
    }

    @Override // defpackage.qad
    @dza
    public q18 invalidate(@dza nad nadVar, @k1b Object obj) {
        nn2 nn2Var;
        if (nadVar.getDefaultsInScope()) {
            nadVar.setDefaultsInvalid(true);
        }
        ao anchor = nadVar.getAnchor();
        if (anchor == null || !anchor.getValid()) {
            return q18.IGNORED;
        }
        if (this.f.ownsAnchor(anchor)) {
            return !nadVar.getCanRecompose() ? q18.IGNORED : invalidateChecked(nadVar, anchor, obj);
        }
        synchronized (this.d) {
            nn2Var = this.Y;
        }
        return (nn2Var == null || !nn2Var.tryImminentInvalidation(nadVar, obj)) ? q18.IGNORED : q18.IMMINENT;
    }

    @Override // defpackage.nz2
    public void invalidateAll() {
        synchronized (this.d) {
            try {
                for (Object obj : this.f.getSlots()) {
                    nad nadVar = obj instanceof nad ? (nad) obj : null;
                    if (nadVar != null) {
                        nadVar.invalidate();
                    }
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void invalidateGroupsWithKey(int i) {
        List<nad> listInvalidateGroupsWithKey$runtime_release;
        synchronized (this.d) {
            listInvalidateGroupsWithKey$runtime_release = this.f.invalidateGroupsWithKey$runtime_release(i);
        }
        if (listInvalidateGroupsWithKey$runtime_release != null) {
            int size = listInvalidateGroupsWithKey$runtime_release.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (listInvalidateGroupsWithKey$runtime_release.get(i2).invalidateForResult(null) != q18.IGNORED) {
                }
            }
            return;
        }
        if (this.h1.forceRecomposeScopes$runtime_release()) {
            this.a.invalidate$runtime_release(this);
        }
    }

    @Override // defpackage.nz2
    public boolean isComposing() {
        return this.h1.isComposing$runtime_release();
    }

    @Override // defpackage.in2
    public boolean isDisposed() {
        return this.k1;
    }

    public final boolean isRoot() {
        return this.j1;
    }

    @dza
    public final ao2 observe$runtime_release(@dza zn2 zn2Var) {
        synchronized (this.d) {
            this.g1.setObserver(zn2Var);
            this.g1.setRoot(true);
            u1h u1hVar = u1h.a;
        }
        return new b(zn2Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[LOOP:0: B:7:0x0016->B:21:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[SYNTHETIC] */
    @Override // defpackage.nz2
    public boolean observesAnyOf(@dza Set<? extends Object> set) {
        if (set instanceof q5e) {
            o5e set$runtime_release = ((q5e) set).getSet$runtime_release();
            Object[] objArr = set$runtime_release.b;
            long[] jArr = set$runtime_release.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (this.m.contains(obj) || this.H.contains(obj)) {
                                    break loop0;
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
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (this.m.contains(obj2) || this.H.contains(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.nz2
    public void prepareCompose(@dza dm6<u1h> dm6Var) {
        this.h1.prepareCompose$runtime_release(dm6Var);
    }

    @Override // defpackage.nz2
    public boolean recompose() {
        boolean zRecompose$runtime_release;
        synchronized (this.d) {
            try {
                drainPendingModificationsForCompositionLocked();
                try {
                    e8e<nad, Object> e8eVarTakeInvalidations = takeInvalidations();
                    try {
                        zn2 zn2VarObserver = observer();
                        if (zn2VarObserver != null) {
                            Map<nad, Set<Object>> mapAsMap = e8eVarTakeInvalidations.asMap();
                            t08.checkNotNull(mapAsMap, "null cannot be cast to non-null type kotlin.collections.Map<androidx.compose.runtime.RecomposeScope, kotlin.collections.Set<kotlin.Any>?>");
                            zn2VarObserver.onBeginComposition(this, mapAsMap);
                        }
                        zRecompose$runtime_release = this.h1.recompose$runtime_release(e8eVarTakeInvalidations);
                        if (!zRecompose$runtime_release) {
                            drainPendingModificationsLocked();
                        }
                        if (zn2VarObserver != null) {
                            zn2VarObserver.onEndComposition(this);
                        }
                    } catch (Exception e) {
                        this.Q = e8eVarTakeInvalidations;
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.e.isEmpty()) {
                            new a(this.e).dispatchAbandons();
                        }
                        throw th;
                    } catch (Exception e2) {
                        abandonChanges();
                        throw e2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zRecompose$runtime_release;
    }

    @Override // defpackage.qad
    public void recomposeScopeReleased(@dza nad nadVar) {
        this.X = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nz2
    public void recordModificationsOf(@dza Set<? extends Object> set) {
        Object obj;
        Object objPlus;
        do {
            obj = this.c.get();
            if (obj == null ? true : t08.areEqual(obj, on2.a)) {
                objPlus = set;
            } else if (obj instanceof Set) {
                objPlus = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.c).toString());
                }
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objPlus = q70.plus((Set<? extends Object>[]) obj, set);
            }
        } while (!fra.a(this.c, obj, objPlus));
        if (obj == null) {
            synchronized (this.d) {
                drainPendingModificationsLocked();
                u1h u1hVar = u1h.a;
            }
        }
    }

    @Override // defpackage.nz2, defpackage.qad
    public void recordReadOf(@dza Object obj) {
        nad currentRecomposeScope$runtime_release;
        long[] jArr;
        int i;
        if (getAreChildrenComposing() || (currentRecomposeScope$runtime_release = this.h1.getCurrentRecomposeScope$runtime_release()) == null) {
            return;
        }
        currentRecomposeScope$runtime_release.setUsed(true);
        if (currentRecomposeScope$runtime_release.recordRead(obj)) {
            return;
        }
        if (obj instanceof rff) {
            h9d.a aVar = h9d.b;
            ((rff) obj).m4131recordReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(1));
        }
        this.m.add(obj, currentRecomposeScope$runtime_release);
        if (obj instanceof zz3) {
            zz3<?> zz3Var = (zz3) obj;
            zz3.a<?> currentRecord = zz3Var.getCurrentRecord();
            this.H.removeScope(obj);
            f3b<qff> dependencies = currentRecord.getDependencies();
            Object[] objArr = dependencies.b;
            long[] jArr2 = dependencies.a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr2[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j & 255) < 128) {
                                qff qffVar = (qff) objArr[(i2 << 3) + i5];
                                if (qffVar instanceof rff) {
                                    h9d.a aVar2 = h9d.b;
                                    ((rff) qffVar).m4131recordReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(1));
                                }
                                this.H.add(qffVar, obj);
                                i = 8;
                            } else {
                                jArr2 = jArr2;
                                i = i3;
                            }
                            j >>= i;
                            i5++;
                            i3 = i;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i4 != i3) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                    jArr2 = jArr;
                }
            }
            currentRecomposeScope$runtime_release.recordDerivedStateValue(zz3Var, currentRecord.getCurrentValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060, B:25:0x0065), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065 A[EDGE_INSN: B:33:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    @Override // defpackage.nz2
    public void recordWriteOf(@dza Object obj) {
        synchronized (this.d) {
            try {
                invalidateScopeOfLocked(obj);
                Object obj2 = this.H.getMap().get(obj);
                if (obj2 != null) {
                    if (obj2 instanceof eqa) {
                        eqa eqaVar = (eqa) obj2;
                        Object[] objArr = eqaVar.b;
                        long[] jArr = eqaVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            invalidateScopeOfLocked((zz3) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        invalidateScopeOfLocked((zz3) obj2);
                    }
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeDerivedStateObservation$runtime_release(@dza zz3<?> zz3Var) {
        if (this.m.contains(zz3Var)) {
            return;
        }
        this.H.removeScope(zz3Var);
    }

    public final void removeObservation$runtime_release(@dza Object obj, @dza nad nadVar) {
        this.m.remove(obj, nadVar);
    }

    public final void setComposable(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.l1 = wm6Var;
    }

    @Override // defpackage.in2
    public void setContent(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        composeInitial(wm6Var);
    }

    @Override // defpackage.yqd
    public void setContentWithReuse(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.h1.startReuseFromRoot();
        composeInitial(wm6Var);
        this.h1.endReuseFromRoot();
    }

    public final void setPendingInvalidScopes$runtime_release(boolean z) {
        this.X = z;
    }

    @Override // defpackage.nz2
    public void verifyConsistent() {
        synchronized (this.d) {
            try {
                if (!isComposing()) {
                    this.h1.verifyConsistent$runtime_release();
                    this.f.verifyWellFormed();
                    validateRecomposeScopeAnchors(this.f);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:193:0x00d3 A[EDGE_INSN: B:193:0x00d3->B:37:0x00d3 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0111 A[EDGE_INSN: B:221:0x0111->B:216:0x0111 BREAK  A[LOOP:13: B:59:0x0146->B:70:0x0182], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[LOOP:13: B:59:0x0146->B:70:0x0182, LOOP_END] */
    private final void addPendingInvalidationsLocked(Set<? extends Object> set, boolean z) {
        long[] jArr;
        String str;
        int i;
        int i2;
        String str2;
        boolean zContains;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        long[] jArr3;
        String str3;
        long[] jArr4;
        int i3;
        String str4;
        long[] jArr5;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean zIsEmpty;
        Object[] objArr3;
        long[] jArr6;
        Object[] objArr4;
        long[] jArr7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        char c = 7;
        long j = -9187201950435737472L;
        int i14 = 8;
        if (set instanceof q5e) {
            o5e set$runtime_release = ((q5e) set).getSet$runtime_release();
            Object[] objArr5 = set$runtime_release.b;
            long[] jArr8 = set$runtime_release.a;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i15 = 0;
                while (true) {
                    long j2 = jArr8[i15];
                    if ((((~j2) << c) & j2 & j) != j) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j2 & 255) < 128) {
                                Object obj = objArr5[(i15 << 3) + i17];
                                if (obj instanceof nad) {
                                    ((nad) obj).invalidateForResult(null);
                                } else {
                                    addPendingInvalidationsLocked(obj, z);
                                    Object obj2 = this.H.getMap().get(obj);
                                    if (obj2 != null) {
                                        if (obj2 instanceof eqa) {
                                            eqa eqaVar = (eqa) obj2;
                                            Object[] objArr6 = eqaVar.b;
                                            long[] jArr9 = eqaVar.a;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                i11 = length;
                                                i12 = i15;
                                                int i18 = 0;
                                                while (true) {
                                                    long j3 = jArr9[i18];
                                                    i9 = i16;
                                                    i10 = i17;
                                                    if ((((~j3) << c) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i18 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i18++;
                                                        i16 = i9;
                                                        i17 = i10;
                                                        c = 7;
                                                    } else {
                                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                        for (int i20 = 0; i20 < i19; i20++) {
                                                            if ((j3 & 255) < 128) {
                                                                addPendingInvalidationsLocked((zz3) objArr6[(i18 << 3) + i20], z);
                                                            }
                                                            j3 >>= 8;
                                                        }
                                                        if (i19 != 8) {
                                                            break;
                                                        }
                                                        if (i18 != length2) {
                                                            break;
                                                        }
                                                        i18++;
                                                        i16 = i9;
                                                        i17 = i10;
                                                        c = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            i9 = i16;
                                            i10 = i17;
                                            i11 = length;
                                            i12 = i15;
                                            addPendingInvalidationsLocked((zz3) obj2, z);
                                        }
                                    }
                                    i13 = 8;
                                }
                                i9 = i16;
                                i10 = i17;
                                i11 = length;
                                i12 = i15;
                                i13 = 8;
                            } else {
                                i9 = i16;
                                i10 = i17;
                                i11 = length;
                                i12 = i15;
                                i13 = i14;
                            }
                            j2 >>= i13;
                            i17 = i10 + 1;
                            length = i11;
                            i14 = i13;
                            i15 = i12;
                            i16 = i9;
                            c = 7;
                        }
                        int i21 = length;
                        i8 = i15;
                        if (i16 != i14) {
                            break;
                        } else {
                            length = i21;
                        }
                    } else {
                        i8 = i15;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i15 = i8 + 1;
                    c = 7;
                    j = -9187201950435737472L;
                    i14 = 8;
                }
            }
        } else {
            for (Object obj3 : set) {
                if (obj3 instanceof nad) {
                    ((nad) obj3).invalidateForResult(null);
                } else {
                    addPendingInvalidationsLocked(obj3, z);
                    Object obj4 = this.H.getMap().get(obj3);
                    if (obj4 != null) {
                        if (obj4 instanceof eqa) {
                            eqa eqaVar2 = (eqa) obj4;
                            Object[] objArr7 = eqaVar2.b;
                            long[] jArr10 = eqaVar2.a;
                            int length3 = jArr10.length - 2;
                            if (length3 >= 0) {
                                int i22 = 0;
                                while (true) {
                                    long j4 = jArr10[i22];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i22 != length3) {
                                            break;
                                            break;
                                        }
                                        i22++;
                                    } else {
                                        int i23 = 8 - ((~(i22 - length3)) >>> 31);
                                        for (int i24 = 0; i24 < i23; i24++) {
                                            if ((j4 & 255) < 128) {
                                                addPendingInvalidationsLocked((zz3) objArr7[(i22 << 3) + i24], z);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i23 != 8) {
                                            break;
                                        } else if (i22 != length3) {
                                            break;
                                        } else {
                                            i22++;
                                        }
                                    }
                                }
                            }
                        } else {
                            addPendingInvalidationsLocked((zz3) obj4, z);
                        }
                    }
                }
            }
        }
        eqa<nad> eqaVar3 = this.F;
        eqa<nad> eqaVar4 = this.C;
        String str5 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (z && eqaVar3.isNotEmpty()) {
            cqa<Object, Object> map = this.m.getMap();
            long[] jArr11 = map.a;
            int length4 = jArr11.length - 2;
            if (length4 >= 0) {
                int i25 = 0;
                while (true) {
                    long j5 = jArr11[i25];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i26 = 8 - ((~(i25 - length4)) >>> 31);
                        int i27 = 0;
                        while (i27 < i26) {
                            if ((j5 & 255) < 128) {
                                int i28 = (i25 << 3) + i27;
                                Object obj5 = map.b[i28];
                                Object obj6 = map.c[i28];
                                if (obj6 instanceof eqa) {
                                    t08.checkNotNull(obj6, str5);
                                    eqa eqaVar5 = (eqa) obj6;
                                    Object[] objArr8 = eqaVar5.b;
                                    jArr5 = jArr11;
                                    long[] jArr12 = eqaVar5.a;
                                    str4 = str5;
                                    int length5 = jArr12.length - 2;
                                    i4 = length4;
                                    i5 = i25;
                                    if (length5 >= 0) {
                                        int i29 = 0;
                                        while (true) {
                                            long j6 = jArr12[i29];
                                            i6 = i26;
                                            i7 = i27;
                                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i30 = 8 - ((~(i29 - length5)) >>> 31);
                                                int i31 = 0;
                                                while (i31 < i30) {
                                                    if ((j6 & 255) < 128) {
                                                        jArr7 = jArr12;
                                                        int i32 = (i29 << 3) + i31;
                                                        objArr4 = objArr8;
                                                        nad nadVar = (nad) objArr8[i32];
                                                        if (eqaVar3.contains(nadVar) || eqaVar4.contains(nadVar)) {
                                                            eqaVar5.removeElementAt(i32);
                                                        }
                                                    } else {
                                                        objArr4 = objArr8;
                                                        jArr7 = jArr12;
                                                    }
                                                    j6 >>= 8;
                                                    i31++;
                                                    jArr12 = jArr7;
                                                    objArr8 = objArr4;
                                                }
                                                objArr3 = objArr8;
                                                jArr6 = jArr12;
                                                if (i30 != 8) {
                                                    break;
                                                }
                                            } else {
                                                objArr3 = objArr8;
                                                jArr6 = jArr12;
                                            }
                                            if (i29 == length5) {
                                                break;
                                            }
                                            i29++;
                                            i26 = i6;
                                            i27 = i7;
                                            jArr12 = jArr6;
                                            objArr8 = objArr3;
                                        }
                                    } else {
                                        i6 = i26;
                                        i7 = i27;
                                    }
                                    zIsEmpty = eqaVar5.isEmpty();
                                } else {
                                    str4 = str5;
                                    jArr5 = jArr11;
                                    i4 = length4;
                                    i5 = i25;
                                    i6 = i26;
                                    i7 = i27;
                                    t08.checkNotNull(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    nad nadVar2 = (nad) obj6;
                                    zIsEmpty = eqaVar3.contains(nadVar2) || eqaVar4.contains(nadVar2);
                                }
                                if (zIsEmpty) {
                                    map.removeValueAt(i28);
                                }
                            } else {
                                str4 = str5;
                                jArr5 = jArr11;
                                i4 = length4;
                                i5 = i25;
                                i6 = i26;
                                i7 = i27;
                            }
                            j5 >>= 8;
                            i27 = i7 + 1;
                            length4 = i4;
                            jArr11 = jArr5;
                            str5 = str4;
                            i25 = i5;
                            i26 = i6;
                        }
                        str3 = str5;
                        jArr4 = jArr11;
                        int i33 = length4;
                        int i34 = i25;
                        if (i26 != 8) {
                            break;
                        }
                        length4 = i33;
                        i3 = i34;
                    } else {
                        str3 = str5;
                        jArr4 = jArr11;
                        i3 = i25;
                    }
                    if (i3 == length4) {
                        break;
                    }
                    i25 = i3 + 1;
                    jArr11 = jArr4;
                    str5 = str3;
                }
            }
            eqaVar3.clear();
            cleanUpDerivedStateObservations();
            return;
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (eqaVar4.isNotEmpty()) {
            cqa<Object, Object> map2 = this.m.getMap();
            long[] jArr13 = map2.a;
            int length6 = jArr13.length - 2;
            if (length6 >= 0) {
                int i35 = 0;
                while (true) {
                    long j7 = jArr13[i35];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i36 = 8 - ((~(i35 - length6)) >>> 31);
                        int i37 = 0;
                        while (i37 < i36) {
                            if ((j7 & 255) < 128) {
                                int i38 = (i35 << 3) + i37;
                                Object obj7 = map2.b[i38];
                                Object obj8 = map2.c[i38];
                                if (obj8 instanceof eqa) {
                                    String str7 = str6;
                                    t08.checkNotNull(obj8, str7);
                                    eqa eqaVar6 = (eqa) obj8;
                                    Object[] objArr9 = eqaVar6.b;
                                    long[] jArr14 = eqaVar6.a;
                                    int length7 = jArr14.length - 2;
                                    if (length7 >= 0) {
                                        int i39 = 0;
                                        while (true) {
                                            long j8 = jArr14[i39];
                                            str2 = str7;
                                            i2 = i36;
                                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                                int i41 = 0;
                                                while (i41 < i40) {
                                                    if ((j8 & 255) < 128) {
                                                        jArr3 = jArr14;
                                                        int i42 = (i39 << 3) + i41;
                                                        objArr2 = objArr9;
                                                        if (eqaVar4.contains((nad) objArr9[i42])) {
                                                            eqaVar6.removeElementAt(i42);
                                                        }
                                                    } else {
                                                        objArr2 = objArr9;
                                                        jArr3 = jArr14;
                                                    }
                                                    j8 >>= 8;
                                                    i41++;
                                                    jArr14 = jArr3;
                                                    objArr9 = objArr2;
                                                }
                                                objArr = objArr9;
                                                jArr2 = jArr14;
                                                if (i40 != 8) {
                                                    break;
                                                }
                                            } else {
                                                objArr = objArr9;
                                                jArr2 = jArr14;
                                            }
                                            if (i39 == length7) {
                                                break;
                                            }
                                            i39++;
                                            i36 = i2;
                                            str7 = str2;
                                            jArr14 = jArr2;
                                            objArr9 = objArr;
                                        }
                                    } else {
                                        str2 = str7;
                                        i2 = i36;
                                    }
                                    zContains = eqaVar6.isEmpty();
                                } else {
                                    i2 = i36;
                                    str2 = str6;
                                    t08.checkNotNull(obj8, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zContains = eqaVar4.contains((nad) obj8);
                                }
                                if (zContains) {
                                    map2.removeValueAt(i38);
                                }
                            } else {
                                jArr13 = jArr13;
                                length6 = length6;
                                i2 = i36;
                                str2 = str6;
                                i35 = i35;
                            }
                            j7 >>= 8;
                            i37++;
                            length6 = length6;
                            jArr13 = jArr13;
                            i35 = i35;
                            i36 = i2;
                            str6 = str2;
                        }
                        jArr = jArr13;
                        int i43 = length6;
                        str = str6;
                        int i44 = i35;
                        if (i36 != 8) {
                            break;
                        }
                        length6 = i43;
                        i = i44;
                    } else {
                        jArr = jArr13;
                        str = str6;
                        i = i35;
                    }
                    if (i == length6) {
                        break;
                    }
                    i35 = i + 1;
                    jArr13 = jArr;
                    str6 = str;
                }
            }
            cleanUpDerivedStateObservations();
            eqaVar4.clear();
        }
    }

    public /* synthetic */ nn2(jn2 jn2Var, l40 l40Var, y03 y03Var, int i, oo3 oo3Var) {
        this(jn2Var, l40Var, (i & 4) != 0 ? null : y03Var);
    }
}
