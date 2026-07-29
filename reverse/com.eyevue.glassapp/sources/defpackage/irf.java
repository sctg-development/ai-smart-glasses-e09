package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.CLASS, oz.ANNOTATION_CLASS, oz.TYPE_PARAMETER, oz.PROPERTY, oz.FIELD, oz.LOCAL_VARIABLE, oz.VALUE_PARAMETER, oz.CONSTRUCTOR, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.TYPE, oz.EXPRESSION, oz.FILE, oz.TYPEALIAS})
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface irf {
    String[] names();
}
