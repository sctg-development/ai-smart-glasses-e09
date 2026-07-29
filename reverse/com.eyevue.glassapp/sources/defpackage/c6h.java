package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.METHOD})
@oxf(allowedTargets = {oz.FUNCTION})
@smd(16)
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface c6h {
    Class<?> entity() default Object.class;
}
