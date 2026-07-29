package com.platon.offlinesdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.permissions.OnPermission;
import com.hjq.permissions.XXPermissions;
import com.iflytek.aikit.core.AiHelper;
import com.platon.offlinesdk.recognize.RecognizeActivity;
import com.platon.offlinesdk.xtts.XTTSActivity;
import defpackage.cf4;
import defpackage.dib;
import defpackage.i;
import defpackage.mbf;
import defpackage.y6c;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TestActivity extends AppCompatActivity implements mbf.a.c {
    public TextView F;
    public RecyclerView b;
    public mbf.a c;
    public String d;
    public String e;
    public String f;
    public String m;
    public final String a = "AEELog";
    public int C = -1;

    public class a implements OnPermission {
        public a() {
        }

        public void hasPermission(List<String> list, boolean z) {
            StringBuilder sb = new StringBuilder();
            sb.append("SDK获取系统权限成功:");
            sb.append(z);
            for (int i = 0; i < list.size(); i++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("获取到的权限有：");
                sb2.append(list.get(i));
            }
            if (z) {
                dib.getInstance().initSDK(TestActivity.this);
            }
        }

        public void noPermission(List<String> list, boolean z) {
            if (!z) {
                Log.e("AEELog", "onDenied:权限获取失败");
            } else {
                Log.e("AEELog", "onDenied:被永久拒绝授权，请手动授予权限");
                XXPermissions.startPermissionActivity((Context) TestActivity.this, list);
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i.values().length];
            a = iArr;
            try {
                iArr[i.XTTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[i.RECOGNIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void getPermission() {
        XXPermissions.with((Activity) this).permission(y6c.E, y6c.D, "android.permission.INTERNET", y6c.G).request(new a());
    }

    private void jump(Class cls) {
        try {
            startActivity(new Intent(this, (Class<?>) cls));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerview);
        this.b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.F = (TextView) findViewById(R.id.auth);
        mbf.a aVar = new mbf.a();
        this.c = aVar;
        aVar.setListener(this);
        this.b.setAdapter(this.c);
        cf4.getInstance().init(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AiHelper.getInst().unInit();
    }

    @Override // mbf.a.c
    public void onItemClicked(i iVar) {
        if (iVar == i.SDK_INIT) {
            getPermission();
            return;
        }
        if (dib.getInstance().getAuthResult() != 0) {
            this.F.setText("请先初始化SDK");
            return;
        }
        int i = b.a[iVar.ordinal()];
        if (i == 1) {
            jump(XTTSActivity.class);
        } else {
            if (i != 2) {
                return;
            }
            jump(RecognizeActivity.class);
        }
    }
}
