package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({})
@oxf(allowedTargets = {})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface la8 {
    String entityColumn() default "";

    String parentColumn() default "";

    Class<?> value();
}
