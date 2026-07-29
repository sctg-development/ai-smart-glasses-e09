package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@oxf(allowedTargets = {oz.FIELD, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface k07 {
    String value();
}
