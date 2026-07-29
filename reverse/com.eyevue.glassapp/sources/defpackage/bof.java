package defpackage;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE})
@oxf(allowedTargets = {oz.CLASS})
@noh(markerClass = {m65.class})
@Retention(RetentionPolicy.CLASS)
@nxe(version = "2.1")
@aqd(mz.BINARY)
public @interface bof {
    Class<? extends Annotation>[] markerClass();
}
