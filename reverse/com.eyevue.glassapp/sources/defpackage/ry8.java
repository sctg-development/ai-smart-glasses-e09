package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@oxf(allowedTargets = {oz.FUNCTION})
@pl2
@Retention(RetentionPolicy.RUNTIME)
@aqd(mz.RUNTIME)
public @interface ry8 {
    String key();

    int offset();
}
