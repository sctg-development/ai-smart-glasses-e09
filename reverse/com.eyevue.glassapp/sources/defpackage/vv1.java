package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface vv1 {
    String suggest() default "";
}
