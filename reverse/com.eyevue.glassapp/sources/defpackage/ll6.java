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
public @interface ll6 {
    String tokenizer() default "simple";

    String[] tokenizerArgs() default {};
}
