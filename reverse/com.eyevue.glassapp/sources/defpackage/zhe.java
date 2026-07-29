package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.TYPE_USE})
@oxf(allowedTargets = {oz.PROPERTY, oz.CLASS, oz.TYPE})
@tna
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface zhe {
    Class<? extends tc8<?>> with() default tc8.class;
}
