package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes7.dex */
@xug
@ttf("RegEx")
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface jed {

    public static class a implements yug<jed> {
        @Override // defpackage.yug
        public grh forConstantValue(jed jedVar, Object obj) {
            if (!(obj instanceof String)) {
                return grh.NEVER;
            }
            try {
                Pattern.compile((String) obj);
                return grh.ALWAYS;
            } catch (PatternSyntaxException unused) {
                return grh.NEVER;
            }
        }
    }

    grh when() default grh.ALWAYS;
}
