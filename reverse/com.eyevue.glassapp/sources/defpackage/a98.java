package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({})
@j65
@oxf(allowedTargets = {oz.PROPERTY})
@vhe
@Retention(RetentionPolicy.RUNTIME)
public @interface a98 {

    public /* synthetic */ class a implements a98 {
        public final /* synthetic */ String[] w0;

        public a(@dza String[] strArr) {
            t08.checkNotNullParameter(strArr, "names");
            this.w0 = strArr;
        }

        @Override // defpackage.a98
        public final /* synthetic */ String[] names() {
            return this.w0;
        }
    }

    String[] names();
}
