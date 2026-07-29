package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class qrc {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final rrc.b readFrom(@dza InputStream inputStream) throws IOException {
            t08.checkNotNullParameter(inputStream, "input");
            try {
                rrc.b from = rrc.b.parseFrom(inputStream);
                t08.checkNotNullExpressionValue(from, "{\n                Prefer…From(input)\n            }");
                return from;
            } catch (i18 e) {
                throw new x13("Unable to parse preferences proto.", e);
            }
        }

        private a() {
        }
    }
}
