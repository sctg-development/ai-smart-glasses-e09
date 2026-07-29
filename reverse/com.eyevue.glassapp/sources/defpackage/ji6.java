package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.aichat.R;
import com.watchfun.transcommon.widget.BottomEditView;

/* JADX INFO: loaded from: classes5.dex */
public final class ji6 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final LinearLayout F;

    @kya
    public final ImageView H;

    @kya
    public final LinearLayout L;

    @kya
    public final ImageView M;

    @kya
    public final TextView N;

    @kya
    public final LinearLayout Q;

    @kya
    public final ImageView X;

    @kya
    public final ImageView Y;

    @kya
    public final ImageView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final BottomEditView c;

    @kya
    public final LinearLayout d;

    @kya
    public final RelativeLayout e;

    @kya
    public final EditText f;

    @kya
    public final ImageView g1;

    @kya
    public final LinearLayout h1;

    @kya
    public final LinearLayout i1;

    @kya
    public final LinearLayout j1;

    @kya
    public final LinearLayout k1;

    @kya
    public final TextView l1;

    @kya
    public final TextView m;

    @kya
    public final TextView m1;

    @kya
    public final TextView n1;

    @kya
    public final TextView o1;

    @kya
    public final TextView p1;

    @kya
    public final View q1;

    @kya
    public final LinearLayout r1;

    private ji6(@kya RelativeLayout relativeLayout, @kya RecyclerView recyclerView, @kya BottomEditView bottomEditView, @kya LinearLayout linearLayout, @kya RelativeLayout relativeLayout2, @kya EditText editText, @kya TextView textView, @kya TextView textView2, @kya LinearLayout linearLayout2, @kya ImageView imageView, @kya LinearLayout linearLayout3, @kya ImageView imageView2, @kya TextView textView3, @kya LinearLayout linearLayout4, @kya ImageView imageView3, @kya ImageView imageView4, @kya ImageView imageView5, @kya ImageView imageView6, @kya LinearLayout linearLayout5, @kya LinearLayout linearLayout6, @kya LinearLayout linearLayout7, @kya LinearLayout linearLayout8, @kya TextView textView4, @kya TextView textView5, @kya TextView textView6, @kya TextView textView7, @kya TextView textView8, @kya View view, @kya LinearLayout linearLayout9) {
        this.a = relativeLayout;
        this.b = recyclerView;
        this.c = bottomEditView;
        this.d = linearLayout;
        this.e = relativeLayout2;
        this.f = editText;
        this.m = textView;
        this.C = textView2;
        this.F = linearLayout2;
        this.H = imageView;
        this.L = linearLayout3;
        this.M = imageView2;
        this.N = textView3;
        this.Q = linearLayout4;
        this.X = imageView3;
        this.Y = imageView4;
        this.Z = imageView5;
        this.g1 = imageView6;
        this.h1 = linearLayout5;
        this.i1 = linearLayout6;
        this.j1 = linearLayout7;
        this.k1 = linearLayout8;
        this.l1 = textView4;
        this.m1 = textView5;
        this.n1 = textView6;
        this.o1 = textView7;
        this.p1 = textView8;
        this.q1 = view;
        this.r1 = linearLayout9;
    }

    @kya
    public static ji6 bind(@kya View view) {
        View viewFindViewById;
        int i = R.id.ai_rc;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            i = R.id.bottomEditView;
            BottomEditView bottomEditView = (BottomEditView) view.findViewById(i);
            if (bottomEditView != null) {
                i = R.id.bottom_view;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = R.id.bottom_view_layout;
                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                    if (relativeLayout != null) {
                        i = R.id.btn_et;
                        EditText editText = (EditText) view.findViewById(i);
                        if (editText != null) {
                            i = R.id.btn_from_trans;
                            TextView textView = (TextView) view.findViewById(i);
                            if (textView != null) {
                                i = R.id.btn_record_send;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    i = R.id.content_root;
                                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                                    if (linearLayout2 != null) {
                                        i = R.id.empty_icon;
                                        ImageView imageView = (ImageView) view.findViewById(i);
                                        if (imageView != null) {
                                            i = R.id.ic_et_send;
                                            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                                            if (linearLayout3 != null) {
                                                i = R.id.ic_record_send;
                                                ImageView imageView2 = (ImageView) view.findViewById(i);
                                                if (imageView2 != null) {
                                                    i = R.id.ic_send;
                                                    TextView textView3 = (TextView) view.findViewById(i);
                                                    if (textView3 != null) {
                                                        i = R.id.ic_send_view;
                                                        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                                                        if (linearLayout4 != null) {
                                                            i = R.id.img_arrow;
                                                            ImageView imageView3 = (ImageView) view.findViewById(i);
                                                            if (imageView3 != null) {
                                                                i = R.id.img_trans_voice;
                                                                ImageView imageView4 = (ImageView) view.findViewById(i);
                                                                if (imageView4 != null) {
                                                                    i = R.id.img_voice;
                                                                    ImageView imageView5 = (ImageView) view.findViewById(i);
                                                                    if (imageView5 != null) {
                                                                        i = R.id.iv_back;
                                                                        ImageView imageView6 = (ImageView) view.findViewById(i);
                                                                        if (imageView6 != null) {
                                                                            i = R.id.ll_ai_model;
                                                                            LinearLayout linearLayout5 = (LinearLayout) view.findViewById(i);
                                                                            if (linearLayout5 != null) {
                                                                                i = R.id.ll_empty;
                                                                                LinearLayout linearLayout6 = (LinearLayout) view.findViewById(i);
                                                                                if (linearLayout6 != null) {
                                                                                    i = R.id.ll_online_search;
                                                                                    LinearLayout linearLayout7 = (LinearLayout) view.findViewById(i);
                                                                                    if (linearLayout7 != null) {
                                                                                        i = R.id.ll_record_send;
                                                                                        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(i);
                                                                                        if (linearLayout8 != null) {
                                                                                            i = R.id.tv_ai_model;
                                                                                            TextView textView4 = (TextView) view.findViewById(i);
                                                                                            if (textView4 != null) {
                                                                                                i = R.id.tv_edit;
                                                                                                TextView textView5 = (TextView) view.findViewById(i);
                                                                                                if (textView5 != null) {
                                                                                                    i = R.id.tv_empty;
                                                                                                    TextView textView6 = (TextView) view.findViewById(i);
                                                                                                    if (textView6 != null) {
                                                                                                        i = R.id.tv_title;
                                                                                                        TextView textView7 = (TextView) view.findViewById(i);
                                                                                                        if (textView7 != null) {
                                                                                                            i = R.id.txt_voice_value;
                                                                                                            TextView textView8 = (TextView) view.findViewById(i);
                                                                                                            if (textView8 != null && (viewFindViewById = view.findViewById((i = R.id.view_lines))) != null) {
                                                                                                                i = R.id.voice_view;
                                                                                                                LinearLayout linearLayout9 = (LinearLayout) view.findViewById(i);
                                                                                                                if (linearLayout9 != null) {
                                                                                                                    return new ji6((RelativeLayout) view, recyclerView, bottomEditView, linearLayout, relativeLayout, editText, textView, textView2, linearLayout2, imageView, linearLayout3, imageView2, textView3, linearLayout4, imageView3, imageView4, imageView5, imageView6, linearLayout5, linearLayout6, linearLayout7, linearLayout8, textView4, textView5, textView6, textView7, textView8, viewFindViewById, linearLayout9);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ji6 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ji6 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_chat_ai, viewGroup, false);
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
