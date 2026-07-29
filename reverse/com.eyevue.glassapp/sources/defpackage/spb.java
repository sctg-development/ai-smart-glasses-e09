package defpackage;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE})
@oxf(allowedTargets = {oz.CLASS, oz.PROPERTY, oz.LOCAL_VARIABLE, oz.VALUE_PARAMETER, oz.CONSTRUCTOR, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.EXPRESSION, oz.FILE, oz.TYPEALIAS})
@Retention(RetentionPolicy.SOURCE)
@nxe(version = "1.3")
@aqd(mz.SOURCE)
public @interface spb {
    Class<? extends Annotation>[] markerClass();
}
