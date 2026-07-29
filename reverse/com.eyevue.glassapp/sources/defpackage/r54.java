package defpackage;

import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.AbstractComposeView;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n148#2:479\n1#3:480\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n*L\n314#1:479\n*E\n"})
public final class r54 extends ak2 implements rih {
    public final float C;
    public final int F;

    @dza
    public dm6<u1h> d;

    @dza
    public r44 e;

    @dza
    public final View f;

    @dza
    public final b44 m;

    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@dza View view, @dza Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    public static final class b extends ah8 implements gm6<rkb, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(rkb rkbVar) {
            invoke2(rkbVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza rkb rkbVar) {
            if (r54.this.e.getDismissOnBackPress()) {
                r54.this.d.invoke();
            }
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ti8.values().length];
            try {
                iArr[ti8.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ti8.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public r54(@dza dm6<u1h> dm6Var, @dza r44 r44Var, @dza View view, @dza ti8 ti8Var, @dza cz3 cz3Var, @dza UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), (Build.VERSION.SDK_INT >= 31 || r44Var.getDecorFitsSystemWindows()) ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0, 2, null);
        this.d = dm6Var;
        this.e = r44Var;
        this.f = view;
        float fM5426constructorimpl = yf4.m5426constructorimpl(8);
        this.C = fM5426constructorimpl;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.F = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        rsh.setDecorFitsSystemWindows(window, this.e.getDecorFitsSystemWindows());
        b44 b44Var = new b44(getContext(), window);
        b44Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        b44Var.setClipChildren(false);
        b44Var.setElevation(cz3Var.mo648toPx0680j_4(fM5426constructorimpl));
        b44Var.setOutlineProvider(new a());
        this.m = b44Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            _init_$disableClipping(viewGroup);
        }
        setContentView(b44Var);
        gjh.set(b44Var, gjh.get(view));
        ijh.set(b44Var, ijh.get(view));
        androidx.savedstate.a.set(b44Var, androidx.savedstate.a.get(view));
        updateParameters(this.d, this.e, ti8Var);
        ukb.addCallback$default(getOnBackPressedDispatcher(), this, false, new b(), 2, null);
    }

    private static final void _init_$disableClipping(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof b44) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                _init_$disableClipping(viewGroup2);
            }
        }
    }

    private final void setLayoutDirection(ti8 ti8Var) {
        b44 b44Var = this.m;
        int i = c.a[ti8Var.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new ixa();
        }
        b44Var.setLayoutDirection(i2);
    }

    private final void setSecurePolicy(dbe dbeVar) {
        boolean zShouldApplySecureFlag = ebe.shouldApplySecureFlag(dbeVar, mu.isFlagSecureEnabled(this.f));
        Window window = getWindow();
        t08.checkNotNull(window);
        window.setFlags(zShouldApplySecureFlag ? 8192 : -8193, 8192);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    public final void disposeComposition() {
        this.m.disposeComposition();
    }

    @Override // defpackage.rih
    @dza
    public AbstractComposeView getSubCompositionView() {
        return this.m;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@dza MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent && this.e.getDismissOnClickOutside()) {
            this.d.invoke();
        }
        return zOnTouchEvent;
    }

    public final void setContent(@dza jn2 jn2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.m.setContent(jn2Var, wm6Var);
    }

    public final void updateParameters(@dza dm6<u1h> dm6Var, @dza r44 r44Var, @dza ti8 ti8Var) {
        Window window;
        this.d = dm6Var;
        this.e = r44Var;
        setSecurePolicy(r44Var.getSecurePolicy());
        setLayoutDirection(ti8Var);
        if (r44Var.getUsePlatformDefaultWidth() && !this.m.getUsePlatformDefaultWidth() && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        this.m.setUsePlatformDefaultWidth(r44Var.getUsePlatformDefaultWidth());
        if (Build.VERSION.SDK_INT < 31) {
            if (r44Var.getDecorFitsSystemWindows()) {
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(this.F);
                    return;
                }
                return;
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setSoftInputMode(16);
            }
        }
    }
}
