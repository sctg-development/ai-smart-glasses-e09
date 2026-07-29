package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.CONSTRUCTOR, oz.FIELD, oz.VALUE_PARAMETER})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface zmd {

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    @oxf(allowedTargets = {oz.FIELD, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.VALUE_PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        zmd value() default @zmd;
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    @oxf(allowedTargets = {oz.FIELD, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.VALUE_PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        zmd value() default @zmd;
    }

    String[] allOf() default {};

    String[] anyOf() default {};

    boolean conditional() default false;

    String value() default "";
}
