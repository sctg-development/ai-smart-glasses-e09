package defpackage;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE})
@oxf(allowedTargets = {oz.CLASS, oz.PROPERTY, oz.LOCAL_VARIABLE, oz.VALUE_PARAMETER, oz.CONSTRUCTOR, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.FILE, oz.TYPEALIAS})
@qz3(message = "This annotation has been replaced by `@OptIn`", replaceWith = @bkd(expression = "OptIn", imports = {"androidx.annotation.OptIn"}))
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface y6h {
    Class<? extends Annotation>[] markerClass();
}
