package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD})
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface a63 {

    @Target({ElementType.METHOD})
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @to7
    public @interface a {
        a63[] value();
    }

    @e68
    String value() default "this";
}
