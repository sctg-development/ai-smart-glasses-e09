package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class yob {
    public static final int c = 0;
    public final int a;
    public final int b;

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy\n*L\n1#1,990:1\n116#1:991\n116#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy\n*L\n119#1:991\n128#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class a extends yob {

        @dza
        public static final a d = new a();
        public static final int e = 0;

        private a() {
            super(1, 0, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.advanceBy(cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getDistance-jn0FJLE, reason: not valid java name */
        public final int m5467getDistancejn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "distance" : super.mo5465intParamNamew8GmfQM(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$SideEffect\n*L\n1#1,990:1\n135#1:991\n135#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$SideEffect\n*L\n138#1:991\n147#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class a0 extends yob {

        @dza
        public static final a0 d = new a0();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private a0() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            bgdVar.sideEffect((dm6) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getEffect-HpuvwBQ, reason: not valid java name */
        public final int m5468getEffectHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "effect" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AppendValue\n*L\n1#1,990:1\n169#1:991\n170#1:992\n169#1:993\n170#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AppendValue\n*L\n173#1:991\n174#1:992\n183#1:993\n184#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class b extends yob {

        @dza
        public static final b d = new b();
        public static final int e = 0;

        private b() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            Object objMo1075getObject31yXWZQ = cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            if (objMo1075getObject31yXWZQ instanceof dgd) {
                bgdVar.remembering(((dgd) objMo1075getObject31yXWZQ).getWrapped());
            }
            g5fVar.appendSlot(aoVar, objMo1075getObject31yXWZQ);
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5469getAnchorHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m5470getValueHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "anchor";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "value" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @ddf(parameters = 1)
    public static final class b0 extends yob {

        @dza
        public static final b0 d = new b0();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private b0() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.skipToGroupEnd();
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ApplyChangeList\n*L\n1#1,990:1\n788#1:991\n789#1:992\n789#1:993\n788#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ApplyChangeList\n*L\n792#1:991\n793#1:992\n802#1:993\n804#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class c extends yob {

        @dza
        public static final c d = new c();
        public static final int e = 0;

        private c() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            tu7 tu7Var = (tu7) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            int element = tu7Var != null ? tu7Var.getElement() : 0;
            vr1 vr1Var = (vr1) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            if (element > 0) {
                l40Var = new lib(l40Var, element);
            }
            vr1Var.executeAndFlushAllPendingChanges(l40Var, g5fVar, bgdVar);
        }

        /* JADX INFO: renamed from: getChanges-HpuvwBQ, reason: not valid java name */
        public final int m5471getChangesHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getEffectiveNodeIndex-HpuvwBQ, reason: not valid java name */
        public final int m5472getEffectiveNodeIndexHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "changes";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "effectiveNodeIndex" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TestOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,990:1\n1#2:991\n*E\n"})
    @ddf(parameters = 0)
    public static final class c0 extends yob {
        public static final int g = 8;

        @dza
        public final an6<l40<?>, g5f, bgd, u1h> d;

        @dza
        public final List<q> e;

        @dza
        public final List<t<Object>> f;

        public static final class a extends ah8 implements an6<l40<?>, g5f, bgd, u1h> {
            public static final a a = new a();

            public a() {
                super(3);
            }

            @Override // defpackage.an6
            public /* bridge */ /* synthetic */ u1h invoke(l40<?> l40Var, g5f g5fVar, bgd bgdVar) {
                invoke2(l40Var, g5fVar, bgdVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            }
        }

        @c0g
        public c0() {
            this(0, 0, null, 7, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            this.d.invoke(l40Var, g5fVar, bgdVar);
        }

        @dza
        public final an6<l40<?>, g5f, bgd, u1h> getBlock() {
            return this.d;
        }

        @dza
        public final List<q> getIntParams() {
            return this.e;
        }

        @dza
        public final List<t<Object>> getObjParams() {
            return this.f;
        }

        @Override // defpackage.yob
        @dza
        public String toString() {
            return "TestOperation(ints = " + getInts() + ", objects = " + getObjects() + ")@" + System.identityHashCode(this);
        }

        public /* synthetic */ c0(int i, int i2, an6 an6Var, int i3, oo3 oo3Var) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? a.a : an6Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @c0g
        public c0(int i, int i2, @dza an6<? super l40<?>, ? super g5f, ? super bgd, u1h> an6Var) {
            super(i, i2, null);
            this.d = an6Var;
            ArrayList arrayList = new ArrayList(i);
            for (int i3 = 0; i3 < i; i3++) {
                arrayList.add(q.m5503boximpl(q.m5504constructorimpl(i3)));
            }
            this.e = arrayList;
            ArrayList arrayList2 = new ArrayList(i2);
            for (int i4 = 0; i4 < i2; i4++) {
                arrayList2.add(t.m5514boximpl(t.m5515constructorimpl(i4)));
            }
            this.f = arrayList2;
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,990:1\n674#1:991\n675#1:992\n674#1:993\n675#1:994\n64#2,6:995\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation\n*L\n678#1:991\n679#1:992\n688#1:993\n689#1:994\n691#1:995,6\n*E\n"})
    @ddf(parameters = 1)
    public static final class d extends yob {

        @dza
        public static final d d = new d();
        public static final int e = 0;

        private d() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            int element = ((tu7) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0))).getElement();
            List list = (List) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj = list.get(i);
                t08.checkNotNull(l40Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i2 = element + i;
                l40Var.insertBottomUp(i2, obj);
                l40Var.insertTopDown(i2, obj);
            }
        }

        /* JADX INFO: renamed from: getEffectiveNodeIndex-HpuvwBQ, reason: not valid java name */
        public final int m5473getEffectiveNodeIndexHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getNodes-HpuvwBQ, reason: not valid java name */
        public final int m5474getNodesHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "effectiveNodeIndex";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "nodes" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TrimParentValues\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotWriter\n*L\n1#1,990:1\n193#1:991\n193#1:992\n1871#2,6:993\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TrimParentValues\n*L\n196#1:991\n205#1:992\n207#1:993,6\n*E\n"})
    @ddf(parameters = 1)
    public static final class d0 extends yob {

        @dza
        public static final d0 d = new d0();
        public static final int e = 0;

        private d0() {
            super(1, 0, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            int iMo1074getIntw8GmfQM = cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0));
            int slotsSize = g5fVar.getSlotsSize();
            int parent = g5fVar.getParent();
            int iSlotsStartIndex$runtime_release = g5fVar.slotsStartIndex$runtime_release(parent);
            int iSlotsEndIndex$runtime_release = g5fVar.slotsEndIndex$runtime_release(parent);
            for (int iMax = Math.max(iSlotsStartIndex$runtime_release, iSlotsEndIndex$runtime_release - iMo1074getIntw8GmfQM); iMax < iSlotsEndIndex$runtime_release; iMax++) {
                Object obj = g5fVar.c[g5fVar.dataIndexToDataAddress(iMax)];
                if (obj instanceof dgd) {
                    bgdVar.forgetting(((dgd) obj).getWrapped(), slotsSize - iMax, -1, -1);
                } else if (obj instanceof nad) {
                    ((nad) obj).release();
                }
            }
            g5fVar.trimTailSlots(iMo1074getIntw8GmfQM);
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m5475getCountjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "count" : super.mo5465intParamNamew8GmfQM(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation\n*L\n1#1,990:1\n701#1:991\n702#1:992\n703#1:993\n704#1:994\n703#1:995\n704#1:996\n702#1:997\n701#1:998\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation\n*L\n707#1:991\n708#1:992\n709#1:993\n710#1:994\n719#1:995\n720#1:996\n722#1:997\n724#1:998\n*E\n"})
    @ddf(parameters = 1)
    public static final class e extends yob {

        @dza
        public static final e d = new e();
        public static final int e = 0;

        private e() {
            super(0, 4, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            cka ckaVar = (cka) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(2));
            cka ckaVar2 = (cka) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(3));
            jn2 jn2Var = (jn2) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            bka bkaVarMovableContentStateResolve$runtime_release = (bka) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            if (bkaVarMovableContentStateResolve$runtime_release == null && (bkaVarMovableContentStateResolve$runtime_release = jn2Var.movableContentStateResolve$runtime_release(ckaVar)) == null) {
                qm2.composeRuntimeError("Could not resolve state for movable content");
                throw new bg8();
            }
            List<ao> listMoveIntoGroupFrom = g5fVar.moveIntoGroupFrom(1, bkaVarMovableContentStateResolve$runtime_release.getSlotTable$runtime_release(), 2);
            nad.a aVar = nad.i;
            nz2 composition$runtime_release = ckaVar2.getComposition$runtime_release();
            t08.checkNotNull(composition$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
            aVar.adoptAnchoredScopes$runtime_release(g5fVar, listMoveIntoGroupFrom, (qad) composition$runtime_release);
        }

        /* JADX INFO: renamed from: getFrom-HpuvwBQ, reason: not valid java name */
        public final int m5476getFromHpuvwBQ() {
            return t.m5515constructorimpl(2);
        }

        /* JADX INFO: renamed from: getParentCompositionContext-HpuvwBQ, reason: not valid java name */
        public final int m5477getParentCompositionContextHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        /* JADX INFO: renamed from: getResolvedState-HpuvwBQ, reason: not valid java name */
        public final int m5478getResolvedStateHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getTo-HpuvwBQ, reason: not valid java name */
        public final int m5479getToHpuvwBQ() {
            return t.m5515constructorimpl(3);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "resolvedState";
            }
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(1))) {
                return "resolvedCompositionContext";
            }
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(2))) {
                return svg.h.c;
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(3)) ? "to" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,990:1\n264#1:991\n262#1:992\n263#1:993\n262#1:994\n263#1:995\n264#1:996\n4184#2,8:997\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue\n*L\n267#1:991\n272#1:992\n273#1:993\n282#1:994\n283#1:995\n284#1:996\n293#1:997,8\n*E\n"})
    @ddf(parameters = 1)
    public static final class e0 extends yob {

        @dza
        public static final e0 d = new e0();
        public static final int e = 0;

        private e0() {
            super(1, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            int iAnchorIndex;
            int slotsSize;
            Object objMo1075getObject31yXWZQ = cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            int iMo1074getIntw8GmfQM = cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0));
            if (objMo1075getObject31yXWZQ instanceof dgd) {
                bgdVar.remembering(((dgd) objMo1075getObject31yXWZQ).getWrapped());
            }
            int iAnchorIndex2 = g5fVar.anchorIndex(aoVar);
            Object obj = g5fVar.set(iAnchorIndex2, iMo1074getIntw8GmfQM, objMo1075getObject31yXWZQ);
            if (!(obj instanceof dgd)) {
                if (obj instanceof nad) {
                    ((nad) obj).release();
                    return;
                }
                return;
            }
            int slotsSize2 = g5fVar.getSlotsSize() - g5fVar.slotIndexOfGroupSlotIndex(iAnchorIndex2, iMo1074getIntw8GmfQM);
            dgd dgdVar = (dgd) obj;
            ao after = dgdVar.getAfter();
            if (after == null || !after.getValid()) {
                iAnchorIndex = -1;
                slotsSize = -1;
            } else {
                iAnchorIndex = g5fVar.anchorIndex(after);
                slotsSize = g5fVar.getSlotsSize() - g5fVar.slotsEndAllIndex$runtime_release(iAnchorIndex);
            }
            bgdVar.forgetting(dgdVar.getWrapped(), slotsSize2, iAnchorIndex, slotsSize);
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5480getAnchorHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        /* JADX INFO: renamed from: getGroupSlotIndex-jn0FJLE, reason: not valid java name */
        public final int m5481getGroupSlotIndexjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m5482getValueHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "groupSlotIndex" : super.mo5465intParamNamew8GmfQM(i);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "value";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "anchor" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @ddf(parameters = 1)
    public static final class f extends yob {

        @dza
        public static final f d = new f();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private f() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            qm2.deactivateCurrentGroup(g5fVar, bgdVar);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAuxData\n*L\n1#1,990:1\n310#1:991\n310#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAuxData\n*L\n313#1:991\n322#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class f0 extends yob {

        @dza
        public static final f0 d = new f0();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private f0() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.updateAux(cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getData-HpuvwBQ, reason: not valid java name */
        public final int m5483getDataHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "data" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n1#1,990:1\n646#1:991\n647#1:992\n646#1:993\n647#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n650#1:991\n651#1:992\n661#1:993\n665#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class g extends yob {

        @dza
        public static final g d = new g();
        public static final int e = 0;

        private g() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            tu7 tu7Var = (tu7) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            t08.checkNotNull(l40Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            tu7Var.setElement(ipb.positionToInsert(g5fVar, aoVar, l40Var));
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5484getAnchorHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        /* JADX INFO: renamed from: getEffectiveNodeIndexOut-HpuvwBQ, reason: not valid java name */
        public final int m5485getEffectiveNodeIndexOutHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "effectiveNodeIndexOut";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "anchor" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n*L\n1#1,990:1\n433#1:991\n434#1:992\n433#1:993\n434#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n*L\n437#1:991\n438#1:992\n447#1:993\n448#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class g0 extends yob {

        @dza
        public static final g0 d = new g0();
        public static final int e = 0;

        private g0() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            ((wm6) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1))).invoke(l40Var.getCurrent(), cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getBlock-HpuvwBQ, reason: not valid java name */
        public final int m5486getBlockHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m5487getValueHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "value";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "block" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Downs\n*L\n1#1,990:1\n94#1:991\n94#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Downs\n*L\n97#1:991\n108#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class h extends yob {

        @dza
        public static final h d = new h();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private h() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            t08.checkNotNull(l40Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0))) {
                l40Var.down(obj);
            }
        }

        /* JADX INFO: renamed from: getNodes-HpuvwBQ, reason: not valid java name */
        public final int m5488getNodesHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "nodes" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateValue\n*L\n1#1,990:1\n224#1:991\n223#1:992\n223#1:993\n224#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateValue\n*L\n227#1:991\n232#1:992\n241#1:993\n242#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class h0 extends yob {

        @dza
        public static final h0 d = new h0();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private h0() {
            int i = 1;
            super(i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            Object objMo1075getObject31yXWZQ = cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            int iMo1074getIntw8GmfQM = cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0));
            if (objMo1075getObject31yXWZQ instanceof dgd) {
                bgdVar.remembering(((dgd) objMo1075getObject31yXWZQ).getWrapped());
            }
            Object obj = g5fVar.set(iMo1074getIntw8GmfQM, objMo1075getObject31yXWZQ);
            if (obj instanceof dgd) {
                bgdVar.forgetting(((dgd) obj).getWrapped(), g5fVar.getSlotsSize() - g5fVar.slotIndexOfGroupSlotIndex(g5fVar.getCurrentGroup(), iMo1074getIntw8GmfQM), -1, -1);
            } else if (obj instanceof nad) {
                ((nad) obj).release();
            }
        }

        /* JADX INFO: renamed from: getGroupSlotIndex-jn0FJLE, reason: not valid java name */
        public final int m5489getGroupSlotIndexjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m5490getValueHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "groupSlotIndex" : super.mo5465intParamNamew8GmfQM(i);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "value" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndCompositionScope\n*L\n1#1,990:1\n401#1:991\n402#1:992\n401#1:993\n402#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndCompositionScope\n*L\n405#1:991\n406#1:992\n415#1:993\n416#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class i extends yob {

        @dza
        public static final i d = new i();
        public static final int e = 0;

        private i() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            ((gm6) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0))).invoke((in2) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1)));
        }

        /* JADX INFO: renamed from: getAction-HpuvwBQ, reason: not valid java name */
        public final int m5491getActionHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getComposition-HpuvwBQ, reason: not valid java name */
        public final int m5492getCompositionHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "anchor";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "composition" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Ups\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,990:1\n77#1:991\n77#1:992\n1#2:993\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Ups\n*L\n80#1:991\n89#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class i0 extends yob {

        @dza
        public static final i0 d = new i0();
        public static final int e = 0;

        private i0() {
            super(1, 0, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            int iMo1074getIntw8GmfQM = cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0));
            for (int i = 0; i < iMo1074getIntw8GmfQM; i++) {
                l40Var.up();
            }
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m5493getCountjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "count" : super.mo5465intParamNamew8GmfQM(i);
        }
    }

    @ddf(parameters = 1)
    public static final class j extends yob {

        @dza
        public static final j d = new j();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private j() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.endGroup();
        }
    }

    @ddf(parameters = 1)
    public static final class j0 extends yob {

        @dza
        public static final j0 d = new j0();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private j0() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            Object current = l40Var.getCurrent();
            t08.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback");
            ((zl2) current).onReuse();
        }
    }

    @ddf(parameters = 1)
    public static final class k extends yob {

        @dza
        public static final k d = new k();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private k() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            t08.checkNotNull(l40Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            ipb.positionToParentOf(g5fVar, l40Var, 0);
            g5fVar.endGroup();
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EnsureGroupStarted\n*L\n1#1,990:1\n337#1:991\n337#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EnsureGroupStarted\n*L\n340#1:991\n349#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class l extends yob {

        @dza
        public static final l d = new l();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private l() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.ensureStarted((ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5494getAnchorHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "anchor" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @ddf(parameters = 1)
    public static final class m extends yob {

        @dza
        public static final m d = new m();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private m() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.ensureStarted(0);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertNodeFixup\n*L\n1#1,990:1\n564#1:991\n563#1:992\n565#1:993\n563#1:994\n565#1:995\n564#1:996\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertNodeFixup\n*L\n568#1:991\n573#1:992\n574#1:993\n583#1:994\n584#1:995\n585#1:996\n*E\n"})
    @ddf(parameters = 1)
    public static final class n extends yob {

        @dza
        public static final n d = new n();
        public static final int e = 0;

        private n() {
            super(1, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            Object objInvoke = ((dm6) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0))).invoke();
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            int iMo1074getIntw8GmfQM = cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0));
            t08.checkNotNull(l40Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            g5fVar.updateNode(aoVar, objInvoke);
            l40Var.insertTopDown(iMo1074getIntw8GmfQM, objInvoke);
            l40Var.down(objInvoke);
        }

        /* JADX INFO: renamed from: getFactory-HpuvwBQ, reason: not valid java name */
        public final int m5495getFactoryHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getGroupAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5496getGroupAnchorHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        /* JADX INFO: renamed from: getInsertIndex-jn0FJLE, reason: not valid java name */
        public final int m5497getInsertIndexjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "insertIndex" : super.mo5465intParamNamew8GmfQM(i);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "factory";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? "groupAnchor" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlots\n*L\n1#1,990:1\n501#1:991\n502#1:992\n502#1:993\n501#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlots\n*L\n505#1:991\n506#1:992\n515#1:993\n516#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class o extends yob {

        @dza
        public static final o d = new o();
        public static final int e = 0;

        private o() {
            super(0, 2, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            d5f d5fVar = (d5f) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            g5fVar.beginInsert();
            g5fVar.moveFrom(d5fVar, aoVar.toIndexFor(d5fVar), false);
            g5fVar.endInsert();
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5498getAnchorHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getFromSlotTable-HpuvwBQ, reason: not valid java name */
        public final int m5499getFromSlotTableHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "anchor";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(1)) ? svg.h.c : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,990:1\n529#1:991\n530#1:992\n531#1:993\n530#1:994\n529#1:995\n531#1:996\n174#2,5:997\n180#2,3:1003\n1#3:1002\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups\n*L\n534#1:991\n535#1:992\n536#1:993\n545#1:994\n546#1:995\n547#1:996\n549#1:997,5\n549#1:1003,3\n549#1:1002\n*E\n"})
    @ddf(parameters = 1)
    public static final class p extends yob {

        @dza
        public static final p d = new p();
        public static final int e = 0;

        private p() {
            super(0, 3, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            d5f d5fVar = (d5f) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1));
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            gr5 gr5Var = (gr5) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(2));
            g5f g5fVarOpenWriter = d5fVar.openWriter();
            try {
                gr5Var.executeAndFlushAllPendingFixups(l40Var, g5fVarOpenWriter, bgdVar);
                u1h u1hVar = u1h.a;
                g5fVarOpenWriter.close(true);
                g5fVar.beginInsert();
                g5fVar.moveFrom(d5fVar, aoVar.toIndexFor(d5fVar), false);
                g5fVar.endInsert();
            } catch (Throwable th) {
                g5fVarOpenWriter.close(false);
                throw th;
            }
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5500getAnchorHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getFixups-HpuvwBQ, reason: not valid java name */
        public final int m5501getFixupsHpuvwBQ() {
            return t.m5515constructorimpl(2);
        }

        /* JADX INFO: renamed from: getFromSlotTable-HpuvwBQ, reason: not valid java name */
        public final int m5502getFromSlotTableHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "anchor";
            }
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(1))) {
                return svg.h.c;
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(2)) ? "fixups" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @db8
    public static final class q {
        public final int a;

        private /* synthetic */ q(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ q m5503boximpl(int i) {
            return new q(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m5504constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m5505equalsimpl(int i, Object obj) {
            return (obj instanceof q) && i == ((q) obj).m5509unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m5506equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m5507hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m5508toStringimpl(int i) {
            return "IntParameter(offset=" + i + ')';
        }

        public boolean equals(Object obj) {
            return m5505equalsimpl(this.a, obj);
        }

        public final int getOffset() {
            return this.a;
        }

        public int hashCode() {
            return m5507hashCodeimpl(this.a);
        }

        public String toString() {
            return m5508toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m5509unboximpl() {
            return this.a;
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveCurrentGroup\n*L\n1#1,990:1\n364#1:991\n364#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveCurrentGroup\n*L\n367#1:991\n376#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class r extends yob {

        @dza
        public static final r d = new r();
        public static final int e = 0;

        private r() {
            super(1, 0, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.moveGroup(cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getOffset-jn0FJLE, reason: not valid java name */
        public final int m5510getOffsetjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? svg.c.R : super.mo5465intParamNamew8GmfQM(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveNode\n*L\n1#1,990:1\n476#1:991\n477#1:992\n478#1:993\n476#1:994\n477#1:995\n478#1:996\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveNode\n*L\n481#1:991\n482#1:992\n483#1:993\n493#1:994\n494#1:995\n495#1:996\n*E\n"})
    @ddf(parameters = 1)
    public static final class s extends yob {

        @dza
        public static final s d = new s();
        public static final int e = 0;

        private s() {
            super(3, 0, 2, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            l40Var.move(cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0)), cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(1)), cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(2)));
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m5511getCountjn0FJLE() {
            return q.m5504constructorimpl(2);
        }

        /* JADX INFO: renamed from: getFrom-jn0FJLE, reason: not valid java name */
        public final int m5512getFromjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        /* JADX INFO: renamed from: getTo-jn0FJLE, reason: not valid java name */
        public final int m5513getTojn0FJLE() {
            return q.m5504constructorimpl(1);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            if (q.m5506equalsimpl0(i, q.m5504constructorimpl(0))) {
                return svg.h.c;
            }
            if (q.m5506equalsimpl0(i, q.m5504constructorimpl(1))) {
                return "to";
            }
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(2)) ? "count" : super.mo5465intParamNamew8GmfQM(i);
        }
    }

    @db8
    public static final class t<T> {
        public final int a;

        private /* synthetic */ t(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ t m5514boximpl(int i) {
            return new t(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T> int m5515constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m5516equalsimpl(int i, Object obj) {
            return (obj instanceof t) && i == ((t) obj).m5520unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m5517equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m5518hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m5519toStringimpl(int i) {
            return "ObjectParameter(offset=" + i + ')';
        }

        public boolean equals(Object obj) {
            return m5516equalsimpl(this.a, obj);
        }

        public final int getOffset() {
            return this.a;
        }

        public int hashCode() {
            return m5518hashCodeimpl(this.a);
        }

        public String toString() {
            return m5519toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m5520unboximpl() {
            return this.a;
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup\n*L\n1#1,990:1\n595#1:991\n596#1:992\n596#1:993\n595#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup\n*L\n599#1:991\n604#1:992\n613#1:993\n614#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class u extends yob {

        @dza
        public static final u d = new u();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private u() {
            int i = 1;
            super(i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            ao aoVar = (ao) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0));
            int iMo1074getIntw8GmfQM = cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0));
            l40Var.up();
            t08.checkNotNull(l40Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            l40Var.insertBottomUp(iMo1074getIntw8GmfQM, g5fVar.node(aoVar));
        }

        /* JADX INFO: renamed from: getGroupAnchor-HpuvwBQ, reason: not valid java name */
        public final int m5521getGroupAnchorHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getInsertIndex-jn0FJLE, reason: not valid java name */
        public final int m5522getInsertIndexjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(0)) ? "insertIndex" : super.mo5465intParamNamew8GmfQM(i);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "groupAnchor" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent\n*L\n1#1,990:1\n762#1:991\n763#1:992\n764#1:993\n762#1:994\n763#1:995\n764#1:996\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent\n*L\n767#1:991\n768#1:992\n769#1:993\n779#1:994\n780#1:995\n781#1:996\n*E\n"})
    @ddf(parameters = 1)
    public static final class v extends yob {

        @dza
        public static final v d = new v();
        public static final int e = 0;

        private v() {
            super(0, 3, 1, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            ipb.releaseMovableGroupAtCurrent((nz2) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0)), (jn2) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(1)), (cka) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(2)), g5fVar);
        }

        /* JADX INFO: renamed from: getComposition-HpuvwBQ, reason: not valid java name */
        public final int m5523getCompositionHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        /* JADX INFO: renamed from: getParentCompositionContext-HpuvwBQ, reason: not valid java name */
        public final int m5524getParentCompositionContextHpuvwBQ() {
            return t.m5515constructorimpl(1);
        }

        /* JADX INFO: renamed from: getReference-HpuvwBQ, reason: not valid java name */
        public final int m5525getReferenceHpuvwBQ() {
            return t.m5515constructorimpl(2);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(0))) {
                return "composition";
            }
            if (t.m5517equalsimpl0(i, t.m5515constructorimpl(1))) {
                return "parentCompositionContext";
            }
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(2)) ? "reference" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Remember\n*L\n1#1,990:1\n152#1:991\n152#1:992\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Remember\n*L\n155#1:991\n164#1:992\n*E\n"})
    @ddf(parameters = 1)
    public static final class w extends yob {

        @dza
        public static final w d = new w();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private w() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            bgdVar.remembering((cgd) cpbVar.mo1075getObject31yXWZQ(t.m5515constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m5526getValueHpuvwBQ() {
            return t.m5515constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo5466objectParamName31yXWZQ(int i) {
            return t.m5517equalsimpl0(i, t.m5515constructorimpl(0)) ? "value" : super.mo5466objectParamName31yXWZQ(i);
        }
    }

    @ddf(parameters = 1)
    public static final class x extends yob {

        @dza
        public static final x d = new x();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private x() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            qm2.removeCurrentGroup(g5fVar, bgdVar);
        }
    }

    @p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RemoveNode\n*L\n1#1,990:1\n454#1:991\n455#1:992\n454#1:993\n455#1:994\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RemoveNode\n*L\n458#1:991\n459#1:992\n469#1:993\n470#1:994\n*E\n"})
    @ddf(parameters = 1)
    public static final class y extends yob {

        @dza
        public static final y d = new y();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private y() {
            int i = 2;
            super(i, 0, i, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            l40Var.remove(cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(0)), cpbVar.mo1074getIntw8GmfQM(q.m5504constructorimpl(1)));
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m5527getCountjn0FJLE() {
            return q.m5504constructorimpl(1);
        }

        /* JADX INFO: renamed from: getRemoveIndex-jn0FJLE, reason: not valid java name */
        public final int m5528getRemoveIndexjn0FJLE() {
            return q.m5504constructorimpl(0);
        }

        @Override // defpackage.yob
        @dza
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo5465intParamNamew8GmfQM(int i) {
            if (q.m5506equalsimpl0(i, q.m5504constructorimpl(0))) {
                return "removeIndex";
            }
            return q.m5506equalsimpl0(i, q.m5504constructorimpl(1)) ? "count" : super.mo5465intParamNamew8GmfQM(i);
        }
    }

    @ddf(parameters = 1)
    public static final class z extends yob {

        @dza
        public static final z d = new z();
        public static final int e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private z() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // defpackage.yob
        public void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
            g5fVar.reset();
        }
    }

    public /* synthetic */ yob(int i2, int i3, oo3 oo3Var) {
        this(i2, i3);
    }

    public abstract void execute(@dza cpb cpbVar, @dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar);

    public final int getInts() {
        return this.a;
    }

    @dza
    public final String getName() {
        String simpleName = sdd.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public final int getObjects() {
        return this.b;
    }

    @dza
    /* JADX INFO: renamed from: intParamName-w8GmfQM, reason: not valid java name */
    public String mo5465intParamNamew8GmfQM(int i2) {
        return "IntParameter(" + i2 + ')';
    }

    @dza
    /* JADX INFO: renamed from: objectParamName-31yXWZQ, reason: not valid java name */
    public String mo5466objectParamName31yXWZQ(int i2) {
        return "ObjectParameter(" + i2 + ')';
    }

    @dza
    public String toString() {
        return getName();
    }

    private yob(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public /* synthetic */ yob(int i2, int i3, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, null);
    }
}
