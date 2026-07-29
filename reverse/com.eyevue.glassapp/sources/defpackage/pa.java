package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class pa implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final ViewPager2 b;

    private pa(@kya ConstraintLayout rootView, @kya ViewPager2 viewPager) {
        this.a = rootView;
        this.b = viewPager;
    }

    @kya
    public static pa bind(@kya View rootView) {
        int i = R.id.view_pager;
        ViewPager2 viewPager2 = (ViewPager2) sfh.findChildViewById(rootView, i);
        if (viewPager2 != null) {
            return new pa((ConstraintLayout) rootView, viewPager2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static pa inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static pa inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_preview, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
