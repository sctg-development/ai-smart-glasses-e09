package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR})
@oxf(allowedTargets = {oz.FUNCTION, oz.FIELD, oz.CONSTRUCTOR})
@Retention(RetentionPolicy.RUNTIME)
public @interface ckd {
    String expression();

    String[] imports() default {};
}
