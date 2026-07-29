package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.METHOD})
@oxf(allowedTargets = {oz.CLASS, oz.FUNCTION, oz.PROPERTY, oz.TYPE})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface nb8 {
    boolean suppress() default true;
}
