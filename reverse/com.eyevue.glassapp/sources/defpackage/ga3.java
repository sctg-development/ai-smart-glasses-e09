package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nCursorAnchorInfoController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnchorInfoController.android.kt\nandroidx/compose/foundation/text/input/internal/CursorAnchorInfoController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1#2:204\n*E\n"})
public final class ga3 {
    public static final int o = 8;

    @dza
    public final sng a;

    @dza
    public final h5g b;

    @dza
    public final rl2 c;

    @dza
    public final r13 d;
    public boolean e;
    public boolean f;

    @k1b
    public s68 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;

    @dza
    public final CursorAnchorInfo.Builder l = new CursorAnchorInfo.Builder();

    @dza
    public final float[] m = nq9.m3439constructorimpl$default(null, 1, null);

    @dza
    public final Matrix n = new Matrix();

    @si3(c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", f = "CursorAnchorInfoController.android.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        /* JADX INFO: renamed from: ga3$a$a, reason: collision with other inner class name */
        public static final class C0374a extends ah8 implements dm6<CursorAnchorInfo> {
            public final /* synthetic */ ga3 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0374a(ga3 ga3Var) {
                super(0);
                this.a = ga3Var;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @k1b
            public final CursorAnchorInfo invoke() {
                return this.a.calculateCursorAnchorInfo();
            }
        }

        public static final class b<T> implements dv5 {
            public final /* synthetic */ ga3 a;

            public b(ga3 ga3Var) {
                this.a = ga3Var;
            }

            @k1b
            public final Object emit(@dza CursorAnchorInfo cursorAnchorInfo, @dza uy2<? super u1h> uy2Var) {
                this.a.c.updateCursorAnchorInfo(cursorAnchorInfo);
                return u1h.a;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit((CursorAnchorInfo) obj, (uy2<? super u1h>) uy2Var);
            }
        }

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return ga3.this.new a(uy2Var);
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
                iu5 iu5VarFilterNotNull = mv5.filterNotNull(mv5.drop(j7f.snapshotFlow(new C0374a(ga3.this)), 1));
                b bVar = new b(ga3.this);
                this.a = 1;
                if (iu5VarFilterNotNull.collect(bVar, this) == coroutine_suspended) {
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

    public ga3(@dza sng sngVar, @dza h5g h5gVar, @dza rl2 rl2Var, @dza r13 r13Var) {
        this.a = sngVar;
        this.b = h5gVar;
        this.c = rl2Var;
        this.d = r13Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CursorAnchorInfo calculateCursorAnchorInfo() {
        ri8 coreNodeCoordinates;
        ri8 decoratorNodeCoordinates;
        d5g layoutResult;
        ri8 textLayoutNodeCoordinates = this.b.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            if (!textLayoutNodeCoordinates.isAttached()) {
                textLayoutNodeCoordinates = null;
            }
            if (textLayoutNodeCoordinates != null && (coreNodeCoordinates = this.b.getCoreNodeCoordinates()) != null) {
                if (!coreNodeCoordinates.isAttached()) {
                    coreNodeCoordinates = null;
                }
                if (coreNodeCoordinates != null && (decoratorNodeCoordinates = this.b.getDecoratorNodeCoordinates()) != null) {
                    if (!decoratorNodeCoordinates.isAttached()) {
                        decoratorNodeCoordinates = null;
                    }
                    if (decoratorNodeCoordinates == null || (layoutResult = this.b.getLayoutResult()) == null) {
                        return null;
                    }
                    f2g visualText = this.a.getVisualText();
                    nq9.m3448resetimpl(this.m);
                    textLayoutNodeCoordinates.mo1634transformToScreen58bKbWc(this.m);
                    pt.m3873setFromEL8BTi8(this.n, this.m);
                    ocd ocdVarVisibleBounds = zde.visibleBounds(coreNodeCoordinates);
                    kib.a aVar = kib.b;
                    return ea3.m1636buildvxqZcH0(this.l, visualText, visualText.m1756getSelectiond9O1mEE(), visualText.m1755getCompositionMzsxiRA(), layoutResult, this.n, ocdVarVisibleBounds.m3564translatek4lQ0M(textLayoutNodeCoordinates.mo1627localPositionOfR5De75A(coreNodeCoordinates, aVar.m2915getZeroF1C5BW0())), zde.visibleBounds(decoratorNodeCoordinates).m3564translatek4lQ0M(textLayoutNodeCoordinates.mo1627localPositionOfR5De75A(decoratorNodeCoordinates, aVar.m2915getZeroF1C5BW0())), this.h, this.i, this.j, this.k);
                }
            }
        }
        return null;
    }

    private final void startOrStopMonitoring() {
        if (!this.e) {
            s68 s68Var = this.g;
            if (s68Var != null) {
                s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
            }
            this.g = null;
            return;
        }
        s68 s68Var2 = this.g;
        if (s68Var2 == null || !s68Var2.isActive()) {
            this.g = of1.launch$default(this.d, null, v13.UNDISPATCHED, new a(null), 1, null);
        }
    }

    public final void requestUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            boolean z8 = (i & 16) != 0;
            boolean z9 = (i & 8) != 0;
            boolean z10 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z8 || z9 || z10 || z5) {
                z2 = z5;
                z = z10;
                z4 = z9;
                z3 = z8;
            } else if (i2 >= 34) {
                z3 = true;
                z4 = true;
                z = true;
                z2 = true;
            } else {
                z2 = z5;
                z3 = true;
                z4 = true;
                z = true;
            }
        } else {
            z = false;
            z2 = false;
            z3 = true;
            z4 = true;
        }
        requestUpdates(z6, z7, z3, z4, z, z2);
    }

    private final void requestUpdates(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.h = z3;
        this.i = z4;
        this.j = z5;
        this.k = z6;
        if (z) {
            this.f = true;
            CursorAnchorInfo cursorAnchorInfoCalculateCursorAnchorInfo = calculateCursorAnchorInfo();
            if (cursorAnchorInfoCalculateCursorAnchorInfo != null) {
                this.c.updateCursorAnchorInfo(cursorAnchorInfoCalculateCursorAnchorInfo);
            }
        }
        this.e = z2;
        startOrStopMonitoring();
    }
}
