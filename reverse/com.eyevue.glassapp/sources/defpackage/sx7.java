package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.METHOD})
@ymd(level = ymd.a.ERROR, message = "This is an internal kotlinx.coroutines API that should not be used from outside of kotlinx.coroutines. No compatibility guarantees are provided. It is recommended to report your use-case of internal API to kotlinx.coroutines issue tracker, so stable API could be provided instead")
@tna
@Retention(RetentionPolicy.CLASS)
@oxf(allowedTargets = {oz.CLASS, oz.FUNCTION, oz.TYPEALIAS, oz.PROPERTY})
@Documented
@aqd(mz.BINARY)
public @interface sx7 {
}
