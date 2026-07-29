package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR})
@oxf(allowedTargets = {oz.CLASS, oz.PROPERTY, oz.FIELD, oz.CONSTRUCTOR, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.TYPEALIAS})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface nxe {
    String version();
}
