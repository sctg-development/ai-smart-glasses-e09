package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class zc3 {

    @m92
    @l1b
    public final Integer a;

    @m92
    @l1b
    public final Integer b;

    @m92
    @l1b
    public final Integer c;

    @m92
    @l1b
    public final Integer d;

    public static final class a {

        @m92
        @l1b
        public Integer a;

        @m92
        @l1b
        public Integer b;

        @m92
        @l1b
        public Integer c;

        @m92
        @l1b
        public Integer d;

        @kya
        public zc3 build() {
            return new zc3(this.a, this.b, this.c, this.d);
        }

        @kya
        public a setNavigationBarColor(@m92 int i) {
            this.c = Integer.valueOf(i | (-16777216));
            return this;
        }

        @kya
        public a setNavigationBarDividerColor(@m92 int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        @kya
        public a setSecondaryToolbarColor(@m92 int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @kya
        public a setToolbarColor(@m92 int i) {
            this.a = Integer.valueOf(i | (-16777216));
            return this;
        }
    }

    public zc3(@m92 @l1b Integer num, @m92 @l1b Integer num2, @m92 @l1b Integer num3, @m92 @l1b Integer num4) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = num4;
    }

    @kya
    public static zc3 a(@l1b Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        return new zc3((Integer) bundle.get(cd3.k), (Integer) bundle.get(cd3.s), (Integer) bundle.get(cd3.M), (Integer) bundle.get(cd3.N));
    }

    @kya
    public Bundle b() {
        Bundle bundle = new Bundle();
        Integer num = this.a;
        if (num != null) {
            bundle.putInt(cd3.k, num.intValue());
        }
        Integer num2 = this.b;
        if (num2 != null) {
            bundle.putInt(cd3.s, num2.intValue());
        }
        Integer num3 = this.c;
        if (num3 != null) {
            bundle.putInt(cd3.M, num3.intValue());
        }
        Integer num4 = this.d;
        if (num4 != null) {
            bundle.putInt(cd3.N, num4.intValue());
        }
        return bundle;
    }

    @kya
    public zc3 c(@kya zc3 zc3Var) {
        Integer num = this.a;
        if (num == null) {
            num = zc3Var.a;
        }
        Integer num2 = this.b;
        if (num2 == null) {
            num2 = zc3Var.b;
        }
        Integer num3 = this.c;
        if (num3 == null) {
            num3 = zc3Var.c;
        }
        Integer num4 = this.d;
        if (num4 == null) {
            num4 = zc3Var.d;
        }
        return new zc3(num, num2, num3, num4);
    }
}
