package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class qb implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final TabLayout b;

    @kya
    public final ToolBar c;

    @kya
    public final ViewPager2 d;

    private qb(@kya LinearLayout rootView, @kya TabLayout tabLayout, @kya ToolBar titleBar, @kya ViewPager2 viewPager) {
        this.a = rootView;
        this.b = tabLayout;
        this.c = titleBar;
        this.d = viewPager;
    }

    @kya
    public static qb bind(@kya View rootView) {
        int i = R.id.tab_layout;
        TabLayout tabLayout = (TabLayout) sfh.findChildViewById(rootView, i);
        if (tabLayout != null) {
            i = R.id.title_bar;
            ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
            if (toolBar != null) {
                i = R.id.viewPager;
                ViewPager2 viewPager2 = (ViewPager2) sfh.findChildViewById(rootView, i);
                if (viewPager2 != null) {
                    return new qb((LinearLayout) rootView, tabLayout, toolBar, viewPager2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static qb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static qb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_new_student_guide, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
