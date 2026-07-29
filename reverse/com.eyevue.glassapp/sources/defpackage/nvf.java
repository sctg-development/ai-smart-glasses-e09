package defpackage;

import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import io.noties.markwon.ext.tables.b;

/* JADX INFO: loaded from: classes6.dex */
public class nvf implements MovementMethod {
    public final MovementMethod a;

    public nvf(@kya MovementMethod movementMethod) {
        this.a = movementMethod;
    }

    @kya
    public static nvf create() {
        return new nvf(LinkMovementMethod.getInstance());
    }

    public static boolean handleTableRowTouchEvent(@kya TextView textView, @kya Spannable spannable, @kya MotionEvent motionEvent) {
        b bVar;
        Layout layoutFindLayoutForHorizontalOffset;
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - textView.getTotalPaddingLeft();
        int totalPaddingTop = y - textView.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + textView.getScrollX();
        int scrollY = totalPaddingTop + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(scrollY);
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
        b[] bVarArr = (b[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, b.class);
        if (bVarArr.length != 0 && (layoutFindLayoutForHorizontalOffset = (bVar = bVarArr[0]).findLayoutForHorizontalOffset(scrollX)) != null) {
            int offsetForHorizontal2 = layoutFindLayoutForHorizontalOffset.getOffsetForHorizontal(layoutFindLayoutForHorizontalOffset.getLineForVertical(scrollY - layout.getLineTop(lineForVertical)), scrollX % bVar.cellWidth());
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) layoutFindLayoutForHorizontalOffset.getText()).getSpans(offsetForHorizontal2, offsetForHorizontal2, ClickableSpan.class);
            if (clickableSpanArr.length > 0) {
                clickableSpanArr[0].onClick(textView);
                return true;
            }
        }
        return false;
    }

    @kya
    public static nvf wrap(@kya MovementMethod movementMethod) {
        return new nvf(movementMethod);
    }

    @Override // android.text.method.MovementMethod
    public boolean canSelectArbitrarily() {
        return this.a.canSelectArbitrarily();
    }

    @Override // android.text.method.MovementMethod
    public void initialize(TextView textView, Spannable spannable) {
        this.a.initialize(textView, spannable);
    }

    @Override // android.text.method.MovementMethod
    public boolean onGenericMotionEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.a.onGenericMotionEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onKeyDown(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.a.onKeyDown(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onKeyOther(TextView textView, Spannable spannable, KeyEvent keyEvent) {
        return this.a.onKeyOther(textView, spannable, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onKeyUp(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.a.onKeyUp(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public void onTakeFocus(TextView textView, Spannable spannable, int i) {
        this.a.onTakeFocus(textView, spannable, i);
    }

    @Override // android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.a.onTouchEvent(textView, spannable, motionEvent) || handleTableRowTouchEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public boolean onTrackballEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.a.onTrackballEvent(textView, spannable, motionEvent);
    }
}
