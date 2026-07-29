package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.eyevue.common.R;
import com.watchfun.base.BaseApplication;

/* JADX INFO: loaded from: classes4.dex */
public class doh extends Dialog {
    public ImageView a;

    public doh(@kya Context context) {
        super(context, R.style.custom_dialog);
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setGravity(17);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
        setCancelable(true);
    }

    private void initView() {
        setContentView(com.eyevue.glassapp.R.layout.dialog_waiting);
        this.a = (ImageView) findViewById(com.eyevue.glassapp.R.id.pb_waiting);
        startSyncAnim();
    }

    private void startSyncAnim() {
        if (this.a != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(BaseApplication.getInstance(), R.anim.rotate_anim);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.a.startAnimation(animationLoadAnimation);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        startSyncAnim();
    }
}
