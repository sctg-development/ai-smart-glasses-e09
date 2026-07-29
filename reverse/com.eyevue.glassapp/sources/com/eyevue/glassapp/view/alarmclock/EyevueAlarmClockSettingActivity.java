package com.eyevue.glassapp.view.alarmclock;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import com.eyevue.common.R;
import com.eyevue.common.bean.RepeatBean;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessage;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDatabase;
import com.eyevue.glassapp.utils.BatteryOptimization.BatteryOptimizationUtils;
import com.eyevue.glassapp.view.batterypermissions.EyevueBatteryPermissionsActivity;
import com.google.android.material.timepicker.TimeModel;
import com.haibin.calendarview.CalendarView;
import com.watchfun.base.BaseActivity;
import com.watchfun.voicenotes.widget.WatchDialog;
import defpackage.em;
import defpackage.fm;
import defpackage.gm;
import defpackage.j9h;
import defpackage.kya;
import defpackage.nrf;
import defpackage.ot;
import defpackage.ou6;
import defpackage.ul1;
import defpackage.wdg;
import defpackage.xl1;
import defpackage.y6c;
import defpackage.y9;
import defpackage.zn0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueAlarmClockSettingActivity extends BaseActivity<y9> {
    public static final String Q = "alarm_id";
    public static final String X = "alarm_time";
    public static final String Y = "is_edit";
    public static final String Z = "calendar_id";
    public long C;
    public ul1 F;
    public int H;
    public WatchDialog L;
    public WatchDialog M;
    public AlarmManager N;
    public fm b;
    public em c;
    public AlarmClockMessageDao d;
    public boolean f;
    public long m;
    public final String a = "EyevueAlarmClockSettingActivity";
    public int e = 0;

    public class a implements em.b {
        public a() {
        }

        @Override // em.b
        public void onOk(RepeatBean repeatBean) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).N.setText(repeatBean.getRepeatStr());
            EyevueAlarmClockSettingActivity.this.e = repeatBean.getRepeatType();
        }
    }

    public class b implements ul1.a {
        public b() {
        }

        @Override // ul1.a
        public void onOk() {
        }
    }

    public class c implements com.blankj.utilcode.util.h.b {
        public c() {
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onDenied(@kya List<String> deniedForever, @kya List<String> denied) {
            com.blankj.utilcode.util.f.e("EyevueAlarmClockSettingActivity", "日历权限请求失败！！！2222222！！！！");
            wdg.showToastShort(EyevueAlarmClockSettingActivity.this.getString(R.string.eyevue_permission_system_set));
            if (EyevueAlarmClockSettingActivity.this.F == null || !EyevueAlarmClockSettingActivity.this.F.isShowing()) {
                return;
            }
            EyevueAlarmClockSettingActivity.this.F.dismiss();
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onGranted(@kya List<String> granted) {
            com.blankj.utilcode.util.f.e("EyevueAlarmClockSettingActivity", "日历权限请求成功！！！！");
            if (EyevueAlarmClockSettingActivity.this.F == null || !EyevueAlarmClockSettingActivity.this.F.isShowing()) {
                return;
            }
            EyevueAlarmClockSettingActivity.this.F.dismiss();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAlarmClockSettingActivity.this.finish();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAlarmClockSettingActivity.this.showTimeRepeatDialog();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAlarmClockSettingActivity.this.showTimeSettingDialg();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).C.scrollToPre();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).C.scrollToNext();
        }
    }

    public class i implements CalendarView.n {
        public i() {
        }

        @Override // com.haibin.calendarview.CalendarView.n
        public void onMonthChange(int year, int month) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).L.setText(year + EyevueAlarmClockSettingActivity.this.getString(R.string.string_year) + ou6.a.d + month + EyevueAlarmClockSettingActivity.this.getString(R.string.string_month));
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).H.setSelected(!((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).H.isSelected());
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        @nrf({"ScheduleExactAlarm"})
        public void onClick(View v) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).F.clearFocus();
            if (!com.blankj.utilcode.util.h.isGranted(y6c.M) || !com.blankj.utilcode.util.h.isGranted(y6c.N)) {
                EyevueAlarmClockSettingActivity.this.showPermissionDialog();
                return;
            }
            if (!com.blankj.utilcode.util.g.areNotificationsEnabled()) {
                EyevueAlarmClockSettingActivity.this.showNotifyDialog();
                return;
            }
            if (!BatteryOptimizationUtils.isIgnoringBatteryOptimizations(EyevueAlarmClockSettingActivity.this)) {
                EyevueAlarmClockSettingActivity.this.showBackgroundDialog();
                return;
            }
            if (EyevueAlarmClockSettingActivity.this.N != null && Build.VERSION.SDK_INT >= 31 && !EyevueAlarmClockSettingActivity.this.N.canScheduleExactAlarms()) {
                Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent.setData(Uri.parse("package:" + EyevueAlarmClockSettingActivity.this.getPackageName()));
                EyevueAlarmClockSettingActivity.this.startActivity(intent);
                return;
            }
            String string = ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).X.getText().toString();
            String string2 = ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).N.getText().toString();
            String string3 = ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).F.getText().toString();
            long jConvertToTimestamp = xl1.convertToTimestamp(((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).C.getSelectedCalendar().getYear() + "-" + ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).C.getSelectedCalendar().getMonth() + "-" + ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).C.getSelectedCalendar().getDay() + com.blankj.utilcode.util.f.z + string + ":00");
            StringBuilder sb = new StringBuilder();
            sb.append("时间戳:::");
            sb.append(jConvertToTimestamp);
            sb.append(":::");
            sb.append(EyevueAlarmClockSettingActivity.this.f);
            com.blankj.utilcode.util.f.e(sb.toString());
            if (string.isEmpty() || string2.isEmpty()) {
                return;
            }
            if (string3.isEmpty()) {
                string3 = xl1.convertToTimestampMonAndDay(jConvertToTimestamp, EyevueAlarmClockSettingActivity.this.getString(R.string.string_month), EyevueAlarmClockSettingActivity.this.getString(R.string.string_day)) + EyevueAlarmClockSettingActivity.this.getString(R.string.string_alarm_reminder);
            }
            String str = string3;
            EyevueAlarmClockSettingActivity eyevueAlarmClockSettingActivity = EyevueAlarmClockSettingActivity.this;
            gm.setAlarm(eyevueAlarmClockSettingActivity, eyevueAlarmClockSettingActivity.f ? EyevueAlarmClockSettingActivity.this.H : -1, EyevueAlarmClockSettingActivity.this.m, jConvertToTimestamp, EyevueAlarmClockSettingActivity.this.e, str, ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).H.isSelected(), EyevueAlarmClockSettingActivity.this.C, EyevueAlarmClockSettingActivity.this.f);
            EyevueAlarmClockSettingActivity.this.finish();
        }
    }

    public class l implements fm.e {
        public l() {
        }

        @Override // fm.e
        public void onOk(int hour, int minute) {
            ((y9) ((BaseActivity) EyevueAlarmClockSettingActivity.this).binding).X.setText(String.format(TimeModel.C, Integer.valueOf(hour)) + j9h.c + String.format(TimeModel.C, Integer.valueOf(minute)));
        }
    }

    private void dismissBackgroundDialog() {
        WatchDialog watchDialog = this.M;
        if (watchDialog != null) {
            if (watchDialog.isShow() && !isDestroyed()) {
                this.M.dismiss();
            }
            this.M = null;
        }
    }

    private void dismissNotifyDialog() {
        WatchDialog watchDialog = this.L;
        if (watchDialog != null) {
            if (watchDialog.isShow() && !isDestroyed()) {
                this.L.dismiss();
            }
            this.L = null;
        }
    }

    private void initListener() {
        ((y9) this.binding).b.setOnClickListener(new d());
        ((y9) this.binding).e.setOnClickListener(new e());
        ((y9) this.binding).m.setOnClickListener(new f());
        ((y9) this.binding).d.setOnClickListener(new g());
        ((y9) this.binding).f.setOnClickListener(new h());
        ((y9) this.binding).C.setOnMonthChangeListener(new i());
        ((y9) this.binding).H.setOnClickListener(new j());
        ((y9) this.binding).c.setOnClickListener(new k());
    }

    private void initSetting() {
        ((y9) this.binding).L.setText(((y9) this.binding).C.getCurYear() + getString(R.string.string_year) + ou6.a.d + ((y9) this.binding).C.getCurMonth() + getString(R.string.string_month));
        ((y9) this.binding).X.setText(xl1.convertTimestampToOnlyHour(System.currentTimeMillis() + 60000));
        ((y9) this.binding).N.setText(RepeatBean.getRepeatTypeStr(this, 0));
        ((y9) this.binding).H.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBackgroundDialog$2(View view, DialogFragment dialogFragment) {
        dismissBackgroundDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBackgroundDialog$3(View view, DialogFragment dialogFragment) {
        dismissBackgroundDialog();
        startActivity(new Intent(this, (Class<?>) EyevueBatteryPermissionsActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$0(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$1(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
        startNotificationSetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBackgroundDialog() {
        if (isFinishing()) {
            return;
        }
        if (this.M == null) {
            this.M = new WatchDialog.Builder().title(getString(R.string.permission)).content(getString(R.string.string_alarm_background_tip)).cancel(true).left(getString(R.string.cancel)).leftColor(getResources().getColor(R.color.gray_d4d4d4)).right(getString(R.string.to_setting)).rightColor(getResources().getColor(com.watchfun.transcommon.R.color.text_important_color)).leftClickListener(new WatchDialog.c() { // from class: r95
                @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showBackgroundDialog$2(view, dialogFragment);
                }
            }).rightClickListener(new WatchDialog.c() { // from class: s95
                @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showBackgroundDialog$3(view, dialogFragment);
                }
            }).build();
        }
        if (this.M.isShow()) {
            return;
        }
        this.M.show(getSupportFragmentManager(), "backgroundDialog_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotifyDialog() {
        if (isFinishing()) {
            return;
        }
        if (this.L == null) {
            this.L = new WatchDialog.Builder().title(getString(R.string.permission)).content(getString(R.string.string_alarm_notification_tip)).cancel(true).left(getString(R.string.cancel)).leftColor(getResources().getColor(R.color.gray_d4d4d4)).right(getString(R.string.to_setting)).rightColor(getResources().getColor(com.watchfun.transcommon.R.color.text_important_color)).leftClickListener(new WatchDialog.c() { // from class: t95
                @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$0(view, dialogFragment);
                }
            }).rightClickListener(new WatchDialog.c() { // from class: u95
                @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$1(view, dialogFragment);
                }
            }).build();
        }
        if (this.L.isShow()) {
            return;
        }
        this.L.show(getSupportFragmentManager(), "notify_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPermissionDialog() {
        if (this.F == null) {
            this.F = new ul1(this, new b());
        }
        if (this.F.isShowing()) {
            return;
        }
        this.F.show();
        com.blankj.utilcode.util.h.permission(y6c.M, y6c.N).callback(new c()).request();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTimeRepeatDialog() {
        if (this.c == null) {
            this.c = new em(this, new a());
        }
        if (this.c.isShowing()) {
            return;
        }
        this.c.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTimeSettingDialg() {
        if (this.b == null) {
            this.b = new fm(this, new l());
        }
        if (this.b.isShowing()) {
            return;
        }
        this.b.show();
        if (TextUtils.isEmpty(((y9) this.binding).X.getText().toString())) {
            return;
        }
        this.b.setTime(Integer.parseInt(((y9) this.binding).X.getText().toString().split(j9h.c)[0]), Integer.parseInt(((y9) this.binding).X.getText().toString().split(j9h.c)[1]));
    }

    public static void start(Context context, int alarmid, long alarmTime, long calendarId, boolean isEdit) {
        Intent intent = new Intent(context, (Class<?>) EyevueAlarmClockSettingActivity.class);
        intent.putExtra(X, alarmTime);
        intent.putExtra(Z, calendarId);
        intent.putExtra(Y, isEdit);
        intent.putExtra(Q, alarmid);
        context.startActivity(intent);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public y9 getViewBinding() {
        return y9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    @nrf({"SetTextI18n"})
    public void initView() {
        AlarmClockMessage alarmClockMessageFindByResult;
        super.initView();
        this.d = AlarmClockMessageDatabase.getDatabase(this).messageDao();
        this.N = (AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.H = getIntent().getIntExtra(Q, 0);
        this.m = getIntent().getLongExtra(X, 0L);
        this.f = getIntent().getBooleanExtra(Y, false);
        this.C = getIntent().getLongExtra(Z, 0L);
        com.blankj.utilcode.util.f.e("EyevueAlarmClockSettingActivity", "oldAlarmTime:::" + this.m + "isEdit:::" + this.f + "calendarId:::" + this.C);
        long j2 = this.m;
        if (j2 <= 0 || (alarmClockMessageFindByResult = this.d.findByResult(this.H, j2)) == null) {
            initSetting();
        } else {
            ((y9) this.binding).F.setText(alarmClockMessageFindByResult.getAlarmDescription());
            ((y9) this.binding).X.setText(xl1.convertTimestampToOnlyHour(alarmClockMessageFindByResult.getAlarmTime()));
            ((y9) this.binding).N.setText(RepeatBean.getRepeatTypeStr(this, alarmClockMessageFindByResult.getAlarmRepeat()));
            ((y9) this.binding).H.setSelected(alarmClockMessageFindByResult.isSyncCalendar());
            this.e = alarmClockMessageFindByResult.getAlarmRepeat();
            String[] strArrSplit = xl1.convertTimestampToStringNoHour(alarmClockMessageFindByResult.getAlarmTime()).split("-");
            if (strArrSplit.length > 0) {
                ((y9) this.binding).C.scrollToCalendar(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
                ((y9) this.binding).L.setText(Integer.parseInt(strArrSplit[0]) + getString(R.string.string_year) + ou6.a.d + Integer.parseInt(strArrSplit[1]) + getString(R.string.string_month));
            } else {
                ((y9) this.binding).L.setText(((y9) this.binding).C.getCurYear() + getString(R.string.string_year) + ou6.a.d + ((y9) this.binding).C.getCurMonth() + getString(R.string.string_month));
            }
        }
        initListener();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, false, false, getColor(R.color.tab_bg));
        zn0.setStatusBarLightMode((Activity) this, false);
    }

    public void startNotificationSetting() {
        ApplicationInfo applicationInfo = getApplicationInfo();
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", applicationInfo.packageName);
            intent.putExtra("android.provider.extra.APP_PACKAGE", applicationInfo.packageName);
            intent.putExtra("app_uid", applicationInfo.uid);
            startActivity(intent);
        } catch (Exception unused) {
            Intent intent2 = new Intent();
            intent2.setFlags(268435456);
            intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts(ot.l, applicationInfo.packageName, null));
            startActivity(intent2);
        }
    }
}
