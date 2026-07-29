package defpackage;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD})
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface xu4 {

    @Target({ElementType.METHOD})
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @to7
    public @interface a {
        xu4[] value();
    }

    String[] expression();

    Class<? extends Annotation> qualifier();

    boolean result();
}
