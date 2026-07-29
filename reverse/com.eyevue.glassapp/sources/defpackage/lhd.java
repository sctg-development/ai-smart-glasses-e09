package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.TYPE})
@oxf(allowedTargets = {oz.CLASS})
@Repeatable(a.class)
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface lhd {

    @Target({ElementType.TYPE})
    @oxf(allowedTargets = {oz.CLASS})
    @Retention(RetentionPolicy.CLASS)
    @aqd(mz.BINARY)
    public @interface a {
        lhd[] value();
    }

    String fromTableName();

    String toTableName();
}
