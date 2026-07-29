package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class ls6 extends n63 {

    @dza
    public static final a j = new a(null);

    @dza
    public static final String k = "androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS";

    @dza
    public final Set<String> i;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final ls6 createFrom$credentials_release(@dza Bundle bundle, @dza Set<ComponentName> set, @dza Bundle bundle2) {
            Set setEmptySet;
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(set, "allowedProviders");
            t08.checkNotNullParameter(bundle2, "candidateQueryData");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(ls6.k);
            if (stringArrayList == null || (setEmptySet = d92.toSet(stringArrayList)) == null) {
                setEmptySet = vne.emptySet();
            }
            return new ls6(setEmptySet, bundle.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), set, bundle, bundle2, null);
        }

        @lb8
        @dza
        public final Bundle toBundle$credentials_release(@dza Set<String> set) {
            t08.checkNotNullParameter(set, "allowUserIds");
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(ls6.k, new ArrayList<>(set));
            return bundle;
        }

        private a() {
        }
    }

    @gb8
    public ls6() {
        this((Set) null, false, (Set) null, 7, (oo3) null);
    }

    @dza
    public final Set<String> getAllowedUserIds() {
        return this.i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public ls6(@dza Set<String> set) {
        this((Set) set, false, (Set) null, 6, (oo3) null);
        t08.checkNotNullParameter(set, "allowedUserIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public ls6(@dza Set<String> set, boolean z) {
        this(set, z, (Set) null, 4, (oo3) null);
        t08.checkNotNullParameter(set, "allowedUserIds");
    }

    public /* synthetic */ ls6(Set set, boolean z, Set set2, Bundle bundle, Bundle bundle2, oo3 oo3Var) {
        this((Set<String>) set, z, (Set<ComponentName>) set2, bundle, bundle2);
    }

    private ls6(Set<String> set, boolean z, Set<ComponentName> set2, Bundle bundle, Bundle bundle2) {
        super(p1c.g, bundle, bundle2, false, z, set2);
        this.i = set;
    }

    public /* synthetic */ ls6(Set set, boolean z, Set set2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? vne.emptySet() : set, (i & 2) != 0 ? false : z, (i & 4) != 0 ? vne.emptySet() : set2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @gb8
    public ls6(@dza Set<String> set, boolean z, @dza Set<ComponentName> set2) {
        t08.checkNotNullParameter(set, "allowedUserIds");
        t08.checkNotNullParameter(set2, "allowedProviders");
        a aVar = j;
        this(set, z, set2, aVar.toBundle$credentials_release(set), aVar.toBundle$credentials_release(set));
    }
}
