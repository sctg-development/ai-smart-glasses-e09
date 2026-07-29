package defpackage;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class dc0 {
    public static final dc0 h = new e().build();
    public static final String i = x8h.intToStringMaxRadix(0);
    public static final String j = x8h.intToStringMaxRadix(1);
    public static final String k = x8h.intToStringMaxRadix(2);
    public static final String l = x8h.intToStringMaxRadix(3);
    public static final String m = x8h.intToStringMaxRadix(4);
    public static final String n = x8h.intToStringMaxRadix(5);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    @f4h
    public final boolean f;

    @l1b
    public d g;

    @smd(29)
    public static final class b {
        private b() {
        }

        @nrf({"WrongConstant"})
        public static void setAllowedCapturePolicy(AudioAttributes.Builder builder, int i) {
            builder.setAllowedCapturePolicy(i);
        }
    }

    @smd(32)
    public static final class c {
        private c() {
        }

        public static void setIsContentSpatialized(AudioAttributes.Builder builder, boolean z) {
            builder.setIsContentSpatialized(z);
        }

        @nrf({"WrongConstant"})
        public static void setSpatializationBehavior(AudioAttributes.Builder builder, int i) {
            builder.setSpatializationBehavior(i);
        }
    }

    public static final class d {
        public final AudioAttributes a;

        private d(dc0 dc0Var) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(dc0Var.a).setFlags(dc0Var.b).setUsage(dc0Var.c);
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                b.setAllowedCapturePolicy(usage, dc0Var.d);
            }
            if (i >= 32) {
                c.setSpatializationBehavior(usage, dc0Var.e);
                c.setIsContentSpatialized(usage, dc0Var.f);
            }
            this.a = usage.build();
        }
    }

    public static final class e {
        public int a = 0;
        public int b = 0;
        public int c = 1;
        public int d = 1;
        public int e = 0;
        public boolean f = false;

        public dc0 build() {
            return new dc0(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @vn1
        public e setAllowedCapturePolicy(int i) {
            this.d = i;
            return this;
        }

        @vn1
        public e setContentType(int i) {
            this.a = i;
            return this;
        }

        @vn1
        public e setFlags(int i) {
            this.b = i;
            return this;
        }

        @vn1
        @f4h
        public e setIsContentSpatialized(boolean z) {
            this.f = z;
            return this;
        }

        @vn1
        public e setSpatializationBehavior(int i) {
            this.e = i;
            return this;
        }

        @vn1
        public e setUsage(int i) {
            this.c = i;
            return this;
        }
    }

    @f4h
    public static dc0 fromBundle(Bundle bundle) {
        e eVar = new e();
        String str = i;
        if (bundle.containsKey(str)) {
            eVar.setContentType(bundle.getInt(str));
        }
        String str2 = j;
        if (bundle.containsKey(str2)) {
            eVar.setFlags(bundle.getInt(str2));
        }
        String str3 = k;
        if (bundle.containsKey(str3)) {
            eVar.setUsage(bundle.getInt(str3));
        }
        String str4 = l;
        if (bundle.containsKey(str4)) {
            eVar.setAllowedCapturePolicy(bundle.getInt(str4));
        }
        String str5 = m;
        if (bundle.containsKey(str5)) {
            eVar.setSpatializationBehavior(bundle.getInt(str5));
        }
        String str6 = n;
        if (bundle.containsKey(str6)) {
            eVar.setIsContentSpatialized(bundle.getBoolean(str6));
        }
        return eVar.build();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dc0.class != obj.getClass()) {
            return false;
        }
        dc0 dc0Var = (dc0) obj;
        return this.a == dc0Var.a && this.b == dc0Var.b && this.c == dc0Var.c && this.d == dc0Var.d && this.e == dc0Var.e && this.f == dc0Var.f;
    }

    public d getAudioAttributesV21() {
        if (this.g == null) {
            this.g = new d();
        }
        return this.g;
    }

    @f4h
    public int getStreamType() {
        if ((this.b & 1) == 1) {
            return 1;
        }
        switch (this.c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public int hashCode() {
        return ((((((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + (this.f ? 1 : 0);
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(i, this.a);
        bundle.putInt(j, this.b);
        bundle.putInt(k, this.c);
        bundle.putInt(l, this.d);
        bundle.putInt(m, this.e);
        bundle.putBoolean(n, this.f);
        return bundle;
    }

    private dc0(int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = z;
    }
}
