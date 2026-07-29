package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@nx7
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface sk2 {
    String scheme();
}
