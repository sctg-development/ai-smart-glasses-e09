package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.eyevue.glassapp.view.guidance.GuideCommonFragment;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class gih extends si6 {
    public final List<fvf> l;

    public gih(@kya FragmentActivity fragmentActivity, List<fvf> tabNameModes) {
        super(fragmentActivity);
        this.l = tabNameModes;
    }

    @Override // defpackage.si6
    @kya
    public Fragment createFragment(int position) {
        return GuideCommonFragment.newInstance(this.l.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.l.size();
    }
}
