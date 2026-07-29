package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
@vug(applicableTo = String.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface si9 {

    public static class a implements yug<si9> {
        @Override // defpackage.yug
        public grh forConstantValue(si9 si9Var, Object obj) {
            return Pattern.compile(si9Var.value(), si9Var.flags()).matcher((String) obj).matches() ? grh.ALWAYS : grh.NEVER;
        }
    }

    int flags() default 0;

    @jed
    String value();
}
