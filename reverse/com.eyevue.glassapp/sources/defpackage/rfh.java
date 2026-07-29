package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.library.baseAdapters.R;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:backgroundTint", method = "setBackgroundTintList", type = View.class), @r01(attribute = "android:fadeScrollbars", method = "setScrollbarFadingEnabled", type = View.class), @r01(attribute = "android:getOutline", method = "setOutlineProvider", type = View.class), @r01(attribute = "android:nextFocusForward", method = "setNextFocusForwardId", type = View.class), @r01(attribute = "android:nextFocusLeft", method = "setNextFocusLeftId", type = View.class), @r01(attribute = "android:nextFocusRight", method = "setNextFocusRightId", type = View.class), @r01(attribute = "android:nextFocusUp", method = "setNextFocusUpId", type = View.class), @r01(attribute = "android:nextFocusDown", method = "setNextFocusDownId", type = View.class), @r01(attribute = "android:requiresFadingEdge", method = "setVerticalFadingEdgeEnabled", type = View.class), @r01(attribute = "android:scrollbarDefaultDelayBeforeFade", method = "setScrollBarDefaultDelayBeforeFade", type = View.class), @r01(attribute = "android:scrollbarFadeDuration", method = "setScrollBarFadeDuration", type = View.class), @r01(attribute = "android:scrollbarSize", method = "setScrollBarSize", type = View.class), @r01(attribute = "android:scrollbarStyle", method = "setScrollBarStyle", type = View.class), @r01(attribute = "android:transformPivotX", method = "setPivotX", type = View.class), @r01(attribute = "android:transformPivotY", method = "setPivotY", type = View.class), @r01(attribute = "android:onDrag", method = "setOnDragListener", type = View.class), @r01(attribute = "android:onClick", method = "setOnClickListener", type = View.class), @r01(attribute = "android:onApplyWindowInsets", method = "setOnApplyWindowInsetsListener", type = View.class), @r01(attribute = "android:onCreateContextMenu", method = "setOnCreateContextMenuListener", type = View.class), @r01(attribute = "android:onFocusChange", method = "setOnFocusChangeListener", type = View.class), @r01(attribute = "android:onGenericMotion", method = "setOnGenericMotionListener", type = View.class), @r01(attribute = "android:onHover", method = "setOnHoverListener", type = View.class), @r01(attribute = "android:onKey", method = "setOnKeyListener", type = View.class), @r01(attribute = "android:onLongClick", method = "setOnLongClickListener", type = View.class), @r01(attribute = "android:onSystemUiVisibilityChange", method = "setOnSystemUiVisibilityChangeListener", type = View.class), @r01(attribute = "android:onTouch", method = "setOnTouchListener", type = View.class)})
@fpd({fpd.a.LIBRARY})
public class rfh {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;

    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ b a;
        public final /* synthetic */ c b;

        public a(b bVar, c cVar) {
            this.a = bVar;
            this.b = cVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.onViewAttachedToWindow(view);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            c cVar = this.b;
            if (cVar != null) {
                cVar.onViewDetachedFromWindow(view);
            }
        }
    }

    @pxf(12)
    public interface b {
        void onViewAttachedToWindow(View view);
    }

    @pxf(12)
    public interface c {
        void onViewDetachedFromWindow(View view);
    }

    private static int pixelsToDimensionPixelSize(float f) {
        int i = (int) (0.5f + f);
        if (i != 0) {
            return i;
        }
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    @l01({"android:background"})
    public static void setBackground(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    @l01({"android:onClickListener", "android:clickable"})
    public static void setClickListener(View view, View.OnClickListener onClickListener, boolean z) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z);
    }

    @l01(requireAll = false, value = {"android:onViewDetachedFromWindow", "android:onViewAttachedToWindow"})
    public static void setOnAttachStateChangeListener(View view, c cVar, b bVar) {
        a aVar = (cVar == null && bVar == null) ? null : new a(bVar, cVar);
        View.OnAttachStateChangeListener onAttachStateChangeListener = (View.OnAttachStateChangeListener) zx8.trackListener(view, aVar, R.id.onAttachStateChangeListener);
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        if (aVar != null) {
            view.addOnAttachStateChangeListener(aVar);
        }
    }

    @l01({"android:onClick", "android:clickable"})
    public static void setOnClick(View view, View.OnClickListener onClickListener, boolean z) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z);
    }

    @l01({"android:onLayoutChange"})
    public static void setOnLayoutChangeListener(View view, View.OnLayoutChangeListener onLayoutChangeListener, View.OnLayoutChangeListener onLayoutChangeListener2) {
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        if (onLayoutChangeListener2 != null) {
            view.addOnLayoutChangeListener(onLayoutChangeListener2);
        }
    }

    @l01({"android:onLongClick", "android:longClickable"})
    public static void setOnLongClick(View view, View.OnLongClickListener onLongClickListener, boolean z) {
        view.setOnLongClickListener(onLongClickListener);
        view.setLongClickable(z);
    }

    @l01({"android:onLongClickListener", "android:longClickable"})
    public static void setOnLongClickListener(View view, View.OnLongClickListener onLongClickListener, boolean z) {
        view.setOnLongClickListener(onLongClickListener);
        view.setLongClickable(z);
    }

    @l01({"android:padding"})
    public static void setPadding(View view, float f) {
        int iPixelsToDimensionPixelSize = pixelsToDimensionPixelSize(f);
        view.setPadding(iPixelsToDimensionPixelSize, iPixelsToDimensionPixelSize, iPixelsToDimensionPixelSize, iPixelsToDimensionPixelSize);
    }

    @l01({"android:paddingBottom"})
    public static void setPaddingBottom(View view, float f) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), pixelsToDimensionPixelSize(f));
    }

    @l01({"android:paddingEnd"})
    public static void setPaddingEnd(View view, float f) {
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), pixelsToDimensionPixelSize(f), view.getPaddingBottom());
    }

    @l01({"android:paddingLeft"})
    public static void setPaddingLeft(View view, float f) {
        view.setPadding(pixelsToDimensionPixelSize(f), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    @l01({"android:paddingRight"})
    public static void setPaddingRight(View view, float f) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), pixelsToDimensionPixelSize(f), view.getPaddingBottom());
    }

    @l01({"android:paddingStart"})
    public static void setPaddingStart(View view, float f) {
        view.setPaddingRelative(pixelsToDimensionPixelSize(f), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    @l01({"android:paddingTop"})
    public static void setPaddingTop(View view, float f) {
        view.setPadding(view.getPaddingLeft(), pixelsToDimensionPixelSize(f), view.getPaddingRight(), view.getPaddingBottom());
    }

    @l01({"android:requiresFadingEdge"})
    public static void setRequiresFadingEdge(View view, int i) {
        boolean z = (i & 2) != 0;
        boolean z2 = (i & 1) != 0;
        view.setVerticalFadingEdgeEnabled(z);
        view.setHorizontalFadingEdgeEnabled(z2);
    }
}
