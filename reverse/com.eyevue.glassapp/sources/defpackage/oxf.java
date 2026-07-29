package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS})
@tna
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface oxf {
    oz[] allowedTargets();
}
