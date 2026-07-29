package com.eyevue.glassapp.view.qr;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.core.app.ActivityCompat;
import com.eyevue.common.R;
import com.journeyapps.barcodescanner.CaptureManager;
import com.watchfun.base.BaseActivity;
import defpackage.gk7;
import defpackage.gx2;
import defpackage.kya;
import defpackage.nrf;
import defpackage.smd;
import defpackage.sn1;
import defpackage.wb;
import defpackage.wdg;
import defpackage.y6c;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueQrCaptureActivity extends BaseActivity<wb> {
    public static final int c = 100;
    public CaptureManager a;
    public Bundle b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueQrCaptureActivity.this.finish();
        }
    }

    public class b implements sn1.a {
        public b() {
        }

        @Override // sn1.a
        public void onOk() {
            EyevueQrCaptureActivity.this.checkAndRequestCameraPermission();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndRequestCameraPermission() {
        if (gx2.checkSelfPermission(this, y6c.F) != 0) {
            ActivityCompat.requestPermissions(this, new String[]{y6c.F}, 100);
        } else {
            initCamera();
        }
    }

    private void initCamera() {
        CaptureManager captureManager = new CaptureManager(this, ((wb) this.binding).b);
        this.a = captureManager;
        captureManager.initializeFromIntent(getIntent(), this.b);
        this.a.decode();
    }

    @smd(api = 23)
    public static void setStatusBarDark(Activity activity) {
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        window.getDecorView().setSystemUiVisibility(gk7.a);
        window.setStatusBarColor(activity.getResources().getColor(R.color.transparent, null));
        window.setNavigationBarColor(activity.getResources().getColor(R.color.black, null));
        window.addFlags(Integer.MIN_VALUE);
    }

    private void showCameraPermissionDialog() {
        new sn1(this, new b()).show();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public wb getViewBinding() {
        return wb.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView(Bundle savedInstanceState) {
        super.initView(savedInstanceState);
        setStatusBarDark(this);
        this.b = savedInstanceState;
        T t = this.binding;
        if (((wb) t).b != null) {
            ((wb) t).b.getStatusView().setVisibility(8);
        }
        if (gx2.checkSelfPermission(this, y6c.F) == 0) {
            initCamera();
        } else {
            showCameraPermissionDialog();
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CaptureManager captureManager = this.a;
        if (captureManager != null) {
            captureManager.onDestroy();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return ((wb) this.binding).b.onKeyDown(keyCode, event) || super.onKeyDown(keyCode, event);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CaptureManager captureManager = this.a;
        if (captureManager != null) {
            captureManager.onPause();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @nrf({"MissingSuperCall"})
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        if (requestCode == 100) {
            if (grantResults.length <= 0 || grantResults[0] != 0) {
                wdg.showToastShort(getString(R.string.eyevue_permission_system_set));
            } else {
                initCamera();
            }
        }
        CaptureManager captureManager = this.a;
        if (captureManager != null) {
            captureManager.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setStatusBarDark(this);
        CaptureManager captureManager = this.a;
        if (captureManager != null) {
            captureManager.onResume();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        CaptureManager captureManager = this.a;
        if (captureManager != null) {
            captureManager.onSaveInstanceState(outState);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        setStatusBarDark(this);
        ((wb) this.binding).c.setOnClickListener(new a());
    }
}
