package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class fy0 extends mw0 {

    @dza
    public static final a f = new a(null);

    @dza
    public final Set<String> e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @mkh
        public final fy0 createForTest(@dza Bundle bundle, @dza String str) {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(str, "id");
            return createFrom$credentials_release(bundle, str);
        }

        @dza
        public final fy0 createFrom$credentials_release(@dza Bundle bundle, @dza String str) {
            Set setEmptySet;
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(str, "id");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(ls6.k);
            if (stringArrayList == null || (setEmptySet = d92.toSet(stringArrayList)) == null) {
                setEmptySet = vne.emptySet();
            }
            return new fy0(setEmptySet, bundle, str);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(@dza Set<String> set, @dza Bundle bundle, @dza String str) {
        super(str, p1c.g, bundle);
        t08.checkNotNullParameter(set, "allowedUserIds");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        t08.checkNotNullParameter(str, "id");
        this.e = set;
    }

    @lb8
    @dza
    @mkh
    public static final fy0 createForTest(@dza Bundle bundle, @dza String str) {
        return f.createForTest(bundle, str);
    }

    @dza
    public final Set<String> getAllowedUserIds() {
        return this.e;
    }
}
