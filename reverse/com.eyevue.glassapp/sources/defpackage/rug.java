package defpackage;

import defpackage.d0c;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE})
@oxf(allowedTargets = {oz.CLASS, oz.PROPERTY})
@tjd
@Repeatable(a.class)
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface rug<T, P extends d0c<? super T>> {

    @Target({ElementType.TYPE})
    @oxf(allowedTargets = {oz.CLASS, oz.PROPERTY})
    @ujd
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface a {
        rug[] value();
    }
}
