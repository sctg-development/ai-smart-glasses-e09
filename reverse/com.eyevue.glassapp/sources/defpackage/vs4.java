package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({})
@j65
@oxf(allowedTargets = {oz.PROPERTY})
@tna
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface vs4 {

    @j65
    public enum a {
        ALWAYS,
        NEVER;

        public static final /* synthetic */ qv4 d = sv4.enumEntries(values());

        @dza
        public static qv4<a> getEntries() {
            return d;
        }
    }

    a mode() default a.ALWAYS;
}
