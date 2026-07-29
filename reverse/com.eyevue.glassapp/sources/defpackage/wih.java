package defpackage;

import android.os.Bundle;
import android.view.ViewStructure;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class wih {
    public final Object a;

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        @la4
        public static void b(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        @la4
        public static void c(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        @la4
        public static void d(ViewStructure viewStructure, int i, int i2, int i3, int i4, int i5, int i6) {
            viewStructure.setDimens(i, i2, i3, i4, i5, i6);
        }

        public static void e(ViewStructure viewStructure, int i, String str, String str2, String str3) {
            viewStructure.setId(i, str, str2, str3);
        }

        @la4
        public static void f(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        @la4
        public static void g(ViewStructure viewStructure, float f, int i, int i2, int i3) {
            viewStructure.setTextStyle(f, i, i2, i3);
        }
    }

    private wih(@kya ViewStructure viewStructure) {
        this.a = viewStructure;
    }

    @kya
    @smd(23)
    public static wih toViewStructureCompat(@kya ViewStructure viewStructure) {
        return new wih(viewStructure);
    }

    @l1b
    public Bundle getExtras() {
        return a.a((ViewStructure) this.a);
    }

    public void setClassName(@kya String str) {
        a.b((ViewStructure) this.a, str);
    }

    public void setContentDescription(@kya CharSequence charSequence) {
        a.c((ViewStructure) this.a, charSequence);
    }

    public void setDimens(int i, int i2, int i3, int i4, int i5, int i6) {
        a.d((ViewStructure) this.a, i, i2, i3, i4, i5, i6);
    }

    public void setId(int i, @l1b String str, @l1b String str2, @l1b String str3) {
        a.e((ViewStructure) this.a, i, str, str2, str3);
    }

    public void setText(@kya CharSequence charSequence) {
        a.f((ViewStructure) this.a, charSequence);
    }

    public void setTextStyle(float f, int i, int i2, int i3) {
        a.g((ViewStructure) this.a, f, i, i2, i3);
    }

    @kya
    @smd(23)
    public ViewStructure toViewStructure() {
        return (ViewStructure) this.a;
    }
}
