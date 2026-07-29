package defpackage;

import android.view.ViewStructure;

/* JADX INFO: loaded from: classes3.dex */
public class xih {
    public final Object a;

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static void a(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        @la4
        public static void b(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        @la4
        public static void c(ViewStructure viewStructure, int i, int i2, int i3, int i4, int i5, int i6) {
            viewStructure.setDimens(i, i2, i3, i4, i5, i6);
        }

        @la4
        public static void d(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }
    }

    private xih(@kya ViewStructure viewStructure) {
        this.a = viewStructure;
    }

    @kya
    @smd(23)
    public static xih toViewStructureCompat(@kya ViewStructure viewStructure) {
        return new xih(viewStructure);
    }

    public void setClassName(@kya String str) {
        a.a((ViewStructure) this.a, str);
    }

    public void setContentDescription(@kya CharSequence charSequence) {
        a.b((ViewStructure) this.a, charSequence);
    }

    public void setDimens(int i, int i2, int i3, int i4, int i5, int i6) {
        a.c((ViewStructure) this.a, i, i2, i3, i4, i5, i6);
    }

    public void setText(@kya CharSequence charSequence) {
        a.d((ViewStructure) this.a, charSequence);
    }

    @kya
    @smd(23)
    public ViewStructure toViewStructure() {
        return (ViewStructure) this.a;
    }
}
