package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@aoc(qualifier = jya.class)
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface su4 {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @aoc(qualifier = jya.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @to7
    public @interface a {
        su4[] value();
    }

    String[] value();
}
