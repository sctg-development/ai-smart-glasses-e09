package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@aoc(qualifier = rg8.class)
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface nu4 {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @aoc(qualifier = rg8.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @to7
    public @interface a {
        nu4[] value();
    }

    @e68
    @i2d(svg.c.R)
    String[] offset() default {};

    @e68
    @i2d("value")
    String[] targetValue();

    @e68
    String[] value();
}
