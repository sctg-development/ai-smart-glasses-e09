package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@fqf({qg8.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface rg8 {
    @e68
    String[] offset() default {};

    @e68
    String[] value();
}
