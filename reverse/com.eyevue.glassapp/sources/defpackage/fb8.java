package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD})
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.FILE})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface fb8 {
    String name();
}
