package com.watchfun.transcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.transcommon.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qfh;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogPermissionExplanationBinding implements qfh {

    @kya
    public final TextView dialogAllowTextRightTv;

    @kya
    public final LinearLayout dialogClearTextContainerLayout;

    @kya
    public final LinearLayout dialogClearTextEditLayout;

    @kya
    public final View dialogClearTextHorizontalDivide;

    @kya
    public final LinearLayout dialogClearTextMainLayout;

    @kya
    public final TextView dialogClearTextTipTv;

    @kya
    public final TextView dialogClearTextTitleTv;

    @kya
    public final View dialogClearTextVerticalDivide;

    @kya
    public final TextView dialogRefuseTextLeftTv;

    @kya
    public final LinearLayout dialogTextBottomLayout;

    @kya
    private final LinearLayout rootView;

    private DialogPermissionExplanationBinding(@kya LinearLayout linearLayout, @kya TextView textView, @kya LinearLayout linearLayout2, @kya LinearLayout linearLayout3, @kya View view, @kya LinearLayout linearLayout4, @kya TextView textView2, @kya TextView textView3, @kya View view2, @kya TextView textView4, @kya LinearLayout linearLayout5) {
        this.rootView = linearLayout;
        this.dialogAllowTextRightTv = textView;
        this.dialogClearTextContainerLayout = linearLayout2;
        this.dialogClearTextEditLayout = linearLayout3;
        this.dialogClearTextHorizontalDivide = view;
        this.dialogClearTextMainLayout = linearLayout4;
        this.dialogClearTextTipTv = textView2;
        this.dialogClearTextTitleTv = textView3;
        this.dialogClearTextVerticalDivide = view2;
        this.dialogRefuseTextLeftTv = textView4;
        this.dialogTextBottomLayout = linearLayout5;
    }

    @kya
    public static DialogPermissionExplanationBinding bind(@kya View view) {
        View viewFindViewById;
        View viewFindViewById2;
        int i = R.id.dialog_allow_text_right_tv;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.dialog_clear_text_container_layout;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = R.id.dialog_clear_text_edit_layout;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null && (viewFindViewById = view.findViewById((i = R.id.dialog_clear_text_horizontal_divide))) != null) {
                    i = R.id.dialog_clear_text_main_layout;
                    LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                    if (linearLayout3 != null) {
                        i = R.id.dialog_clear_text_tip_tv;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = R.id.dialog_clear_text_title_tv;
                            TextView textView3 = (TextView) view.findViewById(i);
                            if (textView3 != null && (viewFindViewById2 = view.findViewById((i = R.id.dialog_clear_text_vertical_divide))) != null) {
                                i = R.id.dialog_refuse_text_left_tv;
                                TextView textView4 = (TextView) view.findViewById(i);
                                if (textView4 != null) {
                                    i = R.id.dialog_text_bottom_layout;
                                    LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                                    if (linearLayout4 != null) {
                                        return new DialogPermissionExplanationBinding((LinearLayout) view, textView, linearLayout, linearLayout2, viewFindViewById, linearLayout3, textView2, textView3, viewFindViewById2, textView4, linearLayout4);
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
    public static DialogPermissionExplanationBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static DialogPermissionExplanationBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_permission_explanation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
