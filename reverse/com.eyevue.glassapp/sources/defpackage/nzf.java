package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface nzf {

    public static class a extends Throwable {
        private static final long serialVersionUID = 1;

        private a() {
        }
    }

    Class<? extends Throwable> expected() default a.class;

    long timeout() default 0;
}
