package defpackage;

import android.widget.NumberPicker;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:format", method = "setFormatter", type = NumberPicker.class), @r01(attribute = "android:onScrollStateChange", method = "setOnScrollListener", type = NumberPicker.class)})
@w18({@v18(attribute = "android:value", type = NumberPicker.class)})
@fpd({fpd.a.LIBRARY})
public class d2b {

    public class a implements NumberPicker.OnValueChangeListener {
        public final /* synthetic */ NumberPicker.OnValueChangeListener a;
        public final /* synthetic */ u18 b;

        public a(NumberPicker.OnValueChangeListener onValueChangeListener, u18 u18Var) {
            this.a = onValueChangeListener;
            this.b = u18Var;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public void onValueChange(NumberPicker numberPicker, int i, int i2) {
            NumberPicker.OnValueChangeListener onValueChangeListener = this.a;
            if (onValueChangeListener != null) {
                onValueChangeListener.onValueChange(numberPicker, i, i2);
            }
            this.b.onChange();
        }
    }

    @l01(requireAll = false, value = {"android:onValueChange", "android:valueAttrChanged"})
    public static void setListeners(NumberPicker numberPicker, NumberPicker.OnValueChangeListener onValueChangeListener, u18 u18Var) {
        if (u18Var == null) {
            numberPicker.setOnValueChangedListener(onValueChangeListener);
        } else {
            numberPicker.setOnValueChangedListener(new a(onValueChangeListener, u18Var));
        }
    }

    @l01({"android:value"})
    public static void setValue(NumberPicker numberPicker, int i) {
        if (numberPicker.getValue() != i) {
            numberPicker.setValue(i);
        }
    }
}
