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
public final class zd implements qfh {

    @kya
    public final fk8 C;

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

    private zd(@kya RelativeLayout rootView, @kya LinearLayout emptyView, @kya FrameLayout frBack, @kya ImageView imgVoiceNote, @kya RelativeLayout ivRecord, @kya SwipeRecyclerView recyclerView, @kya RelativeLayout rlTitle, @kya fk8 viewVoiceNoteLimitTime) {
        this.a = rootView;
        this.b = emptyView;
        this.c = frBack;
        this.d = imgVoiceNote;
        this.e = ivRecord;
        this.f = recyclerView;
        this.m = rlTitle;
        this.C = viewVoiceNoteLimitTime;
    }

    @kya
    public static zd bind(@kya View rootView) {
        View viewFindChildViewById;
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
                            if (relativeLayout2 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_voice_note_limit_time))) != null) {
                                return new zd((RelativeLayout) rootView, linearLayout, frameLayout, imageView, relativeLayout, swipeRecyclerView, relativeLayout2, fk8.bind(viewFindChildViewById));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static zd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static zd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_voice_notes_v2, parent, false);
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
