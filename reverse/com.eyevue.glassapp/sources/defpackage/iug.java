package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@oxf(allowedTargets = {oz.FUNCTION, oz.VALUE_PARAMETER, oz.FIELD, oz.CLASS})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface iug {
    pf1 builtInTypeConverters() default @pf1;

    Class<?>[] value() default {};
}
