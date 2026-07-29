package defpackage;

import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class k47 {

    @ba2
    @kya
    public final int[] a;

    @l1b
    public final i47 b;

    @qb0
    public final int c;

    public static class b {

        @l1b
        public i47 b;

        @ba2
        @kya
        public int[] a = new int[0];

        @qb0
        public int c = R.attr.colorPrimary;

        @kya
        public k47 build() {
            return new k47(this);
        }

        @vn1
        @kya
        public b setColorAttributeToHarmonizeWith(@qb0 int i) {
            this.c = i;
            return this;
        }

        @vn1
        @kya
        public b setColorAttributes(@l1b i47 i47Var) {
            this.b = i47Var;
            return this;
        }

        @vn1
        @kya
        public b setColorResourceIds(@ba2 @kya int[] iArr) {
            this.a = iArr;
            return this;
        }
    }

    @kya
    public static k47 createMaterialDefaults() {
        return new b().setColorAttributes(i47.createMaterialDefaults()).build();
    }

    @qnf
    public int a(@qnf int i) {
        i47 i47Var = this.b;
        return (i47Var == null || i47Var.getThemeOverlay() == 0) ? i : this.b.getThemeOverlay();
    }

    @qb0
    public int getColorAttributeToHarmonizeWith() {
        return this.c;
    }

    @l1b
    public i47 getColorAttributes() {
        return this.b;
    }

    @ba2
    @kya
    public int[] getColorResourceIds() {
        return this.a;
    }

    private k47(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
    }
}
