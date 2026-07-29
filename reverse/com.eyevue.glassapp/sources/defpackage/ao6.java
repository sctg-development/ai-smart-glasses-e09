package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE})
@pl2
@Retention(RetentionPolicy.RUNTIME)
@oxf(allowedTargets = {oz.CLASS})
@tjd
@Repeatable(a.class)
@aqd(mz.RUNTIME)
public @interface ao6 {

    @Target({ElementType.TYPE})
    @oxf(allowedTargets = {oz.CLASS})
    @ujd
    @Retention(RetentionPolicy.RUNTIME)
    @aqd(mz.RUNTIME)
    public @interface a {
        ao6[] value();
    }

    int endOffset();

    int key();

    int startOffset();
}
