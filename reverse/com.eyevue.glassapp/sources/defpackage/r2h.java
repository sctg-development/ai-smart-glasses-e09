package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@up3({jvg.LOCAL_VARIABLE, jvg.RESOURCE_VARIABLE})
@fqf({})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface r2h {
    Class<?> value() default Object.class;
}
