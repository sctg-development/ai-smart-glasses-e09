package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface xmd {

    public enum a {
        WARNING,
        ERROR
    }

    a level() default a.ERROR;
}
