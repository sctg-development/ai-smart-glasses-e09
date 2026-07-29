package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.watchfun.voicenotes.R;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class wd implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final FrameLayout c;

    @kya
    public final ImageView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final SwipeRecyclerView f;

    @kya
    public final RelativeLayout m;

    private wd(@kya RelativeLayout relativeLayout, @kya LinearLayout linearLayout, @kya FrameLayout frameLayout, @kya ImageView imageView, @kya RelativeLayout relativeLayout2, @kya SwipeRecyclerView swipeRecyclerView, @kya RelativeLayout relativeLayout3) {
        this.a = relativeLayout;
        this.b = linearLayout;
        this.c = frameLayout;
        this.d = imageView;
        this.e = relativeLayout2;
        this.f = swipeRecyclerView;
        this.m = relativeLayout3;
    }

    @kya
    public static wd bind(@kya View view) {
        int i = R.id.empty_view;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R.id.fr_back;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R.id.img_voice_note;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R.id.iv_record;
                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                    if (relativeLayout != null) {
                        i = R.id.recyclerView;
                        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(i);
                        if (swipeRecyclerView != null) {
                            i = R.id.rl_title;
                            RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(i);
                            if (relativeLayout2 != null) {
                                return new wd((RelativeLayout) view, linearLayout, frameLayout, imageView, relativeLayout, swipeRecyclerView, relativeLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static wd inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static wd inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_voice_notes_v1, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
