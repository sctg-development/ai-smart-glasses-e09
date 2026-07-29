package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD, ElementType.ANNOTATION_TYPE})
@tna
@Retention(RetentionPolicy.CLASS)
@oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.FUNCTION})
@tjd
@Documented
@Repeatable(a.class)
@aqd(mz.BINARY)
public @interface btc {

    @Target({ElementType.METHOD, ElementType.ANNOTATION_TYPE})
    @oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.FUNCTION})
    @ujd
    @Retention(RetentionPolicy.CLASS)
    @aqd(mz.BINARY)
    public @interface a {
        btc[] value();
    }

    int apiLevel() default -1;

    long backgroundColor() default 0;

    String device() default "";

    float fontScale() default 1.0f;

    String group() default "";

    int heightDp() default -1;

    String locale() default "";

    String name() default "";

    boolean showBackground() default false;

    boolean showSystemUi() default false;

    int uiMode() default 0;

    int wallpaper() default -1;

    int widthDp() default -1;
}
