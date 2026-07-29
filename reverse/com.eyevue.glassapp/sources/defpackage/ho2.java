package defpackage;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:buttonTint", method = "setButtonTintList", type = CompoundButton.class), @r01(attribute = "android:onCheckedChanged", method = "setOnCheckedChangeListener", type = CompoundButton.class)})
@w18({@v18(attribute = "android:checked", type = CompoundButton.class)})
@fpd({fpd.a.LIBRARY})
public class ho2 {

    public class a implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ CompoundButton.OnCheckedChangeListener a;
        public final /* synthetic */ u18 b;

        public a(CompoundButton.OnCheckedChangeListener onCheckedChangeListener, u18 u18Var) {
            this.a = onCheckedChangeListener;
            this.b = u18Var;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.a;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(compoundButton, z);
            }
            this.b.onChange();
        }
    }

    @l01({"android:checked"})
    public static void setChecked(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isChecked() != z) {
            compoundButton.setChecked(z);
        }
    }

    @l01(requireAll = false, value = {"android:onCheckedChanged", "android:checkedAttrChanged"})
    public static void setListeners(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, u18 u18Var) {
        if (u18Var == null) {
            compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
        } else {
            compoundButton.setOnCheckedChangeListener(new a(onCheckedChangeListener, u18Var));
        }
    }
}
