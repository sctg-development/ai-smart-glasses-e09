package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.focus.c;
import androidx.compose.ui.layout.t;
import androidx.compose.ui.layout.u;

/* JADX INFO: loaded from: classes.dex */
public interface gtb extends inc {

    @dza
    public static final a P = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();
        public static boolean b;

        private a() {
        }

        public final boolean getEnableExtraAssertions() {
            return b;
        }

        public final void setEnableExtraAssertions(boolean z) {
            b = z;
        }
    }

    public interface b {
        void onLayoutComplete();
    }

    static /* synthetic */ ftb createLayer$default(gtb gtbVar, wm6 wm6Var, dm6 dm6Var, gx6 gx6Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i & 4) != 0) {
            gx6Var = null;
        }
        return gtbVar.createLayer(wm6Var, dm6Var, gx6Var);
    }

    static /* synthetic */ void forceMeasureTheSubtree$default(gtb gtbVar, qj8 qj8Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        gtbVar.forceMeasureTheSubtree(qj8Var, z);
    }

    @o55
    static /* synthetic */ void getAutofill$annotations() {
    }

    @o55
    static /* synthetic */ void getAutofillTree$annotations() {
    }

    @qz3(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @bkd(expression = "fontFamilyResolver", imports = {}))
    static /* synthetic */ void getFontLoader$annotations() {
    }

    static /* synthetic */ void measureAndLayout$default(gtb gtbVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        gtbVar.measureAndLayout(z);
    }

    static /* synthetic */ void onRequestMeasure$default(gtb gtbVar, qj8 qj8Var, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = true;
        }
        gtbVar.onRequestMeasure(qj8Var, z, z2, z3);
    }

    static /* synthetic */ void onRequestRelayout$default(gtb gtbVar, qj8 qj8Var, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        gtbVar.onRequestRelayout(qj8Var, z, z2);
    }

    /* JADX INFO: renamed from: calculateLocalPosition-MK-Hz9U */
    long mo712calculateLocalPositionMKHz9U(long j);

    /* JADX INFO: renamed from: calculatePositionInWindow-MK-Hz9U */
    long mo713calculatePositionInWindowMKHz9U(long j);

    @dza
    ftb createLayer(@dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var, @k1b gx6 gx6Var);

    void forceMeasureTheSubtree(@dza qj8 qj8Var, boolean z);

    @dza
    i6 getAccessibilityManager();

    @o55
    @k1b
    pk0 getAutofill();

    @dza
    @o55
    wk0 getAutofillTree();

    @dza
    p22 getClipboardManager();

    @dza
    y03 getCoroutineContext();

    @dza
    cz3 getDensity();

    @dza
    ig4 getDragAndDropManager();

    @k1b
    /* JADX INFO: renamed from: getFocusDirection-P8AzH3I */
    c mo714getFocusDirectionP8AzH3I(@dza KeyEvent keyEvent);

    @dza
    hb6 getFocusOwner();

    @dza
    lc6.b getFontFamilyResolver();

    @dza
    fc6.b getFontLoader();

    @dza
    ex6 getGraphicsContext();

    @dza
    d47 getHapticFeedBack();

    @dza
    ir7 getInputModeManager();

    @dza
    ti8 getLayoutDirection();

    long getMeasureIteration();

    @dza
    yga getModifierLocalManager();

    @dza
    default t.a getPlacementScope() {
        return u.PlacementScope(this);
    }

    @dza
    kkc getPointerIconService();

    @dza
    qj8 getRoot();

    @dza
    tsd getRootForTest();

    @dza
    sj8 getSharedDrawScope();

    boolean getShowLayoutBounds();

    @dza
    itb getSnapshotObserver();

    @dza
    g8f getSoftwareKeyboardController();

    @dza
    o4g getTextInputService();

    @dza
    u6g getTextToolbar();

    @dza
    bgh getViewConfiguration();

    @dza
    vsh getWindowInfo();

    void measureAndLayout(boolean z);

    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw */
    void mo717measureAndLayout0kLqBqw(@dza qj8 qj8Var, long j);

    void onAttach(@dza qj8 qj8Var);

    void onDetach(@dza qj8 qj8Var);

    void onEndApplyChanges();

    @px7
    void onInteropViewLayoutChange(@dza View view);

    void onLayoutChange(@dza qj8 qj8Var);

    void onRequestMeasure(@dza qj8 qj8Var, boolean z, boolean z2, boolean z3);

    void onRequestRelayout(@dza qj8 qj8Var, boolean z, boolean z2);

    void onSemanticsChange();

    void registerOnEndApplyChangesListener(@dza dm6<u1h> dm6Var);

    void registerOnLayoutCompletedListener(@dza b bVar);

    boolean requestFocus();

    void requestOnPositionedCallback(@dza qj8 qj8Var);

    @fpd({fpd.a.LIBRARY})
    @rx7
    void setShowLayoutBounds(boolean z);

    @k1b
    Object textInputSession(@dza wm6<? super wgc, ? super uy2<?>, ? extends Object> wm6Var, @dza uy2<?> uy2Var);
}
