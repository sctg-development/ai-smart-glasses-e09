package defpackage;

import android.widget.RadioGroup;

/* JADX INFO: loaded from: classes3.dex */
@w18({@v18(attribute = "android:checkedButton", method = "getCheckedRadioButtonId", type = RadioGroup.class)})
@fpd({fpd.a.LIBRARY})
public class i6d {

    public class a implements RadioGroup.OnCheckedChangeListener {
        public final /* synthetic */ RadioGroup.OnCheckedChangeListener a;
        public final /* synthetic */ u18 b;

        public a(RadioGroup.OnCheckedChangeListener onCheckedChangeListener, u18 u18Var) {
            this.a = onCheckedChangeListener;
            this.b = u18Var;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            RadioGroup.OnCheckedChangeListener onCheckedChangeListener = this.a;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(radioGroup, i);
            }
            this.b.onChange();
        }
    }

    @l01({"android:checkedButton"})
    public static void setCheckedButton(RadioGroup radioGroup, int i) {
        if (i != radioGroup.getCheckedRadioButtonId()) {
            radioGroup.check(i);
        }
    }

    @l01(requireAll = false, value = {"android:onCheckedChanged", "android:checkedButtonAttrChanged"})
    public static void setListeners(RadioGroup radioGroup, RadioGroup.OnCheckedChangeListener onCheckedChangeListener, u18 u18Var) {
        if (u18Var == null) {
            radioGroup.setOnCheckedChangeListener(onCheckedChangeListener);
        } else {
            radioGroup.setOnCheckedChangeListener(new a(onCheckedChangeListener, u18Var));
        }
    }
}
