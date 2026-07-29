package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@fqf({m07.class})
@Retention(RetentionPolicy.RUNTIME)
@ms3
@up3(typeKinds = {lug.BOOLEAN, lug.BYTE, lug.CHAR, lug.DOUBLE, lug.FLOAT, lug.INT, lug.LONG, lug.SHORT}, types = {String.class, Void.class}, value = {jvg.EXCEPTION_PARAMETER, jvg.UPPER_BOUND})
@z5h(typeKinds = {lug.BOOLEAN, lug.BYTE, lug.CHAR, lug.DOUBLE, lug.FLOAT, lug.INT, lug.LONG, lug.SHORT}, types = {String.class})
@Documented
public @interface j07 {
    @e68
    String[] value() default {};
}
