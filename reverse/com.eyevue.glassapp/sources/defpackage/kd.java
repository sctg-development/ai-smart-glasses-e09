package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class kd implements qfh {

    @kya
    public final RecyclerView C;

    @kya
    public final RelativeLayout F;

    @kya
    public final SeekBar H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final RelativeLayout a;

    @kya
    public final ConstraintLayout b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final View f;

    @kya
    public final RelativeLayout m;

    private kd(@kya RelativeLayout rootView, @kya ConstraintLayout clRecordInfo, @kya ImageView frBack, @kya ImageView ivPlaying, @kya ImageView ivRecordShare, @kya View line, @kya RelativeLayout musicPlayerLayout, @kya RecyclerView rcRecordDetail, @kya RelativeLayout rlTitle, @kya SeekBar seekbar, @kya TextView tvPlayEndTime, @kya TextView tvPlayStartTime, @kya TextView tvRecordingDate, @kya TextView tvRecordingName, @kya TextView tvRecordingTime) {
        this.a = rootView;
        this.b = clRecordInfo;
        this.c = frBack;
        this.d = ivPlaying;
        this.e = ivRecordShare;
        this.f = line;
        this.m = musicPlayerLayout;
        this.C = rcRecordDetail;
        this.F = rlTitle;
        this.H = seekbar;
        this.L = tvPlayEndTime;
        this.M = tvPlayStartTime;
        this.N = tvRecordingDate;
        this.Q = tvRecordingName;
        this.X = tvRecordingTime;
    }

    @kya
    public static kd bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.cl_record_info;
        ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.fr_back;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.iv_playing;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.iv_record_share;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.line))) != null) {
                        i = R.id.music_player_layout;
                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                        if (relativeLayout != null) {
                            i = R.id.rc_record_detail;
                            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.rl_title;
                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                if (relativeLayout2 != null) {
                                    i = R.id.seekbar;
                                    SeekBar seekBar = (SeekBar) sfh.findChildViewById(rootView, i);
                                    if (seekBar != null) {
                                        i = R.id.tv_play_end_time;
                                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tv_play_start_time;
                                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvRecordingDate;
                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tvRecordingName;
                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tvRecordingTime;
                                                        TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            return new kd((RelativeLayout) rootView, constraintLayout, imageView, imageView2, imageView3, viewFindChildViewById, relativeLayout, recyclerView, relativeLayout2, seekBar, textView, textView2, textView3, textView4, textView5);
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
    public static kd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static kd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_trans_machine_record_detail, parent, false);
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
