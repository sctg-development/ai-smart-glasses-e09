package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@bq2(qualifier = ifa.class)
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface ru4 {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @bq2(qualifier = ifa.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @to7
    public @interface a {
        ru4[] value();
    }

    String[] expression();

    boolean result();

    @i2d("value")
    int targetValue() default 0;
}
