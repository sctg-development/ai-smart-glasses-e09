package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransformedTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,678:1\n81#2:679\n107#2,2:680\n261#3,15:682\n261#3,15:697\n261#3,15:712\n261#3,15:727\n261#3,15:742\n267#3,9:757\n261#3,15:766\n261#3,15:781\n261#3,15:796\n261#3,15:811\n1#4:826\n314#5,11:827\n*S KotlinDebug\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n*L\n174#1:679\n174#1:680,2\n198#1:682,15\n205#1:697,15\n211#1:712,15\n218#1:727,15\n224#1:742,15\n244#1:757,9\n265#1:766,15\n283#1:781,15\n290#1:796,15\n318#1:811,15\n419#1:827,11\n*E\n"})
@edf
public final class sng {

    @dza
    public static final a h = new a(null);
    public static final int i = 0;

    @dza
    public final s3g a;

    @k1b
    public nr7 b;

    @k1b
    public final w42 c;

    @k1b
    public final ssb d;

    @k1b
    public final bff<b> e;

    @k1b
    public final bff<b> f;

    @dza
    public final jqa g;

    @p9f({"SMAP\nTransformedTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,678:1\n1#2:679\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: sng$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0651a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[zqh.values().length];
                try {
                    iArr[zqh.Start.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[zqh.End.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ long a(a aVar, long j, qib qibVar, gee geeVar, int i, Object obj) {
            if ((i & 4) != 0) {
                geeVar = null;
            }
            return aVar.m4422mapToTransformedXGyztTk(j, qibVar, geeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @lb8
        public final b calculateTransformedText(f2g f2gVar, ssb ssbVar, gee geeVar) {
            qib qibVar = new qib();
            d2g d2gVar = new d2g(f2gVar, null, null, qibVar, 6, null);
            ssbVar.transformOutput(d2gVar);
            e6g e6gVarM1541boximpl = null;
            if (d2gVar.getChanges().getChangeCount() == 0) {
                return null;
            }
            long jM4422mapToTransformedXGyztTk = m4422mapToTransformedXGyztTk(f2gVar.m1756getSelectiond9O1mEE(), qibVar, geeVar);
            e6g e6gVarM1755getCompositionMzsxiRA = f2gVar.m1755getCompositionMzsxiRA();
            if (e6gVarM1755getCompositionMzsxiRA != null) {
                e6gVarM1541boximpl = e6g.m1541boximpl(sng.h.m4422mapToTransformedXGyztTk(e6gVarM1755getCompositionMzsxiRA.m1557unboximpl(), qibVar, geeVar));
            }
            return new b(d2gVar.m1210toTextFieldCharSequenceudt6zUU$foundation_release(jM4422mapToTransformedXGyztTk, e6gVarM1541boximpl), qibVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @lb8
        /* JADX INFO: renamed from: mapFromTransformed-xdX6-G0, reason: not valid java name */
        public final long m4421mapFromTransformedxdX6G0(long j, qib qibVar) {
            long jM3972mapFromDestjx7JFs = qibVar.m3972mapFromDestjx7JFs(e6g.m1553getStartimpl(j));
            long jM3972mapFromDestjx7JFs2 = e6g.m1547getCollapsedimpl(j) ? jM3972mapFromDestjx7JFs : qibVar.m3972mapFromDestjx7JFs(e6g.m1548getEndimpl(j));
            int iMin = Math.min(e6g.m1551getMinimpl(jM3972mapFromDestjx7JFs), e6g.m1551getMinimpl(jM3972mapFromDestjx7JFs2));
            int iMax = Math.max(e6g.m1550getMaximpl(jM3972mapFromDestjx7JFs), e6g.m1550getMaximpl(jM3972mapFromDestjx7JFs2));
            return e6g.m1552getReversedimpl(j) ? f6g.TextRange(iMax, iMin) : f6g.TextRange(iMin, iMax);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @lb8
        /* JADX INFO: renamed from: mapToTransformed-XGyztTk, reason: not valid java name */
        public final long m4422mapToTransformedXGyztTk(long j, qib qibVar, gee geeVar) {
            long jM3973mapFromSourcejx7JFs = qibVar.m3973mapFromSourcejx7JFs(e6g.m1553getStartimpl(j));
            long jM3973mapFromSourcejx7JFs2 = e6g.m1547getCollapsedimpl(j) ? jM3973mapFromSourcejx7JFs : qibVar.m3973mapFromSourcejx7JFs(e6g.m1548getEndimpl(j));
            int iMin = Math.min(e6g.m1551getMinimpl(jM3973mapFromSourcejx7JFs), e6g.m1551getMinimpl(jM3973mapFromSourcejx7JFs2));
            int iMax = Math.max(e6g.m1550getMaximpl(jM3973mapFromSourcejx7JFs), e6g.m1550getMaximpl(jM3973mapFromSourcejx7JFs2));
            long jTextRange = e6g.m1552getReversedimpl(j) ? f6g.TextRange(iMax, iMin) : f6g.TextRange(iMin, iMax);
            if (!e6g.m1547getCollapsedimpl(j) || e6g.m1547getCollapsedimpl(jTextRange)) {
                return jTextRange;
            }
            zqh startAffinity = geeVar != null ? geeVar.getStartAffinity() : null;
            int i = startAffinity == null ? -1 : C0651a.a[startAffinity.ordinal()];
            if (i == -1) {
                return jTextRange;
            }
            if (i == 1) {
                return f6g.TextRange(e6g.m1553getStartimpl(jTextRange));
            }
            if (i == 2) {
                return f6g.TextRange(e6g.m1548getEndimpl(jTextRange));
            }
            throw new ixa();
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @lb8
        public final b calculateTransformedText(f2g f2gVar, w42 w42Var, gee geeVar) {
            e6g e6gVarM1541boximpl;
            qib qibVar = new qib();
            CharSequence visualText = x42.toVisualText(f2gVar, w42Var, qibVar);
            if (visualText == f2gVar) {
                return null;
            }
            long jM4422mapToTransformedXGyztTk = m4422mapToTransformedXGyztTk(f2gVar.m1756getSelectiond9O1mEE(), qibVar, geeVar);
            e6g e6gVarM1755getCompositionMzsxiRA = f2gVar.m1755getCompositionMzsxiRA();
            if (e6gVarM1755getCompositionMzsxiRA != null) {
                e6gVarM1541boximpl = e6g.m1541boximpl(sng.h.m4422mapToTransformedXGyztTk(e6gVarM1755getCompositionMzsxiRA.m1557unboximpl(), qibVar, geeVar));
            } else {
                e6gVarM1541boximpl = null;
            }
            return new b(new f2g(visualText, jM4422mapToTransformedXGyztTk, e6gVarM1541boximpl, null, 8, null), qibVar);
        }
    }

    public static final class b {

        @dza
        public final f2g a;

        @dza
        public final qib b;

        public b(@dza f2g f2gVar, @dza qib qibVar) {
            this.a = f2gVar;
            this.b = qibVar;
        }

        public static /* synthetic */ b copy$default(b bVar, f2g f2gVar, qib qibVar, int i, Object obj) {
            if ((i & 1) != 0) {
                f2gVar = bVar.a;
            }
            if ((i & 2) != 0) {
                qibVar = bVar.b;
            }
            return bVar.copy(f2gVar, qibVar);
        }

        @dza
        public final f2g component1() {
            return this.a;
        }

        @dza
        public final qib component2() {
            return this.b;
        }

        @dza
        public final b copy(@dza f2g f2gVar, @dza qib qibVar) {
            return new b(f2gVar, qibVar);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(this.a, bVar.a) && t08.areEqual(this.b, bVar.b);
        }

        @dza
        public final qib getOffsetMapping() {
            return this.b;
        }

        @dza
        public final f2g getText() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @dza
        public String toString() {
            return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ')';
        }
    }

    public static final class c extends ah8 implements dm6<b> {
        public final /* synthetic */ w42 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(w42 w42Var) {
            super(0);
            this.b = w42Var;
        }

        @Override // defpackage.dm6
        @k1b
        public final b invoke() {
            f2g value$foundation_release;
            b bVar;
            a aVar = sng.h;
            bff bffVar = sng.this.e;
            if (bffVar == null || (bVar = (b) bffVar.getValue()) == null || (value$foundation_release = bVar.getText()) == null) {
                value$foundation_release = sng.this.a.getValue$foundation_release();
            }
            return aVar.calculateTransformedText(value$foundation_release, this.b, sng.this.getSelectionWedgeAffinity());
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState", f = "TransformedTextFieldState.kt", i = {0, 0}, l = {679}, m = "collectImeNotifications", n = {"this", "notifyImeListener"}, s = {"L$0", "L$1"})
    public static final class d extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return sng.this.collectImeNotifications(null, this);
        }
    }

    public static final class e extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ s3g.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(s3g.a aVar) {
            super(1);
            this.b = aVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            sng.this.a.removeNotifyImeListener$foundation_release(this.b);
        }
    }

    public static final class f extends ah8 implements dm6<b> {
        public final /* synthetic */ ssb b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ssb ssbVar) {
            super(0);
            this.b = ssbVar;
        }

        @Override // defpackage.dm6
        @k1b
        public final b invoke() {
            return sng.h.calculateTransformedText(sng.this.a.getValue$foundation_release(), this.b, sng.this.getSelectionWedgeAffinity());
        }
    }

    public sng(@dza s3g s3gVar, @k1b nr7 nr7Var, @k1b w42 w42Var, @k1b ssb ssbVar) {
        this.a = s3gVar;
        this.b = nr7Var;
        this.c = w42Var;
        this.d = ssbVar;
        this.e = ssbVar != null ? j7f.derivedStateOf(new f(ssbVar)) : null;
        this.f = w42Var != null ? j7f.derivedStateOf(new c(w42Var)) : null;
        this.g = o7f.mutableStateOf$default(new gee(zqh.Start), null, 2, null);
    }

    @lb8
    private static final b calculateTransformedText(f2g f2gVar, w42 w42Var, gee geeVar) {
        return h.calculateTransformedText(f2gVar, w42Var, geeVar);
    }

    public static /* synthetic */ void editUntransformedTextAsUser$default(sng sngVar, boolean z, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        s3g s3gVar = sngVar.a;
        nr7 nr7Var = sngVar.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        gm6Var.invoke(s3gVar.getMainBuffer$foundation_release());
        s3gVar.commitEditAsUser(nr7Var, z, q2gVar);
    }

    @lb8
    /* JADX INFO: renamed from: mapFromTransformed-xdX6-G0, reason: not valid java name */
    private static final long m4408mapFromTransformedxdX6G0(long j, qib qibVar) {
        return h.m4421mapFromTransformedxdX6G0(j, qibVar);
    }

    @lb8
    /* JADX INFO: renamed from: mapToTransformed-XGyztTk, reason: not valid java name */
    private static final long m4409mapToTransformedXGyztTk(long j, qib qibVar, gee geeVar) {
        return h.m4422mapToTransformedXGyztTk(j, qibVar, geeVar);
    }

    public static /* synthetic */ void replaceSelectedText$default(sng sngVar, CharSequence charSequence, boolean z, q2g q2gVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            q2gVar = q2g.MergeIfPossible;
        }
        sngVar.replaceSelectedText(charSequence, z, q2gVar);
    }

    /* JADX INFO: renamed from: replaceText-M8tDOmk$default, reason: not valid java name */
    public static /* synthetic */ void m4410replaceTextM8tDOmk$default(sng sngVar, CharSequence charSequence, long j, q2g q2gVar, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            q2gVar = q2g.MergeIfPossible;
        }
        q2g q2gVar2 = q2gVar;
        if ((i2 & 8) != 0) {
            z = true;
        }
        sngVar.m4416replaceTextM8tDOmk(charSequence, j, q2gVar2, z);
    }

    public final void collapseSelectionToEnd() {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        mainBuffer$foundation_release.setSelection(e6g.m1548getEndimpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()), e6g.m1548getEndimpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()));
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    public final void collapseSelectionToMax() {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        mainBuffer$foundation_release.setSelection(e6g.m1550getMaximpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()), e6g.m1550getMaximpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()));
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object collectImeNotifications(@dza s3g.a aVar, @dza uy2<?> uy2Var) {
        d dVar;
        if (uy2Var instanceof d) {
            dVar = (d) uy2Var;
            int i2 = dVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(uy2Var);
            }
        } else {
            dVar = new d(uy2Var);
        }
        Object obj = dVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = dVar.e;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            dVar.a = this;
            dVar.b = aVar;
            dVar.e = 1;
            mo1 mo1Var = new mo1(v08.intercepted(dVar), 1);
            mo1Var.initCancellability();
            this.a.addNotifyImeListener$foundation_release(aVar);
            mo1Var.invokeOnCancellation(new e(aVar));
            Object result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(dVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    public final void deleteSelectedText() {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.NeverMerge;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        mainBuffer$foundation_release.delete(e6g.m1551getMinimpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()), e6g.m1550getMaximpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()));
        mainBuffer$foundation_release.setSelection(e6g.m1551getMinimpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()), e6g.m1551getMinimpl(mainBuffer$foundation_release.m3108getSelectiond9O1mEE()));
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    public final void editUntransformedTextAsUser(boolean z, @dza gm6<? super lo4, u1h> gm6Var) {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        gm6Var.invoke(s3gVar.getMainBuffer$foundation_release());
        s3gVar.commitEditAsUser(nr7Var, z, q2gVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sng)) {
            return false;
        }
        sng sngVar = (sng) obj;
        if (t08.areEqual(this.a, sngVar.a) && t08.areEqual(this.c, sngVar.c)) {
            return t08.areEqual(this.d, sngVar.d);
        }
        return false;
    }

    @dza
    public final f2g getOutputText() {
        b value;
        f2g text;
        bff<b> bffVar = this.e;
        return (bffVar == null || (value = bffVar.getValue()) == null || (text = value.getText()) == null) ? getUntransformedText() : text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final gee getSelectionWedgeAffinity() {
        return (gee) this.g.getValue();
    }

    @dza
    public final f2g getUntransformedText() {
        return this.a.getValue$foundation_release();
    }

    @dza
    public final f2g getVisualText() {
        b value;
        f2g text;
        bff<b> bffVar = this.f;
        return (bffVar == null || (value = bffVar.getValue()) == null || (text = value.getText()) == null) ? getOutputText() : text;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        w42 w42Var = this.c;
        int iHashCode2 = (iHashCode + (w42Var != null ? w42Var.hashCode() : 0)) * 31;
        ssb ssbVar = this.d;
        return iHashCode2 + (ssbVar != null ? ssbVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: highlightCharsIn-7RAjNK8, reason: not valid java name */
    public final void m4411highlightCharsIn7RAjNK8(int i2, long j) {
        long jM4413mapFromTransformedGEjPoXI = m4413mapFromTransformedGEjPoXI(j);
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        s3gVar.getMainBuffer$foundation_release().m3109setHighlightK7f2yys(i2, e6g.m1553getStartimpl(jM4413mapFromTransformedGEjPoXI), e6g.m1548getEndimpl(jM4413mapFromTransformedGEjPoXI));
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    /* JADX INFO: renamed from: mapFromTransformed--jx7JFs, reason: not valid java name */
    public final long m4412mapFromTransformedjx7JFs(int i2) {
        b value;
        b value2;
        bff<b> bffVar = this.e;
        qib offsetMapping = null;
        qib offsetMapping2 = (bffVar == null || (value2 = bffVar.getValue()) == null) ? null : value2.getOffsetMapping();
        bff<b> bffVar2 = this.f;
        if (bffVar2 != null && (value = bffVar2.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        long jM3972mapFromDestjx7JFs = offsetMapping != null ? offsetMapping.m3972mapFromDestjx7JFs(i2) : f6g.TextRange(i2);
        return offsetMapping2 != null ? h.m4421mapFromTransformedxdX6G0(jM3972mapFromDestjx7JFs, offsetMapping2) : jM3972mapFromDestjx7JFs;
    }

    /* JADX INFO: renamed from: mapFromTransformed-GEjPoXI, reason: not valid java name */
    public final long m4413mapFromTransformedGEjPoXI(long j) {
        b value;
        b value2;
        bff<b> bffVar = this.e;
        qib offsetMapping = null;
        qib offsetMapping2 = (bffVar == null || (value2 = bffVar.getValue()) == null) ? null : value2.getOffsetMapping();
        bff<b> bffVar2 = this.f;
        if (bffVar2 != null && (value = bffVar2.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        if (offsetMapping != null) {
            j = h.m4421mapFromTransformedxdX6G0(j, offsetMapping);
        }
        return offsetMapping2 != null ? h.m4421mapFromTransformedxdX6G0(j, offsetMapping2) : j;
    }

    /* JADX INFO: renamed from: mapToTransformed--jx7JFs, reason: not valid java name */
    public final long m4414mapToTransformedjx7JFs(int i2) {
        b value;
        b value2;
        bff<b> bffVar = this.e;
        qib offsetMapping = null;
        qib offsetMapping2 = (bffVar == null || (value2 = bffVar.getValue()) == null) ? null : value2.getOffsetMapping();
        bff<b> bffVar2 = this.f;
        if (bffVar2 != null && (value = bffVar2.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        long jM3973mapFromSourcejx7JFs = offsetMapping2 != null ? offsetMapping2.m3973mapFromSourcejx7JFs(i2) : f6g.TextRange(i2);
        return offsetMapping != null ? h.m4422mapToTransformedXGyztTk(jM3973mapFromSourcejx7JFs, offsetMapping, getSelectionWedgeAffinity()) : jM3973mapFromSourcejx7JFs;
    }

    /* JADX INFO: renamed from: mapToTransformed-GEjPoXI, reason: not valid java name */
    public final long m4415mapToTransformedGEjPoXI(long j) {
        b value;
        b value2;
        bff<b> bffVar = this.e;
        qib offsetMapping = null;
        qib offsetMapping2 = (bffVar == null || (value2 = bffVar.getValue()) == null) ? null : value2.getOffsetMapping();
        bff<b> bffVar2 = this.f;
        if (bffVar2 != null && (value = bffVar2.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        if (offsetMapping2 != null) {
            j = a.a(h, j, offsetMapping2, null, 4, null);
        }
        return offsetMapping != null ? h.m4422mapToTransformedXGyztTk(j, offsetMapping, getSelectionWedgeAffinity()) : j;
    }

    public final void placeCursorBeforeCharAt(int i2) {
        m4417selectCharsIn5zctL8(f6g.TextRange(i2));
    }

    public final void redo() {
        this.a.getUndoState().redo();
    }

    public final void replaceAll(@dza CharSequence charSequence) {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        io4.deleteAll(mainBuffer$foundation_release);
        io4.commitText(mainBuffer$foundation_release, charSequence.toString(), 1);
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    public final void replaceSelectedText(@dza CharSequence charSequence, boolean z, @dza q2g q2gVar) {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        if (z) {
            mainBuffer$foundation_release.commitComposition();
        }
        long jM3108getSelectiond9O1mEE = mainBuffer$foundation_release.m3108getSelectiond9O1mEE();
        mainBuffer$foundation_release.replace(e6g.m1551getMinimpl(jM3108getSelectiond9O1mEE), e6g.m1550getMaximpl(jM3108getSelectiond9O1mEE), charSequence);
        int iM1551getMinimpl = e6g.m1551getMinimpl(jM3108getSelectiond9O1mEE) + charSequence.length();
        mainBuffer$foundation_release.setSelection(iM1551getMinimpl, iM1551getMinimpl);
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    /* JADX INFO: renamed from: replaceText-M8tDOmk, reason: not valid java name */
    public final void m4416replaceTextM8tDOmk(@dza CharSequence charSequence, long j, @dza q2g q2gVar, boolean z) {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        long jM4413mapFromTransformedGEjPoXI = m4413mapFromTransformedGEjPoXI(j);
        mainBuffer$foundation_release.replace(e6g.m1551getMinimpl(jM4413mapFromTransformedGEjPoXI), e6g.m1550getMaximpl(jM4413mapFromTransformedGEjPoXI), charSequence);
        int iM1551getMinimpl = e6g.m1551getMinimpl(jM4413mapFromTransformedGEjPoXI) + charSequence.length();
        mainBuffer$foundation_release.setSelection(iM1551getMinimpl, iM1551getMinimpl);
        s3gVar.commitEditAsUser(nr7Var, z, q2gVar);
    }

    public final void selectAll() {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        mainBuffer$foundation_release.setSelection(0, mainBuffer$foundation_release.getLength());
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    /* JADX INFO: renamed from: selectCharsIn-5zc-tL8, reason: not valid java name */
    public final void m4417selectCharsIn5zctL8(long j) {
        m4418selectUntransformedCharsIn5zctL8(m4413mapFromTransformedGEjPoXI(j));
    }

    /* JADX INFO: renamed from: selectUntransformedCharsIn-5zc-tL8, reason: not valid java name */
    public final void m4418selectUntransformedCharsIn5zctL8(long j) {
        s3g s3gVar = this.a;
        nr7 nr7Var = this.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        s3gVar.getMainBuffer$foundation_release().setSelection(e6g.m1553getStartimpl(j), e6g.m1548getEndimpl(j));
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    public final void setSelectionWedgeAffinity(@dza gee geeVar) {
        this.g.setValue(geeVar);
    }

    @dza
    public String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.a + ", outputTransformation=" + this.d + ", outputTransformedText=" + this.e + ", codepointTransformation=" + this.c + ", codepointTransformedText=" + this.f + ", outputText=\"" + ((Object) getOutputText()) + "\", visualText=\"" + ((Object) getVisualText()) + "\")";
    }

    public final void undo() {
        this.a.getUndoState().undo();
    }

    public final void update(@k1b nr7 nr7Var) {
        this.b = nr7Var;
    }

    @lb8
    private static final b calculateTransformedText(f2g f2gVar, ssb ssbVar, gee geeVar) {
        return h.calculateTransformedText(f2gVar, ssbVar, geeVar);
    }

    public /* synthetic */ sng(s3g s3gVar, nr7 nr7Var, w42 w42Var, ssb ssbVar, int i2, oo3 oo3Var) {
        this(s3gVar, (i2 & 2) != 0 ? null : nr7Var, (i2 & 4) != 0 ? null : w42Var, (i2 & 8) != 0 ? null : ssbVar);
    }
}
