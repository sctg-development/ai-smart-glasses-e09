package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@bq2(qualifier = rg8.class)
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface ou4 {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @bq2(qualifier = rg8.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @to7
    public @interface a {
        ou4[] value();
    }

    String[] expression();

    @e68
    @i2d(svg.c.R)
    String[] offset() default {};

    boolean result();

    @e68
    @i2d("value")
    String[] targetValue();
}
