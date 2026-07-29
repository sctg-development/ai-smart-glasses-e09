package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.FIELD})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface ow1 {
    int api() default -1;

    String codename() default "";

    int extension() default 0;

    int lambda() default -1;

    int parameter() default -1;
}
