package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS})
@Retention(RetentionPolicy.CLASS)
@nxe(version = "1.3")
@aqd(mz.BINARY)
public @interface ymd {

    public enum a {
        WARNING,
        ERROR;

        public static final /* synthetic */ qv4 d = sv4.enumEntries(values());

        @dza
        public static qv4<a> getEntries() {
            return d;
        }
    }

    a level() default a.ERROR;

    String message() default "";
}
