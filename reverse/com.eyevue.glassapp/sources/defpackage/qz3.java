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
public @interface qz3 {
    uz3 level() default uz3.WARNING;

    String message();

    bkd replaceWith() default @bkd(expression = "", imports = {});
}
