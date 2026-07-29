package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.CLASS, oz.FUNCTION, oz.PROPERTY, oz.ANNOTATION_CLASS, oz.CONSTRUCTOR, oz.PROPERTY_SETTER, oz.PROPERTY_GETTER, oz.TYPEALIAS})
@tna
@Documented
@Retention(RetentionPolicy.RUNTIME)
@nxe(version = "1.4")
public @interface tz3 {
    String errorSince() default "";

    String hiddenSince() default "";

    String warningSince() default "";
}
