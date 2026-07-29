package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.TYPE})
@oxf(allowedTargets = {oz.CLASS})
@smd(16)
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface ml6 {
    Class<?> contentEntity() default Object.class;

    String languageId() default "";

    nl6.a matchInfo() default nl6.a.FTS4;

    String[] notIndexed() default {};

    nl6.b order() default nl6.b.ASC;

    int[] prefix() default {};

    String tokenizer() default "simple";

    String[] tokenizerArgs() default {};
}
