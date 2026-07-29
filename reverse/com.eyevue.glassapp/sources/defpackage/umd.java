package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@tna
@Retention(RetentionPolicy.CLASS)
@oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.CLASS, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.CONSTRUCTOR, oz.FIELD, oz.FILE})
@tjd
@Documented
@Repeatable(a.class)
@aqd(mz.BINARY)
public @interface umd {

    @Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
    @oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.CLASS, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.CONSTRUCTOR, oz.FIELD, oz.FILE})
    @ujd
    @Retention(RetentionPolicy.CLASS)
    @aqd(mz.BINARY)
    public @interface a {
        umd[] value();
    }

    int extension();

    int version();
}
