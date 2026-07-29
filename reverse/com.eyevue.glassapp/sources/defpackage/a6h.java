package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@eyf({jvg.EXPLICIT_LOWER_BOUND, jvg.EXPLICIT_UPPER_BOUND})
@fqf({qg8.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface a6h {
    int value();
}
