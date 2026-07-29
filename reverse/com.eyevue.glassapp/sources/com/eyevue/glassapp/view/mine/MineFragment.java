package com.eyevue.glassapp.view.mine;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityCompat;
import com.eyevue.common.R;
import com.eyevue.common.bean.update.VersionData;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.helper.UpdateHelper;
import com.eyevue.glassapp.view.about.EyevueAboutActivity;
import com.eyevue.glassapp.view.auth.EyevueLoginActivity;
import com.eyevue.glassapp.view.batterypermissions.EyevueBatteryPermissionsActivity;
import com.eyevue.glassapp.view.feedback.EyevueFeedbackActivity;
import com.eyevue.glassapp.view.guidance.NewStudentGuideActivity;
import com.eyevue.glassapp.view.language.EyevueLanguageActivity;
import com.eyevue.glassapp.view.qr.EyevueBindDeviceActivity;
import com.eyevue.glassapp.view.setting.EyevueSettingActivity;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;
import com.google.gson.Gson;
import com.watchfun.base.BaseFragment;
import defpackage.b24;
import defpackage.e0b;
import defpackage.f9h;
import defpackage.g5h;
import defpackage.gx2;
import defpackage.hv6;
import defpackage.i5h;
import defpackage.ih8;
import defpackage.kxd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nh8;
import defpackage.nof;
import defpackage.nrf;
import defpackage.pi6;
import defpackage.rc;
import defpackage.st2;
import defpackage.wdg;
import defpackage.y6c;

/* JADX INFO: loaded from: classes4.dex */
public class MineFragment extends BaseFragment<pi6> implements View.OnClickListener, g5h.b {
    public static final String e = "MineFragment";
    public rc<Intent> a;
    public i5h b;
    public boolean c;
    public final nof<b24> d = new nof() { // from class: nfa
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$1((b24) obj);
        }
    };

    private void checkStoragePermission(VersionData versionData, boolean isClick) {
        if (gx2.checkSelfPermission(getActivity(), y6c.E) != 0) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{y6c.E}, 10000);
        } else {
            UpdateHelper.getInstance().checkVersion(getActivity(), versionData, this.a, isClick);
        }
    }

    private VersionData getData(String text) {
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        return (VersionData) new Gson().fromJson(text, VersionData.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(b24 b24Var) {
        int i = b24Var.a;
        if (i == 1 || i == 3) {
            String str = hv6.r;
            StringBuilder sb = new StringBuilder();
            sb.append("mine  authCode = ");
            sb.append(str);
            if (!TextUtils.isEmpty(str)) {
                ((pi6) this.binding).b.setText(R.string.eyevue_already_binding);
                ((pi6) this.binding).d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                ((pi6) this.binding).b.setText(R.string.eyevue_binding_device);
                ((pi6) this.binding).d.setText("");
                ((pi6) this.binding).d.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_bv_more, 0);
            }
        }
    }

    public static MineFragment newInstance() {
        return new MineFragment();
    }

    private void toLogin() {
        Intent intent = new Intent(getActivity(), (Class<?>) EyevueLoginActivity.class);
        intent.putExtra(st2.a, 0);
        startActivity(intent);
    }

    private void toSetting() {
        startActivity(new Intent(getActivity(), (Class<?>) EyevueSettingActivity.class));
    }

    @Override // com.watchfun.base.BaseFragment
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pi6 provideViewBinding(ViewGroup container) {
        return pi6.inflate(getLayoutInflater(), container, false);
    }

    @Override // com.watchfun.base.BaseFragment, defpackage.us0
    public String getPageName() {
        return "mi";
    }

    @Override // com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        e0b.defaultCenter().subscriber(b24.class, this.d);
        this.b = new i5h(this);
        ((pi6) this.binding).c.setOnClickListener(this);
        ((pi6) this.binding).Y.setOnClickListener(this);
        ((pi6) this.binding).i1.setOnClickListener(this);
        ((pi6) this.binding).C.setOnClickListener(this);
        ((pi6) this.binding).h1.setOnClickListener(this);
        ((pi6) this.binding).X.setOnClickListener(this);
        ((pi6) this.binding).N.setOnClickListener(this);
        ((pi6) this.binding).f.setOnClickListener(this);
        ((pi6) this.binding).H.setOnClickListener(this);
        ((pi6) this.binding).F.setOnClickListener(this);
        ((pi6) this.binding).g1.setOnClickListener(this);
        String string = kxd.getInstance().getString("CURRENT_LANGUAGE");
        if (TextUtils.isEmpty(string)) {
            ((pi6) this.binding).L.setText(R.string.is_follow_system);
        } else {
            ((pi6) this.binding).L.setText(ih8.getLanguageString(string, getActivity()));
        }
        ((pi6) this.binding).g1.setText("v" + f9h.getVersion(getActivity()));
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // g5h.b
    public void loadVersionSuccess(VersionData versionData, boolean isCache) {
        String str = "v" + f9h.getVersion(getActivity());
        if (!versionData.isNeedUpdate() || versionData.getVersion().equals(str)) {
            kxd.getInstance().putString("SP_UPDATE_DATA", "");
            UpdateHelper.getInstance().deleteApkIfExists(getActivity());
            return;
        }
        this.c = false;
        kxd.getInstance().putBoolean("SP_UPDATE_GET", true);
        kxd.getInstance().putString("SP_UPDATE_DATA", VersionData.toJson(versionData));
        checkStoragePermission(versionData, this.c);
        ((pi6) this.binding).g1.setText(R.string.eyevue_check_app_name);
    }

    @Override // android.view.View.OnClickListener
    @nrf({"NonConstantResourceId"})
    public void onClick(View v) {
        if (v.getId() == R.id.login_layout || v.getId() == R.id.tv_user_info) {
            String string = kxd.getInstance().getString("KEY_TOKEN");
            String string2 = kxd.getInstance().getString("KEY_LOGIN_EMAIL");
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                toLogin();
                return;
            } else {
                toSetting();
                return;
            }
        }
        if (v.getId() == R.id.user_feedback) {
            startActivity(new Intent(getActivity(), (Class<?>) EyevueFeedbackActivity.class));
            return;
        }
        if (v.getId() == R.id.update_app) {
            return;
        }
        if (v.getId() == R.id.mine_about) {
            startActivity(new Intent(getActivity(), (Class<?>) EyevueAboutActivity.class));
            return;
        }
        if (v.getId() == R.id.update_language) {
            startActivity(new Intent(getActivity(), (Class<?>) EyevueLanguageActivity.class));
            return;
        }
        if (v.getId() == R.id.tv_user_agreement) {
            Bundle bundle = new Bundle();
            Intent intent = new Intent(getActivity(), (Class<?>) EyevueStatementActivity.class);
            bundle.putBoolean("isUserAgreement", true);
            bundle.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
            intent.putExtras(bundle);
            startActivity(intent);
            return;
        }
        if (v.getId() == R.id.tv_privacy_policy) {
            Bundle bundle2 = new Bundle();
            Intent intent2 = new Intent(getActivity(), (Class<?>) EyevueStatementActivity.class);
            bundle2.putBoolean("isUserAgreement", false);
            bundle2.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
            intent2.putExtras(bundle2);
            startActivity(intent2);
            return;
        }
        if (v.getId() == R.id.mine_permission) {
            startActivity(new Intent(getActivity(), (Class<?>) EyevueBatteryPermissionsActivity.class));
            return;
        }
        if (v.getId() == R.id.mine_beginner_guide) {
            startActivity(new Intent(getActivity(), (Class<?>) NewStudentGuideActivity.class));
            return;
        }
        if (v.getId() == R.id.bind_device_layout) {
            String str = hv6.r;
            StringBuilder sb = new StringBuilder();
            sb.append("authCode = ");
            sb.append(str);
            String str2 = hv6.b;
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str2)) {
                    wdg.showToastShort(getString(R.string.eyevue_add_device_dialog_tip));
                } else {
                    startActivity(new Intent(getActivity(), (Class<?>) EyevueBindDeviceActivity.class));
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(@kya LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        nh8.setLanguage(getActivity());
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(b24.class, this.d);
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentFirstVisible() {
        super.onFragmentFirstVisible();
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
        nh8.setLanguage(getActivity());
        String str = hv6.r;
        StringBuilder sb = new StringBuilder();
        sb.append("authCode = ");
        sb.append(str);
        if (!TextUtils.isEmpty(str)) {
            ((pi6) this.binding).b.setText(R.string.eyevue_already_binding);
            ((pi6) this.binding).d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            ((pi6) this.binding).b.setText(R.string.eyevue_binding_device);
            ((pi6) this.binding).d.setText("");
            ((pi6) this.binding).d.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_bv_more, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        VersionData data;
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 10000 && grantResults.length > 0 && grantResults[0] == 0) {
            String string = kxd.getInstance().getString("SP_UPDATE_DATA");
            if (TextUtils.isEmpty(string) || (data = getData(string)) == null) {
                return;
            }
            String str = "v" + f9h.getVersion(getActivity());
            if (!data.isNeedUpdate() || data.getVersion().equals(str)) {
                return;
            }
            UpdateHelper.getInstance().checkVersion(getActivity(), data, this.a, this.c);
        }
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String string = kxd.getInstance().getString("KEY_TOKEN");
        String string2 = kxd.getInstance().getString("KEY_LOGIN_EMAIL");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            ((pi6) this.binding).m.setText(getString(R.string.click_to_login));
        } else {
            ((pi6) this.binding).m.setText(string2);
        }
    }
}
