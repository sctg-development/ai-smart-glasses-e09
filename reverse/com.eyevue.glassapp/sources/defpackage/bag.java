package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface bag {
    Class<? extends Throwable>[] exceptionClasses();
}
