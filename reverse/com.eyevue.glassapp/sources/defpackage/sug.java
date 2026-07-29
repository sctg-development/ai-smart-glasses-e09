package defpackage;

import defpackage.e0c;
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
public @interface sug<T, P extends e0c<? super T>> {

    @Target({ElementType.TYPE})
    @oxf(allowedTargets = {oz.CLASS, oz.PROPERTY})
    @ujd
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface a {
        sug[] value();
    }
}
