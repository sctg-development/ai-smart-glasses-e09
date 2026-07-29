package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nBeginGetCustomCredentialOption.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeginGetCustomCredentialOption.kt\nandroidx/credentials/provider/BeginGetCustomCredentialOption\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
public class ey0 extends mw0 {

    @dza
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final ey0 createFrom$credentials_release(@dza Bundle bundle, @dza String str, @dza String str2) {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(str, "id");
            t08.checkNotNullParameter(str2, "type");
            return new ey0(str, str2, bundle);
        }

        @lb8
        @dza
        public final ey0 createFromEntrySlice$credentials_release(@dza Bundle bundle, @dza String str, @dza String str2) {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(str, "id");
            t08.checkNotNullParameter(str2, "type");
            return new ey0(str, str2, bundle);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey0(@dza String str, @dza String str2, @dza Bundle bundle) {
        super(str, str2, bundle);
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "type");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("id should not be empty");
        }
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
    }
}
