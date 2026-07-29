package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@ms3
@up3({jvg.EXCEPTION_PARAMETER, jvg.UPPER_BOUND})
@fqf({xna.class})
@Retention(RetentionPolicy.RUNTIME)
public @interface vna {
    String[] value() default {};
}
