package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 4 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 5 Trace.kt\nandroidx/compose/runtime/TraceKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 8 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 9 Composer.kt\nandroidx/compose/runtime/GroupKind\n+ 10 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n+ 11 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 12 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 13 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 14 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 15 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 16 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,4582:1\n3958#1,3:4592\n3971#1:4595\n3972#1:4597\n3962#1,11:4598\n3958#1,3:4636\n3971#1:4639\n3972#1:4641\n3962#1,11:4642\n3981#1,3:4655\n3994#1:4658\n3995#1:4660\n3985#1,11:4661\n3981#1,3:4672\n3994#1:4675\n3995#1:4677\n3985#1,11:4678\n3958#1,3:4690\n3971#1:4693\n3972#1:4695\n3962#1,11:4696\n3981#1,3:4707\n3994#1:4710\n3995#1:4712\n3985#1,11:4713\n3444#1,8:4758\n3453#1,3:4781\n3971#1:4900\n3972#1:4902\n3971#1:4903\n3972#1:4905\n3971#1:4906\n3972#1:4908\n3971#1:4909\n3972#1:4911\n3994#1:4913\n3995#1:4915\n3994#1:4916\n3995#1:4918\n3994#1:4919\n3995#1:4921\n3994#1:4922\n3995#1:4924\n1#2:4583\n158#3,8:4584\n158#3,8:4746\n158#3,4:4754\n163#3,3:4784\n158#3,4:4878\n163#3,3:4890\n26#4:4596\n26#4:4640\n22#4:4659\n22#4:4676\n26#4:4689\n26#4:4694\n22#4:4711\n26#4:4901\n26#4:4904\n26#4:4907\n26#4:4910\n26#4:4912\n22#4:4914\n22#4:4917\n22#4:4920\n22#4:4923\n22#4:4925\n46#5,5:4609\n46#5,3:4825\n50#5:4863\n4551#6,7:4614\n4551#6,7:4621\n4551#6,7:4724\n4551#6,7:4731\n4551#6,7:4797\n4551#6,7:4804\n4551#6,7:4811\n4551#6,7:4818\n4551#6,7:4864\n4551#6,7:4871\n4551#6,7:4893\n33#7,7:4628\n82#8:4635\n4468#9:4653\n4469#9:4654\n182#10,4:4738\n182#10,4:4766\n192#10,8:4770\n187#10,3:4778\n187#10,3:4788\n182#10,8:4882\n33#11,4:4742\n38#11:4787\n33#11,6:4791\n82#11,3:4926\n33#11,4:4929\n85#11,2:4933\n38#11:4935\n87#11:4936\n391#12,4:4828\n363#12,6:4832\n373#12,3:4839\n376#12,2:4843\n396#12,2:4845\n379#12,6:4847\n398#12:4853\n1810#13:4838\n1672#13:4842\n392#14,6:4854\n398#14,2:4861\n48#15:4860\n1855#16,2:4937\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n*L\n1493#1:4592,3\n1493#1:4595\n1493#1:4597\n1493#1:4598,11\n2455#1:4636,3\n2455#1:4639\n2455#1:4641\n2455#1:4642,11\n2602#1:4655,3\n2602#1:4658\n2602#1:4660\n2602#1:4661,11\n2610#1:4672,3\n2610#1:4675\n2610#1:4677\n2610#1:4678,11\n3112#1:4690,3\n3112#1:4693\n3112#1:4695\n3112#1:4696,11\n3116#1:4707,3\n3116#1:4710\n3116#1:4712\n3116#1:4713,11\n3407#1:4758,8\n3407#1:4781,3\n3960#1:4900\n3960#1:4902\n3962#1:4903\n3962#1:4905\n3964#1:4906\n3964#1:4908\n3966#1:4909\n3966#1:4911\n3983#1:4913\n3983#1:4915\n3985#1:4916\n3985#1:4918\n3987#1:4919\n3987#1:4921\n3989#1:4922\n3989#1:4924\n1428#1:4584,8\n3348#1:4746,8\n3406#1:4754,4\n3406#1:4784,3\n3771#1:4878,4\n3771#1:4890,3\n1493#1:4596\n2455#1:4640\n2602#1:4659\n2610#1:4676\n3056#1:4689\n3112#1:4694\n3116#1:4711\n3960#1:4901\n3962#1:4904\n3964#1:4907\n3966#1:4910\n3971#1:4912\n3983#1:4914\n3985#1:4917\n3987#1:4920\n3989#1:4923\n3994#1:4925\n1753#1:4609,5\n3561#1:4825,3\n3561#1:4863\n1826#1:4614,7\n1839#1:4621,7\n3130#1:4724,7\n3143#1:4731,7\n3519#1:4797,7\n3524#1:4804,7\n3540#1:4811,7\n3560#1:4818,7\n3626#1:4864,7\n3633#1:4871,7\n3783#1:4893,7\n1886#1:4628,7\n2256#1:4635\n2461#1:4653\n2485#1:4654\n3325#1:4738,4\n3412#1:4766,4\n3413#1:4770,8\n3412#1:4778,3\n3325#1:4788,3\n3773#1:4882,8\n3327#1:4742,4\n3327#1:4787\n3471#1:4791,6\n3682#1:4926,3\n3682#1:4929,4\n3682#1:4933,2\n3682#1:4935\n3682#1:4936\n3564#1:4828,4\n3564#1:4832,6\n3564#1:4839,3\n3564#1:4843,2\n3564#1:4845,2\n3564#1:4847,6\n3564#1:4853\n3564#1:4838\n3564#1:4842\n3590#1:4854,6\n3590#1:4861,2\n3590#1:4860\n3714#1:4937,2\n*E\n"})
public final class om2 implements jm2 {
    public static final int T = 8;
    public int B;
    public int C;
    public boolean D;

    @dza
    public final c E;

    @dza
    public final hdf<nad> F;
    public boolean G;
    public boolean H;

    @dza
    public c5f I;

    @dza
    public d5f J;

    @dza
    public g5f K;
    public boolean L;

    @k1b
    public r9c M;

    @k1b
    public vr1 N;

    @dza
    public final lm2 O;

    @dza
    public ao P;

    @dza
    public gr5 Q;
    public boolean R;
    public int S;

    @dza
    public final l40<?> b;

    @dza
    public final jn2 c;

    @dza
    public final d5f d;

    @dza
    public final Set<cgd> e;

    @dza
    public vr1 f;

    @dza
    public vr1 g;

    @dza
    public final nz2 h;

    @k1b
    public l5c j;
    public int k;
    public int l;
    public int m;

    @k1b
    public int[] o;

    @k1b
    public poa p;
    public boolean q;
    public boolean r;
    public boolean s;

    @k1b
    public bu7<r9c> w;
    public boolean x;
    public boolean z;

    @dza
    public final hdf<l5c> i = new hdf<>();

    @dza
    public final bv7 n = new bv7();

    @dza
    public final List<n18> t = new ArrayList();

    @dza
    public final bv7 u = new bv7();

    @dza
    public r9c v = s9c.persistentCompositionLocalHashMapOf();

    @dza
    public final bv7 y = new bv7();
    public int A = -1;

    public static final class a implements zqd {

        @dza
        public final b a;

        public a(@dza b bVar) {
            this.a = bVar;
        }

        @dza
        public final b getRef() {
            return this.a;
        }

        @Override // defpackage.cgd
        public void onAbandoned() {
            this.a.dispose();
        }

        @Override // defpackage.cgd
        public void onForgotten() {
            this.a.dispose();
        }

        @Override // defpackage.cgd
        public void onRemembered() {
        }
    }

    @p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$CompositionContextImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,4582:1\n1855#2,2:4583\n81#3:4585\n107#3,2:4586\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$CompositionContextImpl\n*L\n3849#1:4583,2\n3899#1:4585\n3899#1:4586,2\n*E\n"})
    public final class b extends jn2 {
        public final int b;
        public final boolean c;
        public final boolean d;

        @k1b
        public final bo2 e;

        @k1b
        public Set<Set<ln2>> f;

        @dza
        public final Set<om2> g = new LinkedHashSet();

        @dza
        public final jqa h = j7f.mutableStateOf(s9c.persistentCompositionLocalHashMapOf(), j7f.referentialEqualityPolicy());

        public b(int i, boolean z, @k1b boolean z2, bo2 bo2Var) {
            this.b = i;
            this.c = z;
            this.d = z2;
            this.e = bo2Var;
        }

        private final r9c getCompositionLocalScope() {
            return (r9c) this.h.getValue();
        }

        public static /* synthetic */ void getRecomposeCoroutineContext$runtime_release$annotations() {
        }

        private final void setCompositionLocalScope(r9c r9cVar) {
            this.h.setValue(r9cVar);
        }

        @Override // defpackage.jn2
        @sk2(scheme = "[0[0]]")
        public void composeInitial$runtime_release(@dza nz2 nz2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            om2.this.c.composeInitial$runtime_release(nz2Var, wm6Var);
        }

        @Override // defpackage.jn2
        public void deletedMovableContent$runtime_release(@dza cka ckaVar) {
            om2.this.c.deletedMovableContent$runtime_release(ckaVar);
        }

        public final void dispose() {
            if (this.g.isEmpty()) {
                return;
            }
            Set<Set<ln2>> set = this.f;
            if (set != null) {
                for (om2 om2Var : this.g) {
                    Iterator<Set<ln2>> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().remove(om2Var.d);
                    }
                }
            }
            this.g.clear();
        }

        @Override // defpackage.jn2
        public void doneComposing$runtime_release() {
            om2.this.B--;
        }

        @Override // defpackage.jn2
        public boolean getCollectingCallByInformation$runtime_release() {
            return om2.this.c.getCollectingCallByInformation$runtime_release();
        }

        @Override // defpackage.jn2
        public boolean getCollectingParameterInformation$runtime_release() {
            return this.c;
        }

        @Override // defpackage.jn2
        public boolean getCollectingSourceInformation$runtime_release() {
            return this.d;
        }

        @dza
        public final Set<om2> getComposers() {
            return this.g;
        }

        @Override // defpackage.jn2
        @dza
        public r9c getCompositionLocalScope$runtime_release() {
            return getCompositionLocalScope();
        }

        @Override // defpackage.jn2
        public int getCompoundHashKey$runtime_release() {
            return this.b;
        }

        @Override // defpackage.jn2
        @dza
        public y03 getEffectCoroutineContext() {
            return om2.this.c.getEffectCoroutineContext();
        }

        @k1b
        public final Set<Set<ln2>> getInspectionTables() {
            return this.f;
        }

        @Override // defpackage.jn2
        @k1b
        public bo2 getObserverHolder$runtime_release() {
            return this.e;
        }

        @Override // defpackage.jn2
        @dza
        public y03 getRecomposeCoroutineContext$runtime_release() {
            return on2.getRecomposeCoroutineContext(om2.this.getComposition());
        }

        @Override // defpackage.jn2
        public void insertMovableContent$runtime_release(@dza cka ckaVar) {
            om2.this.c.insertMovableContent$runtime_release(ckaVar);
        }

        @Override // defpackage.jn2
        public void invalidate$runtime_release(@dza nz2 nz2Var) {
            om2.this.c.invalidate$runtime_release(om2.this.getComposition());
            om2.this.c.invalidate$runtime_release(nz2Var);
        }

        @Override // defpackage.jn2
        public void invalidateScope$runtime_release(@dza nad nadVar) {
            om2.this.c.invalidateScope$runtime_release(nadVar);
        }

        @Override // defpackage.jn2
        public void movableContentStateReleased$runtime_release(@dza cka ckaVar, @dza bka bkaVar) {
            om2.this.c.movableContentStateReleased$runtime_release(ckaVar, bkaVar);
        }

        @Override // defpackage.jn2
        @k1b
        public bka movableContentStateResolve$runtime_release(@dza cka ckaVar) {
            return om2.this.c.movableContentStateResolve$runtime_release(ckaVar);
        }

        @Override // defpackage.jn2
        public void recordInspectionTable$runtime_release(@dza Set<ln2> set) {
            Set hashSet = this.f;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f = hashSet;
            }
            hashSet.add(set);
        }

        @Override // defpackage.jn2
        public void registerComposer$runtime_release(@dza jm2 jm2Var) {
            t08.checkNotNull(jm2Var, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.registerComposer$runtime_release((om2) jm2Var);
            this.g.add(jm2Var);
        }

        @Override // defpackage.jn2
        public void registerComposition$runtime_release(@dza nz2 nz2Var) {
            om2.this.c.registerComposition$runtime_release(nz2Var);
        }

        @Override // defpackage.jn2
        public void reportRemovedComposition$runtime_release(@dza nz2 nz2Var) {
            om2.this.c.reportRemovedComposition$runtime_release(nz2Var);
        }

        public final void setInspectionTables(@k1b Set<Set<ln2>> set) {
            this.f = set;
        }

        @Override // defpackage.jn2
        public void startComposing$runtime_release() {
            om2.this.B++;
        }

        @Override // defpackage.jn2
        public void unregisterComposer$runtime_release(@dza jm2 jm2Var) {
            Set<Set<ln2>> set = this.f;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    t08.checkNotNull(jm2Var, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((om2) jm2Var).d);
                }
            }
            kug.asMutableCollection(this.g).remove(jm2Var);
        }

        @Override // defpackage.jn2
        public void unregisterComposition$runtime_release(@dza nz2 nz2Var) {
            om2.this.c.unregisterComposition$runtime_release(nz2Var);
        }

        public final void updateCompositionLocalScope(@dza r9c r9cVar) {
            setCompositionLocalScope(r9cVar);
        }
    }

    public static final class c implements a04 {
        public c() {
        }

        @Override // defpackage.a04
        public void done(@dza zz3<?> zz3Var) {
            om2.this.B--;
        }

        @Override // defpackage.a04
        public void start(@dza zz3<?> zz3Var) {
            om2.this.B++;
        }
    }

    @p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$insertMovableContentGuarded$1$1$1$1\n+ 2 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n*L\n1#1,4582:1\n182#2,4:4583\n192#2,8:4595\n187#2,3:4606\n3444#3,8:4587\n3453#3,3:4603\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$insertMovableContentGuarded$1$1$1$1\n*L\n3353#1:4583,4\n3355#1:4595,8\n3353#1:4606,3\n3354#1:4587,8\n3354#1:4603,3\n*E\n"})
    public static final class d extends ah8 implements dm6<u1h> {
        public final /* synthetic */ vr1 b;
        public final /* synthetic */ c5f c;
        public final /* synthetic */ cka d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(vr1 vr1Var, c5f c5fVar, cka ckaVar) {
            super(0);
            this.b = vr1Var;
            this.c = c5fVar;
            this.d = ckaVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            lm2 lm2Var = om2.this.O;
            vr1 vr1Var = this.b;
            om2 om2Var = om2.this;
            c5f c5fVar = this.c;
            cka ckaVar = this.d;
            vr1 changeList = lm2Var.getChangeList();
            try {
                lm2Var.setChangeList(vr1Var);
                c5f reader$runtime_release = om2Var.getReader$runtime_release();
                int[] iArr = om2Var.o;
                bu7 bu7Var = om2Var.w;
                om2Var.o = null;
                om2Var.w = null;
                try {
                    om2Var.setReader$runtime_release(c5fVar);
                    lm2 lm2Var2 = om2Var.O;
                    boolean implicitRootStart = lm2Var2.getImplicitRootStart();
                    try {
                        lm2Var2.setImplicitRootStart(false);
                        om2Var.invokeMovableContentLambda(ckaVar.getContent$runtime_release(), ckaVar.getLocals$runtime_release(), ckaVar.getParameter$runtime_release(), true);
                        lm2Var2.setImplicitRootStart(implicitRootStart);
                        u1h u1hVar = u1h.a;
                        om2Var.setReader$runtime_release(reader$runtime_release);
                        om2Var.o = iArr;
                        om2Var.w = bu7Var;
                        lm2Var.setChangeList(changeList);
                    } catch (Throwable th) {
                        lm2Var2.setImplicitRootStart(implicitRootStart);
                        throw th;
                    }
                } catch (Throwable th2) {
                    om2Var.setReader$runtime_release(reader$runtime_release);
                    om2Var.o = iArr;
                    om2Var.w = bu7Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                lm2Var.setChangeList(changeList);
                throw th3;
            }
        }
    }

    public static final class e extends ah8 implements dm6<u1h> {
        public final /* synthetic */ cka b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(cka ckaVar) {
            super(0);
            this.b = ckaVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            om2.this.invokeMovableContentLambda(this.b.getContent$runtime_release(), this.b.getLocals$runtime_release(), this.b.getParameter$runtime_release(), true);
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ zja<Object> a;
        public final /* synthetic */ Object b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(zja<Object> zjaVar, Object obj) {
            super(2);
            this.a = zjaVar;
            this.b = obj;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(316014703, i, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3291)");
            }
            this.a.getContent().invoke(this.b, jm2Var, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public om2(@dza l40<?> l40Var, @dza jn2 jn2Var, @dza d5f d5fVar, @dza Set<cgd> set, @dza vr1 vr1Var, @dza vr1 vr1Var2, @dza nz2 nz2Var) {
        this.b = l40Var;
        this.c = jn2Var;
        this.d = d5fVar;
        this.e = set;
        this.f = vr1Var;
        this.g = vr1Var2;
        this.h = nz2Var;
        this.D = jn2Var.getCollectingSourceInformation$runtime_release() || jn2Var.getCollectingCallByInformation$runtime_release();
        this.E = new c();
        this.F = new hdf<>();
        c5f c5fVarOpenReader = d5fVar.openReader();
        c5fVarOpenReader.close();
        this.I = c5fVarOpenReader;
        d5f d5fVar2 = new d5f();
        if (jn2Var.getCollectingSourceInformation$runtime_release()) {
            d5fVar2.collectSourceInformation();
        }
        if (jn2Var.getCollectingCallByInformation$runtime_release()) {
            d5fVar2.collectCalledByInformation();
        }
        this.J = d5fVar2;
        g5f g5fVarOpenWriter = d5fVar2.openWriter();
        g5fVarOpenWriter.close(true);
        this.K = g5fVarOpenWriter;
        this.O = new lm2(this, this.f);
        c5f c5fVarOpenReader2 = this.J.openReader();
        try {
            ao aoVarAnchor = c5fVarOpenReader2.anchor(0);
            c5fVarOpenReader2.close();
            this.P = aoVarAnchor;
            this.Q = new gr5();
        } catch (Throwable th) {
            c5fVarOpenReader2.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object a(om2 om2Var, nz2 nz2Var, nz2 nz2Var2, Integer num, List list, dm6 dm6Var, int i, Object obj) {
        nz2 nz2Var3 = (i & 1) != 0 ? null : nz2Var;
        nz2 nz2Var4 = (i & 2) != 0 ? null : nz2Var2;
        Integer num2 = (i & 4) != 0 ? null : num;
        if ((i & 8) != 0) {
            list = t82.emptyList();
        }
        return om2Var.recomposeMovableContent(nz2Var3, nz2Var4, num2, list, dm6Var);
    }

    private final void abortRoot() {
        cleanUpCompose();
        this.i.clear();
        this.n.clear();
        this.u.clear();
        this.y.clear();
        this.w = null;
        this.Q.clear();
        this.S = 0;
        this.B = 0;
        this.s = false;
        this.R = false;
        this.z = false;
        this.G = false;
        this.r = false;
        this.A = -1;
        if (!this.I.getClosed()) {
            this.I.close();
        }
        if (this.K.getClosed()) {
            return;
        }
        forceFreshInsertTable();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    private final void addRecomposeScope() {
        nad nadVar;
        boolean z;
        if (getInserting()) {
            nz2 composition = getComposition();
            t08.checkNotNull(composition, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            nad nadVar2 = new nad((nn2) composition);
            this.F.push(nadVar2);
            updateValue(nadVar2);
            nadVar2.start(this.C);
            return;
        }
        n18 n18VarRemoveLocation = qm2.removeLocation(this.t, this.I.getParent());
        Object next = this.I.next();
        if (t08.areEqual(next, jm2.a.getEmpty())) {
            nz2 composition2 = getComposition();
            t08.checkNotNull(composition2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            nadVar = new nad((nn2) composition2);
            updateValue(nadVar);
        } else {
            t08.checkNotNull(next, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            nadVar = (nad) next;
        }
        if (n18VarRemoveLocation == null) {
            boolean forcedRecompose = nadVar.getForcedRecompose();
            if (forcedRecompose) {
                nadVar.setForcedRecompose(false);
            }
            z = forcedRecompose;
        }
        nadVar.setRequiresRecompose(z);
        this.F.push(nadVar);
        nadVar.start(this.C);
    }

    private final void cleanUpCompose() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.S = 0;
        this.s = false;
        this.O.resetTransientState();
        this.F.clear();
        clearUpdatedNodeCounts();
    }

    private final void clearUpdatedNodeCounts() {
        this.o = null;
        this.p = null;
    }

    private final int compoundKeyOf(int i, int i2, int i3, int i4) {
        if (i == i3) {
            return i4;
        }
        int iGroupCompoundKeyPart = groupCompoundKeyPart(this.I, i);
        if (iGroupCompoundKeyPart == 126665345) {
            return iGroupCompoundKeyPart;
        }
        int iParent = this.I.parent(i);
        if (iParent != i3) {
            i4 = compoundKeyOf(iParent, rGroupIndexOf(iParent), i3, i4);
        }
        if (this.I.hasObjectKey(i)) {
            i2 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i4, 3) ^ iGroupCompoundKeyPart, 3) ^ i2;
    }

    private final void createFreshInsertTable() {
        qm2.runtimeCheck(this.K.getClosed());
        forceFreshInsertTable();
    }

    private final r9c currentCompositionLocalScope() {
        r9c r9cVar = this.M;
        return r9cVar != null ? r9cVar : currentCompositionLocalScope(this.I.getParent());
    }

    private final void doCompose(e8e<nad, Object> e8eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        long[] jArr;
        int i;
        if (this.G) {
            qm2.composeImmediateRuntimeError("Reentrant composition is not supported");
        }
        Object objBeginSection = agg.a.beginSection("Compose:recompose");
        try {
            this.C = x6f.currentSnapshot().getId();
            this.w = null;
            cqa<Object, Object> map = e8eVar.getMap();
            Object[] objArr = map.b;
            Object[] objArr2 = map.c;
            long[] jArr2 = map.a;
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
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                Object obj2 = objArr2[i6];
                                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                ao anchor = ((nad) obj).getAnchor();
                                if (anchor != null) {
                                    int location$runtime_release = anchor.getLocation$runtime_release();
                                    List<n18> list = this.t;
                                    nad nadVar = (nad) obj;
                                    if (obj2 == d8e.a) {
                                        obj2 = null;
                                    }
                                    list.add(new n18(nadVar, location$runtime_release, obj2));
                                }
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
            x82.sortWith(this.t, qm2.s);
            this.k = 0;
            this.G = true;
            try {
                startRoot();
                Object objNextSlot = nextSlot();
                if (objNextSlot != wm6Var && wm6Var != null) {
                    updateValue(wm6Var);
                }
                c cVar = this.E;
                pqa<a04> pqaVarDerivedStateObservers = j7f.derivedStateObservers();
                try {
                    pqaVarDerivedStateObservers.add(cVar);
                    if (wm6Var != null) {
                        startGroup(200, qm2.getInvocation());
                        he.invokeComposable(this, wm6Var);
                        endGroup();
                    } else if ((!this.r && !this.x) || objNextSlot == null || t08.areEqual(objNextSlot, jm2.a.getEmpty())) {
                        skipCurrentGroup();
                    } else {
                        startGroup(200, qm2.getInvocation());
                        he.invokeComposable(this, (wm6) kug.beforeCheckcastToFunctionOfArity(objNextSlot, 2));
                        endGroup();
                    }
                    pqaVarDerivedStateObservers.removeAt(pqaVarDerivedStateObservers.getSize() - 1);
                    endRoot();
                    this.G = false;
                    this.t.clear();
                    createFreshInsertTable();
                    u1h u1hVar = u1h.a;
                    agg.a.endSection(objBeginSection);
                } catch (Throwable th) {
                    pqaVarDerivedStateObservers.removeAt(pqaVarDerivedStateObservers.getSize() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.G = false;
                this.t.clear();
                abortRoot();
                createFreshInsertTable();
                throw th2;
            }
        } catch (Throwable th3) {
            agg.a.endSection(objBeginSection);
            throw th3;
        }
    }

    private final void doRecordDownsFor(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        doRecordDownsFor(this.I.parent(i), i2);
        if (this.I.isNode(i)) {
            this.O.moveDown(nodeAt(this.I, i));
        }
    }

    private final void end(boolean z) {
        int iHashCode;
        Set set;
        int iHashCode2;
        int iPeek2 = this.n.peek2() - 1;
        if (getInserting()) {
            int parent = this.K.getParent();
            int iGroupKey = this.K.groupKey(parent);
            Object objGroupObjectKey = this.K.groupObjectKey(parent);
            Object objGroupAux = this.K.groupAux(parent);
            if (objGroupObjectKey != null) {
                iHashCode2 = Integer.hashCode(objGroupObjectKey instanceof Enum ? ((Enum) objGroupObjectKey).ordinal() : objGroupObjectKey.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else if (objGroupAux == null || iGroupKey != 207 || t08.areEqual(objGroupAux, jm2.a.getEmpty())) {
                iHashCode2 = Integer.rotateRight(iPeek2 ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(iGroupKey);
            } else {
                this.S = Integer.rotateRight(Integer.rotateRight(iPeek2 ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(objGroupAux.hashCode()), 3);
            }
            this.S = Integer.rotateRight(iHashCode2, 3);
        } else {
            int parent2 = this.I.getParent();
            int iGroupKey2 = this.I.groupKey(parent2);
            Object objGroupObjectKey2 = this.I.groupObjectKey(parent2);
            Object objGroupAux2 = this.I.groupAux(parent2);
            if (objGroupObjectKey2 != null) {
                iHashCode = Integer.hashCode(objGroupObjectKey2 instanceof Enum ? ((Enum) objGroupObjectKey2).ordinal() : objGroupObjectKey2.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else if (objGroupAux2 == null || iGroupKey2 != 207 || t08.areEqual(objGroupAux2, jm2.a.getEmpty())) {
                iHashCode = Integer.rotateRight(iPeek2 ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(iGroupKey2);
            } else {
                this.S = Integer.rotateRight(Integer.rotateRight(iPeek2 ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(objGroupAux2.hashCode()), 3);
            }
            this.S = Integer.rotateRight(iHashCode, 3);
        }
        int i = this.l;
        l5c l5cVar = this.j;
        if (l5cVar != null && l5cVar.getKeyInfos().size() > 0) {
            List<ee8> keyInfos = l5cVar.getKeyInfos();
            List<ee8> used = l5cVar.getUsed();
            Set setFastToSet = xw8.fastToSet(used);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = used.size();
            int size2 = keyInfos.size();
            int i2 = 0;
            int i3 = 0;
            int iUpdatedNodeCountOf = 0;
            while (i2 < size2) {
                ee8 ee8Var = keyInfos.get(i2);
                if (setFastToSet.contains(ee8Var)) {
                    set = setFastToSet;
                    if (!linkedHashSet.contains(ee8Var)) {
                        if (i3 < size) {
                            ee8 ee8Var2 = used.get(i3);
                            if (ee8Var2 != ee8Var) {
                                int iNodePositionOf = l5cVar.nodePositionOf(ee8Var2);
                                linkedHashSet.add(ee8Var2);
                                if (iNodePositionOf != iUpdatedNodeCountOf) {
                                    int iUpdatedNodeCountOf2 = l5cVar.updatedNodeCountOf(ee8Var2);
                                    this.O.moveNode(l5cVar.getStartIndex() + iNodePositionOf, iUpdatedNodeCountOf + l5cVar.getStartIndex(), iUpdatedNodeCountOf2);
                                    l5cVar.registerMoveNode(iNodePositionOf, iUpdatedNodeCountOf, iUpdatedNodeCountOf2);
                                }
                            } else {
                                i2++;
                            }
                            i3++;
                            iUpdatedNodeCountOf += l5cVar.updatedNodeCountOf(ee8Var2);
                            setFastToSet = set;
                            used = used;
                        }
                    }
                    setFastToSet = set;
                } else {
                    this.O.removeNode(l5cVar.nodePositionOf(ee8Var) + l5cVar.getStartIndex(), ee8Var.getNodes());
                    l5cVar.updateNodeCount(ee8Var.getLocation(), 0);
                    this.O.moveReaderRelativeTo(ee8Var.getLocation());
                    this.I.reposition(ee8Var.getLocation());
                    recordDelete();
                    this.I.skipGroup();
                    set = setFastToSet;
                    qm2.removeRange(this.t, ee8Var.getLocation(), ee8Var.getLocation() + this.I.groupSize(ee8Var.getLocation()));
                }
                i2++;
                setFastToSet = set;
            }
            this.O.endNodeMovement();
            if (keyInfos.size() > 0) {
                this.O.moveReaderRelativeTo(this.I.getGroupEnd());
                this.I.skipToGroupEnd();
            }
        }
        int i4 = this.k;
        while (!this.I.isGroupEnd()) {
            int currentGroup = this.I.getCurrentGroup();
            recordDelete();
            this.O.removeNode(i4, this.I.skipGroup());
            qm2.removeRange(this.t, currentGroup, this.I.getCurrentGroup());
        }
        boolean inserting = getInserting();
        if (inserting) {
            if (z) {
                this.Q.endNodeInsert();
                i = 1;
            }
            this.I.endEmpty();
            int parent3 = this.K.getParent();
            this.K.endGroup();
            if (!this.I.getInEmpty()) {
                int iInsertedGroupVirtualIndex = insertedGroupVirtualIndex(parent3);
                this.K.endInsert();
                this.K.close(true);
                recordInsert(this.P);
                this.R = false;
                if (!this.d.isEmpty()) {
                    updateNodeCount(iInsertedGroupVirtualIndex, 0);
                    updateNodeCountOverrides(iInsertedGroupVirtualIndex, i);
                }
            }
        } else {
            if (z) {
                this.O.moveUp();
            }
            int remainingSlots = this.I.getRemainingSlots();
            if (remainingSlots > 0) {
                this.O.trimValues(remainingSlots);
            }
            this.O.endCurrentGroup();
            int parent4 = this.I.getParent();
            if (i != updatedNodeCount(parent4)) {
                updateNodeCountOverrides(parent4, i);
            }
            if (z) {
                i = 1;
            }
            this.I.endGroup();
            this.O.endNodeMovement();
        }
        exitGroup(i, inserting);
    }

    private final void endGroup() {
        end(false);
    }

    private final void endRoot() {
        endGroup();
        this.c.doneComposing$runtime_release();
        endGroup();
        this.O.endRoot();
        finalizeCompose();
        this.I.close();
        this.r = false;
        this.x = qm2.asBool(this.y.pop());
    }

    private final void ensureWriter() {
        if (this.K.getClosed()) {
            g5f g5fVarOpenWriter = this.J.openWriter();
            this.K = g5fVarOpenWriter;
            g5fVarOpenWriter.skipToGroupEnd();
            this.L = false;
            this.M = null;
        }
    }

    private final void enterGroup(boolean z, l5c l5cVar) {
        this.i.push(this.j);
        this.j = l5cVar;
        this.n.push(this.l);
        this.n.push(this.m);
        this.n.push(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    private final void exitGroup(int i, boolean z) {
        l5c l5cVarPop = this.i.pop();
        if (l5cVarPop != null && !z) {
            l5cVarPop.setGroupIndex(l5cVarPop.getGroupIndex() + 1);
        }
        this.j = l5cVarPop;
        this.k = this.n.pop() + i;
        this.m = this.n.pop();
        this.l = this.n.pop() + i;
    }

    private final void finalizeCompose() {
        this.O.finalizeComposition();
        if (!this.i.isEmpty()) {
            qm2.composeImmediateRuntimeError("Start/end imbalance");
        }
        cleanUpCompose();
    }

    private final void forceFreshInsertTable() {
        d5f d5fVar = new d5f();
        if (this.D) {
            d5fVar.collectSourceInformation();
        }
        if (this.c.getCollectingCallByInformation$runtime_release()) {
            d5fVar.collectCalledByInformation();
        }
        this.J = d5fVar;
        g5f g5fVarOpenWriter = d5fVar.openWriter();
        g5fVarOpenWriter.close(true);
        this.K = g5fVarOpenWriter;
    }

    @nx7
    public static /* synthetic */ void getCompoundKeyHash$annotations() {
    }

    @pl2
    public static /* synthetic */ void getDefaultsInvalid$annotations() {
    }

    @pl2
    public static /* synthetic */ void getInserting$annotations() {
    }

    private final Object getNode(c5f c5fVar) {
        return c5fVar.node(c5fVar.getParent());
    }

    @pl2
    public static /* synthetic */ void getSkipping$annotations() {
    }

    private final int groupCompoundKeyPart(c5f c5fVar, int i) {
        Object objGroupAux;
        if (c5fVar.hasObjectKey(i)) {
            Object objGroupObjectKey = c5fVar.groupObjectKey(i);
            if (objGroupObjectKey == null) {
                return 0;
            }
            if (objGroupObjectKey instanceof Enum) {
                return ((Enum) objGroupObjectKey).ordinal();
            }
            return objGroupObjectKey instanceof zja ? aka.a : objGroupObjectKey.hashCode();
        }
        int iGroupKey = c5fVar.groupKey(i);
        if (iGroupKey == 207 && (objGroupAux = c5fVar.groupAux(i)) != null && !t08.areEqual(objGroupAux, jm2.a.getEmpty())) {
            iGroupKey = objGroupAux.hashCode();
        }
        return iGroupKey;
    }

    private final void insertMovableContentGuarded(List<zvb<cka, cka>> list) throws Throwable {
        lm2 lm2Var;
        vr1 vr1Var;
        d5f slotTable$runtime_release;
        ao anchor$runtime_release;
        vr1 vr1Var2;
        lm2 lm2Var2;
        d5f slotTable$runtime_release2;
        c5f c5fVar;
        lm2 lm2Var3 = this.O;
        vr1 vr1Var3 = this.g;
        vr1 changeList = lm2Var3.getChangeList();
        try {
            lm2Var3.setChangeList(vr1Var3);
            this.O.resetSlots();
            int size = list.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                try {
                    zvb<cka, cka> zvbVar = list.get(i2);
                    cka ckaVarComponent1 = zvbVar.component1();
                    cka ckaVarComponent2 = zvbVar.component2();
                    ao anchor$runtime_release2 = ckaVarComponent1.getAnchor$runtime_release();
                    int iAnchorIndex = ckaVarComponent1.getSlotTable$runtime_release().anchorIndex(anchor$runtime_release2);
                    tu7 tu7Var = new tu7(i, 1, null);
                    this.O.determineMovableContentNodeIndex(tu7Var, anchor$runtime_release2);
                    if (ckaVarComponent2 == null) {
                        if (t08.areEqual(ckaVarComponent1.getSlotTable$runtime_release(), this.J)) {
                            createFreshInsertTable();
                        }
                        c5f c5fVarOpenReader = ckaVarComponent1.getSlotTable$runtime_release().openReader();
                        try {
                            c5fVarOpenReader.reposition(iAnchorIndex);
                            this.O.moveReaderToAbsolute(iAnchorIndex);
                            vr1 vr1Var4 = new vr1();
                            c5fVar = c5fVarOpenReader;
                            try {
                                a(this, null, null, null, null, new d(vr1Var4, c5fVarOpenReader, ckaVarComponent1), 15, null);
                                this.O.includeOperationsIn(vr1Var4, tu7Var);
                                u1h u1hVar = u1h.a;
                                c5fVar.close();
                            } catch (Throwable th) {
                                th = th;
                                c5fVar.close();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c5fVar = c5fVarOpenReader;
                        }
                    } else {
                        bka bkaVarMovableContentStateResolve$runtime_release = this.c.movableContentStateResolve$runtime_release(ckaVarComponent2);
                        if (bkaVarMovableContentStateResolve$runtime_release == null || (slotTable$runtime_release = bkaVarMovableContentStateResolve$runtime_release.getSlotTable$runtime_release()) == null) {
                            slotTable$runtime_release = ckaVarComponent2.getSlotTable$runtime_release();
                        }
                        if (bkaVarMovableContentStateResolve$runtime_release == null || (slotTable$runtime_release2 = bkaVarMovableContentStateResolve$runtime_release.getSlotTable$runtime_release()) == null || (anchor$runtime_release = slotTable$runtime_release2.anchor(0)) == null) {
                            anchor$runtime_release = ckaVarComponent2.getAnchor$runtime_release();
                        }
                        List<? extends Object> listCollectNodesFrom = qm2.collectNodesFrom(slotTable$runtime_release, anchor$runtime_release);
                        if (!listCollectNodesFrom.isEmpty()) {
                            this.O.copyNodesToNewAnchorLocation(listCollectNodesFrom, tu7Var);
                            if (t08.areEqual(ckaVarComponent1.getSlotTable$runtime_release(), this.d)) {
                                int iAnchorIndex2 = this.d.anchorIndex(anchor$runtime_release2);
                                updateNodeCount(iAnchorIndex2, updatedNodeCount(iAnchorIndex2) + listCollectNodesFrom.size());
                            }
                        }
                        this.O.copySlotTableToAnchorLocation(bkaVarMovableContentStateResolve$runtime_release, this.c, ckaVarComponent2, ckaVarComponent1);
                        c5f c5fVarOpenReader2 = slotTable$runtime_release.openReader();
                        try {
                            c5f reader$runtime_release = getReader$runtime_release();
                            int[] iArr = this.o;
                            bu7 bu7Var = this.w;
                            this.o = null;
                            this.w = null;
                            try {
                                setReader$runtime_release(c5fVarOpenReader2);
                                int iAnchorIndex3 = slotTable$runtime_release.anchorIndex(anchor$runtime_release);
                                c5fVarOpenReader2.reposition(iAnchorIndex3);
                                this.O.moveReaderToAbsolute(iAnchorIndex3);
                                vr1 vr1Var5 = new vr1();
                                lm2 lm2Var4 = this.O;
                                vr1 changeList2 = lm2Var4.getChangeList();
                                try {
                                    lm2Var4.setChangeList(vr1Var5);
                                    lm2 lm2Var5 = this.O;
                                    try {
                                        boolean implicitRootStart = lm2Var5.getImplicitRootStart();
                                        try {
                                            lm2Var5.setImplicitRootStart(false);
                                            nz2 composition$runtime_release = ckaVarComponent2.getComposition$runtime_release();
                                            nz2 composition$runtime_release2 = ckaVarComponent1.getComposition$runtime_release();
                                            Integer numValueOf = Integer.valueOf(c5fVarOpenReader2.getCurrentGroup());
                                            vr1Var2 = changeList2;
                                            c5fVarOpenReader2 = c5fVarOpenReader2;
                                            lm2Var2 = lm2Var4;
                                            iArr = iArr;
                                            try {
                                                recomposeMovableContent(composition$runtime_release, composition$runtime_release2, numValueOf, ckaVarComponent2.getInvalidations$runtime_release(), new e(ckaVarComponent1));
                                                try {
                                                    lm2Var5.setImplicitRootStart(implicitRootStart);
                                                    try {
                                                        lm2Var2.setChangeList(vr1Var2);
                                                        this.O.includeOperationsIn(vr1Var5, tu7Var);
                                                        u1h u1hVar2 = u1h.a;
                                                        try {
                                                            setReader$runtime_release(reader$runtime_release);
                                                            this.o = iArr;
                                                            this.w = bu7Var;
                                                            c5fVarOpenReader2.close();
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            c5fVarOpenReader2.close();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bu7Var = bu7Var;
                                                        setReader$runtime_release(reader$runtime_release);
                                                        this.o = iArr;
                                                        this.w = bu7Var;
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    bu7Var = bu7Var;
                                                    try {
                                                        lm2Var2.setChangeList(vr1Var2);
                                                        throw th;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        setReader$runtime_release(reader$runtime_release);
                                                        this.o = iArr;
                                                        this.w = bu7Var;
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                bu7Var = bu7Var;
                                                try {
                                                    lm2Var5.setImplicitRootStart(implicitRootStart);
                                                    throw th;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    lm2Var2.setChangeList(vr1Var2);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            bu7Var = bu7Var;
                                            iArr = iArr;
                                            c5fVarOpenReader2 = c5fVarOpenReader2;
                                            vr1Var2 = changeList2;
                                            lm2Var2 = lm2Var4;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        vr1Var2 = changeList2;
                                        lm2Var2 = lm2Var4;
                                        lm2Var2.setChangeList(vr1Var2);
                                        throw th;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                bu7Var = bu7Var;
                                iArr = iArr;
                                c5fVarOpenReader2 = c5fVarOpenReader2;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            c5fVarOpenReader2 = c5fVarOpenReader2;
                        }
                    }
                    try {
                        this.O.skipToEndOfCurrentGroup();
                        i2++;
                        lm2Var3 = lm2Var3;
                        size = size;
                        changeList = changeList;
                        i = 0;
                    } catch (Throwable th14) {
                        th = th14;
                        lm2Var = lm2Var3;
                        vr1Var = changeList;
                        lm2Var.setChangeList(vr1Var);
                        throw th;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    lm2Var3 = lm2Var3;
                    changeList = changeList;
                }
            }
            lm2 lm2Var6 = lm2Var3;
            vr1 vr1Var6 = changeList;
            this.O.endMovableContentPlacement();
            this.O.moveReaderToAbsolute(0);
            lm2Var6.setChangeList(vr1Var6);
        } catch (Throwable th16) {
            th = th16;
            lm2Var = lm2Var3;
            vr1Var = changeList;
        }
    }

    private final int insertedGroupVirtualIndex(int i) {
        return (-2) - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeMovableContentLambda(zja<Object> zjaVar, r9c r9cVar, Object obj, boolean z) {
        startMovableGroup(aka.a, zjaVar);
        updateSlot(obj);
        int compoundKeyHash = getCompoundKeyHash();
        try {
            this.S = aka.a;
            boolean z2 = false;
            if (getInserting()) {
                g5f.markGroup$default(this.K, 0, 1, null);
            }
            if (!getInserting() && !t08.areEqual(this.I.getGroupAux(), r9cVar)) {
                z2 = true;
            }
            if (z2) {
                recordProviderUpdate(r9cVar);
            }
            m3773startBaiHCIY(202, qm2.getCompositionLocalMap(), cz6.b.m1144getGroupULZAiWs(), r9cVar);
            this.M = null;
            if (!getInserting() || z) {
                boolean z3 = this.x;
                this.x = z2;
                he.invokeComposable(this, wk2.composableLambdaInstance(316014703, true, new f(zjaVar, obj)));
                this.x = z3;
            } else {
                this.L = true;
                g5f g5fVar = this.K;
                this.c.insertMovableContent$runtime_release(new cka(zjaVar, obj, getComposition(), this.J, g5fVar.anchor(g5fVar.parent(g5fVar.getParent())), t82.emptyList(), currentCompositionLocalScope()));
            }
        } finally {
            endGroup();
            this.M = null;
            this.S = compoundKeyHash;
            endMovableGroup();
        }
    }

    private final Object nodeAt(c5f c5fVar, int i) {
        return c5fVar.node(i);
    }

    private final int nodeIndexOf(int i, int i2, int i3, int i4) {
        int iParent = this.I.parent(i2);
        while (iParent != i3 && !this.I.isNode(iParent)) {
            iParent = this.I.parent(iParent);
        }
        if (this.I.isNode(iParent)) {
            i4 = 0;
        }
        if (iParent == i2) {
            return i4;
        }
        int iUpdatedNodeCount = (updatedNodeCount(iParent) - this.I.nodeCount(i2)) + i4;
        loop1: while (i4 < iUpdatedNodeCount && iParent != i) {
            iParent++;
            while (iParent < i) {
                int iGroupSize = this.I.groupSize(iParent) + iParent;
                if (i >= iGroupSize) {
                    i4 += this.I.isNode(iParent) ? 1 : updatedNodeCount(iParent);
                    iParent = iGroupSize;
                }
            }
            break loop1;
        }
        return i4;
    }

    private final int rGroupIndexOf(int i) {
        int iParent = this.I.parent(i) + 1;
        int i2 = 0;
        while (iParent < i) {
            if (!this.I.hasObjectKey(iParent)) {
                i2++;
            }
            iParent += this.I.groupSize(iParent);
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    private final <R> R recomposeMovableContent(nz2 nz2Var, nz2 nz2Var2, Integer num, List<? extends zvb<nad, ? extends Object>> list, dm6<? extends R> dm6Var) {
        R rInvoke;
        boolean z = this.G;
        int i = this.k;
        try {
            this.G = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                zvb<nad, ? extends Object> zvbVar = list.get(i2);
                nad nadVarComponent1 = zvbVar.component1();
                Object objComponent2 = zvbVar.component2();
                if (objComponent2 != null) {
                    tryImminentInvalidation$runtime_release(nadVarComponent1, objComponent2);
                } else {
                    tryImminentInvalidation$runtime_release(nadVarComponent1, null);
                }
            }
            if (nz2Var == null) {
                rInvoke = dm6Var.invoke();
            } else {
                rInvoke = (R) nz2Var.delegateInvalidations(nz2Var2, num != null ? num.intValue() : -1, dm6Var);
                if (rInvoke == null) {
                    rInvoke = dm6Var.invoke();
                }
            }
            return rInvoke;
        } finally {
            this.G = z;
            this.k = i;
        }
    }

    private final void recomposeToGroupEnd() {
        boolean z = this.G;
        this.G = true;
        int parent = this.I.getParent();
        int iGroupSize = this.I.groupSize(parent) + parent;
        int i = this.k;
        int compoundKeyHash = getCompoundKeyHash();
        int i2 = this.l;
        int i3 = this.m;
        n18 n18VarFirstInRange = qm2.firstInRange(this.t, this.I.getCurrentGroup(), iGroupSize);
        boolean z2 = false;
        int i4 = parent;
        while (n18VarFirstInRange != null) {
            int location = n18VarFirstInRange.getLocation();
            qm2.removeLocation(this.t, location);
            if (n18VarFirstInRange.isInvalid()) {
                this.I.reposition(location);
                int currentGroup = this.I.getCurrentGroup();
                recordUpsAndDowns(i4, currentGroup, parent);
                this.k = nodeIndexOf(location, currentGroup, parent, i);
                this.m = rGroupIndexOf(currentGroup);
                int iParent = this.I.parent(currentGroup);
                this.S = compoundKeyOf(iParent, rGroupIndexOf(iParent), parent, compoundKeyHash);
                this.M = null;
                n18VarFirstInRange.getScope().compose(this);
                this.M = null;
                this.I.restoreParent(parent);
                i4 = currentGroup;
                z2 = true;
            } else {
                this.F.push(n18VarFirstInRange.getScope());
                n18VarFirstInRange.getScope().rereadTrackedInstances();
                this.F.pop();
            }
            n18VarFirstInRange = qm2.firstInRange(this.t, this.I.getCurrentGroup(), iGroupSize);
        }
        if (z2) {
            recordUpsAndDowns(i4, parent, parent);
            this.I.skipToGroupEnd();
            int iUpdatedNodeCount = updatedNodeCount(parent);
            this.k = i + iUpdatedNodeCount;
            this.l = i2 + iUpdatedNodeCount;
            this.m = i3;
        } else {
            skipReaderToGroupEnd();
        }
        this.S = compoundKeyHash;
        this.G = z;
    }

    private final void recordDelete() {
        reportFreeMovableContent(this.I.getCurrentGroup());
        this.O.removeCurrentGroup();
    }

    private final void recordInsert(ao aoVar) {
        if (this.Q.isEmpty()) {
            this.O.insertSlots(aoVar, this.J);
        } else {
            this.O.insertSlots(aoVar, this.J, this.Q);
            this.Q = new gr5();
        }
    }

    private final void recordProviderUpdate(r9c r9cVar) {
        bu7<r9c> bu7Var = this.w;
        if (bu7Var == null) {
            bu7Var = new bu7<>(0, 1, null);
            this.w = bu7Var;
        }
        bu7Var.set(this.I.getCurrentGroup(), r9cVar);
    }

    private final void recordUpsAndDowns(int i, int i2, int i3) {
        c5f c5fVar = this.I;
        int iNearestCommonRootOf = qm2.nearestCommonRootOf(c5fVar, i, i2, i3);
        while (i > 0 && i != iNearestCommonRootOf) {
            if (c5fVar.isNode(i)) {
                this.O.moveUp();
            }
            i = c5fVar.parent(i);
        }
        doRecordDownsFor(i2, iNearestCommonRootOf);
    }

    private final ao rememberObserverAnchor() {
        int i;
        int i2;
        if (getInserting()) {
            if (!qm2.isAfterFirstChild(this.K)) {
                return null;
            }
            int currentGroup = this.K.getCurrentGroup() - 1;
            int iParent = this.K.parent(currentGroup);
            while (true) {
                int i3 = iParent;
                i2 = currentGroup;
                currentGroup = i3;
                if (currentGroup == this.K.getParent() || currentGroup < 0) {
                    break;
                }
                iParent = this.K.parent(currentGroup);
            }
            return this.K.anchor(i2);
        }
        if (!qm2.isAfterFirstChild(this.I)) {
            return null;
        }
        int currentGroup2 = this.I.getCurrentGroup() - 1;
        int iParent2 = this.I.parent(currentGroup2);
        while (true) {
            int i4 = iParent2;
            i = currentGroup2;
            currentGroup2 = i4;
            if (currentGroup2 == this.I.getParent() || currentGroup2 < 0) {
                break;
            }
            iParent2 = this.I.parent(currentGroup2);
        }
        return this.I.anchor(i);
    }

    private final void reportAllMovableContent() {
        if (this.d.containsMark()) {
            vr1 vr1Var = new vr1();
            this.N = vr1Var;
            c5f c5fVarOpenReader = this.d.openReader();
            try {
                this.I = c5fVarOpenReader;
                lm2 lm2Var = this.O;
                vr1 changeList = lm2Var.getChangeList();
                try {
                    lm2Var.setChangeList(vr1Var);
                    reportFreeMovableContent(0);
                    this.O.releaseMovableContent();
                    lm2Var.setChangeList(changeList);
                    u1h u1hVar = u1h.a;
                    c5fVarOpenReader.close();
                } catch (Throwable th) {
                    lm2Var.setChangeList(changeList);
                    throw th;
                }
            } catch (Throwable th2) {
                c5fVarOpenReader.close();
                throw th2;
            }
        }
    }

    private final void reportFreeMovableContent(int i) {
        reportFreeMovableContent$reportGroup(this, i, false, 0);
        this.O.endNodeMovement();
    }

    private static final int reportFreeMovableContent$reportGroup(om2 om2Var, int i, boolean z, int i2) {
        c5f c5fVar = om2Var.I;
        if (!c5fVar.hasMark(i)) {
            if (!c5fVar.containsMark(i)) {
                if (c5fVar.isNode(i)) {
                    return 1;
                }
                return c5fVar.nodeCount(i);
            }
            int iGroupSize = c5fVar.groupSize(i) + i;
            int iReportFreeMovableContent$reportGroup = 0;
            for (int iGroupSize2 = i + 1; iGroupSize2 < iGroupSize; iGroupSize2 += c5fVar.groupSize(iGroupSize2)) {
                boolean zIsNode = c5fVar.isNode(iGroupSize2);
                if (zIsNode) {
                    om2Var.O.endNodeMovement();
                    om2Var.O.moveDown(c5fVar.node(iGroupSize2));
                }
                iReportFreeMovableContent$reportGroup += reportFreeMovableContent$reportGroup(om2Var, iGroupSize2, zIsNode || z, zIsNode ? 0 : i2 + iReportFreeMovableContent$reportGroup);
                if (zIsNode) {
                    om2Var.O.endNodeMovement();
                    om2Var.O.moveUp();
                }
            }
            if (c5fVar.isNode(i)) {
                return 1;
            }
            return iReportFreeMovableContent$reportGroup;
        }
        int iGroupKey = c5fVar.groupKey(i);
        Object objGroupObjectKey = c5fVar.groupObjectKey(i);
        if (iGroupKey != 126665345 || !(objGroupObjectKey instanceof zja)) {
            if (iGroupKey != 206 || !t08.areEqual(objGroupObjectKey, qm2.getReference())) {
                if (c5fVar.isNode(i)) {
                    return 1;
                }
                return c5fVar.nodeCount(i);
            }
            Object objGroupGet = c5fVar.groupGet(i, 0);
            a aVar = objGroupGet instanceof a ? (a) objGroupGet : null;
            if (aVar != null) {
                for (om2 om2Var2 : aVar.getRef().getComposers()) {
                    om2Var2.reportAllMovableContent();
                    om2Var.c.reportRemovedComposition$runtime_release(om2Var2.getComposition());
                }
            }
            return c5fVar.nodeCount(i);
        }
        zja zjaVar = (zja) objGroupObjectKey;
        Object objGroupGet2 = c5fVar.groupGet(i, 0);
        ao aoVarAnchor = c5fVar.anchor(i);
        List listFilterToRange = qm2.filterToRange(om2Var.t, i, c5fVar.groupSize(i) + i);
        ArrayList arrayList = new ArrayList(listFilterToRange.size());
        int size = listFilterToRange.size();
        for (int i3 = 0; i3 < size; i3++) {
            n18 n18Var = (n18) listFilterToRange.get(i3);
            arrayList.add(rtg.to(n18Var.getScope(), n18Var.getInstances()));
        }
        cka ckaVar = new cka(zjaVar, objGroupGet2, om2Var.getComposition(), om2Var.d, aoVarAnchor, arrayList, om2Var.currentCompositionLocalScope(i));
        om2Var.c.deletedMovableContent$runtime_release(ckaVar);
        om2Var.O.recordSlotEditing();
        om2Var.O.releaseMovableGroupAtCurrent(om2Var.getComposition(), om2Var.c, ckaVar);
        if (!z) {
            return c5fVar.nodeCount(i);
        }
        om2Var.O.endNodeMovementAndDeleteNode(i2, i);
        return 0;
    }

    private final void skipGroup() {
        this.l += this.I.skipGroup();
    }

    private final void skipReaderToGroupEnd() {
        this.l = this.I.getParentNodes();
        this.I.skipToGroupEnd();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x017a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d7  */
    /* JADX INFO: renamed from: start-BaiHCIY, reason: not valid java name */
    private final void m3773startBaiHCIY(int i, Object obj, int i2, Object obj2) {
        int iRotateLeft;
        cz6.a aVar;
        boolean z;
        l5c l5cVar;
        boolean z2;
        l5c l5cVar2;
        int currentGroup;
        l5c l5cVar3;
        Object empty = obj;
        validateNodeNotExpected();
        int i3 = this.m;
        if (empty == null) {
            if (obj2 == null || i != 207 || t08.areEqual(obj2, jm2.a.getEmpty())) {
                iRotateLeft = i3 ^ Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ i, 3);
            } else {
                this.S = i3 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
            }
            if (empty == null) {
                this.m++;
            }
            aVar = cz6.b;
            if (i2 != aVar.m1144getGroupULZAiWs()) {
                z = true;
            } else {
                z = false;
            }
            l5cVar = null;
            if (getInserting()) {
                this.I.beginEmpty();
                currentGroup = this.K.getCurrentGroup();
                if (z) {
                    this.K.startNode(i, jm2.a.getEmpty());
                } else if (obj2 != null) {
                    g5f g5fVar = this.K;
                    if (empty == null) {
                        empty = jm2.a.getEmpty();
                    }
                    g5fVar.startData(i, empty, obj2);
                } else {
                    g5f g5fVar2 = this.K;
                    if (empty == null) {
                        empty = jm2.a.getEmpty();
                    }
                    g5fVar2.startGroup(i, empty);
                }
                l5cVar3 = this.j;
                if (l5cVar3 != null) {
                    ee8 ee8Var = new ee8(i, -1, insertedGroupVirtualIndex(currentGroup), -1, 0);
                    l5cVar3.registerInsert(ee8Var, this.k - l5cVar3.getStartIndex());
                    l5cVar3.recordUsed(ee8Var);
                }
                enterGroup(z, null);
                return;
            }
            if (i2 != aVar.m1145getNodeULZAiWs() && this.z) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.j == null) {
                int groupKey = this.I.getGroupKey();
                if (z2 && groupKey == i && t08.areEqual(obj, this.I.getGroupObjectKey())) {
                    startReaderGroup(z, obj2);
                } else {
                    this.j = new l5c(this.I.extractKeys(), this.k);
                }
            }
            l5cVar2 = this.j;
            if (l5cVar2 != null) {
                ee8 next = l5cVar2.getNext(i, obj);
                if (!z2 || next == null) {
                    this.I.beginEmpty();
                    this.R = true;
                    this.M = null;
                    ensureWriter();
                    this.K.beginInsert();
                    int currentGroup2 = this.K.getCurrentGroup();
                    if (z) {
                        this.K.startNode(i, jm2.a.getEmpty());
                    } else if (obj2 != null) {
                        g5f g5fVar3 = this.K;
                        if (empty == null) {
                            empty = jm2.a.getEmpty();
                        }
                        g5fVar3.startData(i, empty, obj2);
                    } else {
                        g5f g5fVar4 = this.K;
                        if (empty == null) {
                            empty = jm2.a.getEmpty();
                        }
                        g5fVar4.startGroup(i, empty);
                    }
                    this.P = this.K.anchor(currentGroup2);
                    ee8 ee8Var2 = new ee8(i, -1, insertedGroupVirtualIndex(currentGroup2), -1, 0);
                    l5cVar2.registerInsert(ee8Var2, this.k - l5cVar2.getStartIndex());
                    l5cVar2.recordUsed(ee8Var2);
                    l5cVar = new l5c(new ArrayList(), z ? 0 : this.k);
                } else {
                    l5cVar2.recordUsed(next);
                    int location = next.getLocation();
                    this.k = l5cVar2.nodePositionOf(next) + l5cVar2.getStartIndex();
                    int iSlotPositionOf = l5cVar2.slotPositionOf(next);
                    int groupIndex = iSlotPositionOf - l5cVar2.getGroupIndex();
                    l5cVar2.registerMoveSlot(iSlotPositionOf, l5cVar2.getGroupIndex());
                    this.O.moveReaderRelativeTo(location);
                    this.I.reposition(location);
                    if (groupIndex > 0) {
                        this.O.moveCurrentGroup(groupIndex);
                    }
                    startReaderGroup(z, obj2);
                }
            }
            enterGroup(z, l5cVar);
        }
        iRotateLeft = Integer.rotateLeft((empty instanceof Enum ? ((Enum) empty).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
        this.S = iRotateLeft;
        if (empty == null) {
            this.m++;
        }
        aVar = cz6.b;
        if (i2 != aVar.m1144getGroupULZAiWs()) {
            z = true;
        } else {
            z = false;
        }
        l5cVar = null;
        if (getInserting()) {
            this.I.beginEmpty();
            currentGroup = this.K.getCurrentGroup();
            if (z) {
                this.K.startNode(i, jm2.a.getEmpty());
            } else if (obj2 != null) {
                g5f g5fVar5 = this.K;
                if (empty == null) {
                    empty = jm2.a.getEmpty();
                }
                g5fVar5.startData(i, empty, obj2);
            } else {
                g5f g5fVar6 = this.K;
                if (empty == null) {
                    empty = jm2.a.getEmpty();
                }
                g5fVar6.startGroup(i, empty);
            }
            l5cVar3 = this.j;
            if (l5cVar3 != null) {
                ee8 ee8Var3 = new ee8(i, -1, insertedGroupVirtualIndex(currentGroup), -1, 0);
                l5cVar3.registerInsert(ee8Var3, this.k - l5cVar3.getStartIndex());
                l5cVar3.recordUsed(ee8Var3);
            }
            enterGroup(z, null);
            return;
        }
        if (i2 != aVar.m1145getNodeULZAiWs()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.j == null) {
            int groupKey2 = this.I.getGroupKey();
            if (z2) {
                this.j = new l5c(this.I.extractKeys(), this.k);
            } else {
                this.j = new l5c(this.I.extractKeys(), this.k);
            }
        }
        l5cVar2 = this.j;
        if (l5cVar2 != null) {
            ee8 next2 = l5cVar2.getNext(i, obj);
            if (z2) {
                this.I.beginEmpty();
                this.R = true;
                this.M = null;
                ensureWriter();
                this.K.beginInsert();
                int currentGroup3 = this.K.getCurrentGroup();
                if (z) {
                    this.K.startNode(i, jm2.a.getEmpty());
                } else if (obj2 != null) {
                    g5f g5fVar7 = this.K;
                    if (empty == null) {
                        empty = jm2.a.getEmpty();
                    }
                    g5fVar7.startData(i, empty, obj2);
                } else {
                    g5f g5fVar8 = this.K;
                    if (empty == null) {
                        empty = jm2.a.getEmpty();
                    }
                    g5fVar8.startGroup(i, empty);
                }
                this.P = this.K.anchor(currentGroup3);
                ee8 ee8Var4 = new ee8(i, -1, insertedGroupVirtualIndex(currentGroup3), -1, 0);
                l5cVar2.registerInsert(ee8Var4, this.k - l5cVar2.getStartIndex());
                l5cVar2.recordUsed(ee8Var4);
                l5cVar = new l5c(new ArrayList(), z ? 0 : this.k);
            } else {
                this.I.beginEmpty();
                this.R = true;
                this.M = null;
                ensureWriter();
                this.K.beginInsert();
                int currentGroup4 = this.K.getCurrentGroup();
                if (z) {
                    this.K.startNode(i, jm2.a.getEmpty());
                } else if (obj2 != null) {
                    g5f g5fVar9 = this.K;
                    if (empty == null) {
                        empty = jm2.a.getEmpty();
                    }
                    g5fVar9.startData(i, empty, obj2);
                } else {
                    g5f g5fVar10 = this.K;
                    if (empty == null) {
                        empty = jm2.a.getEmpty();
                    }
                    g5fVar10.startGroup(i, empty);
                }
                this.P = this.K.anchor(currentGroup4);
                ee8 ee8Var5 = new ee8(i, -1, insertedGroupVirtualIndex(currentGroup4), -1, 0);
                l5cVar2.registerInsert(ee8Var5, this.k - l5cVar2.getStartIndex());
                l5cVar2.recordUsed(ee8Var5);
                l5cVar = new l5c(new ArrayList(), z ? 0 : this.k);
            }
        }
        enterGroup(z, l5cVar);
    }

    private final void startGroup(int i) {
        m3773startBaiHCIY(i, null, cz6.b.m1144getGroupULZAiWs(), null);
    }

    private final void startReaderGroup(boolean z, Object obj) {
        if (z) {
            this.I.startNode();
            return;
        }
        if (obj != null && this.I.getGroupAux() != obj) {
            this.O.updateAuxData(obj);
        }
        this.I.startGroup();
    }

    private final void startRoot() {
        this.m = 0;
        this.I = this.d.openReader();
        startGroup(100);
        this.c.startComposing$runtime_release();
        this.v = this.c.getCompositionLocalScope$runtime_release();
        this.y.push(qm2.asInt(this.x));
        this.x = changed(this.v);
        this.M = null;
        if (!this.q) {
            this.q = this.c.getCollectingParameterInformation$runtime_release();
        }
        if (!this.D) {
            this.D = this.c.getCollectingSourceInformation$runtime_release();
        }
        Set<ln2> set = (Set) xn2.read(this.v, ls7.getLocalInspectionTables());
        if (set != null) {
            set.add(this.d);
            this.c.recordInspectionTable$runtime_release(set);
        }
        startGroup(this.c.getCompoundHashKey$runtime_release());
    }

    private final void updateCompoundKeyWhenWeEnterGroup(int i, int i2, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.S = Integer.rotateLeft(((Enum) obj).ordinal() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
                return;
            } else {
                this.S = Integer.rotateLeft(obj.hashCode() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
                return;
            }
        }
        if (obj2 == null || i != 207 || t08.areEqual(obj2, jm2.a.getEmpty())) {
            this.S = Integer.rotateLeft(i ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3) ^ i2;
        } else {
            this.S = Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3) ^ i2;
        }
    }

    private final void updateCompoundKeyWhenWeEnterGroupKeyHash(int i, int i2) {
        this.S = Integer.rotateLeft(i ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3) ^ i2;
    }

    private final void updateCompoundKeyWhenWeExitGroup(int i, int i2, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                int iOrdinal = ((Enum) obj).ordinal();
                this.S = Integer.rotateRight(Integer.hashCode(iOrdinal) ^ Integer.rotateRight(getCompoundKeyHash(), 3), 3);
                return;
            } else {
                int iHashCode = obj.hashCode();
                this.S = Integer.rotateRight(Integer.hashCode(iHashCode) ^ Integer.rotateRight(getCompoundKeyHash(), 3), 3);
                return;
            }
        }
        if (obj2 == null || i != 207 || t08.areEqual(obj2, jm2.a.getEmpty())) {
            this.S = Integer.rotateRight(Integer.hashCode(i) ^ Integer.rotateRight(i2 ^ getCompoundKeyHash(), 3), 3);
        } else {
            int iHashCode2 = obj2.hashCode();
            this.S = Integer.rotateRight(Integer.hashCode(iHashCode2) ^ Integer.rotateRight(i2 ^ getCompoundKeyHash(), 3), 3);
        }
    }

    private final void updateCompoundKeyWhenWeExitGroupKeyHash(int i, int i2) {
        this.S = Integer.rotateRight(Integer.hashCode(i) ^ Integer.rotateRight(i2 ^ getCompoundKeyHash(), 3), 3);
    }

    private final void updateNodeCount(int i, int i2) {
        if (updatedNodeCount(i) != i2) {
            if (i < 0) {
                poa poaVar = this.p;
                if (poaVar == null) {
                    poaVar = new poa(0, 1, null);
                    this.p = poaVar;
                }
                poaVar.set(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                iArr = new int[this.I.getSize()];
                q70.fill$default(iArr, -1, 0, 0, 6, (Object) null);
                this.o = iArr;
            }
            iArr[i] = i2;
        }
    }

    private final void updateNodeCountOverrides(int i, int i2) {
        int iUpdatedNodeCount = updatedNodeCount(i);
        if (iUpdatedNodeCount != i2) {
            int i3 = i2 - iUpdatedNodeCount;
            int size = this.i.getSize() - 1;
            while (i != -1) {
                int iUpdatedNodeCount2 = updatedNodeCount(i) + i3;
                updateNodeCount(i, iUpdatedNodeCount2);
                for (int i4 = size; -1 < i4; i4--) {
                    l5c l5cVarPeek = this.i.peek(i4);
                    if (l5cVarPeek != null && l5cVarPeek.updateNodeCount(i, iUpdatedNodeCount2)) {
                        size = i4 - 1;
                        break;
                    }
                }
                if (i < 0) {
                    i = this.I.getParent();
                } else if (this.I.isNode(i)) {
                    return;
                } else {
                    i = this.I.parent(i);
                }
            }
        }
    }

    private final r9c updateProviderMapGroup(r9c r9cVar, r9c r9cVar2) {
        r9c.a aVarBuilder = r9cVar.builder();
        aVarBuilder.putAll(r9cVar2);
        r9c r9cVarBuild = aVarBuilder.build();
        startGroup(qm2.m, qm2.getProviderMaps());
        updateSlot(r9cVarBuild);
        updateSlot(r9cVar2);
        endGroup();
        return r9cVarBuild;
    }

    private final void updateSlot(Object obj) {
        nextSlot();
        updateValue(obj);
    }

    private final int updatedNodeCount(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.I.nodeCount(i) : i2;
        }
        poa poaVar = this.p;
        if (poaVar == null || !poaVar.contains(i)) {
            return 0;
        }
        return poaVar.get(i);
    }

    private final void validateNodeExpected() {
        if (!this.s) {
            qm2.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.s = false;
    }

    private final void validateNodeNotExpected() {
        if (this.s) {
            qm2.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    private final <R> R withReader(c5f c5fVar, dm6<? extends R> dm6Var) {
        c5f reader$runtime_release = getReader$runtime_release();
        int[] iArr = this.o;
        bu7 bu7Var = this.w;
        this.o = null;
        this.w = null;
        try {
            setReader$runtime_release(c5fVar);
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            setReader$runtime_release(reader$runtime_release);
            this.o = iArr;
            this.w = bu7Var;
            wp7.finallyEnd(1);
        }
    }

    @Override // defpackage.jm2
    public <V, T> void apply(V v, @dza wm6<? super T, ? super V, u1h> wm6Var) {
        if (getInserting()) {
            this.Q.updateNode(v, wm6Var);
        } else {
            this.O.updateNode(v, wm6Var);
        }
    }

    @Override // defpackage.jm2
    @dza
    public jn2 buildContext() {
        startGroup(qm2.o, qm2.getReference());
        if (getInserting()) {
            g5f.markGroup$default(this.K, 0, 1, null);
        }
        Object objNextSlot = nextSlot();
        a aVar = objNextSlot instanceof a ? (a) objNextSlot : null;
        if (aVar == null) {
            int compoundKeyHash = getCompoundKeyHash();
            boolean z = this.q;
            boolean z2 = this.D;
            nz2 composition = getComposition();
            nn2 nn2Var = composition instanceof nn2 ? (nn2) composition : null;
            aVar = new a(new b(compoundKeyHash, z, z2, nn2Var != null ? nn2Var.getObserverHolder$runtime_release() : null));
            updateValue(aVar);
        }
        aVar.getRef().updateCompositionLocalScope(currentCompositionLocalScope());
        endGroup();
        return aVar.getRef();
    }

    @pl2
    public final <T> T cache(boolean z, @dza dm6<? extends T> dm6Var) {
        T t = (T) nextSlotForCache();
        if (t != jm2.a.getEmpty() && !z) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        updateCachedValue(tInvoke);
        return tInvoke;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(@k1b Object obj) {
        if (t08.areEqual(nextSlot(), obj)) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changedInstance(@k1b Object obj) {
        if (nextSlot() == obj) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final void changesApplied$runtime_release() {
        this.w = null;
    }

    @Override // defpackage.jm2
    public void collectParameterInformation() {
        this.q = true;
        this.D = true;
        this.d.collectSourceInformation();
        this.J.collectSourceInformation();
        this.K.updateToTableMaps();
    }

    public final void composeContent$runtime_release(@dza e8e<nad, Object> e8eVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        if (!this.f.isEmpty()) {
            qm2.composeImmediateRuntimeError("Expected applyChanges() to have been called");
        }
        doCompose(e8eVar, wm6Var);
    }

    @Override // defpackage.jm2
    @nx7
    public <T> T consume(@dza qn2<T> qn2Var) {
        return (T) xn2.read(currentCompositionLocalScope(), qn2Var);
    }

    @Override // defpackage.jm2
    public <T> void createNode(@dza dm6<? extends T> dm6Var) {
        validateNodeExpected();
        if (!getInserting()) {
            qm2.composeImmediateRuntimeError("createNode() can only be called when inserting");
        }
        int iPeek = this.n.peek();
        g5f g5fVar = this.K;
        ao aoVarAnchor = g5fVar.anchor(g5fVar.getParent());
        this.l++;
        this.Q.createAndInsertNode(dm6Var, iPeek, aoVarAnchor);
    }

    public final void deactivate$runtime_release() {
        this.F.clear();
        this.t.clear();
        this.f.clear();
        this.w = null;
    }

    @Override // defpackage.jm2
    @pl2
    public void deactivateToEndGroup(boolean z) {
        if (!(this.l == 0)) {
            qm2.composeImmediateRuntimeError("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        if (!z) {
            skipReaderToGroupEnd();
            return;
        }
        int currentGroup = this.I.getCurrentGroup();
        int currentEnd = this.I.getCurrentEnd();
        this.O.deactivateCurrentGroup();
        qm2.removeRange(this.t, currentGroup, currentEnd);
        this.I.skipToGroupEnd();
    }

    @Override // defpackage.jm2
    public void disableReusing() {
        this.z = false;
    }

    @Override // defpackage.jm2
    public void disableSourceInformation() {
        this.D = false;
    }

    public final void dispose$runtime_release() {
        Object objBeginSection = agg.a.beginSection("Compose:Composer.dispose");
        try {
            this.c.unregisterComposer$runtime_release(this);
            deactivate$runtime_release();
            getApplier().clear();
            this.H = true;
            u1h u1hVar = u1h.a;
        } finally {
            agg.a.endSection(objBeginSection);
        }
    }

    @Override // defpackage.jm2
    public void enableReusing() {
        this.z = this.A >= 0;
    }

    @Override // defpackage.jm2
    @pl2
    public void endDefaults() {
        endGroup();
        nad currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release == null || !currentRecomposeScope$runtime_release.getUsed()) {
            return;
        }
        currentRecomposeScope$runtime_release.setDefaultsInScope(true);
    }

    @Override // defpackage.jm2
    @pl2
    public void endMovableGroup() {
        endGroup();
    }

    @Override // defpackage.jm2
    public void endNode() {
        end(true);
    }

    @Override // defpackage.jm2
    @nx7
    public void endProvider() {
        endGroup();
        endGroup();
        this.x = qm2.asBool(this.y.pop());
        this.M = null;
    }

    @Override // defpackage.jm2
    @nx7
    public void endProviders() {
        endGroup();
        endGroup();
        this.x = qm2.asBool(this.y.pop());
        this.M = null;
    }

    @Override // defpackage.jm2
    @pl2
    public void endReplaceGroup() {
        endGroup();
    }

    @Override // defpackage.jm2
    @pl2
    public void endReplaceableGroup() {
        endGroup();
    }

    @Override // defpackage.jm2
    @pl2
    @k1b
    public i8e endRestartGroup() {
        ao aoVarAnchor;
        gm6<in2, u1h> gm6VarEnd;
        nad nadVar = null;
        nad nadVarPop = this.F.isNotEmpty() ? this.F.pop() : null;
        if (nadVarPop != null) {
            nadVarPop.setRequiresRecompose(false);
        }
        if (nadVarPop != null && (gm6VarEnd = nadVarPop.end(this.C)) != null) {
            this.O.endCompositionScope(gm6VarEnd, getComposition());
        }
        if (nadVarPop != null && !nadVarPop.getSkipped$runtime_release() && (nadVarPop.getUsed() || this.q)) {
            if (nadVarPop.getAnchor() == null) {
                if (getInserting()) {
                    g5f g5fVar = this.K;
                    aoVarAnchor = g5fVar.anchor(g5fVar.getParent());
                } else {
                    c5f c5fVar = this.I;
                    aoVarAnchor = c5fVar.anchor(c5fVar.getParent());
                }
                nadVarPop.setAnchor(aoVarAnchor);
            }
            nadVarPop.setDefaultsInvalid(false);
            nadVar = nadVarPop;
        }
        end(false);
        return nadVar;
    }

    @Override // defpackage.jm2
    public void endReusableGroup() {
        if (this.z && this.I.getParent() == this.A) {
            this.A = -1;
            this.z = false;
        }
        end(false);
    }

    public final void endReuseFromRoot() {
        if (!(!this.G && this.A == 100)) {
            gqc.throwIllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
        }
        this.A = -1;
        this.z = false;
    }

    @Override // defpackage.jm2
    public void endToMarker(int i) {
        if (i < 0) {
            int i2 = -i;
            g5f g5fVar = this.K;
            while (true) {
                int parent = g5fVar.getParent();
                if (parent <= i2) {
                    return;
                } else {
                    end(g5fVar.isNode(parent));
                }
            }
        } else {
            if (getInserting()) {
                g5f g5fVar2 = this.K;
                while (getInserting()) {
                    end(g5fVar2.isNode(g5fVar2.getParent()));
                }
            }
            c5f c5fVar = this.I;
            while (true) {
                int parent2 = c5fVar.getParent();
                if (parent2 <= i) {
                    return;
                } else {
                    end(c5fVar.isNode(parent2));
                }
            }
        }
    }

    public final boolean forceRecomposeScopes$runtime_release() {
        if (this.q) {
            return false;
        }
        this.q = true;
        this.r = true;
        return true;
    }

    @Override // defpackage.jm2
    @dza
    public l40<?> getApplier() {
        return this.b;
    }

    @Override // defpackage.jm2
    @c0g
    @dza
    public y03 getApplyCoroutineContext() {
        return this.c.getEffectCoroutineContext();
    }

    public final boolean getAreChildrenComposing$runtime_release() {
        return this.B > 0;
    }

    public final int getChangeCount$runtime_release() {
        return this.f.getSize();
    }

    @Override // defpackage.jm2
    @dza
    public nz2 getComposition() {
        return this.h;
    }

    @Override // defpackage.jm2
    @dza
    public ln2 getCompositionData() {
        return this.d;
    }

    @Override // defpackage.jm2
    public int getCompoundKeyHash() {
        return this.S;
    }

    @Override // defpackage.jm2
    @dza
    public wn2 getCurrentCompositionLocalMap() {
        return currentCompositionLocalScope();
    }

    @Override // defpackage.jm2
    public int getCurrentMarker() {
        return getInserting() ? -this.K.getParent() : this.I.getParent();
    }

    @k1b
    public final nad getCurrentRecomposeScope$runtime_release() {
        hdf<nad> hdfVar = this.F;
        if (this.B == 0 && hdfVar.isNotEmpty()) {
            return hdfVar.peek();
        }
        return null;
    }

    @Override // defpackage.jm2
    public boolean getDefaultsInvalid() {
        if (!getSkipping() || this.x) {
            return true;
        }
        nad currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        return currentRecomposeScope$runtime_release != null && currentRecomposeScope$runtime_release.getDefaultsInvalid();
    }

    @k1b
    public final vr1 getDeferredChanges$runtime_release() {
        return this.N;
    }

    public final boolean getHasInvalidations() {
        return !this.t.isEmpty();
    }

    public final boolean getHasPendingChanges$runtime_release() {
        return this.f.isNotEmpty();
    }

    @dza
    public final d5f getInsertTable$runtime_release() {
        return this.J;
    }

    @Override // defpackage.jm2
    public boolean getInserting() {
        return this.R;
    }

    @dza
    public final c5f getReader$runtime_release() {
        return this.I;
    }

    @Override // defpackage.jm2
    @k1b
    public mad getRecomposeScope() {
        return getCurrentRecomposeScope$runtime_release();
    }

    @Override // defpackage.jm2
    @k1b
    public Object getRecomposeScopeIdentity() {
        nad currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release != null) {
            return currentRecomposeScope$runtime_release.getAnchor();
        }
        return null;
    }

    @Override // defpackage.jm2
    public boolean getSkipping() {
        nad currentRecomposeScope$runtime_release;
        return (getInserting() || this.z || this.x || (currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release()) == null || currentRecomposeScope$runtime_release.getRequiresRecompose() || this.r) ? false : true;
    }

    @Override // defpackage.jm2
    @nx7
    public void insertMovableContent(@dza zja<?> zjaVar, @k1b Object obj) {
        t08.checkNotNull(zjaVar, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        invokeMovableContentLambda(zjaVar, currentCompositionLocalScope(), obj, false);
    }

    @Override // defpackage.jm2
    @nx7
    public void insertMovableContentReferences(@dza List<zvb<cka, cka>> list) {
        try {
            insertMovableContentGuarded(list);
            cleanUpCompose();
        } catch (Throwable th) {
            abortRoot();
            throw th;
        }
    }

    public final boolean isComposing$runtime_release() {
        return this.G;
    }

    public final boolean isDisposed$runtime_release() {
        return this.H;
    }

    @Override // defpackage.jm2
    @dza
    @pl2
    public Object joinKey(@k1b Object obj, @k1b Object obj2) {
        Object key = qm2.getKey(this.I.getGroupObjectKey(), obj, obj2);
        return key == null ? new f78(obj, obj2) : key;
    }

    @k1b
    @o1d
    public final Object nextSlot() {
        if (getInserting()) {
            validateNodeNotExpected();
            return jm2.a.getEmpty();
        }
        Object next = this.I.next();
        return (!this.z || (next instanceof zqd)) ? next : jm2.a.getEmpty();
    }

    @k1b
    @o1d
    public final Object nextSlotForCache() {
        if (getInserting()) {
            validateNodeNotExpected();
            return jm2.a.getEmpty();
        }
        Object next = this.I.next();
        if (!this.z || (next instanceof zqd)) {
            return next instanceof dgd ? ((dgd) next).getWrapped() : next;
        }
        return jm2.a.getEmpty();
    }

    @c0g
    public final int parentKey$runtime_release() {
        if (getInserting()) {
            g5f g5fVar = this.K;
            return g5fVar.groupKey(g5fVar.getParent());
        }
        c5f c5fVar = this.I;
        return c5fVar.groupKey(c5fVar.getParent());
    }

    public final void prepareCompose$runtime_release(@dza dm6<u1h> dm6Var) {
        if (this.G) {
            qm2.composeImmediateRuntimeError("Preparing a composition while composing is not supported");
        }
        this.G = true;
        try {
            dm6Var.invoke();
        } finally {
            this.G = false;
        }
    }

    public final boolean recompose$runtime_release(@dza e8e<nad, Object> e8eVar) {
        if (!this.f.isEmpty()) {
            qm2.composeImmediateRuntimeError("Expected applyChanges() to have been called");
        }
        if (e8eVar.getSize() <= 0 && this.t.isEmpty() && !this.r) {
            return false;
        }
        doCompose(e8eVar, null);
        return this.f.isNotEmpty();
    }

    @Override // defpackage.jm2
    public void recordSideEffect(@dza dm6<u1h> dm6Var) {
        this.O.sideEffect(dm6Var);
    }

    @Override // defpackage.jm2
    public void recordUsed(@dza mad madVar) {
        nad nadVar = madVar instanceof nad ? (nad) madVar : null;
        if (nadVar == null) {
            return;
        }
        nadVar.setUsed(true);
    }

    @Override // defpackage.jm2
    @k1b
    public Object rememberedValue() {
        return nextSlotForCache();
    }

    public final void setDeferredChanges$runtime_release(@k1b vr1 vr1Var) {
        this.N = vr1Var;
    }

    public final void setInsertTable$runtime_release(@dza d5f d5fVar) {
        this.J = d5fVar;
    }

    public final void setReader$runtime_release(@dza c5f c5fVar) {
        this.I = c5fVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    @Override // defpackage.jm2
    @pl2
    public void skipCurrentGroup() {
        int iRotateLeft;
        int iHashCode;
        int iHashCode2;
        if (this.t.isEmpty()) {
            skipGroup();
            return;
        }
        c5f c5fVar = this.I;
        int groupKey = c5fVar.getGroupKey();
        Object groupObjectKey = c5fVar.getGroupObjectKey();
        Object groupAux = c5fVar.getGroupAux();
        int i = this.m;
        if (groupObjectKey == null) {
            if (groupAux == null || groupKey != 207 || t08.areEqual(groupAux, jm2.a.getEmpty())) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ groupKey, 3) ^ i;
            } else {
                this.S = Integer.rotateLeft(groupAux.hashCode() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3) ^ i;
            }
            startReaderGroup(c5fVar.isNode(), null);
            recomposeToGroupEnd();
            c5fVar.endGroup();
            if (groupObjectKey != null) {
                if (groupObjectKey instanceof Enum) {
                    iHashCode = ((Enum) groupObjectKey).ordinal();
                } else {
                    iHashCode = groupObjectKey.hashCode();
                }
                iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else {
                if (groupAux == null && groupKey == 207 && !t08.areEqual(groupAux, jm2.a.getEmpty())) {
                    this.S = Integer.rotateRight(Integer.hashCode(groupAux.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash() ^ i, 3), 3);
                    return;
                }
                iHashCode2 = Integer.rotateRight(getCompoundKeyHash() ^ i, 3) ^ Integer.hashCode(groupKey);
            }
            this.S = Integer.rotateRight(iHashCode2, 3);
        }
        iRotateLeft = Integer.rotateLeft((groupObjectKey instanceof Enum ? ((Enum) groupObjectKey).ordinal() : groupObjectKey.hashCode()) ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
        this.S = iRotateLeft;
        startReaderGroup(c5fVar.isNode(), null);
        recomposeToGroupEnd();
        c5fVar.endGroup();
        if (groupObjectKey != null) {
            if (groupAux == null) {
            }
            iHashCode2 = Integer.rotateRight(getCompoundKeyHash() ^ i, 3) ^ Integer.hashCode(groupKey);
        } else {
            if (groupObjectKey instanceof Enum) {
                iHashCode = ((Enum) groupObjectKey).ordinal();
            } else {
                iHashCode = groupObjectKey.hashCode();
            }
            iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
        }
        this.S = Integer.rotateRight(iHashCode2, 3);
    }

    @Override // defpackage.jm2
    @pl2
    public void skipToGroupEnd() {
        if (!(this.l == 0)) {
            qm2.composeImmediateRuntimeError("No nodes can be emitted before calling skipAndEndGroup");
        }
        nad currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release != null) {
            currentRecomposeScope$runtime_release.scopeSkipped();
        }
        if (this.t.isEmpty()) {
            skipReaderToGroupEnd();
        } else {
            recomposeToGroupEnd();
        }
    }

    @Override // defpackage.jm2
    @pl2
    public void sourceInformation(@dza String str) {
        if (getInserting() && this.D) {
            this.K.recordGroupSourceInformation(str);
        }
    }

    @Override // defpackage.jm2
    @pl2
    public void sourceInformationMarkerEnd() {
        if (getInserting() && this.D) {
            this.K.recordGrouplessCallSourceInformationEnd();
        }
    }

    @Override // defpackage.jm2
    @pl2
    public void sourceInformationMarkerStart(int i, @dza String str) {
        if (getInserting() && this.D) {
            this.K.recordGrouplessCallSourceInformationStart(i, str);
        }
    }

    public final int stacksSize$runtime_release() {
        return this.u.getSize() + this.F.getSize() + this.y.getSize() + this.i.getSize() + this.n.getSize();
    }

    @Override // defpackage.jm2
    @pl2
    public void startDefaults() {
        m3773startBaiHCIY(qm2.d, null, cz6.b.m1144getGroupULZAiWs(), null);
    }

    @Override // defpackage.jm2
    @pl2
    public void startMovableGroup(int i, @k1b Object obj) {
        m3773startBaiHCIY(i, obj, cz6.b.m1144getGroupULZAiWs(), null);
    }

    @Override // defpackage.jm2
    public void startNode() {
        m3773startBaiHCIY(125, null, cz6.b.m1145getNodeULZAiWs(), null);
        this.s = true;
    }

    @Override // defpackage.jm2
    @nx7
    public void startProvider(@dza yzc<?> yzcVar) {
        pah<?> pahVar;
        r9c r9cVarCurrentCompositionLocalScope = currentCompositionLocalScope();
        startGroup(201, qm2.getProvider());
        Object objRememberedValue = rememberedValue();
        if (t08.areEqual(objRememberedValue, jm2.a.getEmpty())) {
            pahVar = null;
        } else {
            t08.checkNotNull(objRememberedValue, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            pahVar = (pah) objRememberedValue;
        }
        qn2<?> compositionLocal = yzcVar.getCompositionLocal();
        t08.checkNotNull(compositionLocal, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        t08.checkNotNull(yzcVar, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        pah<?> pahVarUpdatedStateOf$runtime_release = compositionLocal.updatedStateOf$runtime_release(yzcVar, pahVar);
        boolean zAreEqual = t08.areEqual(pahVarUpdatedStateOf$runtime_release, pahVar);
        if (!zAreEqual) {
            updateRememberedValue(pahVarUpdatedStateOf$runtime_release);
        }
        boolean z = true;
        boolean z2 = false;
        if (getInserting()) {
            if (yzcVar.getCanOverride() || !xn2.contains(r9cVarCurrentCompositionLocalScope, compositionLocal)) {
                r9cVarCurrentCompositionLocalScope = r9cVarCurrentCompositionLocalScope.putValue(compositionLocal, pahVarUpdatedStateOf$runtime_release);
            }
            this.L = true;
        } else {
            c5f c5fVar = this.I;
            Object objGroupAux = c5fVar.groupAux(c5fVar.getCurrentGroup());
            t08.checkNotNull(objGroupAux, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            r9c r9cVar = (r9c) objGroupAux;
            r9cVarCurrentCompositionLocalScope = (!(getSkipping() && zAreEqual) && (yzcVar.getCanOverride() || !xn2.contains(r9cVarCurrentCompositionLocalScope, compositionLocal))) ? r9cVarCurrentCompositionLocalScope.putValue(compositionLocal, pahVarUpdatedStateOf$runtime_release) : r9cVar;
            if (!this.z && r9cVar == r9cVarCurrentCompositionLocalScope) {
                z = false;
            }
            z2 = z;
        }
        if (z2 && !getInserting()) {
            recordProviderUpdate(r9cVarCurrentCompositionLocalScope);
        }
        this.y.push(qm2.asInt(this.x));
        this.x = z2;
        this.M = r9cVarCurrentCompositionLocalScope;
        m3773startBaiHCIY(202, qm2.getCompositionLocalMap(), cz6.b.m1144getGroupULZAiWs(), r9cVarCurrentCompositionLocalScope);
    }

    @Override // defpackage.jm2
    @nx7
    public void startProviders(@dza yzc<?>[] yzcVarArr) {
        r9c r9cVarUpdateProviderMapGroup;
        r9c r9cVarCurrentCompositionLocalScope = currentCompositionLocalScope();
        startGroup(201, qm2.getProvider());
        boolean z = true;
        boolean z2 = false;
        if (getInserting()) {
            r9cVarUpdateProviderMapGroup = updateProviderMapGroup(r9cVarCurrentCompositionLocalScope, xn2.updateCompositionMap$default(yzcVarArr, r9cVarCurrentCompositionLocalScope, null, 4, null));
            this.L = true;
        } else {
            Object objGroupGet = this.I.groupGet(0);
            t08.checkNotNull(objGroupGet, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            r9c r9cVar = (r9c) objGroupGet;
            Object objGroupGet2 = this.I.groupGet(1);
            t08.checkNotNull(objGroupGet2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            r9c r9cVar2 = (r9c) objGroupGet2;
            r9c r9cVarUpdateCompositionMap = xn2.updateCompositionMap(yzcVarArr, r9cVarCurrentCompositionLocalScope, r9cVar2);
            if (getSkipping() && !this.z && t08.areEqual(r9cVar2, r9cVarUpdateCompositionMap)) {
                skipGroup();
                r9cVarUpdateProviderMapGroup = r9cVar;
            } else {
                r9cVarUpdateProviderMapGroup = updateProviderMapGroup(r9cVarCurrentCompositionLocalScope, r9cVarUpdateCompositionMap);
                if (!this.z && t08.areEqual(r9cVarUpdateProviderMapGroup, r9cVar)) {
                    z = false;
                }
                z2 = z;
            }
        }
        if (z2 && !getInserting()) {
            recordProviderUpdate(r9cVarUpdateProviderMapGroup);
        }
        this.y.push(qm2.asInt(this.x));
        this.x = z2;
        this.M = r9cVarUpdateProviderMapGroup;
        m3773startBaiHCIY(202, qm2.getCompositionLocalMap(), cz6.b.m1144getGroupULZAiWs(), r9cVarUpdateProviderMapGroup);
    }

    @Override // defpackage.jm2
    @pl2
    public void startReplaceGroup(int i) {
        if (this.j != null) {
            m3773startBaiHCIY(i, null, cz6.b.m1144getGroupULZAiWs(), null);
            return;
        }
        validateNodeNotExpected();
        this.S = this.m ^ Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ i, 3);
        this.m++;
        c5f c5fVar = this.I;
        if (getInserting()) {
            c5fVar.beginEmpty();
            this.K.startGroup(i, jm2.a.getEmpty());
            enterGroup(false, null);
            return;
        }
        if (c5fVar.getGroupKey() == i && !c5fVar.getHasObjectKey()) {
            c5fVar.startGroup();
            enterGroup(false, null);
            return;
        }
        if (!c5fVar.isGroupEnd()) {
            int i2 = this.k;
            int currentGroup = c5fVar.getCurrentGroup();
            recordDelete();
            this.O.removeNode(i2, c5fVar.skipGroup());
            qm2.removeRange(this.t, currentGroup, c5fVar.getCurrentGroup());
        }
        c5fVar.beginEmpty();
        this.R = true;
        this.M = null;
        ensureWriter();
        g5f g5fVar = this.K;
        g5fVar.beginInsert();
        int currentGroup2 = g5fVar.getCurrentGroup();
        g5fVar.startGroup(i, jm2.a.getEmpty());
        this.P = g5fVar.anchor(currentGroup2);
        enterGroup(false, null);
    }

    @Override // defpackage.jm2
    @pl2
    public void startReplaceableGroup(int i) {
        m3773startBaiHCIY(i, null, cz6.b.m1144getGroupULZAiWs(), null);
    }

    @Override // defpackage.jm2
    @dza
    @pl2
    public jm2 startRestartGroup(int i) {
        startReplaceGroup(i);
        addRecomposeScope();
        return this;
    }

    @Override // defpackage.jm2
    public void startReusableGroup(int i, @k1b Object obj) {
        if (!getInserting() && this.I.getGroupKey() == i && !t08.areEqual(this.I.getGroupAux(), obj) && this.A < 0) {
            this.A = this.I.getCurrentGroup();
            this.z = true;
        }
        m3773startBaiHCIY(i, null, cz6.b.m1144getGroupULZAiWs(), obj);
    }

    @Override // defpackage.jm2
    public void startReusableNode() {
        m3773startBaiHCIY(125, null, cz6.b.m1146getReusableNodeULZAiWs(), null);
        this.s = true;
    }

    public final void startReuseFromRoot() {
        this.A = 100;
        this.z = true;
    }

    public final boolean tryImminentInvalidation$runtime_release(@dza nad nadVar, @k1b Object obj) {
        ao anchor = nadVar.getAnchor();
        if (anchor == null) {
            return false;
        }
        int indexFor = anchor.toIndexFor(this.I.getTable$runtime_release());
        if (!this.G || indexFor < this.I.getCurrentGroup()) {
            return false;
        }
        qm2.insertIfMissing(this.t, indexFor, nadVar, obj);
        return true;
    }

    @o1d
    public final void updateCachedValue(@k1b Object obj) {
        if (obj instanceof cgd) {
            if (getInserting()) {
                this.O.remember((cgd) obj);
            }
            this.e.add(obj);
            obj = new dgd((cgd) obj, rememberObserverAnchor());
        }
        updateValue(obj);
    }

    @Override // defpackage.jm2
    public void updateRememberedValue(@k1b Object obj) {
        updateCachedValue(obj);
    }

    @o1d
    public final void updateValue(@k1b Object obj) {
        if (getInserting()) {
            this.K.update(obj);
            return;
        }
        if (!this.I.getHadNext()) {
            lm2 lm2Var = this.O;
            c5f c5fVar = this.I;
            lm2Var.appendValue(c5fVar.anchor(c5fVar.getParent()), obj);
            return;
        }
        int groupSlotIndex = this.I.getGroupSlotIndex() - 1;
        if (!this.O.getPastParent()) {
            this.O.updateValue(obj, groupSlotIndex);
            return;
        }
        lm2 lm2Var2 = this.O;
        c5f c5fVar2 = this.I;
        lm2Var2.updateAnchoredValue(obj, c5fVar2.anchor(c5fVar2.getParent()), groupSlotIndex);
    }

    @Override // defpackage.jm2
    public void useNode() {
        validateNodeExpected();
        if (getInserting()) {
            qm2.composeImmediateRuntimeError("useNode() called while inserting");
        }
        Object node = getNode(this.I);
        this.O.moveDown(node);
        if (this.z && (node instanceof zl2)) {
            this.O.useNode(node);
        }
    }

    public final void verifyConsistent$runtime_release() {
        this.J.verifyWellFormed();
    }

    private final void startGroup(int i, Object obj) {
        m3773startBaiHCIY(i, obj, cz6.b.m1144getGroupULZAiWs(), null);
    }

    private final r9c currentCompositionLocalScope(int i) {
        r9c r9cVar;
        if (getInserting() && this.L) {
            int parent = this.K.getParent();
            while (parent > 0) {
                if (this.K.groupKey(parent) == 202 && t08.areEqual(this.K.groupObjectKey(parent), qm2.getCompositionLocalMap())) {
                    Object objGroupAux = this.K.groupAux(parent);
                    t08.checkNotNull(objGroupAux, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    r9c r9cVar2 = (r9c) objGroupAux;
                    this.M = r9cVar2;
                    return r9cVar2;
                }
                parent = this.K.parent(parent);
            }
        }
        if (this.I.getSize() > 0) {
            while (i > 0) {
                if (this.I.groupKey(i) == 202 && t08.areEqual(this.I.groupObjectKey(i), qm2.getCompositionLocalMap())) {
                    bu7<r9c> bu7Var = this.w;
                    if (bu7Var == null || (r9cVar = bu7Var.get(i)) == null) {
                        Object objGroupAux2 = this.I.groupAux(i);
                        t08.checkNotNull(objGroupAux2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        r9cVar = (r9c) objGroupAux2;
                    }
                    this.M = r9cVar;
                    return r9cVar;
                }
                i = this.I.parent(i);
            }
        }
        r9c r9cVar3 = this.v;
        this.M = r9cVar3;
        return r9cVar3;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(char c2) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Character) && c2 == ((Character) objNextSlot).charValue()) {
            return false;
        }
        updateValue(Character.valueOf(c2));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(byte b2) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Byte) && b2 == ((Number) objNextSlot).byteValue()) {
            return false;
        }
        updateValue(Byte.valueOf(b2));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(short s) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Short) && s == ((Number) objNextSlot).shortValue()) {
            return false;
        }
        updateValue(Short.valueOf(s));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(boolean z) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Boolean) && z == ((Boolean) objNextSlot).booleanValue()) {
            return false;
        }
        updateValue(Boolean.valueOf(z));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(float f2) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Float) && f2 == ((Number) objNextSlot).floatValue()) {
            return false;
        }
        updateValue(Float.valueOf(f2));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(long j) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Long) && j == ((Number) objNextSlot).longValue()) {
            return false;
        }
        updateValue(Long.valueOf(j));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(double d2) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Double) && d2 == ((Number) objNextSlot).doubleValue()) {
            return false;
        }
        updateValue(Double.valueOf(d2));
        return true;
    }

    @Override // defpackage.jm2
    @pl2
    public boolean changed(int i) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Integer) && i == ((Number) objNextSlot).intValue()) {
            return false;
        }
        updateValue(Integer.valueOf(i));
        return true;
    }
}
