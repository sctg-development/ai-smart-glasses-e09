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
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class l9 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final ImageView F;

    @kya
    public final RelativeLayout H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final View N;

    @kya
    public final View Q;

    @kya
    public final RelativeLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final EditText c;

    @kya
    public final TextView d;

    @kya
    public final LinearLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final ImageView m;

    private l9(@kya RelativeLayout rootView, @kya RecyclerView aiRc, @kya EditText btnEt, @kya TextView btnRecordSend, @kya LinearLayout buttomView, @kya LinearLayout contentRoot, @kya ImageView icRecordSend, @kya TextView icSend, @kya ImageView ivBackBtn, @kya RelativeLayout titleLayout, @kya TextView tvEmpty, @kya TextView tvTitle, @kya View viewLine, @kya View viewLines) {
        this.a = rootView;
        this.b = aiRc;
        this.c = btnEt;
        this.d = btnRecordSend;
        this.e = buttomView;
        this.f = contentRoot;
        this.m = icRecordSend;
        this.C = icSend;
        this.F = ivBackBtn;
        this.H = titleLayout;
        this.L = tvEmpty;
        this.M = tvTitle;
        this.N = viewLine;
        this.Q = viewLines;
    }

    @kya
    public static l9 bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.ai_rc;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.btn_et;
            EditText editText = (EditText) sfh.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.btn_record_send;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.buttom_view;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.content_root;
                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.ic_record_send;
                            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.ic_send;
                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.iv_back_btn;
                                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView2 != null) {
                                        i = R.id.title_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                        if (relativeLayout != null) {
                                            i = R.id.tv_empty;
                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tv_title;
                                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView4 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.view_lines))) != null) {
                                                    return new l9((RelativeLayout) rootView, recyclerView, editText, textView, linearLayout, linearLayout2, imageView, textView2, imageView2, relativeLayout, textView3, textView4, viewFindChildViewById, viewFindChildViewById2);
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
    public static l9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static l9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_chat_ai, parent, false);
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
