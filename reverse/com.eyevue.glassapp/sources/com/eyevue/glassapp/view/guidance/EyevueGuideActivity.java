package com.eyevue.glassapp.view.guidance;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.common.bean.GuideVideoBean;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.watchfun.base.BaseActivity;
import defpackage.eb;
import defpackage.iv6;
import defpackage.ka8;
import defpackage.q59;
import defpackage.r07;
import defpackage.r24;
import defpackage.rc4;
import defpackage.y07;
import defpackage.z07;
import defpackage.zn0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueGuideActivity extends BaseActivity<eb> implements r07.a {
    public static final String X = "extra_show_welcome";
    public static final int Y = 3;
    public static final long Z = 1200;
    public static final long g1 = 400;
    public boolean C;
    public boolean F;
    public boolean H;
    public int L;
    public int M;
    public ka8 c;
    public z07 d;
    public y07 e;
    public boolean m;
    public final String a = "EyevueGuideActivity";
    public final List<GuideVideoBean> b = new ArrayList();
    public int f = -1;
    public final Handler N = new Handler(Looper.getMainLooper());
    public final Runnable Q = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((BaseActivity) EyevueGuideActivity.this).binding == null || ((eb) ((BaseActivity) EyevueGuideActivity.this).binding).M == null || ((eb) ((BaseActivity) EyevueGuideActivity.this).binding).M.getVisibility() != 0) {
                return;
            }
            EyevueGuideActivity eyevueGuideActivity = EyevueGuideActivity.this;
            eyevueGuideActivity.M = (eyevueGuideActivity.M + 1) % 4;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < EyevueGuideActivity.this.M; i++) {
                sb.append(".");
            }
            ((eb) ((BaseActivity) EyevueGuideActivity.this).binding).M.setText(sb.toString());
            EyevueGuideActivity.this.N.postDelayed(this, 400L);
        }
    }

    public class b implements ModBleResponse.OnCustomerListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCustomer$0(String str, String str2) {
            if (EyevueGuideActivity.this.isFinishing() || EyevueGuideActivity.this.isDestroyed()) {
                return;
            }
            boolean z = true;
            boolean z2 = str.contains(r24.b) || str.contains(r24.c);
            boolean z3 = str.contains(r24.d) || str.contains(r24.e);
            if (EyevueGuideActivity.this.C == z2 && EyevueGuideActivity.this.F == z3) {
                z = false;
            }
            EyevueGuideActivity.this.C = z2;
            EyevueGuideActivity.this.F = z3;
            q59.e("EyevueGuideActivity", str + ":::" + str2);
            EyevueGuideActivity.this.updateGuideCover();
            if (z && EyevueGuideActivity.this.H) {
                EyevueGuideActivity.this.useDefaultGuideData();
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnCustomerListener
        public void onCustomer(final String customer, final String project) {
            if (TextUtils.isEmpty(customer)) {
                return;
            }
            EyevueGuideActivity.this.runOnUiThread(new Runnable() { // from class: mb5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onCustomer$0(customer, project);
                }
            });
        }
    }

    public class c extends ViewPager2.OnPageChangeCallback {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            EyevueGuideActivity.this.showGuidePage(position);
        }
    }

    public class d implements ka8.c {
        public d() {
        }

        @Override // ka8.c
        public void onAgree() {
            EyevueGuideActivity.this.finish();
        }

        @Override // ka8.c
        public void onDisagree() {
        }
    }

    private void bindGuideData(List<GuideVideoBean> list) {
        if (list == null || list.isEmpty()) {
            showEmptyState("暂无操作指引", "暂未获取到指引内容");
            return;
        }
        this.b.clear();
        this.b.addAll(list);
        this.e.submitList(this.b);
        setupIndicators(this.b.size());
        if (this.m) {
            showWelcomeState();
            return;
        }
        showPagerState();
        ((eb) this.binding).m.setCurrentItem(0, false);
        showGuidePage(0);
    }

    private List<GuideVideoBean> buildDefaultGuideList() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        q59.e("EyevueGuideActivity", "使用默认指引列表");
        ArrayList arrayList = new ArrayList();
        if (this.C) {
            str = "glasses_take_photo_sun";
        } else {
            str = this.F ? "glasses_take_photo_s100" : "glasses_take_photo";
        }
        arrayList.add(createDefaultGuideBean(1, resolveRawVideoUri(str), getString(R.string.string_click_to_take_photo), getString(R.string.string_take_photo), getString(R.string.string_take_photo_tip)));
        if (this.C) {
            str2 = "glasses_take_video_sun";
        } else {
            str2 = this.F ? "glasses_take_video_s100" : "glasses_take_video";
        }
        arrayList.add(createDefaultGuideBean(2, resolveRawVideoUri(str2), getString((this.C || this.F) ? R.string.string_click_to_take_video_sun : R.string.string_click_to_take_video), getString(R.string.string_take_video), getString(R.string.string_take_video_tip)));
        if (this.C) {
            str3 = "glasses_take_audio_sun";
        } else {
            str3 = this.F ? "glasses_take_audio_s100" : "glasses_take_audio";
        }
        arrayList.add(createDefaultGuideBean(3, resolveRawVideoUri(str3), getString((this.C || this.F) ? R.string.string_click_to_take_audio_sun : R.string.string_click_to_take_audio), getString(R.string.string_record), getString(R.string.string_take_video_tip)));
        if (this.C) {
            str4 = "glasses_play_or_stop_sun";
        } else {
            str4 = this.F ? "glasses_play_or_stop_s100" : "glasses_play_or_stop";
        }
        arrayList.add(createDefaultGuideBean(4, resolveRawVideoUri(str4), getString(R.string.string_single_touch), getString(R.string.string_single_touch_music_tip), ""));
        if (this.C) {
            str5 = "glasses_sound_sun";
        } else {
            str5 = this.F ? "glasses_sound_s100" : "glasses_sound";
        }
        arrayList.add(createDefaultGuideBean(5, resolveRawVideoUri(str5), getString(R.string.string_swipe_touch), getString(R.string.string_swipe_touch_sound_tip), ""));
        return arrayList;
    }

    private GuideVideoBean createDefaultGuideBean(int sortNum, String videoUrl, String title, String remark, String tips) {
        GuideVideoBean guideVideoBean = new GuideVideoBean();
        guideVideoBean.setSortNum(sortNum);
        guideVideoBean.setVideoUrl(videoUrl);
        guideVideoBean.setTile(title);
        guideVideoBean.setRemark(remark);
        guideVideoBean.setTips(tips);
        return guideVideoBean;
    }

    private GradientDrawable createIndicatorDrawable(boolean selected) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(getColor(selected ? R.color.white : R.color.gray_999999));
        return gradientDrawable;
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    private void initCustomerFromBle() {
        ModUtils.modBleResponse().setOnCustomerListener(new b());
        ModUtils.sendViaBle().getCustomer();
    }

    private void initListener() {
        ((eb) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: hb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$0(view);
            }
        });
        ((eb) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: ib5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$1(view);
            }
        });
        ((eb) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: jb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$2(view);
            }
        });
        ((eb) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: kb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$3(view);
            }
        });
    }

    private void initLoadingState() {
        if (this.m) {
            showWelcomeState();
        } else {
            showRequestLoadingState();
        }
    }

    private void initPager() {
        ((eb) this.binding).m.setAdapter(this.e);
        ((eb) this.binding).m.setOffscreenPageLimit(1);
        ((eb) this.binding).m.registerOnPageChangeCallback(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1(View view) {
        if (this.m) {
            this.m = false;
            if (this.b.isEmpty()) {
                requestGuideVideos();
                return;
            }
            showPagerState();
            ((eb) this.binding).m.setCurrentItem(0, false);
            showGuidePage(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(View view) {
        if (this.b.isEmpty()) {
            return;
        }
        ((eb) this.binding).m.setCurrentItem(0, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetGuideVideoListFail$4() {
        this.d.requestData(iv6.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$5() {
        this.e.setCurrentPlayPosition(this.f);
    }

    private void requestGuideVideos() {
        if (TextUtils.isEmpty(iv6.e)) {
            useDefaultGuideData();
        } else {
            requestGuideVideosWithRetry(!this.m);
        }
    }

    private void requestGuideVideosWithRetry(boolean showLoadingState) {
        this.L = 0;
        if (showLoadingState) {
            showRequestLoadingState();
        }
        this.d.requestData(iv6.e);
    }

    private String resolveRawVideoUri(String rawName) {
        int identifier = getResources().getIdentifier(rawName, "raw", getPackageName());
        if (identifier == 0) {
            return "";
        }
        return "android.resource://" + getPackageName() + rc4.b + identifier;
    }

    private void setupIndicators(int count) {
        ((eb) this.binding).F.removeAllViews();
        if (count <= 0) {
            ((eb) this.binding).F.setVisibility(8);
            return;
        }
        for (int i = 0; i < count; i++) {
            View view = new View(this);
            int iDpToPx = dpToPx(8);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDpToPx, iDpToPx);
            int iDpToPx2 = dpToPx(4);
            layoutParams.setMarginStart(iDpToPx2);
            layoutParams.setMarginEnd(iDpToPx2);
            view.setLayoutParams(layoutParams);
            view.setBackground(createIndicatorDrawable(false));
            ((eb) this.binding).F.addView(view);
        }
        updateIndicators(0);
    }

    private void showEmptyState(String title, String remark) {
        this.f = -1;
        this.b.clear();
        this.e.submitList(this.b);
        this.e.pauseAll();
        ((eb) this.binding).m.setVisibility(8);
        ((eb) this.binding).b.setVisibility(0);
        ((eb) this.binding).F.setVisibility(8);
        ((eb) this.binding).e.setVisibility(8);
        ((eb) this.binding).H.setVisibility(8);
        ((eb) this.binding).X.setVisibility(8);
        ((eb) this.binding).f.setVisibility(0);
        updateGuideCover();
        updateTextView(((eb) this.binding).Q, title);
        updateTextView(((eb) this.binding).M, remark);
        ((eb) this.binding).N.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGuidePage(int index) {
        if (index < 0 || index >= this.b.size()) {
            return;
        }
        this.f = index;
        this.e.setCurrentPlayPosition(index);
        updateIndicators(index);
    }

    private void showJumpDialog() {
        if (this.c == null) {
            this.c = new ka8(this, new d());
        }
        if (this.c.isShowing()) {
            return;
        }
        this.c.show();
    }

    private void showPagerState() {
        ((eb) this.binding).m.setVisibility(0);
        ((eb) this.binding).b.setVisibility(0);
        ((eb) this.binding).F.setVisibility(this.b.isEmpty() ? 8 : 0);
        ((eb) this.binding).e.setVisibility(8);
        ((eb) this.binding).H.setVisibility(8);
        ((eb) this.binding).X.setVisibility(8);
        ((eb) this.binding).f.setVisibility(8);
        ((eb) this.binding).Q.setVisibility(8);
        ((eb) this.binding).M.setVisibility(8);
        ((eb) this.binding).N.setVisibility(8);
    }

    private void showRequestLoadingState() {
        ((eb) this.binding).m.setVisibility(8);
        ((eb) this.binding).b.setVisibility(0);
        ((eb) this.binding).F.setVisibility(8);
        ((eb) this.binding).e.setVisibility(8);
        ((eb) this.binding).H.setVisibility(8);
        ((eb) this.binding).X.setVisibility(8);
        ((eb) this.binding).f.setVisibility(0);
        updateGuideCover();
        ((eb) this.binding).Q.setText(getString(R.string.eyevue_loading_view_text_hint));
        ((eb) this.binding).Q.setVisibility(0);
        ((eb) this.binding).M.setText("");
        ((eb) this.binding).M.setVisibility(0);
        ((eb) this.binding).N.setVisibility(8);
        startLoadingEffect();
    }

    private void showWelcomeState() {
        ((eb) this.binding).m.setVisibility(8);
        ((eb) this.binding).b.setVisibility(0);
        ((eb) this.binding).F.setVisibility(8);
        ((eb) this.binding).e.setVisibility(0);
        ((eb) this.binding).e.setText(getString(R.string.text_start));
        ((eb) this.binding).H.setVisibility(8);
        ((eb) this.binding).X.setVisibility(8);
        ((eb) this.binding).f.setVisibility(0);
        updateGuideCover();
        ((eb) this.binding).Q.setText(getString(R.string.string_pleas_wear_glasses));
        ((eb) this.binding).Q.setVisibility(0);
        ((eb) this.binding).M.setText(getString(R.string.string_smart_glasses_start_title));
        ((eb) this.binding).M.setVisibility(0);
        ((eb) this.binding).N.setVisibility(8);
    }

    private void startLoadingEffect() {
        stopLoadingEffect();
        this.M = 0;
        this.N.post(this.Q);
    }

    private void stopLoadingEffect() {
        this.N.removeCallbacks(this.Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGuideCover() {
        q59.e("EyevueGuideActivity", "设置封面:::" + this.F + ":::" + this.C);
        if (this.C) {
            ((eb) this.binding).C.setImageResource(R.drawable.ic_guide_glasses_sun);
        } else if (this.F) {
            ((eb) this.binding).C.setImageResource(R.drawable.ic_guide_glasses_s100);
        } else {
            ((eb) this.binding).C.setImageResource(R.drawable.ic_guide_glasses);
        }
    }

    private void updateIndicators(int selectedIndex) {
        int i = 0;
        while (i < ((eb) this.binding).F.getChildCount()) {
            ((eb) this.binding).F.getChildAt(i).setBackground(createIndicatorDrawable(i == selectedIndex));
            i++;
        }
    }

    private void updateTextView(View textView, String text) {
        if (textView instanceof TextView) {
            TextView textView2 = (TextView) textView;
            textView2.setText(text);
            textView2.setVisibility(TextUtils.isEmpty(text) ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void useDefaultGuideData() {
        this.H = true;
        bindGuideData(buildDefaultGuideList());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        this.m = getIntent().getBooleanExtra(X, false);
        this.d = new z07(this);
        this.e = new y07(this);
        initCustomerFromBle();
        initListener();
        initPager();
        initLoadingState();
        requestGuideVideos();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.e.pauseAll();
        stopLoadingEffect();
        this.N.removeCallbacksAndMessages(null);
        ModUtils.modBleResponse().setOnCustomerListener(null);
        super.onDestroy();
    }

    @Override // r07.a
    public void onGetGuideVideoListFail() {
        int i = this.L;
        if (i >= 3) {
            stopLoadingEffect();
            ToastUtils.showShort(getString(R.string.eyevue_loading_no_net_view_text_hint));
            useDefaultGuideData();
            return;
        }
        this.L = i + 1;
        q59.e("EyevueGuideActivity", "请求指引失败，开始第 " + this.L + " 次重试");
        this.N.postDelayed(new Runnable() { // from class: fb5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onGetGuideVideoListFail$4();
            }
        }, Z);
    }

    @Override // r07.a
    public void onGetGuideVideoListSuccess(List<GuideVideoBean> list, boolean isCache, boolean isRefresh) {
        stopLoadingEffect();
        q59.e("EyevueGuideActivity", "请求指引列表:" + (list == null ? 0 : list.size()));
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
            Collections.sort(arrayList, Comparator.comparingInt(new ToIntFunction() { // from class: gb5
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((GuideVideoBean) obj).getSortNum();
                }
            }));
        }
        if (arrayList.isEmpty()) {
            useDefaultGuideData();
        } else {
            this.H = false;
            bindGuideData(arrayList);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.e.pauseAll();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        if (this.f >= 0) {
            ((eb) this.binding).m.post(new Runnable() { // from class: lb5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onResume$5();
                }
            });
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public eb getViewBinding() {
        return eb.inflate(getLayoutInflater());
    }
}
