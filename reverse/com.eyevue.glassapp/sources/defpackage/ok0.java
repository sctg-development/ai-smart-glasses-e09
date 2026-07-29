package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@oxf(allowedTargets = {oz.PROPERTY_SETTER, oz.PROPERTY_GETTER})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface ok0 {
    String preferredPropertyName();
}
