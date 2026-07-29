package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
public class nj7 {

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static ColorStateList a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        @la4
        public static PorterDuff.Mode b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        @la4
        public static void c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        @la4
        public static void d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    private nj7() {
    }

    @l1b
    public static ColorStateList getImageTintList(@kya ImageView imageView) {
        return a.a(imageView);
    }

    @l1b
    public static PorterDuff.Mode getImageTintMode(@kya ImageView imageView) {
        return a.b(imageView);
    }

    public static void setImageTintList(@kya ImageView imageView, @l1b ColorStateList colorStateList) {
        a.c(imageView, colorStateList);
    }

    public static void setImageTintMode(@kya ImageView imageView, @l1b PorterDuff.Mode mode) {
        a.d(imageView, mode);
    }
}
