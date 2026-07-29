package defpackage;

import android.os.Bundle;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class n14 {
    public static final int e = 0;
    public static final int f = 1;
    public static final n14 g = new b(0).build();
    public static final String h = x8h.intToStringMaxRadix(0);
    public static final String i = x8h.intToStringMaxRadix(1);
    public static final String j = x8h.intToStringMaxRadix(2);
    public static final String k = x8h.intToStringMaxRadix(3);
    public final int a;

    @nu7(from = 0)
    public final int b;

    @nu7(from = 0)
    public final int c;

    @l1b
    public final String d;

    public static final class b {
        public final int a;
        public int b;
        public int c;

        @l1b
        public String d;

        public b(int i) {
            this.a = i;
        }

        public n14 build() {
            r80.checkArgument(this.b <= this.c);
            return new n14(this);
        }

        @vn1
        public b setMaxVolume(@nu7(from = 0) int i) {
            this.c = i;
            return this;
        }

        @vn1
        public b setMinVolume(@nu7(from = 0) int i) {
            this.b = i;
            return this;
        }

        @vn1
        public b setRoutingControllerId(@l1b String str) {
            r80.checkArgument(this.a != 0 || str == null);
            this.d = str;
            return this;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @f4h
    public static n14 fromBundle(Bundle bundle) {
        int i2 = bundle.getInt(h, 0);
        int i3 = bundle.getInt(i, 0);
        int i4 = bundle.getInt(j, 0);
        return new b(i2).setMinVolume(i3).setMaxVolume(i4).setRoutingControllerId(bundle.getString(k)).build();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n14)) {
            return false;
        }
        n14 n14Var = (n14) obj;
        return this.a == n14Var.a && this.b == n14Var.b && this.c == n14Var.c && Objects.equals(this.d, n14Var.d);
    }

    public int hashCode() {
        int i2 = (((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31;
        String str = this.d;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i2 = this.a;
        if (i2 != 0) {
            bundle.putInt(h, i2);
        }
        int i3 = this.b;
        if (i3 != 0) {
            bundle.putInt(i, i3);
        }
        int i4 = this.c;
        if (i4 != 0) {
            bundle.putInt(j, i4);
        }
        String str = this.d;
        if (str != null) {
            bundle.putString(k, str);
        }
        return bundle;
    }

    @f4h
    @Deprecated
    public n14(int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4) {
        this(new b(i2).setMinVolume(i3).setMaxVolume(i4));
    }

    private n14(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
    }
}
