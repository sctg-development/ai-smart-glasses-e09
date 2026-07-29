package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface usg {
    public static final String a = "androidx.browser.trusted.displaymode.KEY_ID";

    public static class a implements usg {
        public static final int b = 0;

        @Override // defpackage.usg
        @kya
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(usg.a, 0);
            return bundle;
        }
    }

    public static class b implements usg {
        public static final int d = 1;
        public static final String e = "androidx.browser.trusted.displaymode.KEY_STICKY";
        public static final String f = "androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE";
        public final boolean b;
        public final int c;

        public b(boolean z, int i) {
            this.b = z;
            this.c = i;
        }

        @kya
        public static usg fromBundle(@kya Bundle bundle) {
            return new b(bundle.getBoolean(e), bundle.getInt(f));
        }

        public boolean isSticky() {
            return this.b;
        }

        public int layoutInDisplayCutoutMode() {
            return this.c;
        }

        @Override // defpackage.usg
        @kya
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(usg.a, 1);
            bundle.putBoolean(e, this.b);
            bundle.putInt(f, this.c);
            return bundle;
        }
    }

    @kya
    static usg fromBundle(@kya Bundle bundle) {
        return bundle.getInt(a) != 1 ? new a() : b.fromBundle(bundle);
    }

    @kya
    Bundle toBundle();
}
