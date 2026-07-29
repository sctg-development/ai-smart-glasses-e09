package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.eyevue.common.widget.NoScrollViewPager;
import com.eyevue.common.widget.bottomnav.BottomBarItem;
import com.eyevue.common.widget.bottomnav.BottomBarLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ob implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final LinearLayout F;

    @kya
    public final LinearLayout H;

    @kya
    public final LinearLayout L;

    @kya
    public final LinearLayout M;

    @kya
    public final LinearLayout N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final BottomBarItem X;

    @kya
    public final BottomBarItem Y;

    @kya
    public final NoScrollViewPager Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final BottomBarItem b;

    @kya
    public final BottomBarLayout c;

    @kya
    public final BottomBarItem d;

    @kya
    public final LinearLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final LinearLayout m;

    private ob(@kya RelativeLayout rootView, @kya BottomBarItem aiTab, @kya BottomBarLayout bottomBar, @kya BottomBarItem homeTab, @kya LinearLayout layout, @kya LinearLayout layoutAiEdit, @kya LinearLayout layoutEdit, @kya LinearLayout llAiCancel, @kya LinearLayout llAiDelete, @kya LinearLayout llAiSelectedAll, @kya LinearLayout llDelete, @kya LinearLayout llDownload, @kya LinearLayout llSelectedAll, @kya RelativeLayout mainLayout, @kya BottomBarItem minetab, @kya BottomBarItem photoTab, @kya NoScrollViewPager vpContent) {
        this.a = rootView;
        this.b = aiTab;
        this.c = bottomBar;
        this.d = homeTab;
        this.e = layout;
        this.f = layoutAiEdit;
        this.m = layoutEdit;
        this.C = llAiCancel;
        this.F = llAiDelete;
        this.H = llAiSelectedAll;
        this.L = llDelete;
        this.M = llDownload;
        this.N = llSelectedAll;
        this.Q = mainLayout;
        this.X = minetab;
        this.Y = photoTab;
        this.Z = vpContent;
    }

    @kya
    public static ob bind(@kya View rootView) {
        int i = R.id.ai_tab;
        BottomBarItem bottomBarItem = (BottomBarItem) sfh.findChildViewById(rootView, i);
        if (bottomBarItem != null) {
            i = R.id.bottom_bar;
            BottomBarLayout bottomBarLayout = (BottomBarLayout) sfh.findChildViewById(rootView, i);
            if (bottomBarLayout != null) {
                i = R.id.home_tab;
                BottomBarItem bottomBarItem2 = (BottomBarItem) sfh.findChildViewById(rootView, i);
                if (bottomBarItem2 != null) {
                    i = R.id.layout;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.layout_ai_edit;
                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.layout_edit;
                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout3 != null) {
                                i = R.id.ll_ai_cancel;
                                LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout4 != null) {
                                    i = R.id.ll_ai_delete;
                                    LinearLayout linearLayout5 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout5 != null) {
                                        i = R.id.ll_ai_selected_all;
                                        LinearLayout linearLayout6 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout6 != null) {
                                            i = R.id.ll_delete;
                                            LinearLayout linearLayout7 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout7 != null) {
                                                i = R.id.ll_download;
                                                LinearLayout linearLayout8 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                if (linearLayout8 != null) {
                                                    i = R.id.ll_selected_all;
                                                    LinearLayout linearLayout9 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                    if (linearLayout9 != null) {
                                                        RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                                        i = R.id.minetab;
                                                        BottomBarItem bottomBarItem3 = (BottomBarItem) sfh.findChildViewById(rootView, i);
                                                        if (bottomBarItem3 != null) {
                                                            i = R.id.photo_tab;
                                                            BottomBarItem bottomBarItem4 = (BottomBarItem) sfh.findChildViewById(rootView, i);
                                                            if (bottomBarItem4 != null) {
                                                                i = R.id.vp_content;
                                                                NoScrollViewPager noScrollViewPager = (NoScrollViewPager) sfh.findChildViewById(rootView, i);
                                                                if (noScrollViewPager != null) {
                                                                    return new ob(relativeLayout, bottomBarItem, bottomBarLayout, bottomBarItem2, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, relativeLayout, bottomBarItem3, bottomBarItem4, noScrollViewPager);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static ob inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ob inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_main, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
