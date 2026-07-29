package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE})
@eyf({jvg.RECEIVER, jvg.PARAMETER, jvg.RETURN})
@fqf({m07.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface g07 {
    int value() default -1;
}
