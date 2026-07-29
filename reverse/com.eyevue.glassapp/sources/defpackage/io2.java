package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public final class io2 {
    public static final String a = "CompoundButtonCompat";
    public static Field b;
    public static boolean c;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static ColorStateList a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        @la4
        public static PorterDuff.Mode b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        @la4
        public static void c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        @la4
        public static void d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    @smd(23)
    public static class b {
        private b() {
        }

        @la4
        public static Drawable a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    private io2() {
    }

    @l1b
    public static Drawable getButtonDrawable(@kya CompoundButton compoundButton) {
        return b.a(compoundButton);
    }

    @l1b
    public static ColorStateList getButtonTintList(@kya CompoundButton compoundButton) {
        return a.a(compoundButton);
    }

    @l1b
    public static PorterDuff.Mode getButtonTintMode(@kya CompoundButton compoundButton) {
        return a.b(compoundButton);
    }

    public static void setButtonTintList(@kya CompoundButton compoundButton, @l1b ColorStateList colorStateList) {
        a.c(compoundButton, colorStateList);
    }

    public static void setButtonTintMode(@kya CompoundButton compoundButton, @l1b PorterDuff.Mode mode) {
        a.d(compoundButton, mode);
    }
}
