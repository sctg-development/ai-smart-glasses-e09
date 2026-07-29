package defpackage;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@oxf(allowedTargets = {oz.CLASS, oz.PROPERTY, oz.CONSTRUCTOR, oz.FUNCTION, oz.TYPEALIAS})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface noh {
    Class<? extends Annotation>[] markerClass();
}
