package androidx.fragment.app;

import defpackage.l1b;
import defpackage.thh;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class FragmentManagerNonConfig {

    @l1b
    private final Map<String, FragmentManagerNonConfig> mChildNonConfigs;

    @l1b
    private final Collection<Fragment> mFragments;

    @l1b
    private final Map<String, thh> mViewModelStores;

    public FragmentManagerNonConfig(@l1b Collection<Fragment> collection, @l1b Map<String, FragmentManagerNonConfig> map, @l1b Map<String, thh> map2) {
        this.mFragments = collection;
        this.mChildNonConfigs = map;
        this.mViewModelStores = map2;
    }

    @l1b
    public Map<String, FragmentManagerNonConfig> getChildNonConfigs() {
        return this.mChildNonConfigs;
    }

    @l1b
    public Collection<Fragment> getFragments() {
        return this.mFragments;
    }

    @l1b
    public Map<String, thh> getViewModelStores() {
        return this.mViewModelStores;
    }

    public boolean isRetaining(Fragment fragment) {
        Collection<Fragment> collection = this.mFragments;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }
}
