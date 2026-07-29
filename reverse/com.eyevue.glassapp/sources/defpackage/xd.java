package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.eyevue.glassapp.R;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class xd implements qfh {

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

    private xd(@kya RelativeLayout rootView, @kya LinearLayout emptyView, @kya FrameLayout frBack, @kya ImageView imgVoiceNote, @kya RelativeLayout ivRecord, @kya SwipeRecyclerView recyclerView, @kya RelativeLayout rlTitle) {
        this.a = rootView;
        this.b = emptyView;
        this.c = frBack;
        this.d = imgVoiceNote;
        this.e = ivRecord;
        this.f = recyclerView;
        this.m = rlTitle;
    }

    @kya
    public static xd bind(@kya View rootView) {
        int i = R.id.empty_view;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.fr_back;
            FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.img_voice_note;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_record;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.recyclerView;
                        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) sfh.findChildViewById(rootView, i);
                        if (swipeRecyclerView != null) {
                            i = R.id.rl_title;
                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout2 != null) {
                                return new xd((RelativeLayout) rootView, linearLayout, frameLayout, imageView, relativeLayout, swipeRecyclerView, relativeLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static xd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static xd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_voice_notes_v1, parent, false);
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
