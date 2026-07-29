package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS})
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface bkf {
    boolean open() default false;

    String[] value() default {};
}
