package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@bq2(qualifier = ssc.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface vu4 {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @bq2(qualifier = ssc.class)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        vu4[] value();
    }

    String[] expression();

    boolean result();
}
