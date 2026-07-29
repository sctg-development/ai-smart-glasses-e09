package defpackage;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.METHOD, ElementType.PACKAGE, ElementType.TYPE})
@oxf(allowedTargets = {oz.CLASS, oz.PROPERTY, oz.LOCAL_VARIABLE, oz.VALUE_PARAMETER, oz.CONSTRUCTOR, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.FILE, oz.TYPEALIAS})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface tpb {
    Class<? extends Annotation>[] markerClass();
}
