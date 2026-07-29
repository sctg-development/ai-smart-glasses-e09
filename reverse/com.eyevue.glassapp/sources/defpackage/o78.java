package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE})
@so7
@j65
@oxf(allowedTargets = {oz.CLASS})
@Retention(RetentionPolicy.RUNTIME)
public @interface o78 {

    public /* synthetic */ class a implements o78 {
        public final /* synthetic */ String w0;

        public a(@dza String str) {
            t08.checkNotNullParameter(str, "discriminator");
            this.w0 = str;
        }

        @Override // defpackage.o78
        public final /* synthetic */ String discriminator() {
            return this.w0;
        }
    }

    String discriminator();
}
