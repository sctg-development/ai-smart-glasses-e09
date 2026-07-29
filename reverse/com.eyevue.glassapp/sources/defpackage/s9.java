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

/* JADX INFO: loaded from: classes5.dex */
public final class s9 implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final LinearLayout F;

    @kya
    public final ImageView H;

    @kya
    public final TextView L;

    @kya
    public final LinearLayout M;

    @kya
    public final ImageView N;

    @kya
    public final ImageView Q;

    @kya
    public final ImageView X;

    @kya
    public final LinearLayout Y;

    @kya
    public final LinearLayout Z;

    @kya
    public final LinearLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final LinearLayout c;

    @kya
    public final RelativeLayout d;

    @kya
    public final EditText e;

    @kya
    public final TextView f;

    @kya
    public final LinearLayout g1;

    @kya
    public final LinearLayout h1;

    @kya
    public final RelativeLayout i1;

    @kya
    public final TextView j1;

    @kya
    public final TextView k1;

    @kya
    public final TextView l1;

    @kya
    public final TextView m;

    @kya
    public final TextView m1;

    @kya
    public final View n1;

    @kya
    public final LinearLayout o1;

    private s9(@kya LinearLayout linearLayout, @kya RecyclerView recyclerView, @kya LinearLayout linearLayout2, @kya RelativeLayout relativeLayout, @kya EditText editText, @kya TextView textView, @kya TextView textView2, @kya LinearLayout linearLayout3, @kya LinearLayout linearLayout4, @kya ImageView imageView, @kya TextView textView3, @kya LinearLayout linearLayout5, @kya ImageView imageView2, @kya ImageView imageView3, @kya ImageView imageView4, @kya LinearLayout linearLayout6, @kya LinearLayout linearLayout7, @kya LinearLayout linearLayout8, @kya LinearLayout linearLayout9, @kya RelativeLayout relativeLayout2, @kya TextView textView4, @kya TextView textView5, @kya TextView textView6, @kya TextView textView7, @kya View view, @kya LinearLayout linearLayout10) {
        this.a = linearLayout;
        this.b = recyclerView;
        this.c = linearLayout2;
        this.d = relativeLayout;
        this.e = editText;
        this.f = textView;
        this.m = textView2;
        this.C = linearLayout3;
        this.F = linearLayout4;
        this.H = imageView;
        this.L = textView3;
        this.M = linearLayout5;
        this.N = imageView2;
        this.Q = imageView3;
        this.X = imageView4;
        this.Y = linearLayout6;
        this.Z = linearLayout7;
        this.g1 = linearLayout8;
        this.h1 = linearLayout9;
        this.i1 = relativeLayout2;
        this.j1 = textView4;
        this.k1 = textView5;
        this.l1 = textView6;
        this.m1 = textView7;
        this.n1 = view;
        this.o1 = linearLayout10;
    }

    @kya
    public static s9 bind(@kya View view) {
        View viewFindViewById;
        int i = R.id.ai_rc;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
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
                                    i = R.id.ic_et_send;
                                    LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                                    if (linearLayout3 != null) {
                                        i = R.id.ic_record_send;
                                        ImageView imageView = (ImageView) view.findViewById(i);
                                        if (imageView != null) {
                                            i = R.id.ic_send;
                                            TextView textView3 = (TextView) view.findViewById(i);
                                            if (textView3 != null) {
                                                i = R.id.ic_send_view;
                                                LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                                                if (linearLayout4 != null) {
                                                    i = R.id.img_arrow;
                                                    ImageView imageView2 = (ImageView) view.findViewById(i);
                                                    if (imageView2 != null) {
                                                        i = R.id.img_voice;
                                                        ImageView imageView3 = (ImageView) view.findViewById(i);
                                                        if (imageView3 != null) {
                                                            i = R.id.iv_back;
                                                            ImageView imageView4 = (ImageView) view.findViewById(i);
                                                            if (imageView4 != null) {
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
                                                                                i = R.id.title;
                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(i);
                                                                                if (relativeLayout2 != null) {
                                                                                    i = R.id.tv_ai_model;
                                                                                    TextView textView4 = (TextView) view.findViewById(i);
                                                                                    if (textView4 != null) {
                                                                                        i = R.id.tv_empty;
                                                                                        TextView textView5 = (TextView) view.findViewById(i);
                                                                                        if (textView5 != null) {
                                                                                            i = R.id.tv_title;
                                                                                            TextView textView6 = (TextView) view.findViewById(i);
                                                                                            if (textView6 != null) {
                                                                                                i = R.id.txt_voice_value;
                                                                                                TextView textView7 = (TextView) view.findViewById(i);
                                                                                                if (textView7 != null && (viewFindViewById = view.findViewById((i = R.id.view_lines))) != null) {
                                                                                                    i = R.id.voice_view;
                                                                                                    LinearLayout linearLayout9 = (LinearLayout) view.findViewById(i);
                                                                                                    if (linearLayout9 != null) {
                                                                                                        return new s9((LinearLayout) view, recyclerView, linearLayout, relativeLayout, editText, textView, textView2, linearLayout2, linearLayout3, imageView, textView3, linearLayout4, imageView2, imageView3, imageView4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, relativeLayout2, textView4, textView5, textView6, textView7, viewFindViewById, linearLayout9);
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
    public static s9 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static s9 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_chatgpt_ai, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
