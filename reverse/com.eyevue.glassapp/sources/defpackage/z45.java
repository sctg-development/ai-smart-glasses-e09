package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS})
@qz3(message = "This annotation has been replaced by `@RequiresOptIn`", replaceWith = @bkd(expression = "RequiresOptIn", imports = {"androidx.annotation.RequiresOptIn"}))
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface z45 {

    public enum a {
        WARNING,
        ERROR
    }

    a level() default a.ERROR;
}
