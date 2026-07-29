package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.eyevue.glassapp.R;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class i44 implements qfh {

    @kya
    public final ViewPager2 C;

    @kya
    public final FrameLayout a;

    @kya
    public final Button b;

    @kya
    public final Button c;

    @kya
    public final ImageView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final TabLayout f;

    @kya
    public final RelativeLayout m;

    private i44(@kya FrameLayout rootView, @kya Button btnKnow, @kya Button btnNext, @kya ImageView imgLine, @kya RelativeLayout ivClose, @kya TabLayout tabLayout, @kya RelativeLayout titleLayout, @kya ViewPager2 viewPager) {
        this.a = rootView;
        this.b = btnKnow;
        this.c = btnNext;
        this.d = imgLine;
        this.e = ivClose;
        this.f = tabLayout;
        this.m = titleLayout;
        this.C = viewPager;
    }

    @kya
    public static i44 bind(@kya View rootView) {
        int i = R.id.btn_know;
        Button button = (Button) sfh.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.btn_next;
            Button button2 = (Button) sfh.findChildViewById(rootView, i);
            if (button2 != null) {
                i = R.id.img_line;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_close;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.tab_layout;
                        TabLayout tabLayout = (TabLayout) sfh.findChildViewById(rootView, i);
                        if (tabLayout != null) {
                            i = R.id.title_layout;
                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout2 != null) {
                                i = R.id.viewPager;
                                ViewPager2 viewPager2 = (ViewPager2) sfh.findChildViewById(rootView, i);
                                if (viewPager2 != null) {
                                    return new i44((FrameLayout) rootView, button, button2, imageView, relativeLayout, tabLayout, relativeLayout2, viewPager2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static i44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static i44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_new_student_guide, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
