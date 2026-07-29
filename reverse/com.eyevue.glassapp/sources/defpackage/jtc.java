package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@oxf(allowedTargets = {oz.FIELD, oz.FUNCTION})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface jtc {
    boolean autoGenerate() default false;
}
