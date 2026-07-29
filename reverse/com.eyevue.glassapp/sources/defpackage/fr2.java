package defpackage;

import android.app.Dialog;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.common.bean.SupportDeviceBean;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.manager.BluetoothCore;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.utils.PermissionUtil;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public class fr2 extends Dialog {
    public static final int A1 = 1;
    public static final int B1 = 2;
    public static final int C1 = 3;
    public static final int D1 = 4;
    public static final int E1 = 5;
    public static final int F1 = 6;
    public static final int G1 = 7;
    public static final /* synthetic */ boolean H1 = false;
    public static final String y1 = "support_device_list";
    public static final int z1 = 0;
    public TextView C;
    public TextView F;
    public ImageView H;
    public ImageView L;
    public CardView M;
    public LinearLayout N;
    public ImageView Q;
    public ConstraintLayout X;
    public ConstraintLayout Y;
    public RecyclerView Z;
    public final String a;
    public final String b;
    public Context c;
    public n d;
    public TextView e;
    public ImageView f;
    public o14 g1;
    public LinearLayout h1;
    public LinearLayout i1;
    public RelativeLayout j1;
    public RelativeLayout k1;
    public ImageView l1;
    public VideoView m;
    public TextView m1;
    public TextView n1;
    public TextView o1;
    public TextView p1;
    public String q1;
    public int r1;
    public HashSet<String> s1;
    public m09 t1;
    public boolean u1;
    public ImageView v1;
    public TextView w1;
    public kd3 x1;

    public class a implements m09.a {
        public a() {
        }

        @Override // m09.a
        public void onOk() {
        }
    }

    public class b implements dm6<u1h> {
        public b() {
        }

        @Override // defpackage.dm6
        public u1h invoke() {
            fr2.this.c.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            return null;
        }
    }

    public class c implements dm6<u1h> {
        public c() {
        }

        @Override // defpackage.dm6
        public u1h invoke() {
            return null;
        }
    }

    public class d implements com.blankj.utilcode.util.h.f {
        public d() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
            fr2.this.dismissLocationDialog();
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            fr2.this.dismissLocationDialog();
            fr2.this.showSearchDeviceView();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fr2.this.dismiss();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
            intent.addFlags(268435456);
            fr2.this.c.startActivity(intent);
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fr2.this.showSearchDeviceView();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fr2.this.showIgnoreView();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fr2.this.showConnectFail();
        }
    }

    public class j implements BluetoothCore.ConnectionCallback {
        public j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConnected$0() {
            fr2.this.showConnectSuccess();
            fr2.this.u1 = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisconnected$1() {
            fr2.this.u1 = false;
            fr2.this.showConnectFail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$2() {
            fr2.this.u1 = false;
            fr2.this.showConnectFail();
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore.ConnectionCallback
        public void onConnected(BluetoothDevice device) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: hr2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onConnected$0();
                }
            });
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore.ConnectionCallback
        public void onDisconnected() {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: ir2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onDisconnected$1();
                }
            });
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore.ConnectionCallback
        public void onError(String error) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: gr2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onError$2();
                }
            });
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            fr2.this.L.setVisibility(8);
            fr2.this.m.seekTo(0);
            fr2.this.m.start();
        }
    }

    public class l implements BluetoothCore.ScanDeviceCallback {

        public class a extends hvg<List<SupportDeviceBean>> {
            public a() {
            }
        }

        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$onDeviceFound$0(String str, SupportDeviceBean supportDeviceBean) {
            return str.startsWith(supportDeviceBean.getBtName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScanTimeout$1() {
            if (fr2.this.u1) {
                return;
            }
            if (fr2.this.g1 == null || fr2.this.g1.getItemCount() == 0) {
                fr2.this.showSearchNoneDeviceView();
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore.ScanDeviceCallback
        public void onDeviceFound(BluetoothDevice device, ScanRecord scanRecord) {
            if (device == null || TextUtils.isEmpty(device.getName())) {
                return;
            }
            final String name = device.getName();
            try {
                List list = (List) f07.fromJson(kxd.getInstance().getString(fr2.y1, "[{\"btName\":\"GlassS2\"},{\"btName\":\"AG66\"},{\"btName\":\"G600S\"},{\"btName\":\"SG-02\"}]"), new a().getType());
                if (list != null && !list.isEmpty()) {
                    boolean zAnyMatch = list.stream().anyMatch(new Predicate() { // from class: jr2
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return fr2.l.lambda$onDeviceFound$0(name, (SupportDeviceBean) obj);
                        }
                    });
                    if (!fr2.this.s1.contains(device.getAddress()) && zAnyMatch) {
                        fr2.this.s1.add(device.getAddress());
                        fr2.this.showDeviceListView();
                        if (fr2.this.g1 != null) {
                            fr2.this.g1.addData(device);
                        }
                    }
                } else if (!fr2.this.s1.contains(device.getAddress()) && (name.startsWith("GlassS2") || name.startsWith("SG-02") || name.startsWith("AG66"))) {
                    fr2.this.s1.add(device.getAddress());
                    fr2.this.showDeviceListView();
                    if (fr2.this.g1 != null) {
                        fr2.this.g1.addData(device);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore.ScanDeviceCallback
        public void onScanTimeout() {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: kr2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onScanTimeout$1();
                }
            });
        }
    }

    public class m implements o14.c {
        public m() {
        }

        @Override // o14.c
        public void click(BluetoothDevice bluetoothDevice) {
            if (BluetoothUtil.isBluetoothEnable()) {
                fr2.this.connectDevice(bluetoothDevice.getName(), bluetoothDevice.getAddress());
            } else {
                ToastUtils.showShort(fr2.this.c.getString(R.string.eyevue_bluetooth_is_close));
            }
        }
    }

    public interface n {
        void onFinish();
    }

    public fr2(@kya Context context, int curType, n listener) {
        super(context, R.style.custom_dialog);
        this.a = "ConnectGuidDialog";
        this.b = "[{\"btName\":\"GlassS2\"},{\"btName\":\"AG66\"},{\"btName\":\"G600S\"},{\"btName\":\"SG-02\"}]";
        this.r1 = 0;
        this.s1 = new HashSet<>();
        this.d = listener;
        this.r1 = curType;
        this.c = context;
        initView();
    }

    public static String addColonsWithRegex(String input) {
        return (input == null || input.length() % 2 != 0) ? input : input.replaceAll("(.{2})(?!$)", "$1:");
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice(String name, String address) {
        r59.e("ConnectGuidDialog", "连接::" + address + "::" + name);
        this.u1 = true;
        ModUtils.bleCore.disconnect();
        ModUtils.bleCore.connect(address);
        ModUtils.bleCore.stopScan();
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: er2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.showConnectingView();
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissLocationDialog() {
        m09 m09Var = this.t1;
        if (m09Var != null) {
            if (m09Var.isShowing()) {
                this.t1.dismiss();
            }
            this.t1 = null;
        }
    }

    @nrf({"MissingInflatedId"})
    private void initView() {
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(R.style.BottomToTopAnim);
        window.getDecorView().setPadding(0, 0, 0, 0);
        setCanceledOnTouchOutside(false);
        setContentView(com.eyevue.glassapp.R.layout.dialog_connect_guide);
        this.q1 = this.c.getResources().getConfiguration().locale.toString();
        this.e = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_title);
        this.f = (ImageView) findViewById(com.eyevue.glassapp.R.id.iv_close);
        this.H = (ImageView) findViewById(com.eyevue.glassapp.R.id.iv_guide_img);
        this.L = (ImageView) findViewById(com.eyevue.glassapp.R.id.video_start);
        this.m = (VideoView) findViewById(com.eyevue.glassapp.R.id.video_view);
        this.C = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_guide_desc);
        this.F = (TextView) findViewById(com.eyevue.glassapp.R.id.btn_next);
        this.M = (CardView) findViewById(com.eyevue.glassapp.R.id.rl_guide_video);
        this.N = (LinearLayout) findViewById(com.eyevue.glassapp.R.id.ll_search);
        this.Q = (ImageView) findViewById(com.eyevue.glassapp.R.id.iv_search_anim);
        this.X = (ConstraintLayout) findViewById(com.eyevue.glassapp.R.id.cl_no_find);
        this.Y = (ConstraintLayout) findViewById(com.eyevue.glassapp.R.id.cl_guide);
        this.Z = (RecyclerView) findViewById(com.eyevue.glassapp.R.id.rv_device_list);
        this.h1 = (LinearLayout) findViewById(com.eyevue.glassapp.R.id.ll_connecting);
        this.i1 = (LinearLayout) findViewById(com.eyevue.glassapp.R.id.ll_connect_success);
        this.j1 = (RelativeLayout) findViewById(com.eyevue.glassapp.R.id.rl_connect_fail);
        this.k1 = (RelativeLayout) findViewById(com.eyevue.glassapp.R.id.rl_ignore);
        this.l1 = (ImageView) findViewById(com.eyevue.glassapp.R.id.iv_ignore);
        this.w1 = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_ignore);
        this.m1 = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_tosetting);
        this.n1 = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_cancel);
        this.o1 = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_retry);
        this.p1 = (TextView) findViewById(com.eyevue.glassapp.R.id.tv_fail_solution);
        this.v1 = (ImageView) findViewById(com.eyevue.glassapp.R.id.iv_connect_anim);
        int i2 = this.r1;
        if (i2 == 0) {
            showGuideView();
        } else if (i2 == 1) {
            showSearchDeviceView();
        } else if (i2 == 2) {
            showSearchNoneDeviceView();
        }
        this.f.setOnClickListener(new View.OnClickListener() { // from class: cr2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        this.F.setOnClickListener(new View.OnClickListener() { // from class: dr2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        this.n1.setOnClickListener(new e());
        this.m1.setOnClickListener(new f());
        this.o1.setOnClickListener(new g());
        this.p1.setOnClickListener(new h());
        this.w1.setOnClickListener(new i());
        ModUtils.bleCore.setConnectionCallback(new j());
        playVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        if (!BluetoothUtil.isBluetoothEnable()) {
            ToastUtils.showShort(this.c.getString(R.string.eyevue_bluetooth_is_close));
            return;
        }
        int i2 = this.r1;
        if (i2 == 0) {
            showSearchDeviceView();
            return;
        }
        if (i2 == 1) {
            dismiss();
            return;
        }
        if (i2 == 2) {
            showSearchDeviceView();
            return;
        }
        if (i2 == 5) {
            dismiss();
            n nVar = this.d;
            if (nVar != null) {
                nVar.onFinish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playVideo$2(MediaPlayer mediaPlayer) {
        this.m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playVideo$3(MediaPlayer mediaPlayer) {
        com.blankj.utilcode.util.f.d("CommonFragment", "Video completed");
        this.L.setVisibility(0);
    }

    private void playVideo() {
        int identifier = this.c.getResources().getIdentifier("glasses_pair_guide", "raw", this.c.getPackageName());
        if (identifier == 0) {
            com.blankj.utilcode.util.f.e("CommonFragment", "Resource not found for video: connect_guide");
            return;
        }
        this.m.setVisibility(0);
        this.m.setVideoURI(Uri.parse("android.resource://" + this.c.getPackageName() + rc4.b + identifier));
        this.m.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ar2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                this.a.lambda$playVideo$2(mediaPlayer);
            }
        });
        this.m.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: br2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                this.a.lambda$playVideo$3(mediaPlayer);
            }
        });
        this.L.setOnClickListener(new k());
    }

    private void requestLocationPermission() {
        com.blankj.utilcode.util.h.permission(y6c.H, y6c.I).callback(new d()).request();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConnectFail() {
        this.r1 = 6;
        this.e.setText("");
        this.X.setVisibility(8);
        this.N.setVisibility(8);
        this.Y.setVisibility(8);
        this.Z.setVisibility(8);
        this.h1.setVisibility(8);
        this.F.setVisibility(8);
        this.i1.setVisibility(8);
        this.k1.setVisibility(8);
        this.j1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConnectSuccess() {
        this.r1 = 5;
        this.e.setText("");
        this.X.setVisibility(8);
        this.N.setVisibility(8);
        this.Y.setVisibility(8);
        this.Z.setVisibility(8);
        this.h1.setVisibility(8);
        this.F.setVisibility(0);
        this.F.setText(this.c.getString(R.string.string_start_journey));
        this.i1.setVisibility(0);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConnectingView() {
        this.r1 = 4;
        this.e.setText("");
        this.X.setVisibility(8);
        this.N.setVisibility(8);
        this.Y.setVisibility(8);
        this.Z.setVisibility(8);
        this.F.setVisibility(8);
        this.h1.setVisibility(0);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        com.bumptech.glide.a.with(this.c).asGif().load(Integer.valueOf(R.drawable.gif_binding)).diskCacheStrategy(q74.d).into(this.v1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeviceListView() {
        if (this.r1 == 3) {
            return;
        }
        this.r1 = 3;
        this.e.setText(this.c.getString(R.string.string_device_select_connect));
        this.X.setVisibility(8);
        this.N.setVisibility(8);
        this.Y.setVisibility(8);
        this.Z.setVisibility(0);
        this.F.setVisibility(8);
        this.h1.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        if (this.g1 == null) {
            o14 o14Var = new o14(this.c);
            this.g1 = o14Var;
            this.Z.setAdapter(o14Var);
            this.Z.setLayoutManager(new LinearLayoutManager(this.c, 1, false));
            this.g1.setOnItemClickListener(new m());
        }
    }

    private void showGPSLocationDialog() {
        requestLocationPermission();
        m09 m09Var = new m09(com.blankj.utilcode.util.a.getTopActivity(), new a());
        this.t1 = m09Var;
        m09Var.show();
    }

    private void showGuideView() {
        this.r1 = 0;
        String string = this.c.getString(R.string.string_pair_prepare_desc0);
        String string2 = this.c.getString(R.string.string_pair_prepare_desc1);
        String string3 = this.c.getString(R.string.string_pair_prepare_desc2);
        String string4 = this.c.getString(R.string.string_pair_prepare_desc3);
        String string5 = this.c.getString(R.string.string_pair_prepare_desc4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) string2);
        spannableStringBuilder.append((CharSequence) string3);
        spannableStringBuilder.append((CharSequence) string4);
        spannableStringBuilder.append((CharSequence) string5);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.c.getColor(R.color.base_blue)), string.length(), string.length() + string2.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.c.getColor(R.color.base_blue)), string.length() + string2.length() + string3.length(), string.length() + string2.length() + string3.length() + string4.length(), 33);
        this.C.setText(spannableStringBuilder);
        this.e.setText(this.c.getString(R.string.string_pair_prepare_title));
        this.F.setText(this.c.getString(R.string.string_pair_bluelight_desc));
        this.Y.setVisibility(0);
        this.X.setVisibility(8);
        this.N.setVisibility(8);
        this.Z.setVisibility(8);
        this.h1.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        this.F.setVisibility(0);
        playVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showIgnoreView() {
        this.r1 = 7;
        if (this.q1.contains("zh")) {
            this.l1.setImageResource(R.drawable.img_ignore_zh);
        } else {
            this.l1.setImageResource(R.drawable.img_ignore_en);
        }
        this.e.setText(this.c.getString(R.string.string_please_ignore));
        this.X.setVisibility(8);
        this.N.setVisibility(8);
        this.Y.setVisibility(8);
        this.Z.setVisibility(8);
        this.h1.setVisibility(8);
        this.F.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLocationServiceDialog() {
        kd3 kd3Var = this.x1;
        if (kd3Var == null || !kd3Var.isShowing()) {
            kd3 kd3VarCreate = new kd3.a(this.c).setDialogTitle(this.c.getString(R.string.location_service_dialog_title)).setDialogContent(this.c.getString(R.string.location_service_dialog_message)).setDialogLeftButton(this.c.getString(R.string.cancel), new c()).setDialogRightButton(this.c.getString(R.string.eyevue_go_setting), new b()).create();
            this.x1 = kd3VarCreate;
            kd3VarCreate.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSearchDeviceView() {
        this.r1 = 1;
        this.m.pause();
        this.m.setVisibility(8);
        this.L.setVisibility(8);
        this.M.setCardBackgroundColor(this.c.getColor(R.color.color_dialog_bg));
        this.X.setVisibility(8);
        this.N.setVisibility(0);
        this.Y.setVisibility(8);
        this.Z.setVisibility(8);
        this.h1.setVisibility(8);
        this.F.setVisibility(0);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        this.e.setText(this.c.getString(R.string.string_device_connecting));
        this.F.setText(this.c.getString(R.string.cancel));
        com.bumptech.glide.a.with(this.c).asGif().load(Integer.valueOf(R.drawable.img_glasses_find)).diskCacheStrategy(q74.d).into(this.Q);
        if (!PermissionUtil.isHasLocationPermission(this.c)) {
            showGPSLocationDialog();
            return;
        }
        if (!PermissionUtil.isLocationServiceEnabled(this.c)) {
            showSearchNoneDeviceView();
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: zq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.showLocationServiceDialog();
                }
            }, 500L);
            return;
        }
        this.s1.clear();
        o14 o14Var = this.g1;
        if (o14Var != null) {
            o14Var.clear();
        }
        ModUtils.bleCore.startScan(new l(), 60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSearchNoneDeviceView() {
        this.r1 = 2;
        this.e.setText("");
        this.F.setVisibility(0);
        this.F.setText(this.c.getString(R.string.eyevue_re_search));
        this.X.setVisibility(0);
        this.N.setVisibility(8);
        this.Y.setVisibility(8);
        this.Z.setVisibility(8);
        this.h1.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
    }

    public boolean canShowFailView() {
        return this.r1 != 3;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ModUtils.bleCore.stopScan();
        if (this.r1 == 4) {
            ModUtils.bleCore.disconnect();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
    }

    public void setCurType(int curType) {
        if (this.r1 == 1 && curType == 2) {
            return;
        }
        this.r1 = curType;
        if (curType == 0) {
            showGuideView();
            return;
        }
        if (curType == 1) {
            showSearchDeviceView();
        } else if (curType == 2) {
            showSearchNoneDeviceView();
        } else if (curType == 4) {
            showConnectingView();
        }
    }
}
