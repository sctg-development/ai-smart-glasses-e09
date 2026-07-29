package com.eyevue.glassapp.view.photo;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.viewpager2.widget.ViewPager2;
import com.eyevue.glassapp.EyevueApplication;
import com.watchfun.base.BaseActivity;
import defpackage.c1a;
import defpackage.e0b;
import defpackage.nof;
import defpackage.oy8;
import defpackage.pa;
import defpackage.plh;
import defpackage.xgb;
import defpackage.zn0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class EyevuePreviewActivity extends BaseActivity<pa> {
    public static final String e = "file_position";
    public static final String f = "file_list";
    public int a;
    public com.eyevue.glassapp.view.photo.a b;
    public ArrayList<String> c;
    public final nof<c1a> d = new nof() { // from class: cc5
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$0((c1a) obj);
        }
    };

    public class a extends ViewPager2.OnPageChangeCallback {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            super.onPageScrollStateChanged(state);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            super.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            EyevuePreviewActivity.this.setDeleteListener(position);
        }
    }

    public class b implements xgb<Object> {
        public b() {
        }

        @Override // defpackage.xgb
        public void onChanged(Object o) {
            Pair pair = (Pair) o;
            if (((String) pair.first).isEmpty()) {
                return;
            }
            Log.e("xtest", "PreviewActivity读到图片地址更新，旧地址：" + ((String) pair.first) + ",新地址：" + ((String) pair.second));
            for (int i = 0; i < EyevuePreviewActivity.this.c.size(); i++) {
                if (((String) EyevuePreviewActivity.this.c.get(i)).contains(((String) pair.first).replace(plh.b, ""))) {
                    EyevuePreviewActivity.this.c.set(i, (String) pair.second);
                    EyevuePreviewActivity.this.b.notifyItemChanged(i);
                }
            }
        }
    }

    public class c implements xgb<Object> {

        public class a implements Runnable {
            public final /* synthetic */ Object a;

            public a(final Object val$o) {
                this.a = val$o;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((pa) ((BaseActivity) EyevuePreviewActivity.this).binding).b.setUserInputEnabled(((Boolean) this.a).booleanValue());
            }
        }

        public c() {
        }

        @Override // defpackage.xgb
        public void onChanged(Object o) {
            EyevuePreviewActivity.this.runOnUiThread(new a(o));
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ int a;

        public d(final int val$position) {
            this.a = val$position;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0(int i) {
            Log.e("xtestdelete", "执行删除逻辑，下标：" + i);
            EyevuePreviewActivity.this.c.remove(i);
            EyevuePreviewActivity.this.b.setNewList(EyevuePreviewActivity.this.c);
            if (i < EyevuePreviewActivity.this.b.getItemCount()) {
                ((pa) ((BaseActivity) EyevuePreviewActivity.this).binding).b.setCurrentItem(i, true);
                EyevuePreviewActivity.this.setDeleteListener(i);
            } else if (EyevuePreviewActivity.this.b.getItemCount() > 0) {
                int i2 = i == 0 ? 0 : i - 1;
                ((pa) ((BaseActivity) EyevuePreviewActivity.this).binding).b.setCurrentItem(i2, true);
                EyevuePreviewActivity.this.setDeleteListener(i2);
            }
            if (EyevuePreviewActivity.this.c.isEmpty()) {
                EyevuePreviewActivity.this.finish();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseMediaFragment baseMediaFragment = (BaseMediaFragment) EyevuePreviewActivity.this.b.getFragmentAt(this.a);
            if (baseMediaFragment != null) {
                baseMediaFragment.setCurrentPosition(this.a);
                baseMediaFragment.setOnDeleteListener(new BaseMediaFragment.e() { // from class: dc5
                    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment.e
                    public final void onDelete(int i) {
                        this.a.lambda$run$0(i);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(c1a c1aVar) {
        if (TextUtils.isEmpty(c1aVar.a) || TextUtils.isEmpty(c1aVar.b)) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= this.c.size()) {
                i = -1;
                break;
            }
            String str = this.c.get(i);
            if (str != null && str.contains(c1aVar.a)) {
                this.c.set(i, c1aVar.b);
                z = true;
                break;
            }
            i++;
        }
        if (!z || i < 0 || this.b == null) {
            return;
        }
        this.c.set(i, c1aVar.b);
        this.b.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeleteListener(int position) {
        ((pa) this.binding).b.post(new d(position));
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        getWindow().addFlags(128);
        this.a = getIntent().getIntExtra(e, 0);
        this.c = EyevueApplication.getEyevueApplication().getMediaUris();
        this.b = new com.eyevue.glassapp.view.photo.a(this, this.c);
        e0b.defaultCenter().subscribeStrongly(c1a.class, this.d);
        ((pa) this.binding).b.setAdapter(this.b);
        ((pa) this.binding).b.setOffscreenPageLimit(2);
        ((pa) this.binding).b.setCurrentItem(this.a, false);
        setDeleteListener(this.a);
        ((pa) this.binding).b.setUserInputEnabled(true);
        ((pa) this.binding).b.registerOnPageChangeCallback(new a());
        oy8.get("PHOTO_REFRESH").observe(this, new b());
        oy8.get("ImageSlideEnable").observe(this, new c());
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public pa getViewBinding() {
        return pa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(128);
        e0b.defaultCenter().unsubscribe(c1a.class, this.d);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false, -16777216);
        zn0.setStatusBarLightMode((Activity) this, false);
    }
}
