package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public class eoh extends bp0 {
    public static final /* synthetic */ boolean d = false;
    public boolean c;

    public eoh(FragmentActivity activity) {
        super(activity);
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        window.getAttributes().width = -1;
    }

    private void initView() {
        setContentView(R.layout.dialog_voice_mode_list);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_waiting);
    }

    @Override // android.app.Dialog
    public void setContentView(@kya View view) {
        super.setContentView(view);
        adjustWindow();
    }
}
