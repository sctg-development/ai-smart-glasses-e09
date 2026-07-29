package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,694:1\n1208#2:695\n1187#2,2:696\n81#3:698\n107#3,2:699\n81#3:701\n107#3,2:702\n602#4,8:704\n602#4,8:712\n1#5:720\n460#6,11:721\n*S KotlinDebug\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n572#1:695\n572#1:696,2\n97#1:698\n97#1:699,2\n112#1:701\n112#1:702,2\n184#1:704,8\n203#1:712,8\n432#1:721,11\n*E\n"})
@edf
public final class s3g {
    public static final int g = 0;

    @dza
    public final z6g a;

    @dza
    public lo4 b;

    @dza
    public final jqa c;

    @dza
    public final jqa d;

    @dza
    public final e1h e;

    @dza
    public final pqa<a> f;

    public interface a {
        void onChange(@dza f2g f2gVar, @dza f2g f2gVar2, boolean z);
    }

    @ddf(parameters = 1)
    public static final class b implements o3e<s3g, Object> {

        @dza
        public static final b a = new b();
        public static final int b = 0;

        private b() {
        }

        @Override // defpackage.o3e
        @k1b
        public s3g restore(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = list.get(1);
            Object obj4 = list.get(2);
            Object obj5 = list.get(3);
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            t08.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            t08.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            long jTextRange = f6g.TextRange(iIntValue, ((Integer) obj4).intValue());
            z6g.a.C0811a c0811a = z6g.a.C0811a.a;
            t08.checkNotNull(obj5);
            z6g z6gVarRestore = c0811a.restore(obj5);
            t08.checkNotNull(z6gVarRestore);
            return new s3g(str, jTextRange, z6gVarRestore, (oo3) null);
        }

        @Override // defpackage.o3e
        @k1b
        public Object save(@dza q3e q3eVar, @dza s3g s3gVar) {
            return t82.listOf(s3gVar.getText().toString(), Integer.valueOf(e6g.m1553getStartimpl(s3gVar.m4257getSelectiond9O1mEE())), Integer.valueOf(e6g.m1548getEndimpl(s3gVar.m4257getSelectiond9O1mEE())), z6g.a.C0811a.a.save(q3eVar, s3gVar.getTextUndoManager$foundation_release()));
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q2g.values().length];
            try {
                iArr[q2g.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q2g.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q2g.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ s3g(String str, long j, oo3 oo3Var) {
        this(str, j);
    }

    public static /* synthetic */ void a(s3g s3gVar, nr7 nr7Var, boolean z, q2g q2gVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            q2gVar = q2g.MergeIfPossible;
        }
        s3gVar.commitEditAsUser(nr7Var, z, q2gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commitEditAsUser(nr7 nr7Var, boolean z, q2g q2gVar) {
        d2g d2gVar;
        f2g value$foundation_release = getValue$foundation_release();
        if (this.b.getChangeTracker().getChangeCount() == 0 && e6g.m1546equalsimpl0(value$foundation_release.m1756getSelectiond9O1mEE(), this.b.m3108getSelectiond9O1mEE())) {
            if (t08.areEqual(value$foundation_release.m1755getCompositionMzsxiRA(), this.b.m3107getCompositionMzsxiRA()) && t08.areEqual(value$foundation_release.getHighlight(), this.b.getHighlight())) {
                return;
            }
            updateValueAndNotifyListeners(getValue$foundation_release(), new f2g(this.b.toString(), this.b.m3108getSelectiond9O1mEE(), this.b.m3107getCompositionMzsxiRA(), this.b.getHighlight(), null), z);
            return;
        }
        f2g f2gVar = new f2g(this.b.toString(), this.b.m3108getSelectiond9O1mEE(), this.b.m3107getCompositionMzsxiRA(), this.b.getHighlight(), null);
        if (nr7Var == null) {
            updateValueAndNotifyListeners(value$foundation_release, f2gVar, z);
            recordEditForUndo(value$foundation_release, f2gVar, this.b.getChangeTracker(), q2gVar);
            return;
        }
        d2g d2gVar2 = new d2g(f2gVar, this.b.getChangeTracker(), value$foundation_release, null, 8, null);
        nr7Var.transformInput(d2gVar2);
        boolean zContentEquals = ulf.contentEquals(d2gVar2.asCharSequence(), f2gVar);
        boolean z2 = !zContentEquals;
        boolean zM1546equalsimpl0 = e6g.m1546equalsimpl0(d2gVar2.m1208getSelectiond9O1mEE(), f2gVar.m1756getSelectiond9O1mEE());
        boolean z3 = !zM1546equalsimpl0;
        if (zContentEquals && zM1546equalsimpl0) {
            d2gVar = d2gVar2;
            updateValueAndNotifyListeners(value$foundation_release, d2g.m1206toTextFieldCharSequenceudt6zUU$foundation_release$default(d2gVar2, 0L, f2gVar.m1755getCompositionMzsxiRA(), 1, null), z);
        } else {
            d2gVar = d2gVar2;
            m4258syncMainBufferToTemporaryBufferTS3Rm5k$foundation_release(d2gVar, null, z2, z3);
        }
        recordEditForUndo(value$foundation_release, getValue$foundation_release(), d2gVar.getChanges(), q2gVar);
    }

    public static /* synthetic */ void editAsUser$foundation_release$default(s3g s3gVar, nr7 nr7Var, boolean z, q2g q2gVar, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            q2gVar = q2g.MergeIfPossible;
        }
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        gm6Var.invoke(s3gVar.getMainBuffer$foundation_release());
        s3gVar.commitEditAsUser(nr7Var, z, q2gVar);
    }

    @mkh
    public static /* synthetic */ void getMainBuffer$foundation_release$annotations() {
    }

    @u55
    public static /* synthetic */ void getUndoState$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isEditing() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final void recordEditForUndo(f2g f2gVar, f2g f2gVar2, d2g.a aVar, q2g q2gVar) {
        int i = c.a[q2gVar.ordinal()];
        if (i == 1) {
            this.a.clearHistory();
        } else if (i == 2) {
            a7g.recordChanges(this.a, f2gVar, f2gVar2, aVar, true);
        } else {
            if (i != 3) {
                return;
            }
            a7g.recordChanges(this.a, f2gVar, f2gVar2, aVar, false);
        }
    }

    private final void setEditing(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    private final void setValue(f2g f2gVar) {
        this.d.setValue(f2gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateValueAndNotifyListeners(f2g f2gVar, f2g f2gVar2, boolean z) {
        setValue(f2gVar2);
        finishEditing();
        pqa<a> pqaVar = this.f;
        int size = pqaVar.getSize();
        if (size > 0) {
            a[] content = pqaVar.getContent();
            int i = 0;
            do {
                content[i].onChange(f2gVar, f2gVar2, z);
                i++;
            } while (i < size);
        }
    }

    public final void addNotifyImeListener$foundation_release(@dza a aVar) {
        this.f.add(aVar);
    }

    @o1d
    public final void commitEdit(@dza d2g d2gVar) {
        boolean z = d2gVar.getChanges().getChangeCount() > 0;
        boolean zM1546equalsimpl0 = true ^ e6g.m1546equalsimpl0(d2gVar.m1208getSelectiond9O1mEE(), this.b.m3108getSelectiond9O1mEE());
        if (z) {
            this.a.clearHistory();
        }
        m4258syncMainBufferToTemporaryBufferTS3Rm5k$foundation_release(d2gVar, null, z, zM1546equalsimpl0);
    }

    public final void edit(@dza gm6<? super d2g, u1h> gm6Var) {
        d2g d2gVarStartEdit = startEdit();
        try {
            gm6Var.invoke(d2gVarStartEdit);
            commitEdit(d2gVarStartEdit);
        } finally {
            wp7.finallyStart(1);
            finishEditing();
            wp7.finallyEnd(1);
        }
    }

    public final void editAsUser$foundation_release(@k1b nr7 nr7Var, boolean z, @dza q2g q2gVar, @dza gm6<? super lo4, u1h> gm6Var) {
        getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        gm6Var.invoke(getMainBuffer$foundation_release());
        commitEditAsUser(nr7Var, z, q2gVar);
    }

    public final void editWithNoSideEffects$foundation_release(@dza gm6<? super lo4, u1h> gm6Var) {
        getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        gm6Var.invoke(getMainBuffer$foundation_release());
        updateValueAndNotifyListeners(getValue$foundation_release(), new f2g(getMainBuffer$foundation_release().toString(), getMainBuffer$foundation_release().m3108getSelectiond9O1mEE(), getMainBuffer$foundation_release().m3107getCompositionMzsxiRA(), null, 8, null), true);
    }

    @o1d
    public final void finishEditing() {
        setEditing(false);
    }

    @k1b
    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final e6g m4256getCompositionMzsxiRA() {
        return getValue$foundation_release().m1755getCompositionMzsxiRA();
    }

    @dza
    public final lo4 getMainBuffer$foundation_release() {
        return this.b;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m4257getSelectiond9O1mEE() {
        return getValue$foundation_release().m1756getSelectiond9O1mEE();
    }

    @dza
    public final CharSequence getText() {
        return getValue$foundation_release().getText();
    }

    @dza
    public final z6g getTextUndoManager$foundation_release() {
        return this.a;
    }

    @dza
    @u55
    public final e1h getUndoState() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final f2g getValue$foundation_release() {
        return (f2g) this.d.getValue();
    }

    public final void removeNotifyImeListener$foundation_release(@dza a aVar) {
        this.f.remove(aVar);
    }

    public final void setMainBuffer$foundation_release(@dza lo4 lo4Var) {
        this.b = lo4Var;
    }

    @dza
    @o1d
    public final d2g startEdit() {
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            boolean zIsEditing = isEditing();
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            if (zIsEditing) {
                throw new IllegalStateException("TextFieldState does not support concurrent or nested editing.");
            }
            setEditing(true);
            return new d2g(getValue$foundation_release(), null, null, null, 14, null);
        } catch (Throwable th) {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    @mkh
    /* JADX INFO: renamed from: syncMainBufferToTemporaryBuffer-TS3Rm5k$foundation_release, reason: not valid java name */
    public final void m4258syncMainBufferToTemporaryBufferTS3Rm5k$foundation_release(@dza d2g d2gVar, @k1b e6g e6gVar, boolean z, boolean z2) {
        String string = this.b.toString();
        f2g f2gVar = new f2g(string, this.b.m3108getSelectiond9O1mEE(), this.b.m3107getCompositionMzsxiRA(), null, 8, null);
        boolean zAreEqual = t08.areEqual(e6gVar, this.b.m3107getCompositionMzsxiRA());
        if (z) {
            this.b = new lo4(d2gVar.toString(), d2gVar.m1208getSelectiond9O1mEE(), (oo3) null);
        } else if (z2) {
            this.b.setSelection(e6g.m1553getStartimpl(d2gVar.m1208getSelectiond9O1mEE()), e6g.m1548getEndimpl(d2gVar.m1208getSelectiond9O1mEE()));
        }
        if (e6gVar == null || e6g.m1547getCollapsedimpl(e6gVar.m1557unboximpl())) {
            this.b.commitComposition();
        } else {
            this.b.setComposition(e6g.m1551getMinimpl(e6gVar.m1557unboximpl()), e6g.m1550getMaximpl(e6gVar.m1557unboximpl()));
        }
        if (z || (!z2 && !zAreEqual)) {
            this.b.commitComposition();
        }
        if (z) {
            string = d2gVar.toString();
        }
        updateValueAndNotifyListeners(f2gVar, new f2g(string, this.b.m3108getSelectiond9O1mEE(), this.b.m3107getCompositionMzsxiRA(), null, 8, null), true);
    }

    @dza
    public String toString() {
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            return "TextFieldState(selection=" + ((Object) e6g.m1556toStringimpl(m4257getSelectiond9O1mEE())) + ", text=\"" + ((Object) getText()) + "\")";
        } finally {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
        }
    }

    public /* synthetic */ s3g(String str, long j, z6g z6gVar, oo3 oo3Var) {
        this(str, j, z6gVar);
    }

    private s3g(String str, long j, z6g z6gVar) {
        this.a = z6gVar;
        this.b = new lo4(str, f6g.m1768coerceIn8ffj60Q(j, 0, str.length()), (oo3) null);
        this.c = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.d = o7f.mutableStateOf$default(new f2g(str, j, null, null, 12, null), null, 2, null);
        this.e = new e1h(this);
        this.f = new pqa<>(new a[16], 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ s3g(String str, long j, int i, oo3 oo3Var) {
        str = (i & 1) != 0 ? "" : str;
        this(str, (i & 2) != 0 ? f6g.TextRange(str.length()) : j, (oo3) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private s3g(String str, long j) {
        this(str, j, new z6g(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), (oo3) null);
    }
}
