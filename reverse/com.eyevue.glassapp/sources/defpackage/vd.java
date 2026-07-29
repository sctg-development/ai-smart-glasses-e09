package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class vd implements qfh {

    @kya
    public final RelativeLayout C;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final LinearLayout c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final RelativeLayout f;

    @kya
    public final RecyclerView m;

    private vd(@kya RelativeLayout rootView, @kya TextView btnPhoneVoice, @kya LinearLayout emptyView, @kya ImageView frBack, @kya ImageView imgVoiceNote, @kya RelativeLayout ivRecord, @kya RecyclerView recyclerView, @kya RelativeLayout rlTitle) {
        this.a = rootView;
        this.b = btnPhoneVoice;
        this.c = emptyView;
        this.d = frBack;
        this.e = imgVoiceNote;
        this.f = ivRecord;
        this.m = recyclerView;
        this.C = rlTitle;
    }

    @kya
    public static vd bind(@kya View rootView) {
        int i = R.id.btn_phone_voice;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.empty_view;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.fr_back;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.img_voice_note;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.iv_record;
                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                        if (relativeLayout != null) {
                            i = R.id.recyclerView;
                            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.rl_title;
                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                if (relativeLayout2 != null) {
                                    return new vd((RelativeLayout) rootView, textView, linearLayout, imageView, imageView2, relativeLayout, recyclerView, relativeLayout2);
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
    public static vd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static vd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_voice_notes, parent, false);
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
