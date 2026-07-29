package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@upc(qualifier = ssc.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface and {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @upc(qualifier = ssc.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        and[] value();
    }

    String[] value();
}
