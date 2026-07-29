package com.watchfun.transcommon.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.a;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.utils.DialogWindowUtils;
import defpackage.kya;
import defpackage.nrf;
import defpackage.q74;

/* JADX INFO: loaded from: classes6.dex */
public class PhoneEarModelShowTipDialog extends Dialog {
    private Context mContext;
    private final int mProjectType;
    private final int mType;

    public interface OnDialogClickListener {
        void onCancel(boolean z);
    }

    public PhoneEarModelShowTipDialog(@kya Context context, int i, int i2, OnDialogClickListener onDialogClickListener) {
        super(context, R.style.custom_dialog);
        this.mContext = context;
        this.mProjectType = i;
        this.mType = i2;
        initView(context, onDialogClickListener);
    }

    @nrf({"StringFormatInvalid"})
    private void initView(Context context, final OnDialogClickListener onDialogClickListener) {
        setContentView(R.layout.phone_ear_show_tip);
        setCanceledOnTouchOutside(false);
        if (context == null) {
            return;
        }
        ImageView imageView = (ImageView) findViewById(R.id.img_trans_view);
        TextView textView = (TextView) findViewById(R.id.text_tip);
        int i = this.mType;
        if (i == 1) {
            if (this.mProjectType == 2) {
                a.with(context).asGif().load(Integer.valueOf(R.drawable.ic_trans_glasses_dialog)).diskCacheStrategy(q74.d).into(imageView);
                textView.setText(R.string.ai_tarns_glasses_empty);
            } else {
                a.with(context).asGif().load(Integer.valueOf(R.drawable.ic_trans_ear_model)).diskCacheStrategy(q74.d).into(imageView);
                textView.setText(R.string.ai_tarns_empty);
            }
        } else if (i == 2) {
            a.with(context).asGif().load(Integer.valueOf(R.drawable.ic_trans_phone_model)).diskCacheStrategy(q74.d).into(imageView);
            textView.setText(R.string.ai_tarns_phone_empty);
        } else if (i == 3) {
            a.with(context).asGif().load(Integer.valueOf(R.drawable.free_talk_image)).diskCacheStrategy(q74.d).into(imageView);
            textView.setText(R.string.ai_tarns_freely_empty);
        } else {
            a.with(context).asGif().load(Integer.valueOf(R.drawable.ic_trans_two_ear_model)).diskCacheStrategy(q74.d).into(imageView);
            textView.setText(R.string.ai_tarns_two_ear_empty);
        }
        CheckBox checkBox = (CheckBox) findViewById(R.id.show_checkbox);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.img_cancel);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: tbc
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.lambda$initView$0(onDialogClickListener, compoundButton, z);
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhoneEarModelShowTipDialog.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(OnDialogClickListener onDialogClickListener, CompoundButton compoundButton, boolean z) {
        dismiss();
        if (onDialogClickListener != null) {
            onDialogClickListener.onCancel(z);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DialogWindowUtils.makeBottomDialogImmersive(this, 17);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @kya KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 4) {
            return false;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
