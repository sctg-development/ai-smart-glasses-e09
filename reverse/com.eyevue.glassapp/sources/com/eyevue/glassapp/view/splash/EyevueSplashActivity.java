package com.eyevue.glassapp.view.splash;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.f;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.eyevue.common.R;
import com.eyevue.glassapp.view.MainActivity;
import com.eyevue.glassapp.view.auth.EyevueLoginActivity;
import com.watchfun.base.BaseActivity;
import defpackage.ig3;
import defpackage.kxd;
import defpackage.kxf;
import defpackage.l1b;
import defpackage.nh8;
import defpackage.ou6;
import defpackage.puc;
import defpackage.q74;
import defpackage.st2;
import defpackage.sw;
import defpackage.u69;
import defpackage.va;
import defpackage.wed;
import defpackage.xld;
import defpackage.ygf;
import defpackage.zn0;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueSplashActivity extends BaseActivity<va> implements u69.n {
    public wed a;
    public boolean b;
    public boolean c;
    public boolean d;

    public class a implements xld<GifDrawable> {

        /* JADX INFO: renamed from: com.eyevue.glassapp.view.splash.EyevueSplashActivity$a$a, reason: collision with other inner class name */
        public class C0239a extends sw.a {
            public C0239a() {
            }

            @Override // sw.a
            public void onAnimationEnd(Drawable drawable) {
                super.onAnimationEnd(drawable);
                EyevueSplashActivity.this.c = true;
                if (EyevueSplashActivity.this.d) {
                    EyevueSplashActivity.this.toLoginActivity();
                }
                if (EyevueSplashActivity.this.b) {
                    EyevueSplashActivity.this.toMainActivity();
                }
                f.e("GIF", "播放完成");
            }
        }

        public a() {
        }

        @Override // defpackage.xld
        public boolean onLoadFailed(@l1b ou6 e, Object model, kxf<GifDrawable> target, boolean isFirstResource) {
            return false;
        }

        @Override // defpackage.xld
        public boolean onResourceReady(GifDrawable resource, Object model, kxf<GifDrawable> target, ig3 dataSource, boolean isFirstResource) {
            resource.setLoopCount(1);
            resource.start();
            resource.registerAnimationCallback(new C0239a());
            return false;
        }
    }

    public class b implements puc.f {
        public b() {
        }

        @Override // puc.f
        public void onAgree() {
            kxd.getInstance().putBoolean("KEY_DEVICE_PRIVACY_POLICY", true);
            String string = kxd.getInstance().getString("KEY_UID");
            if (TextUtils.isEmpty(string)) {
                string = UUID.randomUUID().toString();
            }
            kxd.getInstance().putString("KEY_UID", string);
            EyevueSplashActivity.this.a.requestData();
            ygf.initStatistics(EyevueSplashActivity.this);
            EyevueSplashActivity.this.updateView();
        }

        @Override // puc.f
        public void onDisagree() {
            EyevueSplashActivity.this.finish();
        }
    }

    private void showDialog() {
        new puc(this, new b()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toLoginActivity() {
        this.d = true;
        if (this.c) {
            kxd.getInstance().putBoolean("SP_KEY_SUPPORT_AI", true);
            kxd.getInstance().putString("SP_KEY_CLASSIC_ADDRESS", "");
            kxd.getInstance().putString("SP_KEY_CLASSIC_NAME", "");
            Intent intent = new Intent(this, (Class<?>) EyevueLoginActivity.class);
            intent.putExtra(st2.a, 1);
            startActivity(intent);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toMainActivity() {
        this.b = true;
        if (this.c) {
            kxd.getInstance().putBoolean("SP_KEY_SUPPORT_AI", true);
            kxd.getInstance().putString("SP_KEY_CLASSIC_ADDRESS", "");
            kxd.getInstance().putString("SP_KEY_CLASSIC_NAME", "");
            startActivity(new Intent(this, (Class<?>) MainActivity.class));
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView() {
        if (!kxd.getInstance().getBoolean("KEY_DEVICE_PRIVACY_POLICY", false)) {
            showDialog();
            return;
        }
        boolean z = kxd.getInstance().getBoolean("SP_KEY_LOGIN_SKIP", false);
        String string = kxd.getInstance().getString("KEY_TOKEN");
        if (z) {
            toMainActivity();
        } else if (TextUtils.isEmpty(string)) {
            toLoginActivity();
        } else {
            toMainActivity();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.splash)).diskCacheStrategy(q74.d).listener(new a()).into(((va) this.binding).b);
        this.a = new wed(this);
        updateView();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public va getViewBinding() {
        return va.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        zn0.setNavBarVisibility((Activity) this, false);
        nh8.setLanguage(this);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // u69.n, u69.j
    public void onGetDataFail() {
    }

    @Override // u69.n
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
        kxd.getInstance().putBoolean("SP_KEY_REGISTER_TOURIST", true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }
}
