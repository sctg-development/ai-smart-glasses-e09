package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.TYPE_PARAMETER, ElementType.TYPE_USE})
@oxf(allowedTargets = {oz.FILE, oz.CLASS, oz.FUNCTION, oz.PROPERTY_GETTER, oz.TYPE, oz.TYPE_PARAMETER})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface ll2 {
    String applier();
}
