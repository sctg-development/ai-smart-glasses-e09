package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.eyevue.common.bean.RepeatBean;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class em extends Dialog {
    public static final /* synthetic */ boolean c = false;
    public final Context a;
    public b b;

    public class a implements dm.b {
        public a() {
        }

        @Override // dm.b
        public void click(RepeatBean repeatBean) {
            em.this.dismiss();
            em.this.b.onOk(repeatBean);
        }
    }

    public interface b {
        void onOk(RepeatBean repeatBean);
    }

    public em(Context activity, final b listener) {
        super(activity, R.style.custom_dialog);
        this.a = activity;
        this.b = listener;
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
    }

    private void initView() {
        g34 g34VarInflate = g34.inflate(getLayoutInflater());
        setContentView(g34VarInflate.getRoot());
        List<RepeatBean> listAsList = Arrays.asList(new RepeatBean(0, getContext().getString(R.string.string_alarm_repeat_type_none)), new RepeatBean(2, getContext().getString(R.string.string_alarm_repeat_type_day)), new RepeatBean(3, getContext().getString(R.string.string_alarm_repeat_type_week)), new RepeatBean(4, getContext().getString(R.string.string_alarm_repeat_type_month)));
        dm dmVar = new dm(this.a);
        g34VarInflate.b.setAdapter(dmVar);
        dmVar.setData(listAsList);
        g34VarInflate.b.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
        dmVar.setOnItemClickListener(new a());
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCanceledOnTouchOutside(true);
    }
}
