package defpackage;

import android.view.View;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public final class lf {
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public final View a;
    public final int b;

    @l1b
    public final String c;

    public static final class a {
        public final View a;
        public final int b;

        @l1b
        public String c;

        public a(View view, int i) {
            this.a = view;
            this.b = i;
        }

        public lf build() {
            return new lf(this.a, this.b, this.c);
        }

        @vn1
        public a setDetailedReason(@l1b String str) {
            this.c = str;
            return this;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @f4h
    @Deprecated
    public lf(View view, int i) {
        this(view, i, null);
    }

    @f4h
    @Deprecated
    public lf(View view, int i, @l1b String str) {
        this.a = view;
        this.b = i;
        this.c = str;
    }
}
