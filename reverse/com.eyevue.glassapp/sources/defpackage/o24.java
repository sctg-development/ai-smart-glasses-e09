package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.eyevue.common.bean.DeviceSettingBean;
import com.eyevue.glassapp.utils.CustomDividerDecoration;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class o24 extends Dialog {
    public static final /* synthetic */ boolean d = false;
    public final Context a;
    public a b;
    public l54 c;

    public interface a {
        void onValue(int value);
    }

    public o24(Context activity, String title, List<DeviceSettingBean> list, int intValue, final a listener) {
        super(activity, R.style.custom_dialog);
        this.a = activity;
        this.b = listener;
        initView(title, list, intValue);
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(17);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = (int) (y30.getScreenWidth(this.a) * 0.8f);
    }

    private void initView(String title, List<DeviceSettingBean> list, int intValue) {
        l54 l54VarInflate = l54.inflate(getLayoutInflater());
        this.c = l54VarInflate;
        setContentView(l54VarInflate.getRoot());
        this.c.c.setText(title);
        m24 m24Var = new m24(this.a, list, intValue);
        this.c.b.setAdapter(m24Var);
        this.c.b.setLayoutManager(new LinearLayoutManager(this.a, 1, true));
        this.c.b.addItemDecoration(new CustomDividerDecoration(this.a, R.color.color_line, 2));
        m24Var.setOnItemClickListener(new m24.c() { // from class: n24
            @Override // m24.c
            public final void click(int i) {
                this.a.lambda$initView$0(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(int i) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.onValue(i);
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCanceledOnTouchOutside(true);
    }
}
