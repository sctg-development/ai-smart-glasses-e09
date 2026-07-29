package com.eyevue.glassapp.view.alarmclock;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessage;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDao;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDatabase;
import com.eyevue.glassapp.view.alarmclock.EyevueAlarmClockActivity;
import com.watchfun.base.BaseActivity;
import defpackage.bm;
import defpackage.cm;
import defpackage.e0b;
import defpackage.gm;
import defpackage.nof;
import defpackage.vl;
import defpackage.x9;
import defpackage.yl;
import defpackage.zn0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueAlarmClockActivity extends BaseActivity<x9> {
    public final Integer C;
    public int H;
    public AlarmClockMessageDao a;
    public List<AlarmClockMessage> b;
    public vl c;
    public bm d;
    public AlarmClockMessage e;
    public int f;
    public yl m;
    public final Integer F = 1;
    public List<AlarmClockMessage> L = new ArrayList();
    public List<AlarmClockMessage> M = new ArrayList();
    public final nof<cm> N = new e();

    public class a implements vl.f {
        public a() {
        }

        @Override // vl.f
        public void click(AlarmClockMessage alarmClockMessage) {
            EyevueAlarmClockSettingActivity.start(EyevueAlarmClockActivity.this, alarmClockMessage.getId(), alarmClockMessage.getAlarmTime(), alarmClockMessage.getCalendarId(), true);
        }

        @Override // vl.f
        public void onMoreClick(AlarmClockMessage alarmClockMessage, int position) {
            EyevueAlarmClockActivity.this.f = position;
            EyevueAlarmClockActivity.this.e = alarmClockMessage;
            EyevueAlarmClockActivity.this.showMoreDialog();
        }

        @Override // vl.f
        public void onSwitchClick(AlarmClockMessage alarmClockMessage, int i) {
            AlarmClockMessageDao alarmClockMessageDao = EyevueAlarmClockActivity.this.a;
            int id = alarmClockMessage.getId();
            long alarmTime = alarmClockMessage.getAlarmTime();
            long alarmTime2 = alarmClockMessage.getAlarmTime();
            String alarmDescription = alarmClockMessage.getAlarmDescription();
            int alarmRepeat = alarmClockMessage.getAlarmRepeat();
            boolean zIsSyncCalendar = alarmClockMessage.isSyncCalendar();
            alarmClockMessageDao.updateTimeByAlarmTime(id, alarmTime, alarmTime2, alarmDescription, alarmRepeat, zIsSyncCalendar ? 1 : 0, alarmClockMessage.getCalendarId(), alarmClockMessage.isOpen() ? 1 : 0, alarmClockMessage.isOutOfTime() ? 1 : 0);
            if (alarmClockMessage.isOpen()) {
                gm.setAlarm(EyevueAlarmClockActivity.this, alarmClockMessage.getId(), alarmClockMessage.getAlarmTime(), alarmClockMessage.getAlarmTime(), alarmClockMessage.getAlarmRepeat(), alarmClockMessage.getAlarmDescription(), alarmClockMessage.isSyncCalendar(), alarmClockMessage.getCalendarId(), true);
            } else {
                gm.cancelAlarm(EyevueAlarmClockActivity.this, alarmClockMessage.getAlarmTime(), alarmClockMessage.getAlarmRepeat(), alarmClockMessage.getAlarmDescription(), alarmClockMessage.isSyncCalendar(), alarmClockMessage.getCalendarId());
            }
            EyevueAlarmClockActivity.this.initDaoData();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAlarmClockSettingActivity.start(EyevueAlarmClockActivity.this, 0, 0L, 0L, false);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAlarmClockActivity eyevueAlarmClockActivity = EyevueAlarmClockActivity.this;
            eyevueAlarmClockActivity.H = eyevueAlarmClockActivity.C.intValue();
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).C.setBackgroundResource(R.drawable.btn_base_purple);
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).C.setTextColor(-16777216);
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).F.setBackgroundColor(0);
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).F.setTextColor(-1);
            EyevueAlarmClockActivity.this.c.setDataAlarm(EyevueAlarmClockActivity.this.L);
            if (!EyevueAlarmClockActivity.this.L.isEmpty()) {
                ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).c.setVisibility(8);
            } else {
                ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).c.setVisibility(0);
                ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).m.setText(EyevueAlarmClockActivity.this.getString(R.string.string_empty_alarm));
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).F.setBackgroundResource(R.drawable.btn_base_purple);
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).F.setTextColor(-16777216);
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).C.setBackgroundColor(0);
            ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).C.setTextColor(-1);
            EyevueAlarmClockActivity eyevueAlarmClockActivity = EyevueAlarmClockActivity.this;
            List<Object> listGroupAlarmsByDate = eyevueAlarmClockActivity.groupAlarmsByDate(eyevueAlarmClockActivity.M);
            EyevueAlarmClockActivity.this.c.setData(listGroupAlarmsByDate);
            EyevueAlarmClockActivity eyevueAlarmClockActivity2 = EyevueAlarmClockActivity.this;
            eyevueAlarmClockActivity2.H = eyevueAlarmClockActivity2.F.intValue();
            if (!listGroupAlarmsByDate.isEmpty()) {
                ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).c.setVisibility(8);
            } else {
                ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).c.setVisibility(0);
                ((x9) ((BaseActivity) EyevueAlarmClockActivity.this).binding).m.setText(EyevueAlarmClockActivity.this.getString(R.string.string_alarm_empty_expired_tip));
            }
        }
    }

    public class e implements nof<cm> {
        public e() {
        }

        @Override // defpackage.nof
        public void onEvent(cm AlarmMsgEvent) {
            EyevueAlarmClockActivity.this.initDaoData();
        }
    }

    public class f implements bm.c {
        public f() {
        }

        @Override // bm.c
        public void onCopy() {
            EyevueAlarmClockActivity eyevueAlarmClockActivity = EyevueAlarmClockActivity.this;
            EyevueAlarmClockSettingActivity.start(eyevueAlarmClockActivity, eyevueAlarmClockActivity.e.getId(), EyevueAlarmClockActivity.this.e.getAlarmTime(), 0L, false);
        }

        @Override // bm.c
        public void onDelete() {
            EyevueAlarmClockActivity.this.showDeleteDialog();
        }
    }

    public class g implements yl.a {
        public g() {
        }

        @Override // yl.a
        public void onOk() {
            EyevueAlarmClockActivity.this.a.deleteSelect(EyevueAlarmClockActivity.this.e.getId(), EyevueAlarmClockActivity.this.e.getAlarmTime());
            EyevueAlarmClockActivity.this.initDaoData();
            EyevueAlarmClockActivity eyevueAlarmClockActivity = EyevueAlarmClockActivity.this;
            gm.cancelAlarm(eyevueAlarmClockActivity, eyevueAlarmClockActivity.e.getAlarmTime(), EyevueAlarmClockActivity.this.e.getAlarmRepeat(), EyevueAlarmClockActivity.this.e.getAlarmDescription(), EyevueAlarmClockActivity.this.e.isSyncCalendar(), EyevueAlarmClockActivity.this.e.getCalendarId());
        }
    }

    public EyevueAlarmClockActivity() {
        Integer num = 0;
        this.C = num;
        this.H = num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Object> groupAlarmsByDate(List<AlarmClockMessage> alarmList) {
        final Calendar calendar = Calendar.getInstance();
        ArrayList<AlarmClockMessage> arrayList = new ArrayList();
        for (AlarmClockMessage alarmClockMessage : alarmList) {
            if (alarmClockMessage.isOutOfTime()) {
                arrayList.add(alarmClockMessage);
            }
        }
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        for (AlarmClockMessage alarmClockMessage2 : arrayList) {
            String str = simpleDateFormat.format(new Date(alarmClockMessage2.getAlarmTime()));
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, new ArrayList());
            }
            ((List) linkedHashMap.get(str)).add(alarmClockMessage2);
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((List) it.next()).sort(Comparator.comparing(new Function() { // from class: q95
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return EyevueAlarmClockActivity.lambda$groupAlarmsByDate$2(calendar, (AlarmClockMessage) obj);
                }
            }));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            arrayList2.add(str2);
            arrayList2.addAll(list);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void initDaoData() {
        AlarmClockMessageDao alarmClockMessageDao = this.a;
        if (alarmClockMessageDao == null || this.c == null || this.binding == 0) {
            return;
        }
        List<AlarmClockMessage> all = alarmClockMessageDao.getAll();
        this.b = all;
        for (AlarmClockMessage alarmClockMessage : all) {
            if (alarmClockMessage.getAlarmRepeat() == 0 && alarmClockMessage.getAlarmTime() < System.currentTimeMillis() && !alarmClockMessage.isOutOfTime()) {
                AlarmClockMessageDao alarmClockMessageDao2 = this.a;
                int id = alarmClockMessage.getId();
                long alarmTime = alarmClockMessage.getAlarmTime();
                long alarmTime2 = alarmClockMessage.getAlarmTime();
                String alarmDescription = alarmClockMessage.getAlarmDescription();
                int alarmRepeat = alarmClockMessage.getAlarmRepeat();
                boolean zIsSyncCalendar = alarmClockMessage.isSyncCalendar();
                alarmClockMessageDao2.updateTimeByAlarmTime(id, alarmTime, alarmTime2, alarmDescription, alarmRepeat, zIsSyncCalendar ? 1 : 0, alarmClockMessage.getCalendarId(), 0, 1);
            }
        }
        final Calendar calendar = Calendar.getInstance();
        List<AlarmClockMessage> all2 = this.a.getAll();
        this.b = all2;
        this.L = (List) all2.stream().filter(new Predicate() { // from class: n95
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return EyevueAlarmClockActivity.lambda$initDaoData$0((AlarmClockMessage) obj);
            }
        }).sorted(Comparator.comparingLong(new ToLongFunction() { // from class: o95
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return EyevueAlarmClockActivity.lambda$initDaoData$1(calendar, (AlarmClockMessage) obj);
            }
        })).collect(Collectors.toList());
        this.M = (List) this.b.stream().filter(new Predicate() { // from class: p95
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((AlarmClockMessage) obj).isOutOfTime();
            }
        }).collect(Collectors.toList());
        if (this.L.isEmpty() && this.H == this.C.intValue()) {
            ((x9) this.binding).c.setVisibility(0);
            ((x9) this.binding).m.setText(getString(R.string.string_empty_alarm));
        } else if (this.M.isEmpty() && this.H == this.F.intValue()) {
            ((x9) this.binding).c.setVisibility(0);
            ((x9) this.binding).m.setText(getString(R.string.string_alarm_empty_expired_tip));
        } else {
            ((x9) this.binding).c.setVisibility(8);
        }
        if (this.H == this.C.intValue()) {
            this.c.setDataAlarm(this.L);
        } else if (this.H == this.F.intValue()) {
            this.c.setData(groupAlarmsByDate(this.M));
        }
    }

    private void initListener() {
        this.c.setOnItemClickListener(new a());
        ((x9) this.binding).b.setOnClickListener(new b());
        ((x9) this.binding).C.setOnClickListener(new c());
        ((x9) this.binding).F.setOnClickListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$groupAlarmsByDate$2(Calendar calendar, AlarmClockMessage alarmClockMessage) {
        calendar.setTimeInMillis(alarmClockMessage.getAlarmTime());
        return Integer.valueOf((calendar.get(11) * 60) + calendar.get(12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initDaoData$0(AlarmClockMessage alarmClockMessage) {
        return !alarmClockMessage.isOutOfTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ long lambda$initDaoData$1(Calendar calendar, AlarmClockMessage alarmClockMessage) {
        calendar.setTimeInMillis(alarmClockMessage.getAlarmTime());
        return (((long) calendar.get(11)) * 60) + ((long) calendar.get(12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog() {
        if (this.m == null) {
            this.m = new yl(this, new g());
        }
        if (this.m.isShowing()) {
            return;
        }
        this.m.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMoreDialog() {
        if (this.d == null) {
            this.d = new bm(this, new f());
        }
        if (this.d.isShowing()) {
            return;
        }
        this.d.show();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public x9 getViewBinding() {
        return x9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        this.a = AlarmClockMessageDatabase.getDatabase(this).messageDao();
        e0b.defaultCenter().subscribeStrongly(cm.class, this.N);
        ((x9) this.binding).f.setTitle(getString(R.string.string_alarm));
        ((x9) this.binding).f.hideBottomLine();
        vl vlVar = new vl();
        this.c = vlVar;
        ((x9) this.binding).e.setAdapter(vlVar);
        ((x9) this.binding).e.setItemAnimator(null);
        this.c.setDataAlarm(this.L);
        ((x9) this.binding).e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        initListener();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(cm.class, this.N);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, false, false, getColor(R.color.tab_bg));
        zn0.setStatusBarLightMode((Activity) this, false);
        initDaoData();
    }
}
