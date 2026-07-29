package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class fw1 {

    @smd(21)
    public static class a {
        private a() {
        }

        @l1b
        public static ColorStateList a(@kya CheckedTextView checkedTextView) {
            return checkedTextView.getCheckMarkTintList();
        }

        @l1b
        public static PorterDuff.Mode b(@kya CheckedTextView checkedTextView) {
            return checkedTextView.getCheckMarkTintMode();
        }

        public static void c(@kya CheckedTextView checkedTextView, @l1b ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        public static void d(@kya CheckedTextView checkedTextView, @l1b PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    private fw1() {
    }

    @l1b
    public static Drawable getCheckMarkDrawable(@kya CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    @l1b
    public static ColorStateList getCheckMarkTintList(@kya CheckedTextView checkedTextView) {
        return a.a(checkedTextView);
    }

    @l1b
    public static PorterDuff.Mode getCheckMarkTintMode(@kya CheckedTextView checkedTextView) {
        return a.b(checkedTextView);
    }

    public static void setCheckMarkTintList(@kya CheckedTextView checkedTextView, @l1b ColorStateList colorStateList) {
        a.c(checkedTextView, colorStateList);
    }

    public static void setCheckMarkTintMode(@kya CheckedTextView checkedTextView, @l1b PorterDuff.Mode mode) {
        a.d(checkedTextView, mode);
    }
}
