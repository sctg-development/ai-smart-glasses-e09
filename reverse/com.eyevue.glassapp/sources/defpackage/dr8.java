package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1252:1\n148#2:1253\n81#3:1254\n107#3,2:1255\n81#3:1257\n107#3,2:1258\n81#3:1261\n107#3,2:1262\n81#3:1264\n107#3,2:1265\n81#3:1267\n107#3,2:1268\n81#3:1270\n107#3,2:1271\n81#3:1273\n107#3,2:1274\n81#3:1276\n107#3,2:1277\n81#3:1279\n107#3,2:1280\n81#3:1282\n107#3,2:1283\n1#4:1260\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n*L\n883#1:1253\n878#1:1254\n878#1:1255,2\n883#1:1257\n883#1:1258,2\n943#1:1261\n943#1:1262,2\n953#1:1264\n953#1:1265,2\n959#1:1267\n959#1:1268,2\n965#1:1270\n965#1:1271,2\n971#1:1273\n971#1:1274,2\n983#1:1276\n983#1:1277,2\n1015#1:1279\n1015#1:1280,2\n1016#1:1282\n1016#1:1283,2\n*E\n"})
public final class dr8 {
    public static final int z = 8;

    @dza
    public q1g a;

    @dza
    public final mad b;

    @k1b
    public final g8f c;

    @dza
    public final jo4 d = new jo4();

    @k1b
    public u4g e;

    @dza
    public final jqa f;

    @dza
    public final jqa g;

    @k1b
    public ri8 h;

    @dza
    public final jqa<e5g> i;

    @k1b
    public iz j;

    @dza
    public final jqa k;

    @dza
    public final jqa l;

    @dza
    public final jqa m;

    @dza
    public final jqa n;

    @dza
    public final jqa o;
    public boolean p;

    @dza
    public final jqa q;

    @dza
    public final ze8 r;

    @dza
    public gm6<? super v3g, u1h> s;

    @dza
    public final gm6<v3g, u1h> t;

    @dza
    public final gm6<sj7, u1h> u;

    @dza
    public final pvb v;
    public long w;

    @dza
    public final jqa x;

    @dza
    public final jqa y;

    public static final class a extends ah8 implements gm6<sj7, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(sj7 sj7Var) {
            m1486invokeKlQnJC8(sj7Var.m4348unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m1486invokeKlQnJC8(int i) {
            dr8.this.r.m5612runActionKlQnJC8(i);
        }
    }

    public static final class b extends ah8 implements gm6<v3g, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(v3g v3gVar) {
            invoke2(v3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza v3g v3gVar) {
            String text = v3gVar.getText();
            iz untransformedText = dr8.this.getUntransformedText();
            if (!t08.areEqual(text, untransformedText != null ? untransformedText.getText() : null)) {
                dr8.this.setHandleState(v17.None);
            }
            dr8 dr8Var = dr8.this;
            e6g.a aVar = e6g.b;
            dr8Var.m1484setSelectionPreviewHighlightRange5zctL8(aVar.m1558getZerod9O1mEE());
            dr8.this.m1481setDeletionPreviewHighlightRange5zctL8(aVar.m1558getZerod9O1mEE());
            dr8.this.s.invoke(v3gVar);
            dr8.this.getRecomposeScope().invalidate();
        }
    }

    public static final class c extends ah8 implements gm6<v3g, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(v3g v3gVar) {
            invoke2(v3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza v3g v3gVar) {
        }
    }

    public dr8(@dza q1g q1gVar, @dza mad madVar, @k1b g8f g8fVar) {
        this.a = q1gVar;
        this.b = madVar;
        this.c = g8fVar;
        Boolean bool = Boolean.FALSE;
        this.f = o7f.mutableStateOf$default(bool, null, 2, null);
        this.g = o7f.mutableStateOf$default(yf4.m5424boximpl(yf4.m5426constructorimpl(0)), null, 2, null);
        this.i = o7f.mutableStateOf$default(null, null, 2, null);
        this.k = o7f.mutableStateOf$default(v17.None, null, 2, null);
        this.l = o7f.mutableStateOf$default(bool, null, 2, null);
        this.m = o7f.mutableStateOf$default(bool, null, 2, null);
        this.n = o7f.mutableStateOf$default(bool, null, 2, null);
        this.o = o7f.mutableStateOf$default(bool, null, 2, null);
        this.p = true;
        this.q = o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.r = new ze8(g8fVar);
        this.s = c.a;
        this.t = new b();
        this.u = new a();
        this.v = tt.Paint();
        this.w = e92.b.m1620getUnspecified0d7_KjU();
        e6g.a aVar = e6g.b;
        this.x = o7f.mutableStateOf$default(e6g.m1541boximpl(aVar.m1558getZerod9O1mEE()), null, 2, null);
        this.y = o7f.mutableStateOf$default(e6g.m1541boximpl(aVar.m1558getZerod9O1mEE()), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getDeletionPreviewHighlightRange-d9O1mEE, reason: not valid java name */
    public final long m1477getDeletionPreviewHighlightRanged9O1mEE() {
        return ((e6g) this.y.getValue()).m1557unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final v17 getHandleState() {
        return (v17) this.k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getHasFocus() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    @dza
    public final pvb getHighlightPaint() {
        return this.v;
    }

    @k1b
    public final u4g getInputSession() {
        return this.e;
    }

    @k1b
    public final g8f getKeyboardController() {
        return this.c;
    }

    @k1b
    public final ri8 getLayoutCoordinates() {
        ri8 ri8Var = this.h;
        if (ri8Var == null || !ri8Var.isAttached()) {
            return null;
        }
        return ri8Var;
    }

    @k1b
    public final e5g getLayoutResult() {
        return this.i.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getMinHeightForSingleLineField-D9Ej5fM, reason: not valid java name */
    public final float m1478getMinHeightForSingleLineFieldD9Ej5fM() {
        return ((yf4) this.g.getValue()).m5440unboximpl();
    }

    @dza
    public final gm6<sj7, u1h> getOnImeActionPerformed() {
        return this.u;
    }

    @dza
    public final gm6<v3g, u1h> getOnValueChange() {
        return this.t;
    }

    @dza
    public final jo4 getProcessor() {
        return this.d;
    }

    @dza
    public final mad getRecomposeScope() {
        return this.b;
    }

    /* JADX INFO: renamed from: getSelectionBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m1479getSelectionBackgroundColor0d7_KjU() {
        return this.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getSelectionPreviewHighlightRange-d9O1mEE, reason: not valid java name */
    public final long m1480getSelectionPreviewHighlightRanged9O1mEE() {
        return ((e6g) this.x.getValue()).m1557unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowCursorHandle() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowFloatingToolbar() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowSelectionHandleEnd() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowSelectionHandleStart() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    @dza
    public final q1g getTextDelegate() {
        return this.a;
    }

    @k1b
    public final iz getUntransformedText() {
        return this.j;
    }

    public final boolean hasHighlight() {
        return (e6g.m1547getCollapsedimpl(m1480getSelectionPreviewHighlightRanged9O1mEE()) && e6g.m1547getCollapsedimpl(m1477getDeletionPreviewHighlightRanged9O1mEE())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInTouchMode() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    public final boolean isLayoutResultStale() {
        return this.p;
    }

    /* JADX INFO: renamed from: setDeletionPreviewHighlightRange-5zc-tL8, reason: not valid java name */
    public final void m1481setDeletionPreviewHighlightRange5zctL8(long j) {
        this.y.setValue(e6g.m1541boximpl(j));
    }

    public final void setHandleState(@dza v17 v17Var) {
        this.k.setValue(v17Var);
    }

    public final void setHasFocus(boolean z2) {
        this.f.setValue(Boolean.valueOf(z2));
    }

    public final void setInTouchMode(boolean z2) {
        this.q.setValue(Boolean.valueOf(z2));
    }

    public final void setInputSession(@k1b u4g u4gVar) {
        this.e = u4gVar;
    }

    public final void setLayoutCoordinates(@k1b ri8 ri8Var) {
        this.h = ri8Var;
    }

    public final void setLayoutResult(@k1b e5g e5gVar) {
        this.i.setValue(e5gVar);
        this.p = false;
    }

    /* JADX INFO: renamed from: setMinHeightForSingleLineField-0680j_4, reason: not valid java name */
    public final void m1482setMinHeightForSingleLineField0680j_4(float f) {
        this.g.setValue(yf4.m5424boximpl(f));
    }

    /* JADX INFO: renamed from: setSelectionBackgroundColor-8_81llA, reason: not valid java name */
    public final void m1483setSelectionBackgroundColor8_81llA(long j) {
        this.w = j;
    }

    /* JADX INFO: renamed from: setSelectionPreviewHighlightRange-5zc-tL8, reason: not valid java name */
    public final void m1484setSelectionPreviewHighlightRange5zctL8(long j) {
        this.x.setValue(e6g.m1541boximpl(j));
    }

    public final void setShowCursorHandle(boolean z2) {
        this.o.setValue(Boolean.valueOf(z2));
    }

    public final void setShowFloatingToolbar(boolean z2) {
        this.l.setValue(Boolean.valueOf(z2));
    }

    public final void setShowSelectionHandleEnd(boolean z2) {
        this.n.setValue(Boolean.valueOf(z2));
    }

    public final void setShowSelectionHandleStart(boolean z2) {
        this.m.setValue(Boolean.valueOf(z2));
    }

    public final void setTextDelegate(@dza q1g q1gVar) {
        this.a = q1gVar;
    }

    public final void setUntransformedText(@k1b iz izVar) {
        this.j = izVar;
    }

    /* JADX INFO: renamed from: update-fnh65Uc, reason: not valid java name */
    public final void m1485updatefnh65Uc(@dza iz izVar, @dza iz izVar2, @dza s6g s6gVar, boolean z2, @dza cz3 cz3Var, @dza lc6.b bVar, @dza gm6<? super v3g, u1h> gm6Var, @dza bf8 bf8Var, @dza cb6 cb6Var, long j) {
        this.s = gm6Var;
        this.w = j;
        ze8 ze8Var = this.r;
        ze8Var.setKeyboardActions(bf8Var);
        ze8Var.setFocusManager(cb6Var);
        this.j = izVar;
        q1g q1gVarM4254updateTextDelegaterm0N8CA = s1g.m4254updateTextDelegaterm0N8CA(this.a, izVar2, s6gVar, cz3Var, bVar, (448 & 32) != 0 ? true : z2, (448 & 64) != 0 ? w5g.b.m5010getClipgIe3tQ8() : 0, (448 & 128) != 0 ? Integer.MAX_VALUE : 0, (448 & 256) != 0 ? 1 : 0, t82.emptyList());
        if (this.a != q1gVarM4254updateTextDelegaterm0N8CA) {
            this.p = true;
        }
        this.a = q1gVarM4254updateTextDelegaterm0N8CA;
    }
}
