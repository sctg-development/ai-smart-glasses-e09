package defpackage;

import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class bp0 extends Dialog {
    public FragmentActivity a;
    public uq3 b;

    public class a implements uq3 {
        public a() {
        }

        @Override // defpackage.uq3
        public void onDestroy(@kya js8 owner) {
            super.onDestroy(owner);
            bp0.this.dismiss();
        }
    }

    public bp0(FragmentActivity activity) {
        super(activity, R.style.EarjoyDialog);
        this.b = new a();
        this.a = activity;
        activity.getLifecycle().addObserver(this.b);
    }

    public FragmentActivity getActivity() {
        return this.a;
    }
}
