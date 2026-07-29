package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.CONSTRUCTOR, oz.FIELD, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.VALUE_PARAMETER, oz.ANNOTATION_CLASS, oz.CLASS})
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface m74 {
    String message();
}
