package com.eyevue.glassapp.view.batterypermissions;

import android.content.Intent;
import android.view.View;
import com.eyevue.common.R;
import com.watchfun.base.BaseActivity;
import defpackage.z9;

/* JADX INFO: loaded from: classes4.dex */
public class EyevuePhoneListActivity extends BaseActivity<z9> {

    public class a implements View.OnClickListener {
        public final /* synthetic */ String a;

        public a(final String val$languageCode) {
            this.a = val$languageCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intent intent = new Intent(EyevuePhoneListActivity.this, (Class<?>) EyevuePhoneDetailActivity.class);
            intent.putExtra(EyevuePhoneDetailActivity.a, R.string.string_huawei);
            if (this.a.contains("zh")) {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_huawei);
            } else {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_huawei_en);
            }
            EyevuePhoneListActivity.this.startActivity(intent);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ String a;

        public b(final String val$languageCode) {
            this.a = val$languageCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intent intent = new Intent(EyevuePhoneListActivity.this, (Class<?>) EyevuePhoneDetailActivity.class);
            intent.putExtra(EyevuePhoneDetailActivity.a, R.string.string_xiaomi);
            if (this.a.contains("zh")) {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_xiaomi);
            } else {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_xiaomi_en);
            }
            EyevuePhoneListActivity.this.startActivity(intent);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ String a;

        public c(final String val$languageCode) {
            this.a = val$languageCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intent intent = new Intent(EyevuePhoneListActivity.this, (Class<?>) EyevuePhoneDetailActivity.class);
            intent.putExtra(EyevuePhoneDetailActivity.a, R.string.string_oppo_realme_oneplus);
            if (this.a.contains("zh")) {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_oppo);
            } else {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_oppo_en);
            }
            EyevuePhoneListActivity.this.startActivity(intent);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ String a;

        public d(final String val$languageCode) {
            this.a = val$languageCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intent intent = new Intent(EyevuePhoneListActivity.this, (Class<?>) EyevuePhoneDetailActivity.class);
            intent.putExtra(EyevuePhoneDetailActivity.a, R.string.string_vivo_iqoo);
            if (this.a.contains("zh")) {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_vivo);
            } else {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_vivo_en);
            }
            EyevuePhoneListActivity.this.startActivity(intent);
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ String a;

        public e(final String val$languageCode) {
            this.a = val$languageCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intent intent = new Intent(EyevuePhoneListActivity.this, (Class<?>) EyevuePhoneDetailActivity.class);
            intent.putExtra(EyevuePhoneDetailActivity.a, R.string.string_samsung);
            if (this.a.contains("zh")) {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_samsung);
            } else {
                intent.putExtra(EyevuePhoneDetailActivity.b, R.drawable.img_samsung_en);
            }
            EyevuePhoneListActivity.this.startActivity(intent);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public z9 getViewBinding() {
        return z9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        String string = getResources().getConfiguration().locale.toString();
        ((z9) this.binding).b.setTitle(getString(R.string.string_allow_background_tip));
        ((z9) this.binding).b.hideBottomLine();
        ((z9) this.binding).c.setOnClickListener(new a(string));
        ((z9) this.binding).m.setOnClickListener(new b(string));
        ((z9) this.binding).d.setOnClickListener(new c(string));
        ((z9) this.binding).f.setOnClickListener(new d(string));
        ((z9) this.binding).e.setOnClickListener(new e(string));
    }
}
