package defpackage;

import com.google.zxing.pdf417.PDF417Common;
import com.mylhyl.circledialog.params.PopupParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 9 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 10 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1646:1\n1299#1,5:1712\n1305#1:1722\n1299#1,5:1735\n1305#1:1745\n1299#1,5:1766\n1305#1:1829\n1208#2:1647\n1187#2,2:1648\n89#3:1650\n89#3:1651\n89#3:1654\n89#3:1656\n89#3:1663\n89#3:1664\n89#3:1665\n89#3:1666\n89#3:1684\n89#3:1685\n89#3:1686\n89#3:1687\n89#3:1688\n89#3:1689\n89#3:1690\n89#3:1697\n89#3:1707\n89#3:1710\n89#3:1711\n89#3:1723\n89#3:1724\n89#3:1774\n89#3:1816\n89#3:1830\n89#3:1853\n89#3:1854\n89#3:1855\n89#3:1856\n89#3:1859\n89#3:1862\n89#3:1863\n89#3:1864\n89#3:1865\n89#3:1866\n89#3:1867\n89#3:1868\n1229#4,2:1652\n1#5:1655\n1#5:1812\n33#6,6:1657\n33#6,6:1667\n33#6,6:1691\n93#6,2:1725\n33#6,4:1727\n95#6,2:1731\n38#6:1733\n97#6:1734\n120#6,3:1746\n33#6,4:1749\n123#6,2:1753\n125#6,2:1762\n38#6:1764\n127#6:1765\n82#6,3:1775\n33#6,4:1778\n85#6,2:1782\n38#6:1784\n87#6:1785\n110#6,2:1786\n33#6,6:1788\n112#6:1794\n110#6,2:1795\n33#6,6:1797\n112#6:1803\n211#6,3:1804\n33#6,4:1807\n214#6:1811\n215#6:1813\n38#6:1814\n216#6:1815\n231#6,3:1817\n64#6,4:1820\n234#6,2:1824\n69#6:1826\n236#6:1827\n82#6,3:1831\n33#6,4:1834\n85#6,2:1838\n38#6:1840\n87#6:1841\n33#6,6:1842\n460#7,11:1673\n735#7,2:1857\n728#7,2:1860\n314#8,9:1698\n323#8,2:1708\n138#9,5:1717\n138#9,5:1740\n138#9,3:1771\n142#9:1828\n138#9,5:1848\n361#10,7:1755\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n*L\n1121#1:1712,5\n1121#1:1722\n1198#1:1735,5\n1198#1:1745\n1218#1:1766,5\n1218#1:1829\n218#1:1647\n218#1:1648,2\n297#1:1650\n347#1:1651\n441#1:1654\n446#1:1656\n460#1:1663\n469#1:1664\n474#1:1665\n485#1:1666\n497#1:1684\n505#1:1685\n751#1:1686\n781#1:1687\n812#1:1688\n824#1:1689\n841#1:1690\n989#1:1697\n1001#1:1707\n1086#1:1710\n1102#1:1711\n1134#1:1723\n1165#1:1724\n1221#1:1774\n1239#1:1816\n1262#1:1830\n1329#1:1853\n1366#1:1854\n1381#1:1855\n1413#1:1856\n1421#1:1859\n1430#1:1862\n1437#1:1863\n1444#1:1864\n1453#1:1865\n1459#1:1866\n1471#1:1867\n1171#1:1868\n348#1:1652,2\n1236#1:1812\n452#1:1657,6\n491#1:1667,6\n842#1:1691,6\n1166#1:1725,2\n1166#1:1727,4\n1166#1:1731,2\n1166#1:1733\n1166#1:1734\n1215#1:1746,3\n1215#1:1749,4\n1215#1:1753,2\n1215#1:1762,2\n1215#1:1764\n1215#1:1765\n1222#1:1775,3\n1222#1:1778,4\n1222#1:1782,2\n1222#1:1784\n1222#1:1785\n1231#1:1786,2\n1231#1:1788,6\n1231#1:1794\n1231#1:1795,2\n1231#1:1797,6\n1231#1:1803\n1236#1:1804,3\n1236#1:1807,4\n1236#1:1811\n1236#1:1813\n1236#1:1814\n1236#1:1815\n1244#1:1817,3\n1244#1:1820,4\n1244#1:1824,2\n1244#1:1826\n1244#1:1827\n1266#1:1831,3\n1266#1:1834,4\n1266#1:1838,2\n1266#1:1840\n1266#1:1841\n1273#1:1842,6\n495#1:1673,11\n1415#1:1857,2\n1423#1:1860,2\n1000#1:1698,9\n1000#1:1708,2\n1121#1:1717,5\n1198#1:1740,5\n1218#1:1771,3\n1218#1:1828\n1303#1:1848,5\n1215#1:1755,7\n*E\n"})
public final class rad extends jn2 {
    public long b;

    @dza
    public final hc1 c;

    @dza
    public final Object d;

    @k1b
    public s68 e;

    @k1b
    public Throwable f;

    @dza
    public final List<nz2> g;

    @k1b
    public List<? extends nz2> h;

    @dza
    public eqa<Object> i;

    @dza
    public final pqa<nz2> j;

    @dza
    public final List<nz2> k;

    @dza
    public final List<cka> l;

    @dza
    public final Map<zja<Object>, List<cka>> m;

    @dza
    public final Map<cka, bka> n;

    @k1b
    public List<nz2> o;

    @k1b
    public Set<nz2> p;

    @k1b
    public ko1<? super u1h> q;
    public int r;
    public boolean s;

    @k1b
    public c t;
    public boolean u;

    @dza
    public final kqa<e> v;

    @dza
    public final tg2 w;

    @dza
    public final y03 x;

    @dza
    public final d y;

    @dza
    public static final a z = new a(null);
    public static final int A = 8;

    @dza
    public static final kqa<mbc<d>> B = gff.MutableStateFlow(z75.persistentSetOf());

    @dza
    public static final AtomicReference<Boolean> C = new AtomicReference<>(Boolean.FALSE);

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1646:1\n1360#2:1647\n1446#2,5:1648\n1855#2,2:1653\n1855#2,2:1667\n1855#2,2:1669\n1603#2,9:1671\n1855#2:1680\n1856#2:1682\n1612#2:1683\n1603#2,9:1684\n1855#2:1693\n1856#2:1695\n1612#2:1696\n33#3,6:1655\n33#3,6:1661\n1#4:1681\n1#4:1694\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n*L\n1522#1:1647\n1522#1:1648,5\n1530#1:1653,2\n1539#1:1667,2\n1546#1:1669,2\n1560#1:1671,9\n1560#1:1680\n1560#1:1682\n1560#1:1683\n1565#1:1684,9\n1565#1:1693\n1565#1:1695\n1565#1:1696\n1536#1:1655,6\n1537#1:1661,6\n1560#1:1681\n1565#1:1694\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addRunning(d dVar) {
            mbc mbcVar;
            mbc mbcVarAdd;
            do {
                mbcVar = (mbc) rad.B.getValue();
                mbcVarAdd = mbcVar.add(dVar);
                if (mbcVar == mbcVarAdd) {
                    return;
                }
            } while (!rad.B.compareAndSet(mbcVar, mbcVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void removeRunning(d dVar) {
            mbc mbcVar;
            mbc mbcVarRemove;
            do {
                mbcVar = (mbc) rad.B.getValue();
                mbcVarRemove = mbcVar.remove(dVar);
                if (mbcVar == mbcVarRemove) {
                    return;
                }
            } while (!rad.B.compareAndSet(mbcVar, mbcVarRemove));
        }

        public final void clearErrors$runtime_release() {
            Iterable iterable = (Iterable) rad.B.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                c cVarResetErrorState = ((d) it.next()).resetErrorState();
                if (cVarResetErrorState != null) {
                    arrayList.add(cVarResetErrorState);
                }
            }
        }

        @dza
        public final List<sad> getCurrentErrors$runtime_release() {
            Iterable iterable = (Iterable) rad.B.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                sad currentError = ((d) it.next()).getCurrentError();
                if (currentError != null) {
                    arrayList.add(currentError);
                }
            }
            return arrayList;
        }

        @dza
        public final eff<Set<tad>> getRunningRecomposers() {
            return rad.B;
        }

        public final void invalidateGroupsWithKey$runtime_release(int i) {
            rad.C.set(Boolean.TRUE);
            for (d dVar : (Iterable) rad.B.getValue()) {
                sad currentError = dVar.getCurrentError();
                if (currentError == null || currentError.getRecoverable()) {
                    dVar.resetErrorState();
                    dVar.invalidateGroupsWithKey(i);
                    dVar.retryFailedCompositions();
                }
            }
        }

        public final void loadStateAndComposeForHotReload$runtime_release(@dza Object obj) {
            rad.C.set(Boolean.TRUE);
            Iterator it = ((Iterable) rad.B.getValue()).iterator();
            while (it.hasNext()) {
                ((d) it.next()).resetErrorState();
            }
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.runtime.Recomposer.HotReloadable>");
            List list = (List) obj;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((b) list.get(i)).resetContent();
            }
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((b) list.get(i2)).recompose();
            }
            Iterator it2 = ((Iterable) rad.B.getValue()).iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).retryFailedCompositions();
            }
        }

        @dza
        public final Object saveStateAndDisposeForHotReload$runtime_release() {
            rad.C.set(Boolean.TRUE);
            Iterable iterable = (Iterable) rad.B.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                y82.addAll(arrayList, ((d) it.next()).saveStateAndDisposeForHotReload());
            }
            return arrayList;
        }

        public final void setHotReloadEnabled$runtime_release(boolean z) {
            rad.C.set(Boolean.valueOf(z));
        }

        private a() {
        }
    }

    public static final class b {

        @dza
        public final nn2 a;

        @dza
        public wm6<? super jm2, ? super Integer, u1h> b;

        public b(@dza nn2 nn2Var) {
            this.a = nn2Var;
            this.b = nn2Var.getComposable();
        }

        public final void clearContent() {
            if (this.a.isRoot()) {
                this.a.setContent(il2.a.m2287getLambda1$runtime_release());
            }
        }

        public final void recompose() {
            if (this.a.isRoot()) {
                this.a.setContent(this.b);
            }
        }

        public final void resetContent() {
            this.a.setComposable(this.b);
        }
    }

    public static final class c implements sad {
        public final boolean a;

        @dza
        public final Exception b;

        public c(boolean z, @dza Exception exc) {
            this.a = z;
            this.b = exc;
        }

        @Override // defpackage.sad
        @dza
        public Exception getCause() {
            return this.b;
        }

        @Override // defpackage.sad
        public boolean getRecoverable() {
            return this.a;
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$RecomposerInfoImpl\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1646:1\n89#2:1647\n89#2:1648\n89#2:1667\n211#3,3:1649\n33#3,4:1652\n214#3:1656\n215#3:1658\n38#3:1659\n216#3:1660\n33#3,6:1661\n211#3,3:1668\n33#3,4:1671\n214#3:1675\n215#3:1677\n38#3:1678\n216#3:1679\n82#3,3:1680\n33#3,4:1683\n85#3:1687\n86#3:1689\n38#3:1690\n87#3:1691\n1#4:1657\n1#4:1676\n1#4:1688\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$RecomposerInfoImpl\n*L\n373#1:1647\n378#1:1648\n386#1:1667\n382#1:1649,3\n382#1:1652,4\n382#1:1656\n382#1:1658\n382#1:1659\n382#1:1660\n383#1:1661,6\n390#1:1668,3\n390#1:1671,4\n390#1:1675\n390#1:1677\n390#1:1678\n390#1:1679\n391#1:1680,3\n391#1:1683,4\n391#1:1687\n391#1:1689\n391#1:1690\n391#1:1691\n382#1:1657\n390#1:1676\n*E\n"})
    public final class d implements tad {
        public d() {
        }

        @Override // defpackage.tad
        public long getChangeCount() {
            return rad.this.getChangeCount();
        }

        @k1b
        public final sad getCurrentError() {
            c cVar;
            Object obj = rad.this.d;
            rad radVar = rad.this;
            synchronized (obj) {
                cVar = radVar.t;
            }
            return cVar;
        }

        @Override // defpackage.tad
        public boolean getHasPendingWork() {
            return rad.this.getHasPendingWork();
        }

        @Override // defpackage.tad
        @dza
        public iu5<e> getState() {
            return rad.this.getCurrentState();
        }

        public final void invalidateGroupsWithKey(int i) {
            List knownCompositions;
            Object obj = rad.this.d;
            rad radVar = rad.this;
            synchronized (obj) {
                knownCompositions = radVar.getKnownCompositions();
            }
            ArrayList arrayList = new ArrayList(knownCompositions.size());
            int size = knownCompositions.size();
            for (int i2 = 0; i2 < size; i2++) {
                nz2 nz2Var = (nz2) knownCompositions.get(i2);
                nn2 nn2Var = nz2Var instanceof nn2 ? (nn2) nz2Var : null;
                if (nn2Var != null) {
                    arrayList.add(nn2Var);
                }
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((nn2) arrayList.get(i3)).invalidateGroupsWithKey(i);
            }
        }

        @k1b
        public final c resetErrorState() {
            return rad.this.resetErrorState();
        }

        public final void retryFailedCompositions() {
            rad.this.retryFailedCompositions();
        }

        @dza
        public final List<b> saveStateAndDisposeForHotReload() {
            List knownCompositions;
            Object obj = rad.this.d;
            rad radVar = rad.this;
            synchronized (obj) {
                knownCompositions = radVar.getKnownCompositions();
            }
            ArrayList arrayList = new ArrayList(knownCompositions.size());
            int size = knownCompositions.size();
            for (int i = 0; i < size; i++) {
                nz2 nz2Var = (nz2) knownCompositions.get(i);
                nn2 nn2Var = nz2Var instanceof nn2 ? (nn2) nz2Var : null;
                if (nn2Var != null) {
                    arrayList.add(nn2Var);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar = new b((nn2) arrayList.get(i2));
                bVar.clearContent();
                arrayList2.add(bVar);
            }
            return arrayList2;
        }
    }

    public enum e {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork
    }

    @si3(c = "androidx.compose.runtime.Recomposer$awaitIdle$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<e, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public f(uy2<? super f> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = new f(uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza e eVar, @k1b uy2<? super Boolean> uy2Var) {
            return ((f) create(eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(((e) this.b).compareTo(e.Idle) > 0);
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$broadcastFrameClock$1\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,1646:1\n89#2:1647\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$broadcastFrameClock$1\n*L\n146#1:1647\n*E\n"})
    public static final class g extends ah8 implements dm6<u1h> {
        public g() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ko1 ko1VarDeriveStateLocked;
            Object obj = rad.this.d;
            rad radVar = rad.this;
            synchronized (obj) {
                ko1VarDeriveStateLocked = radVar.deriveStateLocked();
                if (((e) radVar.v.getValue()).compareTo(e.ShuttingDown) <= 0) {
                    throw pz4.CancellationException("Recomposer shutdown; frame clock awaiter will never resume", radVar.f);
                }
            }
            if (ko1VarDeriveStateLocked != null) {
                lpd.a aVar = lpd.b;
                ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
            }
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$effectJob$1$1\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,1646:1\n89#2:1647\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$effectJob$1$1\n*L\n251#1:1647\n*E\n"})
    public static final class h extends ah8 implements gm6<Throwable, u1h> {

        @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$effectJob$1$1$1$1\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1646:1\n89#2:1647\n1#3:1648\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$effectJob$1$1$1$1\n*L\n266#1:1647\n*E\n"})
        public static final class a extends ah8 implements gm6<Throwable, u1h> {
            public final /* synthetic */ rad a;
            public final /* synthetic */ Throwable b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(rad radVar, Throwable th) {
                super(1);
                this.a = radVar;
                this.b = th;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
                invoke2(th);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@k1b Throwable th) {
                Object obj = this.a.d;
                rad radVar = this.a;
                Throwable th2 = this.b;
                synchronized (obj) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th != null) {
                        try {
                            if (th instanceof CancellationException) {
                                th = null;
                            }
                            if (th != null) {
                                rz4.addSuppressed(th2, th);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    radVar.f = th2;
                    radVar.v.setValue(e.ShutDown);
                    u1h u1hVar = u1h.a;
                }
            }
        }

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            ko1 ko1Var;
            ko1 ko1Var2;
            CancellationException CancellationException = pz4.CancellationException("Recomposer effect job completed", th);
            Object obj = rad.this.d;
            rad radVar = rad.this;
            synchronized (obj) {
                try {
                    s68 s68Var = radVar.e;
                    ko1Var = null;
                    if (s68Var != null) {
                        radVar.v.setValue(e.ShuttingDown);
                        if (radVar.s) {
                            if (radVar.q != null) {
                                ko1Var2 = radVar.q;
                            }
                            radVar.q = null;
                            s68Var.invokeOnCompletion(new a(radVar, th));
                            ko1Var = ko1Var2;
                        } else {
                            s68Var.cancel(CancellationException);
                        }
                        ko1Var2 = null;
                        radVar.q = null;
                        s68Var.invokeOnCompletion(new a(radVar, th));
                        ko1Var = ko1Var2;
                    } else {
                        radVar.f = CancellationException;
                        radVar.v.setValue(e.ShutDown);
                        u1h u1hVar = u1h.a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (ko1Var != null) {
                lpd.a aVar = lpd.b;
                ko1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
            }
        }
    }

    @si3(c = "androidx.compose.runtime.Recomposer$join$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements wm6<e, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public i(uy2<? super i> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            i iVar = new i(uy2Var);
            iVar.b = obj;
            return iVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza e eVar, @k1b uy2<? super Boolean> uy2Var) {
            return ((i) create(eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(((e) this.b) == e.ShutDown);
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$performRecompose$1$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1646:1\n267#2,4:1647\n237#2,7:1651\n248#2,3:1659\n251#2,2:1663\n272#2,2:1665\n254#2,6:1667\n274#2:1673\n1810#3:1658\n1672#3:1662\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$performRecompose$1$1\n*L\n1203#1:1647,4\n1203#1:1651,7\n1203#1:1659,3\n1203#1:1663,2\n1203#1:1665,2\n1203#1:1667,6\n1203#1:1673\n1203#1:1658\n1203#1:1662\n*E\n"})
    public static final class j extends ah8 implements dm6<u1h> {
        public final /* synthetic */ eqa<Object> a;
        public final /* synthetic */ nz2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(eqa<Object> eqaVar, nz2 nz2Var) {
            super(0);
            this.a = eqaVar;
            this.b = nz2Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            eqa<Object> eqaVar = this.a;
            nz2 nz2Var = this.b;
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
                            nz2Var.recordWriteOf(objArr[(i << 3) + i3]);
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
    }

    public static final class k extends ah8 implements gm6<Object, u1h> {
        public final /* synthetic */ nz2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(nz2 nz2Var) {
            super(1);
            this.a = nz2Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Object obj) {
            this.a.recordReadOf(obj);
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,1646:1\n89#2:1647\n89#2:1654\n33#3,6:1648\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n*L\n1050#1:1647\n1059#1:1654\n1052#1:1648,6\n*E\n"})
    @si3(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", i = {0, 0}, l = {1054}, m = "invokeSuspend", n = {"callingJob", "unregisterApplyObserver"}, s = {"L$0", "L$1"})
    public static final class l extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ an6<r13, fia, uy2<? super u1h>, Object> e;
        public final /* synthetic */ fia f;

        @si3(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", f = "Recomposer.kt", i = {}, l = {jod.a}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ an6<r13, fia, uy2<? super u1h>, Object> c;
            public final /* synthetic */ fia d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(an6<? super r13, ? super fia, ? super uy2<? super u1h>, ? extends Object> an6Var, fia fiaVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = an6Var;
                this.d = fiaVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    an6<r13, fia, uy2<? super u1h>, Object> an6Var = this.c;
                    fia fiaVar = this.d;
                    this.a = 1;
                    if (an6Var.invoke(r13Var, fiaVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2$unregisterApplyObserver$1\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1646:1\n89#2:1647\n48#3,3:1648\n53#3:1679\n55#3:1682\n267#4,4:1651\n237#4,7:1655\n248#4,3:1663\n251#4,2:1667\n272#4:1669\n273#4:1671\n254#4,6:1672\n274#4:1678\n1810#5:1662\n1672#5:1666\n50#6:1670\n1855#7,2:1680\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2$unregisterApplyObserver$1\n*L\n1027#1:1647\n1030#1:1648,3\n1030#1:1679\n1030#1:1682\n1030#1:1651,4\n1030#1:1655,7\n1030#1:1663,3\n1030#1:1667,2\n1030#1:1669\n1030#1:1671\n1030#1:1672,6\n1030#1:1678\n1030#1:1662\n1030#1:1666\n1033#1:1670\n1030#1:1680,2\n*E\n"})
        public static final class b extends ah8 implements wm6<Set<? extends Object>, j6f, u1h> {
            public final /* synthetic */ rad a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(rad radVar) {
                super(2);
                this.a = radVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(Set<? extends Object> set, j6f j6fVar) {
                invoke2(set, j6fVar);
                return u1h.a;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x0078 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:4:0x000d, B:6:0x001f, B:8:0x0028, B:11:0x0038, B:13:0x0048, B:15:0x0054, B:17:0x005d, B:19:0x0066, B:27:0x007f, B:24:0x0078, B:31:0x0089, B:41:0x00b4, B:32:0x008c, B:33:0x0092, B:35:0x0098, B:37:0x00a0, B:40:0x00b0), top: B:50:0x000d }] */
            /* JADX WARN: Code duplicated, block: B:30:0x0087 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x0076, LOOP:0: B:11:0x0038->B:31:0x0089, LOOP_END, TryCatch #0 {all -> 0x0076, blocks: (B:4:0x000d, B:6:0x001f, B:8:0x0028, B:11:0x0038, B:13:0x0048, B:15:0x0054, B:17:0x005d, B:19:0x0066, B:27:0x007f, B:24:0x0078, B:31:0x0089, B:41:0x00b4, B:32:0x008c, B:33:0x0092, B:35:0x0098, B:37:0x00a0, B:40:0x00b0), top: B:50:0x000d }] */
            /* JADX WARN: Code duplicated, block: B:53:0x00b4 A[EDGE_INSN: B:53:0x00b4->B:41:0x00b4 BREAK  A[LOOP:0: B:11:0x0038->B:31:0x0089], SYNTHETIC] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza Set<? extends Object> set, @dza j6f j6fVar) {
                ko1 ko1VarDeriveStateLocked;
                int i;
                Object obj = this.a.d;
                rad radVar = this.a;
                synchronized (obj) {
                    try {
                        if (((e) radVar.v.getValue()).compareTo(e.Idle) >= 0) {
                            eqa eqaVar = radVar.i;
                            if (set instanceof q5e) {
                                o5e set$runtime_release = ((q5e) set).getSet$runtime_release();
                                Object[] objArr = set$runtime_release.b;
                                long[] jArr = set$runtime_release.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i2 = 0;
                                    while (true) {
                                        long j = jArr[i2];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i2 != length) {
                                                break;
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            int i3 = 8;
                                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                                            int i5 = 0;
                                            while (i5 < i4) {
                                                if ((255 & j) < 128) {
                                                    Object obj2 = objArr[(i2 << 3) + i5];
                                                    if (obj2 instanceof rff) {
                                                        h9d.a aVar = h9d.b;
                                                        if (((rff) obj2).m4130isReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(1))) {
                                                            eqaVar.add(obj2);
                                                        }
                                                    } else {
                                                        eqaVar.add(obj2);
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
                                                break;
                                            } else if (i2 != length) {
                                                break;
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (Object obj3 : set) {
                                    if (obj3 instanceof rff) {
                                        h9d.a aVar2 = h9d.b;
                                        if (!((rff) obj3).m4130isReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(1))) {
                                        }
                                    }
                                    eqaVar.add(obj3);
                                }
                            }
                            ko1VarDeriveStateLocked = radVar.deriveStateLocked();
                        } else {
                            ko1VarDeriveStateLocked = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (ko1VarDeriveStateLocked != null) {
                    lpd.a aVar3 = lpd.b;
                    ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(an6<? super r13, ? super fia, ? super uy2<? super u1h>, ? extends Object> an6Var, fia fiaVar, uy2<? super l> uy2Var) {
            super(2, uy2Var);
            this.e = an6Var;
            this.f = fiaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            l lVar = rad.this.new l(this.e, this.f, uy2Var);
            lVar.c = obj;
            return lVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((l) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x009f A[Catch: all -> 0x00a3, TryCatch #2 {all -> 0x00a3, blocks: (B:28:0x0099, B:30:0x009f, B:33:0x00a5), top: B:58:0x0099 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ce A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:44:0x00c8, B:46:0x00ce, B:49:0x00d4), top: B:56:0x00c8 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            s68 job;
            ygb ygbVar;
            Throwable th;
            List knownCompositions;
            Object obj2;
            rad radVar;
            Object obj3;
            rad radVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ygbVar = (ygb) this.a;
                job = (s68) this.c;
                try {
                    opd.throwOnFailure(obj);
                    ygbVar.dispose();
                    obj3 = rad.this.d;
                    radVar2 = rad.this;
                    synchronized (obj3) {
                        try {
                            if (radVar2.e == job) {
                                radVar2.e = null;
                            }
                            radVar2.deriveStateLocked();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    rad.z.removeRunning(rad.this.y);
                    return u1h.a;
                } catch (Throwable th3) {
                    th = th3;
                    ygbVar.dispose();
                    obj2 = rad.this.d;
                    radVar = rad.this;
                    synchronized (obj2) {
                        try {
                            if (radVar.e == job) {
                                radVar.e = null;
                            }
                            radVar.deriveStateLocked();
                            rad.z.removeRunning(rad.this.y);
                            throw th;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            opd.throwOnFailure(obj);
            job = x68.getJob(((r13) this.c).getCoroutineContext());
            rad.this.registerRunnerJob(job);
            ygb ygbVarRegisterApplyObserver = j6f.e.registerApplyObserver(new b(rad.this));
            rad.z.addRunning(rad.this.y);
            try {
                Object obj4 = rad.this.d;
                rad radVar3 = rad.this;
                synchronized (obj4) {
                    knownCompositions = radVar3.getKnownCompositions();
                }
                int size = knownCompositions.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((nz2) knownCompositions.get(i2)).invalidateAll();
                }
                a aVar = new a(this.e, this.f, null);
                this.c = job;
                this.a = ygbVarRegisterApplyObserver;
                this.b = 1;
                if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ygbVar = ygbVarRegisterApplyObserver;
                ygbVar.dispose();
                obj3 = rad.this.d;
                radVar2 = rad.this;
                synchronized (obj3) {
                    if (radVar2.e == job) {
                        radVar2.e = null;
                    }
                    radVar2.deriveStateLocked();
                    rad.z.removeRunning(rad.this.y);
                    return u1h.a;
                }
            } catch (Throwable th5) {
                ygbVar = ygbVarRegisterApplyObserver;
                th = th5;
                ygbVar.dispose();
                obj2 = rad.this.d;
                radVar = rad.this;
                synchronized (obj2) {
                    if (radVar.e == job) {
                        radVar.e = null;
                    }
                    radVar.deriveStateLocked();
                }
                rad.z.removeRunning(rad.this.y);
                throw th;
            }
        }
    }

    @si3(c = "androidx.compose.runtime.Recomposer", f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {921, PDF417Common.MAX_CODEWORDS_IN_BARCODE}, m = "runFrameLoop", n = {"this", "parentFrameClock", "frameSignal", "toRecompose", "toApply", "this", "parentFrameClock", "frameSignal", "toRecompose", "toApply"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class m extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;

        public m(uy2<? super m> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.C |= Integer.MIN_VALUE;
            return rad.this.runFrameLoop(null, null, this);
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runFrameLoop$2\n+ 2 Trace.kt\nandroidx/compose/runtime/TraceKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1646:1\n46#2,5:1647\n46#2,3:1652\n50#2:1686\n89#3:1655\n89#3:1685\n33#4,6:1656\n33#4,6:1673\n33#4,6:1679\n460#5,11:1662\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runFrameLoop$2\n*L\n932#1:1647,5\n942#1:1652,3\n942#1:1686\n947#1:1655\n980#1:1685\n948#1:1656,6\n958#1:1673,6\n973#1:1679,6\n950#1:1662,11\n*E\n"})
    public static final class n extends ah8 implements gm6<Long, ko1<? super u1h>> {
        public final /* synthetic */ List<nz2> b;
        public final /* synthetic */ List<nz2> c;
        public final /* synthetic */ svc d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<nz2> list, List<nz2> list2, svc svcVar) {
            super(1);
            this.b = list;
            this.c = list2;
            this.d = svcVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ ko1<? super u1h> invoke(Long l) {
            return invoke(l.longValue());
        }

        @k1b
        public final ko1<u1h> invoke(long j) {
            int i;
            ko1<u1h> ko1VarDeriveStateLocked;
            if (rad.this.getHasBroadcastFrameClockAwaiters()) {
                rad radVar = rad.this;
                agg aggVar = agg.a;
                Object objBeginSection = aggVar.beginSection("Recomposer:animation");
                try {
                    radVar.c.sendFrame(j);
                    j6f.e.sendApplyNotifications();
                    u1h u1hVar = u1h.a;
                    aggVar.endSection(objBeginSection);
                } catch (Throwable th) {
                    agg.a.endSection(objBeginSection);
                    throw th;
                }
            }
            rad radVar2 = rad.this;
            List<nz2> list = this.b;
            List<nz2> list2 = this.c;
            svc svcVar = this.d;
            Object objBeginSection2 = agg.a.beginSection("Recomposer:recompose");
            try {
                radVar2.recordComposerModifications();
                synchronized (radVar2.d) {
                    try {
                        List list3 = radVar2.k;
                        int size = list3.size();
                        i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            list2.add((nz2) list3.get(i2));
                        }
                        radVar2.k.clear();
                        pqa pqaVar = radVar2.j;
                        int size2 = pqaVar.getSize();
                        if (size2 > 0) {
                            Object[] content = pqaVar.getContent();
                            int i3 = 0;
                            do {
                                list.add((nz2) content[i3]);
                                i3++;
                            } while (i3 < size2);
                        }
                        radVar2.j.clear();
                        svcVar.takeFrameRequestLocked();
                        u1h u1hVar2 = u1h.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                eqa eqaVar = new eqa(i, 1, null);
                try {
                    int size3 = list.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        nz2 nz2VarPerformRecompose = radVar2.performRecompose(list.get(i4), eqaVar);
                        if (nz2VarPerformRecompose != null) {
                            list2.add(nz2VarPerformRecompose);
                        }
                    }
                    list.clear();
                    if (!list2.isEmpty()) {
                        radVar2.b = radVar2.getChangeCount() + 1;
                    }
                    try {
                        int size4 = list2.size();
                        while (i < size4) {
                            list2.get(i).applyChanges();
                            i++;
                        }
                        list2.clear();
                        synchronized (radVar2.d) {
                            ko1VarDeriveStateLocked = radVar2.deriveStateLocked();
                        }
                        agg.a.endSection(objBeginSection2);
                        return ko1VarDeriveStateLocked;
                    } catch (Throwable th3) {
                        list2.clear();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    list.clear();
                    throw th4;
                }
            } catch (Throwable th5) {
                agg.a.endSection(objBeginSection2);
                throw th5;
            }
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1646:1\n89#2:1647\n89#2:1735\n33#3,6:1648\n33#3,6:1736\n267#4,4:1654\n237#4,7:1658\n248#4,3:1666\n251#4,2:1670\n272#4,2:1672\n254#4,6:1674\n274#4:1680\n267#4,4:1681\n237#4,7:1685\n248#4,3:1693\n251#4,2:1697\n272#4,2:1699\n254#4,6:1701\n274#4:1707\n267#4,4:1708\n237#4,7:1712\n248#4,3:1720\n251#4,2:1724\n272#4,2:1726\n254#4,6:1728\n274#4:1734\n1810#5:1665\n1672#5:1669\n1810#5:1692\n1672#5:1696\n1810#5:1719\n1672#5:1723\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2\n*L\n536#1:1647\n567#1:1735\n540#1:1648,6\n568#1:1736,6\n546#1:1654,4\n546#1:1658,7\n546#1:1666,3\n546#1:1670,2\n546#1:1672,2\n546#1:1674,6\n546#1:1680\n552#1:1681,4\n552#1:1685,7\n552#1:1693,3\n552#1:1697,2\n552#1:1699,2\n552#1:1701,6\n552#1:1707\n557#1:1708,4\n557#1:1712,7\n557#1:1720,3\n557#1:1724,2\n557#1:1726,2\n557#1:1728,6\n557#1:1734\n546#1:1665\n546#1:1669\n552#1:1692\n552#1:1696\n557#1:1719\n557#1:1723\n*E\n"})
    @si3(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {574, PopupParams.r1}, m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed", "parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    public static final class o extends yrf implements an6<r13, fia, uy2<? super u1h>, Object> {
        public Object C;
        public int F;
        public /* synthetic */ Object H;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public Object m;

        @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2$1\n+ 2 Trace.kt\nandroidx/compose/runtime/TraceKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1646:1\n46#2,5:1647\n46#2,3:1652\n50#2:1673\n89#3:1655\n89#3:1674\n89#3:1762\n460#4,11:1656\n838#4,15:1681\n33#5,6:1667\n33#5,6:1675\n33#5,6:1696\n33#5,6:1702\n267#6,4:1708\n237#6,7:1712\n248#6,3:1720\n251#6,2:1724\n272#6,2:1726\n254#6,6:1728\n274#6:1734\n267#6,4:1735\n237#6,7:1739\n248#6,3:1747\n251#6,2:1751\n272#6,2:1753\n254#6,6:1755\n274#6:1761\n1810#7:1719\n1672#7:1723\n1810#7:1746\n1672#7:1750\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2$1\n*L\n589#1:1647,5\n599#1:1652,3\n599#1:1673\n603#1:1655\n634#1:1674\n725#1:1762\n604#1:1656,11\n647#1:1681,15\n615#1:1667,6\n635#1:1675,6\n681#1:1696,6\n684#1:1702,6\n699#1:1708,4\n699#1:1712,7\n699#1:1720,3\n699#1:1724,2\n699#1:1726,2\n699#1:1728,6\n699#1:1734\n713#1:1735,4\n713#1:1739,7\n713#1:1747,3\n713#1:1751,2\n713#1:1753,2\n713#1:1755,6\n713#1:1761\n699#1:1719\n699#1:1723\n713#1:1746\n713#1:1750\n*E\n"})
        public static final class a extends ah8 implements gm6<Long, u1h> {
            public final /* synthetic */ eqa<nz2> C;
            public final /* synthetic */ Set<Object> F;
            public final /* synthetic */ rad a;
            public final /* synthetic */ eqa<Object> b;
            public final /* synthetic */ eqa<nz2> c;
            public final /* synthetic */ List<nz2> d;
            public final /* synthetic */ List<cka> e;
            public final /* synthetic */ eqa<nz2> f;
            public final /* synthetic */ List<nz2> m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(rad radVar, eqa<Object> eqaVar, eqa<nz2> eqaVar2, List<nz2> list, List<cka> list2, eqa<nz2> eqaVar3, List<nz2> list3, eqa<nz2> eqaVar4, Set<? extends Object> set) {
                super(1);
                this.a = radVar;
                this.b = eqaVar;
                this.c = eqaVar2;
                this.d = list;
                this.e = list2;
                this.f = eqaVar3;
                this.m = list3;
                this.C = eqaVar4;
                this.F = set;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Long l) throws Throwable {
                invoke(l.longValue());
                return u1h.a;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x01b3  */
            /* JADX WARN: Code duplicated, block: B:103:0x01c2 A[Catch: all -> 0x01e8, Exception -> 0x01ea, TryCatch #1 {Exception -> 0x01ea, blocks: (B:98:0x01aa, B:101:0x01b4, B:103:0x01c2, B:105:0x01ce, B:107:0x01d8), top: B:205:0x01aa, outer: #2 }] */
            /* JADX WARN: Code duplicated, block: B:105:0x01ce A[Catch: all -> 0x01e8, Exception -> 0x01ea, TryCatch #1 {Exception -> 0x01ea, blocks: (B:98:0x01aa, B:101:0x01b4, B:103:0x01c2, B:105:0x01ce, B:107:0x01d8), top: B:205:0x01aa, outer: #2 }] */
            /* JADX WARN: Code duplicated, block: B:107:0x01d8 A[Catch: all -> 0x01e8, Exception -> 0x01ea, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ea, blocks: (B:98:0x01aa, B:101:0x01b4, B:103:0x01c2, B:105:0x01ce, B:107:0x01d8), top: B:205:0x01aa, outer: #2 }] */
            /* JADX WARN: Code duplicated, block: B:117:0x01fe  */
            /* JADX WARN: Code duplicated, block: B:119:0x0208 A[LOOP:4: B:101:0x01b4->B:119:0x0208, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:205:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:218:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:222:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:236:0x020d A[EDGE_INSN: B:236:0x020d->B:120:0x020d BREAK  A[LOOP:4: B:101:0x01b4->B:119:0x0208], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:237:0x020d A[EDGE_INSN: B:237:0x020d->B:120:0x020d BREAK  A[LOOP:4: B:101:0x01b4->B:119:0x0208], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:239:0x0180 A[EDGE_INSN: B:239:0x0180->B:88:0x0180 BREAK  A[LOOP:6: B:64:0x0126->B:84:0x0173], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:240:0x0180 A[EDGE_INSN: B:240:0x0180->B:88:0x0180 BREAK  A[LOOP:6: B:64:0x0126->B:84:0x0173], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:63:0x0125  */
            /* JADX WARN: Code duplicated, block: B:67:0x0137  */
            /* JADX WARN: Code duplicated, block: B:69:0x0143  */
            /* JADX WARN: Code duplicated, block: B:71:0x014d  */
            /* JADX WARN: Code duplicated, block: B:82:0x016f  */
            /* JADX WARN: Code duplicated, block: B:84:0x0173 A[LOOP:6: B:64:0x0126->B:84:0x0173, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:87:0x017e  */
            /* JADX WARN: Code duplicated, block: B:95:0x01a2  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v30, types: [agg] */
            /* JADX WARN: Type inference failed for: r0v64, types: [agg] */
            /* JADX WARN: Type inference failed for: r1v0, types: [rad$o$a] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v13 */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r1v5 */
            /* JADX WARN: Type inference failed for: r1v6 */
            /* JADX WARN: Type inference failed for: r1v7 */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v1, types: [agg] */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r7v1 */
            /* JADX WARN: Type inference failed for: r7v13 */
            /* JADX WARN: Type inference failed for: r7v2 */
            /* JADX WARN: Type inference failed for: r7v33 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void invoke(long j) throws Throwable {
                Set<? extends Object> set;
                Set<? extends Object> set2;
                ?? r1;
                rad radVar;
                Object[] objArr;
                long[] jArr;
                int length;
                int i;
                long j2;
                Object[] objArr2;
                int i2;
                int i3;
                Object[] objArr3;
                long[] jArr2;
                int length2;
                int i4;
                long j3;
                Object[] objArr4;
                int i5;
                int i6;
                ?? r2 = this;
                if (r2.a.getHasBroadcastFrameClockAwaiters()) {
                    rad radVar2 = r2.a;
                    agg aggVar = agg.a;
                    Object objBeginSection = aggVar.beginSection("Recomposer:animation");
                    try {
                        radVar2.c.sendFrame(j);
                        j6f.e.sendApplyNotifications();
                        u1h u1hVar = u1h.a;
                        aggVar.endSection(objBeginSection);
                    } catch (Throwable th) {
                        agg.a.endSection(objBeginSection);
                        throw th;
                    }
                }
                rad radVar3 = r2.a;
                eqa<Object> eqaVar = r2.b;
                eqa<nz2> eqaVar2 = r2.c;
                List<nz2> list = r2.d;
                List<cka> list2 = r2.e;
                eqa<nz2> eqaVar3 = r2.f;
                List<nz2> list3 = r2.m;
                eqa<nz2> eqaVar4 = r2.C;
                Set<? extends Object> set3 = r2.F;
                ?? BeginSection = agg.a.beginSection("Recomposer:recompose");
                try {
                    radVar3.recordComposerModifications();
                    synchronized (radVar3.d) {
                        try {
                            try {
                                pqa pqaVar = radVar3.j;
                                int size = pqaVar.getSize();
                                if (size > 0) {
                                    Object[] content = pqaVar.getContent();
                                    int i7 = 0;
                                    while (true) {
                                        Object[] objArr5 = content;
                                        list.add((nz2) content[i7]);
                                        i7++;
                                        if (i7 >= size) {
                                            break;
                                        } else {
                                            content = objArr5;
                                        }
                                    }
                                }
                                radVar3.j.clear();
                                u1h u1hVar2 = u1h.a;
                            } catch (Throwable th2) {
                                th = th2;
                                agg.a.endSection(r2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    eqaVar.clear();
                    eqaVar2.clear();
                    r2 = r2;
                    BeginSection = BeginSection;
                    while (true) {
                        if (list.isEmpty() && list2.isEmpty()) {
                            break;
                        }
                        r2 = BeginSection;
                        try {
                            try {
                                int size2 = list.size();
                                for (int i8 = 0; i8 < size2; i8++) {
                                    nz2 nz2Var = list.get(i8);
                                    nz2 nz2VarPerformRecompose = radVar3.performRecompose(nz2Var, eqaVar);
                                    if (nz2VarPerformRecompose != null) {
                                        list3.add(nz2VarPerformRecompose);
                                        u1h u1hVar3 = u1h.a;
                                    }
                                    eqaVar2.add(nz2Var);
                                }
                                list.clear();
                                if (eqaVar.isNotEmpty() || radVar3.j.isNotEmpty()) {
                                    synchronized (radVar3.d) {
                                        try {
                                            List knownCompositions = radVar3.getKnownCompositions();
                                            int size3 = knownCompositions.size();
                                            for (int i9 = 0; i9 < size3; i9++) {
                                                nz2 nz2Var2 = (nz2) knownCompositions.get(i9);
                                                if (!eqaVar2.contains(nz2Var2) && nz2Var2.observesAnyOf(set3)) {
                                                    list.add(nz2Var2);
                                                }
                                            }
                                            pqa pqaVar2 = radVar3.j;
                                            int size4 = pqaVar2.getSize();
                                            int i10 = 0;
                                            int i11 = 0;
                                            while (i10 < size4) {
                                                nz2 nz2Var3 = (nz2) pqaVar2.getContent()[i10];
                                                if (eqaVar2.contains(nz2Var3) || list.contains(nz2Var3)) {
                                                    set2 = set3;
                                                    if (i11 > 0) {
                                                        pqaVar2.getContent()[i10 - i11] = pqaVar2.getContent()[i10];
                                                    }
                                                } else {
                                                    set2 = set3;
                                                    list.add(nz2Var3);
                                                    i11++;
                                                }
                                                i10++;
                                                set3 = set2;
                                            }
                                            set = set3;
                                            int i12 = size4 - i11;
                                            q70.fill(pqaVar2.getContent(), (Object) null, i12, size4);
                                            pqaVar2.setSize(i12);
                                            u1h u1hVar4 = u1h.a;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                } else {
                                    set = set3;
                                }
                                if (list.isEmpty()) {
                                    try {
                                        o.invokeSuspend$fillToInsert(list2, radVar3);
                                        while (!list2.isEmpty()) {
                                            eqaVar3.plusAssign(radVar3.performInsertValues(list2, eqaVar));
                                            o.invokeSuspend$fillToInsert(list2, radVar3);
                                        }
                                    } catch (Exception e) {
                                        rad.a(radVar3, e, null, true, 2, null);
                                        o.invokeSuspend$clearRecompositionState(radVar3, list, list2, list3, eqaVar3, eqaVar4, eqaVar, eqaVar2);
                                        r1 = r2;
                                    }
                                }
                                BeginSection = r2;
                                set3 = set;
                                r2 = this;
                            } catch (Exception e2) {
                                rad.a(radVar3, e2, null, true, 2, null);
                                o.invokeSuspend$clearRecompositionState(radVar3, list, list2, list3, eqaVar3, eqaVar4, eqaVar, eqaVar2);
                                list.clear();
                                r1 = r2;
                            }
                        } catch (Throwable th5) {
                            list.clear();
                            throw th5;
                        }
                        agg.a.endSection(r1);
                    }
                    if (list3.isEmpty()) {
                        r2 = BeginSection;
                        if (eqaVar3.isNotEmpty()) {
                            eqaVar4.plusAssign(eqaVar3);
                            objArr = eqaVar3.b;
                            jArr = eqaVar3.a;
                            length = jArr.length - 2;
                            if (length >= 0) {
                                i = 0;
                                while (true) {
                                    j2 = jArr[i];
                                    radVar = radVar3;
                                    if ((j2 & ((~j2) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                        i2 = 8 - ((~(i - length)) >>> 31);
                                        i3 = 0;
                                        while (i3 < i2) {
                                            if ((j2 & 255) < 128) {
                                                ((nz2) objArr[(i << 3) + i3]).applyLateChanges();
                                            }
                                            j2 >>= 8;
                                            i3++;
                                            objArr = objArr;
                                        }
                                        objArr2 = objArr;
                                        if (i2 == 8) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        objArr2 = objArr;
                                    }
                                    if (i != length) {
                                        break;
                                        break;
                                    } else {
                                        i++;
                                        radVar3 = radVar;
                                        objArr = objArr2;
                                    }
                                }
                            } else {
                                radVar = radVar3;
                            }
                            eqaVar3.clear();
                        } else {
                            radVar = radVar3;
                        }
                        if (eqaVar4.isNotEmpty()) {
                            objArr3 = eqaVar4.b;
                            jArr2 = eqaVar4.a;
                            length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                i4 = 0;
                                while (true) {
                                    j3 = jArr2[i4];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        i5 = 8 - ((~(i4 - length2)) >>> 31);
                                        i6 = 0;
                                        while (i6 < i5) {
                                            if ((j3 & 255) < 128) {
                                                ((nz2) objArr3[(i4 << 3) + i6]).changesApplied();
                                            }
                                            j3 >>= 8;
                                            i6++;
                                            objArr3 = objArr3;
                                        }
                                        objArr4 = objArr3;
                                        if (i5 == 8) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        objArr4 = objArr3;
                                    }
                                    if (i4 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i4++;
                                        objArr3 = objArr4;
                                    }
                                }
                            }
                            eqaVar4.clear();
                        }
                        synchronized (radVar.d) {
                            radVar.deriveStateLocked();
                            j6f.e.notifyObjectsInitialized();
                            eqaVar2.clear();
                            eqaVar.clear();
                            radVar.p = null;
                            u1h u1hVar5 = u1h.a;
                            agg.a.endSection(r2);
                            return;
                        }
                    }
                    radVar3.b = radVar3.getChangeCount() + 1;
                    try {
                        int size5 = list3.size();
                        for (int i13 = 0; i13 < size5; i13++) {
                            eqaVar4.add(list3.get(i13));
                        }
                        int size6 = list3.size();
                        for (int i14 = 0; i14 < size6; i14++) {
                            list3.get(i14).applyChanges();
                        }
                        list3.clear();
                        r2 = BeginSection;
                        if (eqaVar3.isNotEmpty()) {
                            try {
                                try {
                                    eqaVar4.plusAssign(eqaVar3);
                                    objArr = eqaVar3.b;
                                    jArr = eqaVar3.a;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i = 0;
                                        while (true) {
                                            j2 = jArr[i];
                                            radVar = radVar3;
                                            if ((j2 & ((~j2) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i2 = 8 - ((~(i - length)) >>> 31);
                                                i3 = 0;
                                                while (i3 < i2) {
                                                    if ((j2 & 255) < 128) {
                                                        try {
                                                            ((nz2) objArr[(i << 3) + i3]).applyLateChanges();
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            rad.a(radVar, e, null, false, 6, null);
                                                            o.invokeSuspend$clearRecompositionState(radVar, list, list2, list3, eqaVar3, eqaVar4, eqaVar, eqaVar2);
                                                            eqaVar3.clear();
                                                            r1 = r2;
                                                            agg.a.endSection(r1);
                                                        }
                                                    }
                                                    j2 >>= 8;
                                                    i3++;
                                                    objArr = objArr;
                                                }
                                                objArr2 = objArr;
                                                if (i2 == 8) {
                                                    break;
                                                }
                                            } else {
                                                objArr2 = objArr;
                                            }
                                            if (i != length) {
                                                break;
                                            }
                                            i++;
                                            radVar3 = radVar;
                                            objArr = objArr2;
                                        }
                                    } else {
                                        radVar = radVar3;
                                    }
                                    eqaVar3.clear();
                                } catch (Exception e4) {
                                    e = e4;
                                    radVar = radVar3;
                                }
                            } catch (Throwable th6) {
                                eqaVar3.clear();
                                throw th6;
                            }
                        } else {
                            radVar = radVar3;
                        }
                        if (eqaVar4.isNotEmpty()) {
                            try {
                                try {
                                    objArr3 = eqaVar4.b;
                                    jArr2 = eqaVar4.a;
                                    length2 = jArr2.length - 2;
                                    if (length2 >= 0) {
                                        i4 = 0;
                                        while (true) {
                                            j3 = jArr2[i4];
                                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i5 = 8 - ((~(i4 - length2)) >>> 31);
                                                i6 = 0;
                                                while (i6 < i5) {
                                                    if ((j3 & 255) < 128) {
                                                        ((nz2) objArr3[(i4 << 3) + i6]).changesApplied();
                                                    }
                                                    j3 >>= 8;
                                                    i6++;
                                                    objArr3 = objArr3;
                                                }
                                                objArr4 = objArr3;
                                                if (i5 == 8) {
                                                    break;
                                                }
                                            } else {
                                                objArr4 = objArr3;
                                            }
                                            if (i4 != length2) {
                                                break;
                                            }
                                            i4++;
                                            objArr3 = objArr4;
                                        }
                                    }
                                    eqaVar4.clear();
                                } catch (Exception e5) {
                                    rad.a(radVar, e5, null, false, 6, null);
                                    o.invokeSuspend$clearRecompositionState(radVar, list, list2, list3, eqaVar3, eqaVar4, eqaVar, eqaVar2);
                                    eqaVar4.clear();
                                    r1 = r2;
                                    agg.a.endSection(r1);
                                }
                            } catch (Throwable th7) {
                                eqaVar4.clear();
                                throw th7;
                            }
                        }
                        synchronized (radVar.d) {
                            radVar.deriveStateLocked();
                        }
                        j6f.e.notifyObjectsInitialized();
                        eqaVar2.clear();
                        eqaVar.clear();
                        radVar.p = null;
                        u1h u1hVar6 = u1h.a;
                        agg.a.endSection(r2);
                        return;
                    } catch (Exception e6) {
                        r1 = BeginSection;
                        try {
                            rad.a(radVar3, e6, null, false, 6, null);
                            o.invokeSuspend$clearRecompositionState(radVar3, list, list2, list3, eqaVar3, eqaVar4, eqaVar, eqaVar2);
                            list3.clear();
                        } catch (Throwable th8) {
                            th = th8;
                            list3.clear();
                            throw th;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        list3.clear();
                        throw th;
                    }
                    agg.a.endSection(r1);
                } catch (Throwable th10) {
                    th = th10;
                    r2 = BeginSection;
                }
            }
        }

        public o(uy2<? super o> uy2Var) {
            super(3, uy2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:22:0x0083 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x0085 A[Catch: all -> 0x002b, LOOP:1: B:12:0x0043->B:23:0x0085, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x004e, B:16:0x005a, B:18:0x0064, B:19:0x0074, B:23:0x0085, B:24:0x008e, B:27:0x009b, B:29:0x00aa, B:31:0x00b6, B:33:0x00c0, B:34:0x00ca, B:38:0x00d6, B:39:0x00d9, B:42:0x00e9, B:44:0x00f8, B:46:0x0104, B:48:0x010e, B:49:0x011e, B:55:0x013a, B:56:0x013d), top: B:61:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x00d6 A[Catch: all -> 0x002b, LOOP:3: B:27:0x009b->B:38:0x00d6, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x004e, B:16:0x005a, B:18:0x0064, B:19:0x0074, B:23:0x0085, B:24:0x008e, B:27:0x009b, B:29:0x00aa, B:31:0x00b6, B:33:0x00c0, B:34:0x00ca, B:38:0x00d6, B:39:0x00d9, B:42:0x00e9, B:44:0x00f8, B:46:0x0104, B:48:0x010e, B:49:0x011e, B:55:0x013a, B:56:0x013d), top: B:61:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:65:0x008e A[EDGE_INSN: B:65:0x008e->B:24:0x008e BREAK  A[LOOP:1: B:12:0x0043->B:23:0x0085], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x00d9 A[EDGE_INSN: B:70:0x00d9->B:39:0x00d9 BREAK  A[LOOP:3: B:27:0x009b->B:38:0x00d6], SYNTHETIC] */
        public static final void invokeSuspend$clearRecompositionState(rad radVar, List<nz2> list, List<cka> list2, List<nz2> list3, eqa<nz2> eqaVar, eqa<nz2> eqaVar2, eqa<Object> eqaVar3, eqa<nz2> eqaVar4) {
            synchronized (radVar.d) {
                try {
                    list.clear();
                    list2.clear();
                    int size = list3.size();
                    for (int i = 0; i < size; i++) {
                        nz2 nz2Var = list3.get(i);
                        nz2Var.abandonChanges();
                        radVar.recordFailedCompositionLocked(nz2Var);
                    }
                    list3.clear();
                    Object[] objArr = eqaVar.b;
                    long[] jArr = eqaVar.a;
                    int length = jArr.length - 2;
                    long j = -9187201950435737472L;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j2 = jArr[i2];
                            long[] jArr2 = jArr;
                            if ((((~j2) << 7) & j2 & j) != j) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((j2 & 255) < 128) {
                                        nz2 nz2Var2 = (nz2) objArr[(i2 << 3) + i4];
                                        nz2Var2.abandonChanges();
                                        radVar.recordFailedCompositionLocked(nz2Var2);
                                    }
                                    j2 >>= 8;
                                }
                                if (i3 != 8) {
                                    break;
                                }
                                if (i2 != length) {
                                    break;
                                }
                                i2++;
                                jArr = jArr2;
                                j = -9187201950435737472L;
                            } else if (i2 != length) {
                                break;
                                break;
                            } else {
                                i2++;
                                jArr = jArr2;
                                j = -9187201950435737472L;
                            }
                        }
                    }
                    eqaVar.clear();
                    Object[] objArr2 = eqaVar2.b;
                    long[] jArr3 = eqaVar2.a;
                    int length2 = jArr3.length - 2;
                    if (length2 >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j3 = jArr3[i5];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length2) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8 - ((~(i5 - length2)) >>> 31);
                                for (int i7 = 0; i7 < i6; i7++) {
                                    if ((j3 & 255) < 128) {
                                        ((nz2) objArr2[(i5 << 3) + i7]).changesApplied();
                                    }
                                    j3 >>= 8;
                                }
                                if (i6 != 8) {
                                    break;
                                } else if (i5 != length2) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    eqaVar2.clear();
                    eqaVar3.clear();
                    Object[] objArr3 = eqaVar4.b;
                    long[] jArr4 = eqaVar4.a;
                    int length3 = jArr4.length - 2;
                    if (length3 >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j4 = jArr4[i8];
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8 - ((~(i8 - length3)) >>> 31);
                                for (int i10 = 0; i10 < i9; i10++) {
                                    if ((j4 & 255) < 128) {
                                        nz2 nz2Var3 = (nz2) objArr3[(i8 << 3) + i10];
                                        nz2Var3.abandonChanges();
                                        radVar.recordFailedCompositionLocked(nz2Var3);
                                    }
                                    j4 >>= 8;
                                }
                                if (i9 != 8) {
                                    break;
                                }
                            }
                            if (i8 == length3) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                    }
                    eqaVar4.clear();
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$fillToInsert(List<cka> list, rad radVar) {
            list.clear();
            synchronized (radVar.d) {
                try {
                    List list2 = radVar.l;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        list.add((cka) list2.get(i));
                    }
                    radVar.l.clear();
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.an6
        @k1b
        public final Object invoke(@dza r13 r13Var, @dza fia fiaVar, @k1b uy2<? super u1h> uy2Var) {
            o oVar = rad.this.new o(uy2Var);
            oVar.H = fiaVar;
            return oVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x00be  */
        /* JADX WARN: Code duplicated, block: B:15:0x00da A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x00db  */
        /* JADX WARN: Code duplicated, block: B:19:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:21:0x0138 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x0139  */
        /* JADX WARN: Code duplicated, block: B:25:0x0151  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0139 -> B:23:0x0142). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0151 -> B:24:0x014d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 361
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rad.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeConcurrentlyAndApplyChanges$2\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n+ 4 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1646:1\n33#2,7:1647\n485#3:1654\n486#3,6:1656\n492#3,2:1666\n495#3:1669\n496#3,7:1682\n89#4:1655\n89#4:1677\n89#4:1689\n33#5,4:1662\n38#5:1668\n460#6,7:1670\n467#6,4:1678\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeConcurrentlyAndApplyChanges$2\n*L\n880#1:1647,7\n893#1:1654\n893#1:1656,6\n893#1:1666,2\n893#1:1669\n893#1:1682,7\n893#1:1655\n894#1:1677\n906#1:1689\n893#1:1662,4\n893#1:1668\n893#1:1670,7\n893#1:1678,4\n*E\n"})
    @si3(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 1}, l = {890, 910, 911}, m = "invokeSuspend", n = {"recomposeCoroutineScope", "frameSignal", "frameLoop", "frameLoop"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class p extends yrf implements an6<r13, fia, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ y03 e;
        public final /* synthetic */ rad f;

        @p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1646:1\n89#2:1647\n1#3:1648\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2\n*L\n899#1:1647\n*E\n"})
        @si3(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ rad b;
            public final /* synthetic */ nz2 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(rad radVar, nz2 nz2Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = radVar;
                this.c = nz2Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                ko1 ko1VarDeriveStateLocked;
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                nz2 nz2VarPerformRecompose = this.b.performRecompose(this.c, null);
                Object obj2 = this.b.d;
                rad radVar = this.b;
                synchronized (obj2) {
                    if (nz2VarPerformRecompose != null) {
                        try {
                            radVar.k.add(nz2VarPerformRecompose);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    radVar.r--;
                    ko1VarDeriveStateLocked = radVar.deriveStateLocked();
                }
                if (ko1VarDeriveStateLocked != null) {
                    lpd.a aVar = lpd.b;
                    ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
                }
                return u1h.a;
            }
        }

        @si3(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$frameLoop$1", f = "Recomposer.kt", i = {}, l = {888}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ rad b;
            public final /* synthetic */ fia c;
            public final /* synthetic */ svc d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(rad radVar, fia fiaVar, svc svcVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = radVar;
                this.c = fiaVar;
                this.d = svcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, this.d, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    rad radVar = this.b;
                    fia fiaVar = this.c;
                    svc svcVar = this.d;
                    this.a = 1;
                    if (radVar.runFrameLoop(fiaVar, svcVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(y03 y03Var, rad radVar, uy2<? super p> uy2Var) {
            super(3, uy2Var);
            this.e = y03Var;
            this.f = radVar;
        }

        @Override // defpackage.an6
        @k1b
        public final Object invoke(@dza r13 r13Var, @dza fia fiaVar, @k1b uy2<? super u1h> uy2Var) {
            p pVar = new p(this.e, this.f, uy2Var);
            pVar.c = r13Var;
            pVar.d = fiaVar;
            return pVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x014d A[EDGE_INSN: B:101:0x014d->B:55:0x014d BREAK  A[LOOP:1: B:43:0x0111->B:50:0x0141], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:50:0x0141 A[LOOP:1: B:43:0x0111->B:50:0x0141, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:94:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00bc -> B:12:0x003a). Please report as a decompilation issue!!! */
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
                Method dump skipped, instruction units count: 446
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rad.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class q extends ah8 implements gm6<Object, u1h> {
        public final /* synthetic */ nz2 a;
        public final /* synthetic */ eqa<Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(nz2 nz2Var, eqa<Object> eqaVar) {
            super(1);
            this.a = nz2Var;
            this.b = eqaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Object obj) {
            this.a.recordWriteOf(obj);
            eqa<Object> eqaVar = this.b;
            if (eqaVar != null) {
                eqaVar.add(obj);
            }
        }
    }

    public rad(@dza y03 y03Var) {
        hc1 hc1Var = new hc1(new g());
        this.c = hc1Var;
        this.d = new Object();
        this.g = new ArrayList();
        this.i = new eqa<>(0, 1, null);
        this.j = new pqa<>(new nz2[16], 0);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.v = gff.MutableStateFlow(e.Inactive);
        tg2 tg2VarM5171Job = x68.m5171Job((s68) y03Var.get(s68.y));
        tg2VarM5171Job.invokeOnCompletion(new h());
        this.w = tg2VarM5171Job;
        this.x = y03Var.plus(hc1Var).plus(tg2VarM5171Job);
        this.y = new d();
    }

    public static /* synthetic */ void a(rad radVar, Exception exc, nz2 nz2Var, boolean z2, int i2, Object obj) throws Exception {
        if ((i2 & 2) != 0) {
            nz2Var = null;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        radVar.processCompositionError(exc, nz2Var, z2);
    }

    private final void addKnownCompositionLocked(nz2 nz2Var) {
        this.g.add(nz2Var);
        this.h = null;
    }

    private final void applyAndCheck(gqa gqaVar) {
        try {
            if (gqaVar.apply() instanceof l6f.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            gqaVar.dispose();
        } catch (Throwable th) {
            gqaVar.dispose();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitWorkAvailable(uy2<? super u1h> uy2Var) {
        mo1 mo1Var;
        if (getHasSchedulingWork()) {
            return u1h.a;
        }
        mo1 mo1Var2 = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var2.initCancellability();
        synchronized (this.d) {
            if (getHasSchedulingWork()) {
                mo1Var = mo1Var2;
            } else {
                this.q = mo1Var2;
                mo1Var = null;
            }
        }
        if (mo1Var != null) {
            lpd.a aVar = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
        Object result = mo1Var2.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    private final void clearKnownCompositionsLocked() {
        this.g.clear();
        this.h = t82.emptyList();
    }

    private final <T> T composing(nz2 nz2Var, eqa<Object> eqaVar, dm6<? extends T> dm6Var) {
        gqa gqaVarTakeMutableSnapshot = j6f.e.takeMutableSnapshot(readObserverOf(nz2Var), writeObserverOf(nz2Var, eqaVar));
        try {
            j6f j6fVarMakeCurrent = gqaVarTakeMutableSnapshot.makeCurrent();
            try {
                T tInvoke = dm6Var.invoke();
                wp7.finallyStart(1);
                gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                wp7.finallyEnd(1);
                wp7.finallyStart(1);
                applyAndCheck(gqaVarTakeMutableSnapshot);
                return tInvoke;
            } finally {
                wp7.finallyStart(1);
                gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                wp7.finallyEnd(1);
            }
        } catch (Throwable th) {
            wp7.finallyStart(1);
            applyAndCheck(gqaVarTakeMutableSnapshot);
            wp7.finallyEnd(1);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ko1<u1h> deriveStateLocked() {
        e eVar;
        int i2 = 0;
        int i3 = 1;
        oo3 oo3Var = null;
        if (this.v.getValue().compareTo(e.ShuttingDown) <= 0) {
            clearKnownCompositionsLocked();
            this.i = new eqa<>(i2, i3, oo3Var);
            this.j.clear();
            this.k.clear();
            this.l.clear();
            this.o = null;
            ko1<? super u1h> ko1Var = this.q;
            if (ko1Var != null) {
                ko1.a.cancel$default(ko1Var, null, 1, null);
            }
            this.q = null;
            this.t = null;
            return null;
        }
        if (this.t != null) {
            eVar = e.Inactive;
        } else if (this.e == null) {
            this.i = new eqa<>(i2, i3, oo3Var);
            this.j.clear();
            eVar = getHasBroadcastFrameClockAwaitersLocked() ? e.InactivePendingWork : e.Inactive;
        } else {
            eVar = (this.j.isNotEmpty() || this.i.isNotEmpty() || !this.k.isEmpty() || !this.l.isEmpty() || this.r > 0 || getHasBroadcastFrameClockAwaitersLocked()) ? e.PendingWork : e.Idle;
        }
        this.v.setValue(eVar);
        if (eVar != e.PendingWork) {
            return null;
        }
        ko1 ko1Var2 = this.q;
        this.q = null;
        return ko1Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void discardUnusedValues() {
        int i2;
        List listEmptyList;
        synchronized (this.d) {
            try {
                if (this.m.isEmpty()) {
                    listEmptyList = t82.emptyList();
                } else {
                    List listFlatten = u82.flatten(this.m.values());
                    this.m.clear();
                    listEmptyList = new ArrayList(listFlatten.size());
                    int size = listFlatten.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        cka ckaVar = (cka) listFlatten.get(i3);
                        listEmptyList.add(rtg.to(ckaVar, this.n.get(ckaVar)));
                    }
                    this.n.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = listEmptyList.size();
        for (i2 = 0; i2 < size2; i2++) {
            zvb zvbVar = (zvb) listEmptyList.get(i2);
            cka ckaVar2 = (cka) zvbVar.component1();
            bka bkaVar = (bka) zvbVar.component2();
            if (bkaVar != null) {
                ckaVar2.getComposition$runtime_release().disposeUnusedMovableContent(bkaVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasBroadcastFrameClockAwaiters() {
        boolean hasBroadcastFrameClockAwaitersLocked;
        synchronized (this.d) {
            hasBroadcastFrameClockAwaitersLocked = getHasBroadcastFrameClockAwaitersLocked();
        }
        return hasBroadcastFrameClockAwaitersLocked;
    }

    private final boolean getHasBroadcastFrameClockAwaitersLocked() {
        return !this.u && this.c.getHasAwaiters();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasConcurrentFrameWorkLocked() {
        return !this.k.isEmpty() || getHasBroadcastFrameClockAwaitersLocked();
    }

    private final boolean getHasFrameWorkLocked() {
        return this.j.isNotEmpty() || getHasBroadcastFrameClockAwaitersLocked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasSchedulingWork() {
        boolean z2;
        synchronized (this.d) {
            z2 = this.i.isNotEmpty() || this.j.isNotEmpty() || getHasBroadcastFrameClockAwaitersLocked();
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<nz2> getKnownCompositions() {
        List list = this.h;
        List list2 = list;
        if (list == null) {
            List<nz2> list3 = this.g;
            List listEmptyList = list3.isEmpty() ? t82.emptyList() : new ArrayList(list3);
            this.h = listEmptyList;
            list2 = listEmptyList;
        }
        return list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShouldKeepRecomposing() {
        boolean z2;
        synchronized (this.d) {
            z2 = this.s;
        }
        if (z2) {
            Iterator<s68> it = this.w.getChildren().iterator();
            while (it.hasNext()) {
                if (it.next().isActive()) {
                }
            }
            return false;
        }
        return true;
    }

    @qz3(message = "Replaced by currentState as a StateFlow", replaceWith = @bkd(expression = "currentState", imports = {}))
    public static /* synthetic */ void getState$annotations() {
    }

    private final void performInitialMovableContentInserts(nz2 nz2Var) {
        synchronized (this.d) {
            List<cka> list = this.l;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (t08.areEqual(list.get(i2).getComposition$runtime_release(), nz2Var)) {
                    u1h u1hVar = u1h.a;
                    ArrayList arrayList = new ArrayList();
                    performInitialMovableContentInserts$fillToInsert(arrayList, this, nz2Var);
                    while (!arrayList.isEmpty()) {
                        performInsertValues(arrayList, null);
                        performInitialMovableContentInserts$fillToInsert(arrayList, this, nz2Var);
                    }
                    return;
                }
            }
        }
    }

    private static final void performInitialMovableContentInserts$fillToInsert(List<cka> list, rad radVar, nz2 nz2Var) {
        list.clear();
        synchronized (radVar.d) {
            try {
                Iterator<cka> it = radVar.l.iterator();
                while (it.hasNext()) {
                    cka next = it.next();
                    if (t08.areEqual(next.getComposition$runtime_release(), nz2Var)) {
                        list.add(next);
                        it.remove();
                    }
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<nz2> performInsertValues(List<cka> list, eqa<Object> eqaVar) {
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            cka ckaVar = list.get(i2);
            nz2 composition$runtime_release = ckaVar.getComposition$runtime_release();
            Object arrayList2 = map.get(composition$runtime_release);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(composition$runtime_release, arrayList2);
            }
            ((ArrayList) arrayList2).add(ckaVar);
        }
        for (Map.Entry entry : map.entrySet()) {
            nz2 nz2Var = (nz2) entry.getKey();
            List list2 = (List) entry.getValue();
            qm2.runtimeCheck(!nz2Var.isComposing());
            gqa gqaVarTakeMutableSnapshot = j6f.e.takeMutableSnapshot(readObserverOf(nz2Var), writeObserverOf(nz2Var, eqaVar));
            try {
                j6f j6fVarMakeCurrent = gqaVarTakeMutableSnapshot.makeCurrent();
                try {
                    synchronized (this.d) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            cka ckaVar2 = (cka) list2.get(i3);
                            arrayList.add(rtg.to(ckaVar2, uad.removeLastMultiValue(this.m, ckaVar2.getContent$runtime_release())));
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        if (arrayList.get(i4).getSecond() != null) {
                            int size4 = arrayList.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                if (arrayList.get(i5).getSecond() == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i6 = 0; i6 < size5; i6++) {
                                        zvb<cka, cka> zvbVar = arrayList.get(i6);
                                        cka first = zvbVar.getSecond() == null ? zvbVar.getFirst() : null;
                                        if (first != null) {
                                            arrayList3.add(first);
                                        }
                                    }
                                    synchronized (this.d) {
                                        y82.addAll(this.l, arrayList3);
                                        u1h u1hVar = u1h.a;
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i7 = 0; i7 < size6; i7++) {
                                        zvb<cka, cka> zvbVar2 = arrayList.get(i7);
                                        if (zvbVar2.getSecond() != null) {
                                            arrayList4.add(zvbVar2);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    nz2Var.insertMovableContent(arrayList);
                    u1h u1hVar2 = u1h.a;
                    gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                    applyAndCheck(gqaVarTakeMutableSnapshot);
                } catch (Throwable th) {
                    gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                    throw th;
                }
            } catch (Throwable th2) {
                applyAndCheck(gqaVarTakeMutableSnapshot);
                throw th2;
            }
        }
        return d92.toList(map.keySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nz2 performRecompose(nz2 nz2Var, eqa<Object> eqaVar) {
        Set<nz2> set;
        if (nz2Var.isComposing() || nz2Var.isDisposed() || ((set = this.p) != null && set.contains(nz2Var))) {
            return null;
        }
        gqa gqaVarTakeMutableSnapshot = j6f.e.takeMutableSnapshot(readObserverOf(nz2Var), writeObserverOf(nz2Var, eqaVar));
        try {
            j6f j6fVarMakeCurrent = gqaVarTakeMutableSnapshot.makeCurrent();
            if (eqaVar != null) {
                try {
                    if (eqaVar.isNotEmpty()) {
                        nz2Var.prepareCompose(new j(eqaVar, nz2Var));
                    }
                } catch (Throwable th) {
                    gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                    throw th;
                }
            }
            boolean zRecompose = nz2Var.recompose();
            gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
            applyAndCheck(gqaVarTakeMutableSnapshot);
            if (zRecompose) {
                return nz2Var;
            }
            return null;
        } catch (Throwable th2) {
            applyAndCheck(gqaVarTakeMutableSnapshot);
            throw th2;
        }
    }

    private final void processCompositionError(Exception exc, nz2 nz2Var, boolean z2) throws Exception {
        int i2 = 0;
        if (!C.get().booleanValue() || (exc instanceof am2)) {
            synchronized (this.d) {
                c cVar = this.t;
                if (cVar != null) {
                    throw cVar.getCause();
                }
                this.t = new c(false, exc);
                u1h u1hVar = u1h.a;
            }
            throw exc;
        }
        synchronized (this.d) {
            try {
                de.logError("Error was captured in composition while live edit was enabled.", exc);
                this.k.clear();
                this.j.clear();
                this.i = new eqa<>(i2, 1, null);
                this.l.clear();
                this.m.clear();
                this.n.clear();
                this.t = new c(z2, exc);
                if (nz2Var != null) {
                    recordFailedCompositionLocked(nz2Var);
                }
                deriveStateLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final gm6<Object, u1h> readObserverOf(nz2 nz2Var) {
        return new k(nz2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object recompositionRunner(an6<? super r13, ? super fia, ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super u1h> uy2Var) {
        Object objWithContext = mf1.withContext(this.c, new l(an6Var, gia.getMonotonicFrameClock(uy2Var.getContext()), null), uy2Var);
        return objWithContext == w08.getCOROUTINE_SUSPENDED() ? objWithContext : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean recordComposerModifications() {
        List<nz2> knownCompositions;
        boolean hasFrameWorkLocked;
        synchronized (this.d) {
            if (this.i.isEmpty()) {
                return getHasFrameWorkLocked();
            }
            Set<? extends Object> setWrapIntoSet = r5e.wrapIntoSet(this.i);
            oo3 oo3Var = null;
            int i2 = 1;
            int i3 = 0;
            this.i = new eqa<>(i3, i2, oo3Var);
            synchronized (this.d) {
                knownCompositions = getKnownCompositions();
            }
            try {
                int size = knownCompositions.size();
                for (int i4 = 0; i4 < size; i4++) {
                    knownCompositions.get(i4).recordModificationsOf(setWrapIntoSet);
                    if (this.v.getValue().compareTo(e.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.d) {
                    this.i = new eqa<>(i3, i2, oo3Var);
                    u1h u1hVar = u1h.a;
                }
                synchronized (this.d) {
                    if (deriveStateLocked() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    hasFrameWorkLocked = getHasFrameWorkLocked();
                }
                return hasFrameWorkLocked;
            } catch (Throwable th) {
                synchronized (this.d) {
                    this.i.addAll(setWrapIntoSet);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFailedCompositionLocked(nz2 nz2Var) {
        List arrayList = this.o;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.o = arrayList;
        }
        if (!arrayList.contains(nz2Var)) {
            arrayList.add(nz2Var);
        }
        removeKnownCompositionLocked(nz2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerRunnerJob(s68 s68Var) {
        synchronized (this.d) {
            Throwable th = this.f;
            if (th != null) {
                throw th;
            }
            if (this.v.getValue().compareTo(e.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.e != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.e = s68Var;
            deriveStateLocked();
        }
    }

    private final void removeKnownCompositionLocked(nz2 nz2Var) {
        this.g.remove(nz2Var);
        this.h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c resetErrorState() {
        c cVar;
        synchronized (this.d) {
            cVar = this.t;
            if (cVar != null) {
                this.t = null;
                deriveStateLocked();
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryFailedCompositions() {
        List<nz2> list;
        int i2;
        synchronized (this.d) {
            list = this.o;
            this.o = null;
        }
        if (list == null) {
            return;
        }
        while (true) {
            i2 = 0;
            try {
                if (list.isEmpty()) {
                    break;
                }
                nz2 nz2Var = (nz2) y82.removeLast(list);
                if (nz2Var instanceof nn2) {
                    nz2Var.invalidateAll();
                    nz2Var.setContent(((nn2) nz2Var).getComposable());
                    if (this.t != null) {
                        break;
                    }
                }
            } catch (Throwable th) {
                if (!list.isEmpty()) {
                    synchronized (this.d) {
                        try {
                            int size = list.size();
                            while (i2 < size) {
                                recordFailedCompositionLocked(list.get(i2));
                                i2++;
                            }
                            u1h u1hVar = u1h.a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                throw th;
            }
        }
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.d) {
            try {
                int size2 = list.size();
                while (i2 < size2) {
                    recordFailedCompositionLocked(list.get(i2));
                    i2++;
                }
                u1h u1hVar2 = u1h.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a2 -> B:13:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runFrameLoop(defpackage.fia r8, defpackage.svc r9, defpackage.uy2<? super defpackage.u1h> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof rad.m
            if (r0 == 0) goto L13
            r0 = r10
            rad$m r0 = (rad.m) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            rad$m r0 = new rad$m
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.C
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L65
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.e
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.d
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.c
            svc r2 = (defpackage.svc) r2
            java.lang.Object r5 = r0.b
            fia r5 = (defpackage.fia) r5
            java.lang.Object r6 = r0.a
            rad r6 = (defpackage.rad) r6
            defpackage.opd.throwOnFailure(r10)
        L3f:
            r10 = r9
            r9 = r2
            r2 = r8
            r8 = r5
            r5 = r6
            goto L73
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.e
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.d
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.c
            svc r2 = (defpackage.svc) r2
            java.lang.Object r5 = r0.b
            fia r5 = (defpackage.fia) r5
            java.lang.Object r6 = r0.a
            rad r6 = (defpackage.rad) r6
            defpackage.opd.throwOnFailure(r10)
            goto L8d
        L65:
            defpackage.opd.throwOnFailure(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5 = r7
        L73:
            java.lang.Object r6 = r5.d
            r0.a = r5
            r0.b = r8
            r0.c = r9
            r0.d = r10
            r0.e = r2
            r0.C = r4
            java.lang.Object r6 = r9.awaitFrameRequest(r6, r0)
            if (r6 != r1) goto L88
            return r1
        L88:
            r6 = r5
            r5 = r8
            r8 = r2
            r2 = r9
            r9 = r10
        L8d:
            rad$n r10 = new rad$n
            r10.<init>(r9, r8, r2)
            r0.a = r6
            r0.b = r5
            r0.c = r2
            r0.d = r9
            r0.e = r8
            r0.C = r3
            java.lang.Object r10 = r5.withFrameNanos(r10, r0)
            if (r10 != r1) goto L3f
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rad.runFrameLoop(fia, svc, uy2):java.lang.Object");
    }

    private final gm6<Object, u1h> writeObserverOf(nz2 nz2Var, eqa<Object> eqaVar) {
        return new q(nz2Var, eqaVar);
    }

    @dza
    public final tad asRecomposerInfo() {
        return this.y;
    }

    @k1b
    public final Object awaitIdle(@dza uy2<? super u1h> uy2Var) {
        Object objCollect = mv5.collect(mv5.takeWhile(getCurrentState(), new f(null)), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    public final void cancel() {
        synchronized (this.d) {
            try {
                if (this.v.getValue().compareTo(e.Idle) >= 0) {
                    this.v.setValue(e.ShuttingDown);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        s68.a.cancel$default((s68) this.w, (CancellationException) null, 1, (Object) null);
    }

    public final void close() {
        if (this.w.complete()) {
            synchronized (this.d) {
                this.s = true;
                u1h u1hVar = u1h.a;
            }
        }
    }

    @Override // defpackage.jn2
    @sk2(scheme = "[0[0]]")
    public void composeInitial$runtime_release(@dza nz2 nz2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) throws Exception {
        boolean zIsComposing = nz2Var.isComposing();
        try {
            j6f.a aVar = j6f.e;
            gqa gqaVarTakeMutableSnapshot = aVar.takeMutableSnapshot(readObserverOf(nz2Var), writeObserverOf(nz2Var, null));
            try {
                j6f j6fVarMakeCurrent = gqaVarTakeMutableSnapshot.makeCurrent();
                try {
                    nz2Var.composeContent(wm6Var);
                    u1h u1hVar = u1h.a;
                    gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                    applyAndCheck(gqaVarTakeMutableSnapshot);
                    if (!zIsComposing) {
                        aVar.notifyObjectsInitialized();
                    }
                    synchronized (this.d) {
                        if (this.v.getValue().compareTo(e.ShuttingDown) > 0 && !getKnownCompositions().contains(nz2Var)) {
                            addKnownCompositionLocked(nz2Var);
                        }
                    }
                    try {
                        performInitialMovableContentInserts(nz2Var);
                        try {
                            nz2Var.applyChanges();
                            nz2Var.applyLateChanges();
                            if (zIsComposing) {
                                return;
                            }
                            aVar.notifyObjectsInitialized();
                        } catch (Exception e2) {
                            a(this, e2, null, false, 6, null);
                        }
                    } catch (Exception e3) {
                        processCompositionError(e3, nz2Var, true);
                    }
                } catch (Throwable th) {
                    gqaVarTakeMutableSnapshot.restoreCurrent(j6fVarMakeCurrent);
                    throw th;
                }
            } catch (Throwable th2) {
                applyAndCheck(gqaVarTakeMutableSnapshot);
                throw th2;
            }
        } catch (Exception e4) {
            processCompositionError(e4, nz2Var, true);
        }
    }

    @Override // defpackage.jn2
    public void deletedMovableContent$runtime_release(@dza cka ckaVar) {
        synchronized (this.d) {
            uad.addMultiValue(this.m, ckaVar.getContent$runtime_release(), ckaVar);
        }
    }

    public final long getChangeCount() {
        return this.b;
    }

    @Override // defpackage.jn2
    public boolean getCollectingCallByInformation$runtime_release() {
        return C.get().booleanValue();
    }

    @Override // defpackage.jn2
    public boolean getCollectingParameterInformation$runtime_release() {
        return false;
    }

    @Override // defpackage.jn2
    public boolean getCollectingSourceInformation$runtime_release() {
        return false;
    }

    @Override // defpackage.jn2
    public int getCompoundHashKey$runtime_release() {
        return 1000;
    }

    @dza
    public final eff<e> getCurrentState() {
        return this.v;
    }

    @Override // defpackage.jn2
    @dza
    public y03 getEffectCoroutineContext() {
        return this.x;
    }

    public final boolean getHasPendingWork() {
        boolean z2;
        synchronized (this.d) {
            z2 = this.i.isNotEmpty() || this.j.isNotEmpty() || this.r > 0 || !this.k.isEmpty() || getHasBroadcastFrameClockAwaitersLocked();
        }
        return z2;
    }

    @Override // defpackage.jn2
    @dza
    public y03 getRecomposeCoroutineContext$runtime_release() {
        return tr4.a;
    }

    @dza
    public final iu5<e> getState() {
        return getCurrentState();
    }

    @Override // defpackage.jn2
    public void insertMovableContent$runtime_release(@dza cka ckaVar) {
        ko1<u1h> ko1VarDeriveStateLocked;
        synchronized (this.d) {
            this.l.add(ckaVar);
            ko1VarDeriveStateLocked = deriveStateLocked();
        }
        if (ko1VarDeriveStateLocked != null) {
            lpd.a aVar = lpd.b;
            ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    @Override // defpackage.jn2
    public void invalidate$runtime_release(@dza nz2 nz2Var) {
        ko1<u1h> ko1VarDeriveStateLocked;
        synchronized (this.d) {
            if (this.j.contains(nz2Var)) {
                ko1VarDeriveStateLocked = null;
            } else {
                this.j.add(nz2Var);
                ko1VarDeriveStateLocked = deriveStateLocked();
            }
        }
        if (ko1VarDeriveStateLocked != null) {
            lpd.a aVar = lpd.b;
            ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    @Override // defpackage.jn2
    public void invalidateScope$runtime_release(@dza nad nadVar) {
        ko1<u1h> ko1VarDeriveStateLocked;
        synchronized (this.d) {
            this.i.add(nadVar);
            ko1VarDeriveStateLocked = deriveStateLocked();
        }
        if (ko1VarDeriveStateLocked != null) {
            lpd.a aVar = lpd.b;
            ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    @k1b
    public final Object join(@dza uy2<? super u1h> uy2Var) {
        Object objFirst = mv5.first(getCurrentState(), new i(null), uy2Var);
        return objFirst == w08.getCOROUTINE_SUSPENDED() ? objFirst : u1h.a;
    }

    @Override // defpackage.jn2
    public void movableContentStateReleased$runtime_release(@dza cka ckaVar, @dza bka bkaVar) {
        synchronized (this.d) {
            this.n.put(ckaVar, bkaVar);
            u1h u1hVar = u1h.a;
        }
    }

    @Override // defpackage.jn2
    @k1b
    public bka movableContentStateResolve$runtime_release(@dza cka ckaVar) {
        bka bkaVarRemove;
        synchronized (this.d) {
            bkaVarRemove = this.n.remove(ckaVar);
        }
        return bkaVarRemove;
    }

    public final void pauseCompositionFrameClock() {
        synchronized (this.d) {
            this.u = true;
            u1h u1hVar = u1h.a;
        }
    }

    @Override // defpackage.jn2
    public void recordInspectionTable$runtime_release(@dza Set<ln2> set) {
    }

    @Override // defpackage.jn2
    public void registerComposition$runtime_release(@dza nz2 nz2Var) {
    }

    @Override // defpackage.jn2
    public void reportRemovedComposition$runtime_release(@dza nz2 nz2Var) {
        synchronized (this.d) {
            try {
                Set linkedHashSet = this.p;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.p = linkedHashSet;
                }
                linkedHashSet.add(nz2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void resumeCompositionFrameClock() {
        ko1<u1h> ko1VarDeriveStateLocked;
        synchronized (this.d) {
            if (this.u) {
                this.u = false;
                ko1VarDeriveStateLocked = deriveStateLocked();
            } else {
                ko1VarDeriveStateLocked = null;
            }
        }
        if (ko1VarDeriveStateLocked != null) {
            lpd.a aVar = lpd.b;
            ko1VarDeriveStateLocked.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    @k1b
    public final Object runRecomposeAndApplyChanges(@dza uy2<? super u1h> uy2Var) {
        Object objRecompositionRunner = recompositionRunner(new o(null), uy2Var);
        return objRecompositionRunner == w08.getCOROUTINE_SUSPENDED() ? objRecompositionRunner : u1h.a;
    }

    @k1b
    @m55
    public final Object runRecomposeConcurrentlyAndApplyChanges(@dza y03 y03Var, @dza uy2<? super u1h> uy2Var) {
        Object objRecompositionRunner = recompositionRunner(new p(y03Var, this, null), uy2Var);
        return objRecompositionRunner == w08.getCOROUTINE_SUSPENDED() ? objRecompositionRunner : u1h.a;
    }

    @Override // defpackage.jn2
    public void unregisterComposition$runtime_release(@dza nz2 nz2Var) {
        synchronized (this.d) {
            removeKnownCompositionLocked(nz2Var);
            this.j.remove(nz2Var);
            this.k.remove(nz2Var);
            u1h u1hVar = u1h.a;
        }
    }

    private final void recordComposerModifications(gm6<? super nz2, u1h> gm6Var) {
        eqa eqaVar;
        int i2;
        synchronized (this.d) {
            int i3 = 1;
            try {
                eqaVar = this.i;
                i2 = 0;
                if (eqaVar.isNotEmpty()) {
                    this.i = new eqa(i2, i3, null);
                }
                wp7.finallyStart(1);
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
        wp7.finallyEnd(1);
        Set<? extends Object> setWrapIntoSet = r5e.wrapIntoSet(eqaVar);
        if (!setWrapIntoSet.isEmpty()) {
            List knownCompositions = getKnownCompositions();
            int size = knownCompositions.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((nz2) knownCompositions.get(i4)).recordModificationsOf(setWrapIntoSet);
            }
        }
        pqa pqaVar = this.j;
        int size2 = pqaVar.getSize();
        if (size2 > 0) {
            Object[] content = pqaVar.getContent();
            do {
                gm6Var.invoke(content[i2]);
                i2++;
            } while (i2 < size2);
        }
        this.j.clear();
        synchronized (this.d) {
            try {
                if (deriveStateLocked() == null) {
                    u1h u1hVar = u1h.a;
                    wp7.finallyStart(1);
                } else {
                    throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                }
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th2;
            }
        }
        wp7.finallyEnd(1);
    }
}
