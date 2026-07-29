package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@oxf(allowedTargets = {oz.FUNCTION, oz.CONSTRUCTOR})
@m55
@Retention(RetentionPolicy.RUNTIME)
public @interface jk3 {
    String[] signature();

    String targetName();
}
