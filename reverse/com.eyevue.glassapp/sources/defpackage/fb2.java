package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@oxf(allowedTargets = {oz.FIELD, oz.FUNCTION})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface fb2 {

    @dza
    public static final b a = b.a;

    @dza
    public static final String b = "[field-name]";
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;

    @smd(21)
    public static final int l = 5;

    @smd(21)
    public static final int m = 6;

    @dza
    public static final String n = "[value-unspecified]";

    @smd(21)
    @Retention(RetentionPolicy.CLASS)
    @aqd(mz.BINARY)
    public @interface a {
    }

    public static final class b {
        public static final /* synthetic */ b a = new b();

        @dza
        public static final String b = "[field-name]";
        public static final int c = 1;
        public static final int d = 2;
        public static final int e = 3;
        public static final int f = 4;
        public static final int g = 5;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
        public static final int k = 4;

        @smd(21)
        public static final int l = 5;

        @smd(21)
        public static final int m = 6;

        @dza
        public static final String n = "[value-unspecified]";

        private b() {
        }
    }

    @Retention(RetentionPolicy.CLASS)
    @aqd(mz.BINARY)
    public @interface c {
    }

    @a
    int collate() default 1;

    String defaultValue() default "[value-unspecified]";

    boolean index() default false;

    String name() default "[field-name]";

    @c
    int typeAffinity() default 1;
}
