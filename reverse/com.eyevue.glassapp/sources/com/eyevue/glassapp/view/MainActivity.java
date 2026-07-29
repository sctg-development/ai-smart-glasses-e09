package com.eyevue.glassapp.view;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.eyevue.common.R;
import com.eyevue.common.bean.adconfig.AdConfigDataBean;
import com.eyevue.common.bean.login.UserInfoBean;
import com.eyevue.common.bean.login.UserTokenBean;
import com.eyevue.common.widget.bottomnav.BottomBarItem;
import com.eyevue.common.widget.bottomnav.BottomBarLayout;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.eyevue.glassapp.view.MainActivity;
import com.eyevue.glassapp.view.ai.EyevueAiFragment;
import com.eyevue.glassapp.view.home.HomeFragment;
import com.eyevue.glassapp.view.mine.MineFragment;
import com.eyevue.glassapp.view.photo.PhotoListFragment;
import com.watchfun.base.BaseActivity;
import com.watchfun.base.BaseFragment;
import defpackage.a08;
import defpackage.ae9;
import defpackage.b08;
import defpackage.dm6;
import defpackage.e07;
import defpackage.e0b;
import defpackage.fj;
import defpackage.hv6;
import defpackage.hvf;
import defpackage.ied;
import defpackage.im;
import defpackage.iv6;
import defpackage.jm;
import defpackage.kd3;
import defpackage.kk;
import defpackage.km;
import defpackage.kxd;
import defpackage.lm;
import defpackage.nh8;
import defpackage.nof;
import defpackage.ob;
import defpackage.q59;
import defpackage.rc2;
import defpackage.so0;
import defpackage.tsf;
import defpackage.u1h;
import defpackage.u69;
import defpackage.wed;
import defpackage.yj;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MainActivity extends BaseActivity<ob> implements BottomBarLayout.b, a08.d, u69.n, u69.t, u69.j {
    public static final String N = "MainActivity";
    public List<BaseFragment> a;
    public wed b;
    public b08 d;
    public ied e;
    public kd3 f;
    public boolean c = false;
    public final nof<im> m = new nof() { // from class: pd9
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$0((im) obj);
        }
    };
    public final nof<km> C = new nof() { // from class: qd9
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$1((km) obj);
        }
    };
    public final nof<hvf> F = new nof() { // from class: rd9
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$2((hvf) obj);
        }
    };
    public final nof<kk> H = new nof() { // from class: sd9
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$3((kk) obj);
        }
    };
    public final nof<fj> L = new nof() { // from class: td9
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$4((fj) obj);
        }
    };
    public final nof<tsf> M = new nof() { // from class: ud9
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$5((tsf) obj);
        }
    };

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ u1h lambda$onClick$0() {
            jm jmVar = new jm();
            jmVar.b = true;
            e0b.defaultCenter().publish(jmVar);
            return u1h.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (MainActivity.this.f != null) {
                MainActivity.this.f.dismiss();
            }
            MainActivity.this.f = new kd3.a(MainActivity.this).setDialogTitle(MainActivity.this.getString(R.string.tips)).setDialogContent(MainActivity.this.getString(R.string.confirm_delete)).setDialogLeftButton(MainActivity.this.getString(R.string.cancel), null).setDialogRightButton(MainActivity.this.getString(R.string.string_delete), new dm6() { // from class: vd9
                @Override // defpackage.dm6
                public final Object invoke() {
                    return MainActivity.a.lambda$onClick$0();
                }
            }).create();
            MainActivity.this.f.show();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            jm jmVar = new jm();
            jmVar.a = true;
            e0b.defaultCenter().publish(jmVar);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            lm lmVar = new lm();
            lmVar.a = ((ob) ((BaseActivity) MainActivity.this).binding).m.isSelected();
            e0b.defaultCenter().publish(lmVar);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            yj yjVar = new yj();
            yjVar.a = true;
            e0b.defaultCenter().publish(yjVar);
            ((ob) ((BaseActivity) MainActivity.this).binding).f.setVisibility(8);
            ((ob) ((BaseActivity) MainActivity.this).binding).c.setVisibility(0);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            yj yjVar = new yj();
            yjVar.b = true;
            e0b.defaultCenter().publish(yjVar);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            yj yjVar = new yj();
            yjVar.c = true;
            e0b.defaultCenter().publish(yjVar);
        }
    }

    private void initFragment() {
        this.c = false;
        ((ob) this.binding).e.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(HomeFragment.newInstance());
        this.a.add(EyevueAiFragment.newInstance());
        this.a.add(PhotoListFragment.newInstance());
        this.a.add(MineFragment.newInstance());
        setTransView();
        ae9 ae9Var = new ae9(this.a, getSupportFragmentManager());
        ((ob) this.binding).Z.setOffscreenPageLimit(this.a.size());
        ((ob) this.binding).Z.setAdapter(ae9Var);
        T t = this.binding;
        ((ob) t).c.setViewPager(((ob) t).Z);
        ((ob) this.binding).c.setOnItemSelectedListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(im imVar) {
        ((ob) this.binding).m.setSelected(imVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(km kmVar) {
        ((ob) this.binding).c.setVisibility(kmVar.a ? 8 : 0);
        ((ob) this.binding).m.setVisibility(kmVar.a ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(hvf hvfVar) {
        if (hvfVar.a == 1) {
            setTransView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(kk kkVar) {
        if (kkVar.a) {
            ((ob) this.binding).f.setVisibility(0);
            ((ob) this.binding).c.setVisibility(8);
        } else {
            ((ob) this.binding).f.setVisibility(8);
            ((ob) this.binding).c.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(fj fjVar) {
        ((ob) this.binding).H.setSelected(fjVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(tsf tsfVar) {
        if (tsfVar.b) {
            if (((ob) this.binding).b.getVisibility() == 0) {
                ((ob) this.binding).b.performClick();
            }
        } else if (tsfVar.a) {
            ((ob) this.binding).d.performClick();
        }
    }

    private void setTransView() {
        boolean z = hv6.e;
        ((ob) this.binding).b.setVisibility(0);
        if (iv6.b.equals(iv6.a)) {
            ((ob) this.binding).Y.setVisibility(0);
        } else {
            ((ob) this.binding).Y.setVisibility(8);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        b08 b08Var = new b08(this);
        this.d = b08Var;
        b08Var.requestData();
        this.e = new ied(this);
        if (!kxd.getInstance().getBoolean("SP_KEY_REGISTER_TOURIST", true)) {
            this.b.requestData();
        }
        initFragment();
        ((ob) this.binding).L.setOnClickListener(new a());
        ((ob) this.binding).M.setOnClickListener(new b());
        ((ob) this.binding).N.setOnClickListener(new c());
        ((ob) this.binding).C.setOnClickListener(new d());
        ((ob) this.binding).F.setOnClickListener(new e());
        ((ob) this.binding).H.setOnClickListener(new f());
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ob getViewBinding() {
        return ob.inflate(getLayoutInflater());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        moveTaskToBack(true);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        nh8.setLanguage(this);
        this.b = new wed(this);
        e0b.defaultCenter().subscriber(hvf.class, this.F);
        e0b.defaultCenter().subscriber(im.class, this.m);
        e0b.defaultCenter().subscriber(km.class, this.C);
        e0b.defaultCenter().subscriber(kk.class, this.H);
        e0b.defaultCenter().subscriber(fj.class, this.L);
        e0b.defaultCenter().subscriber(tsf.class, this.M);
        q59.e(N, "MainActivity  onCreate");
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kxd.getInstance().putBoolean("KEY_RETRY_CONNECT_FIRST", true);
        e0b.defaultCenter().unsubscribe(hvf.class, this.F);
        e0b.defaultCenter().unsubscribe(im.class, this.m);
        e0b.defaultCenter().unsubscribe(km.class, this.C);
        e0b.defaultCenter().unsubscribe(kk.class, this.H);
        e0b.defaultCenter().unsubscribe(fj.class, this.L);
        e0b.defaultCenter().unsubscribe(tsf.class, this.M);
        kd3 kd3Var = this.f;
        if (kd3Var != null) {
            kd3Var.dismiss();
            this.f = null;
        }
    }

    @Override // a08.d, u69.n, u69.j
    public void onGetDataFail() {
    }

    @Override // u69.t
    public void onGetDataSuccess(UserInfoBean userInfo, boolean isCache, boolean isRefresh) {
    }

    @Override // com.eyevue.common.widget.bottomnav.BottomBarLayout.b
    public void onItemSelected(BottomBarItem bottomBarItem, int previousPosition, int currentPosition) {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4 && this.c) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AiWebSocketManager.getInstance().setCanUseAi(true);
    }

    @Override // u69.t
    public void onGetDataFail(int code) {
        if (code == 401) {
            this.e.requestData();
        }
    }

    @Override // u69.n
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
    }

    @Override // a08.d
    public void onGetDataSuccess(List<AdConfigDataBean> adConfigData, boolean isCache, boolean isRefresh) throws Throwable {
        if (rc2.isEmpty(adConfigData)) {
            return;
        }
        String json = e07.toJson(adConfigData);
        Log.i("aaaaaaaa", "saveResultData:json:" + json);
        so0.putToCache("SP_KEY_INTERSTITIAL_CONFIG", json);
    }

    @Override // u69.j
    public void onGetDataSuccess(UserTokenBean userTokenVO, boolean isCache, boolean isRefresh) {
        if (userTokenVO != null) {
            kxd.getInstance().putString("KEY_TOKEN", userTokenVO.getAccessToken());
            kxd.getInstance().putString("SP_KEY_REFRESH_TOKEN", userTokenVO.getRefreshToken());
        }
    }
}
