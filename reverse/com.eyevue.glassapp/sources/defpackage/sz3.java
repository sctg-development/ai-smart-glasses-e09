package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.ANNOTATION_CLASS, oz.CLASS, oz.CONSTRUCTOR})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface sz3 {
    int api();

    String message() default "";
}
