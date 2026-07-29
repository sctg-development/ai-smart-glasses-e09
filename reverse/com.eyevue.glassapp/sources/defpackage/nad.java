package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n*L\n1#1,449:1\n89#2:450\n1#3:451\n296#4,2:452\n267#4,4:454\n237#4,7:458\n248#4,3:466\n251#4,2:470\n272#4:472\n298#4,2:473\n273#4:475\n254#4,6:476\n274#4:482\n300#4:483\n1810#5:465\n1672#5:469\n1810#5:494\n1672#5:498\n1810#5:521\n1672#5:525\n401#6,4:484\n373#6,6:488\n383#6,3:495\n386#6,2:499\n406#6,2:501\n389#6,6:503\n408#6:509\n449#6:510\n401#6,4:511\n373#6,6:515\n383#6,3:522\n386#6,2:526\n406#6:528\n450#6,2:529\n407#6:531\n389#6,6:532\n408#6:538\n452#6:539\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n*L\n197#1:450\n359#1:452,2\n359#1:454,4\n359#1:458,7\n359#1:466,3\n359#1:470,2\n359#1:472\n359#1:473,2\n359#1:475\n359#1:476,6\n359#1:482\n359#1:483\n359#1:465\n359#1:469\n381#1:494\n381#1:498\n404#1:521\n404#1:525\n381#1:484,4\n381#1:488,6\n381#1:495,3\n381#1:499,2\n381#1:501,2\n381#1:503,6\n381#1:509\n404#1:510\n404#1:511,4\n404#1:515,6\n404#1:522,3\n404#1:526,2\n404#1:528\n404#1:529,2\n404#1:531\n404#1:532,6\n404#1:538\n404#1:539\n*E\n"})
public final class nad implements i8e, mad {

    @dza
    public static final a i = new a(null);
    public static final int j = 8;
    public int a;

    @k1b
    public qad b;

    @k1b
    public ao c;

    @k1b
    public wm6<? super jm2, ? super Integer, u1h> d;

    @k1b
    public pad e;
    public int f;

    @k1b
    public opa<Object> g;

    @k1b
    public cqa<zz3<?>, Object> h;

    @p9f({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,449:1\n33#2,6:450\n93#2,2:456\n33#2,4:458\n95#2,2:462\n38#2:464\n97#2:465\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n*L\n434#1:450,6\n444#1:456,2\n444#1:458,4\n444#1:462,2\n444#1:464\n444#1:465\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final void adoptAnchoredScopes$runtime_release(@dza g5f g5fVar, @dza List<ao> list, @dza qad qadVar) {
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object objSlot = g5fVar.slot(list.get(i), 0);
                nad nadVar = objSlot instanceof nad ? (nad) objSlot : null;
                if (nadVar != null) {
                    nadVar.adoptedBy(qadVar);
                }
            }
        }

        public final boolean hasAnchoredRecomposeScopes$runtime_release(@dza d5f d5fVar, @dza List<ao> list) {
            if (list.isEmpty()) {
                return false;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ao aoVar = list.get(i);
                if (d5fVar.ownsAnchor(aoVar) && (d5fVar.slot$runtime_release(d5fVar.anchorIndex(aoVar), 0) instanceof nad)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    @p9f({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$end$1$2\n+ 2 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,449:1\n843#2:450\n845#2,4:464\n849#2:474\n373#3,6:451\n383#3,3:458\n386#3,2:462\n389#3,6:468\n1810#4:457\n1672#4:461\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$end$1$2\n*L\n411#1:450\n411#1:464,4\n411#1:474\n411#1:451,6\n411#1:458,3\n411#1:462,2\n411#1:468,6\n411#1:457\n411#1:461\n*E\n"})
    public static final class b extends ah8 implements gm6<in2, u1h> {
        public final /* synthetic */ int b;
        public final /* synthetic */ opa<Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, opa<Object> opaVar) {
            super(1);
            this.b = i;
            this.c = opaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(in2 in2Var) {
            invoke2(in2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza in2 in2Var) {
            int i;
            if (nad.this.f != this.b || !t08.areEqual(this.c, nad.this.g) || !(in2Var instanceof nn2)) {
                return;
            }
            opa<Object> opaVar = this.c;
            int i2 = this.b;
            nad nadVar = nad.this;
            long[] jArr = opaVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            Object obj = opaVar.b[i7];
                            boolean z = opaVar.c[i7] != i2;
                            if (z) {
                                nn2 nn2Var = (nn2) in2Var;
                                nn2Var.removeObservation$runtime_release(obj, nadVar);
                                if (obj instanceof zz3) {
                                    nn2Var.removeDerivedStateObservation$runtime_release((zz3) obj);
                                    cqa cqaVar = nadVar.h;
                                    if (cqaVar != null) {
                                        cqaVar.remove(obj);
                                    }
                                }
                            }
                            if (z) {
                                opaVar.removeValueAt(i7);
                            }
                            i = 8;
                        } else {
                            i = i4;
                        }
                        j >>= i;
                        i6++;
                        i4 = i;
                    }
                    if (i5 != i4) {
                        return;
                    }
                }
                if (i3 == length) {
                    return;
                } else {
                    i3++;
                }
            }
        }
    }

    @p9f({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$observe$2\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,449:1\n89#2:450\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$observe$2\n*L\n202#1:450\n*E\n"})
    public static final class c implements ao2 {
        public final /* synthetic */ pad b;

        public c(pad padVar) {
            this.b = padVar;
        }

        @Override // defpackage.ao2
        public void dispose() {
            Object obj = oad.k;
            nad nadVar = nad.this;
            pad padVar = this.b;
            synchronized (obj) {
                try {
                    if (t08.areEqual(nadVar.e, padVar)) {
                        nadVar.e = null;
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public nad(@k1b qad qadVar) {
        this.b = qadVar;
    }

    private final boolean checkDerivedStateChanged(zz3<?> zz3Var, cqa<zz3<?>, Object> cqaVar) {
        t08.checkNotNull(zz3Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        h7f<?> policy = zz3Var.getPolicy();
        if (policy == null) {
            policy = j7f.structuralEqualityPolicy();
        }
        return !policy.equivalent(zz3Var.getCurrentRecord().getCurrentValue(), cqaVar.get(zz3Var));
    }

    @n55
    private static /* synthetic */ void getObserver$annotations() {
    }

    private final boolean getRereading() {
        return (this.a & 32) != 0;
    }

    private final void setRereading(boolean z) {
        if (z) {
            this.a |= 32;
        } else {
            this.a &= -33;
        }
    }

    private final void setSkipped(boolean z) {
        if (z) {
            this.a |= 16;
        } else {
            this.a &= -17;
        }
    }

    public final void adoptedBy(@dza qad qadVar) {
        this.b = qadVar;
    }

    public final void compose(@dza jm2 jm2Var) {
        u1h u1hVar;
        wm6<? super jm2, ? super Integer, u1h> wm6Var = this.d;
        pad padVar = this.e;
        if (padVar != null && wm6Var != null) {
            padVar.onBeginScopeComposition(this);
            try {
                wm6Var.invoke(jm2Var, 1);
                return;
            } finally {
                padVar.onEndScopeComposition(this);
            }
        }
        if (wm6Var != null) {
            wm6Var.invoke(jm2Var, 1);
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
    }

    @k1b
    public final gm6<in2, u1h> end(int i2) {
        opa<Object> opaVar = this.g;
        if (opaVar == null || getSkipped$runtime_release()) {
            return null;
        }
        Object[] objArr = opaVar.b;
        int[] iArr = opaVar.c;
        long[] jArr = opaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return null;
        }
        int i3 = 0;
        while (true) {
            long j2 = jArr[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j2) < 128) {
                        int i6 = (i3 << 3) + i5;
                        Object obj = objArr[i6];
                        if (iArr[i6] != i2) {
                            return new b(i2, opaVar);
                        }
                    }
                    j2 >>= 8;
                }
                if (i4 != 8) {
                    return null;
                }
            }
            if (i3 == length) {
                return null;
            }
            i3++;
        }
    }

    @k1b
    public final ao getAnchor() {
        return this.c;
    }

    public final boolean getCanRecompose() {
        return this.d != null;
    }

    public final boolean getDefaultsInScope() {
        return (this.a & 2) != 0;
    }

    public final boolean getDefaultsInvalid() {
        return (this.a & 4) != 0;
    }

    public final boolean getForcedRecompose() {
        return (this.a & 64) != 0;
    }

    public final boolean getRequiresRecompose() {
        return (this.a & 8) != 0;
    }

    public final boolean getSkipped$runtime_release() {
        return (this.a & 16) != 0;
    }

    public final boolean getUsed() {
        return (this.a & 1) != 0;
    }

    public final boolean getValid() {
        if (this.b == null) {
            return false;
        }
        ao aoVar = this.c;
        return aoVar != null ? aoVar.getValid() : false;
    }

    @Override // defpackage.mad
    public void invalidate() {
        qad qadVar = this.b;
        if (qadVar != null) {
            qadVar.invalidate(this, null);
        }
    }

    @dza
    public final q18 invalidateForResult(@k1b Object obj) {
        q18 q18VarInvalidate;
        qad qadVar = this.b;
        return (qadVar == null || (q18VarInvalidate = qadVar.invalidate(this, obj)) == null) ? q18.IGNORED : q18VarInvalidate;
    }

    public final boolean isConditional() {
        return this.h != null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006e A[LOOP:0: B:18:0x002f->B:32:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0071 A[SYNTHETIC] */
    public final boolean isInvalidFor(@k1b Object obj) {
        cqa<zz3<?>, Object> cqaVar;
        if (obj == null || (cqaVar = this.h) == null) {
            return true;
        }
        if (obj instanceof zz3) {
            return checkDerivedStateChanged((zz3) obj, cqaVar);
        }
        if (!(obj instanceof o5e)) {
            return true;
        }
        o5e o5eVar = (o5e) obj;
        if (o5eVar.isNotEmpty()) {
            Object[] objArr = o5eVar.b;
            long[] jArr = o5eVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                Object obj2 = objArr[(i2 << 3) + i4];
                                if (!(obj2 instanceof zz3) || checkDerivedStateChanged((zz3) obj2, cqaVar)) {
                                    return true;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    @n55
    @dza
    public final ao2 observe$runtime_release(@dza pad padVar) {
        synchronized (oad.k) {
            this.e = padVar;
            u1h u1hVar = u1h.a;
        }
        return new c(padVar);
    }

    public final void recordDerivedStateValue(@dza zz3<?> zz3Var, @k1b Object obj) {
        cqa<zz3<?>, Object> cqaVar = this.h;
        if (cqaVar == null) {
            cqaVar = new cqa<>(0, 1, null);
            this.h = cqaVar;
        }
        cqaVar.set(zz3Var, obj);
    }

    public final boolean recordRead(@dza Object obj) {
        if (getRereading()) {
            return false;
        }
        opa<Object> opaVar = this.g;
        if (opaVar == null) {
            opaVar = new opa<>(0, 1, null);
            this.g = opaVar;
        }
        return opaVar.put(obj, this.f, -1) == this.f;
    }

    public final void release() {
        qad qadVar = this.b;
        if (qadVar != null) {
            qadVar.recomposeScopeReleased(this);
        }
        this.b = null;
        this.g = null;
        this.h = null;
        pad padVar = this.e;
        if (padVar != null) {
            padVar.onScopeDisposed(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[LOOP:0: B:10:0x001b->B:23:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[EDGE_INSN: B:31:0x0058->B:24:0x0058 BREAK  A[LOOP:0: B:10:0x001b->B:23:0x0055], SYNTHETIC] */
    public final void rereadTrackedInstances() {
        opa<Object> opaVar;
        qad qadVar = this.b;
        if (qadVar == null || (opaVar = this.g) == null) {
            return;
        }
        setRereading(true);
        try {
            Object[] objArr = opaVar.b;
            int[] iArr = opaVar.c;
            long[] jArr = opaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                int i6 = iArr[i5];
                                qadVar.recordReadOf(obj);
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        } finally {
            setRereading(false);
        }
    }

    public final void scopeSkipped() {
        setSkipped(true);
    }

    public final void setAnchor(@k1b ao aoVar) {
        this.c = aoVar;
    }

    public final void setDefaultsInScope(boolean z) {
        if (z) {
            this.a |= 2;
        } else {
            this.a &= -3;
        }
    }

    public final void setDefaultsInvalid(boolean z) {
        if (z) {
            this.a |= 4;
        } else {
            this.a &= -5;
        }
    }

    public final void setForcedRecompose(boolean z) {
        if (z) {
            this.a |= 64;
        } else {
            this.a &= -65;
        }
    }

    public final void setRequiresRecompose(boolean z) {
        if (z) {
            this.a |= 8;
        } else {
            this.a &= -9;
        }
    }

    public final void setUsed(boolean z) {
        if (z) {
            this.a |= 1;
        } else {
            this.a &= -2;
        }
    }

    public final void start(int i2) {
        this.f = i2;
        setSkipped(false);
    }

    @Override // defpackage.i8e
    public void updateScope(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.d = wm6Var;
    }
}
