package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@oxf(allowedTargets = {oz.CLASS, oz.FUNCTION, oz.PROPERTY, oz.CONSTRUCTOR, oz.TYPEALIAS})
@tjd
@Repeatable(a.class)
@nxe(version = "1.2")
@aqd(mz.SOURCE)
public @interface lmd {

    @Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
    @oxf(allowedTargets = {oz.CLASS, oz.FUNCTION, oz.PROPERTY, oz.CONSTRUCTOR, oz.TYPEALIAS})
    @ujd
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface a {
        lmd[] value();
    }

    int errorCode() default -1;

    uz3 level() default uz3.ERROR;

    String message() default "";

    String version();

    mmd versionKind() default mmd.LANGUAGE_VERSION;
}
