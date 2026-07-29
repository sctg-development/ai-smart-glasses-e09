package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@upc(qualifier = wm1.class)
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface tmd {

    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @upc(qualifier = wm1.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        tmd[] value();
    }

    @i2d("value")
    String[] methods();

    String[] value();
}
