package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.watchfun.base.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ae9 extends FragmentStatePagerAdapter {
    public List<BaseFragment> a;

    public ae9(List<BaseFragment> fragmentList, FragmentManager fm) {
        super(fm, 0);
        this.a = new ArrayList();
        if (fragmentList != null) {
            this.a = fragmentList;
        }
    }

    @Override // defpackage.lub
    public int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @kya
    public Fragment getItem(int position) {
        return this.a.get(position);
    }
}
