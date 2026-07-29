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
public final class qi6 implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final RelativeLayout F;

    @kya
    public final LinearLayout H;

    @kya
    public final LinearLayout L;

    @kya
    public final LinearLayout M;

    @kya
    public final RecyclerView N;

    @kya
    public final ImageView Q;

    @kya
    public final RelativeLayout X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final ImageView m;

    private qi6(@kya RelativeLayout rootView, @kya TextView btnImport, @kya TextView btnTypeAll, @kya TextView btnTypeAudio, @kya TextView btnTypeImg, @kya TextView btnTypeVideo, @kya ImageView cancelButton, @kya ImageView editButton, @kya RelativeLayout layoutImport, @kya LinearLayout layoutType, @kya LinearLayout llAlbumTop, @kya LinearLayout llEmpty, @kya RecyclerView recyclerView, @kya ImageView redpoint, @kya RelativeLayout rlTitle, @kya TextView tvNum, @kya TextView tvRetry) {
        this.a = rootView;
        this.b = btnImport;
        this.c = btnTypeAll;
        this.d = btnTypeAudio;
        this.e = btnTypeImg;
        this.f = btnTypeVideo;
        this.m = cancelButton;
        this.C = editButton;
        this.F = layoutImport;
        this.H = layoutType;
        this.L = llAlbumTop;
        this.M = llEmpty;
        this.N = recyclerView;
        this.Q = redpoint;
        this.X = rlTitle;
        this.Y = tvNum;
        this.Z = tvRetry;
    }

    @kya
    public static qi6 bind(@kya View rootView) {
        int i = R.id.btn_import;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_type_all;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.btn_type_audio;
                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.btn_type_img;
                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.btn_type_video;
                        TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.cancelButton;
                            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.editButton;
                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.layout_import;
                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                    if (relativeLayout != null) {
                                        i = R.id.layout_type;
                                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.ll_album_top;
                                            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.ll_empty;
                                                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.recyclerView;
                                                    RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                    if (recyclerView != null) {
                                                        i = R.id.redpoint;
                                                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                                        if (imageView3 != null) {
                                                            i = R.id.rl_title;
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                            if (relativeLayout2 != null) {
                                                                i = R.id.tv_num;
                                                                TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_retry;
                                                                    TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView7 != null) {
                                                                        return new qi6((RelativeLayout) rootView, textView, textView2, textView3, textView4, textView5, imageView, imageView2, relativeLayout, linearLayout, linearLayout2, linearLayout3, recyclerView, imageView3, relativeLayout2, textView6, textView7);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static qi6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static qi6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_photo_list, parent, false);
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
