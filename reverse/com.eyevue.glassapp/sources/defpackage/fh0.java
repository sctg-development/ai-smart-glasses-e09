package defpackage;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:completionThreshold", method = "setThreshold", type = AutoCompleteTextView.class), @r01(attribute = "android:popupBackground", method = "setDropDownBackgroundDrawable", type = AutoCompleteTextView.class), @r01(attribute = "android:onDismiss", method = "setOnDismissListener", type = AutoCompleteTextView.class), @r01(attribute = "android:onItemClick", method = "setOnItemClickListener", type = AutoCompleteTextView.class)})
@fpd({fpd.a.LIBRARY})
public class fh0 {

    public class a implements AutoCompleteTextView.Validator {
        public final /* synthetic */ c a;
        public final /* synthetic */ b b;

        public a(c cVar, b bVar) {
            this.a = cVar;
            this.b = bVar;
        }

        @Override // android.widget.AutoCompleteTextView.Validator
        public CharSequence fixText(CharSequence charSequence) {
            b bVar = this.b;
            return bVar != null ? bVar.fixText(charSequence) : charSequence;
        }

        @Override // android.widget.AutoCompleteTextView.Validator
        public boolean isValid(CharSequence charSequence) {
            c cVar = this.a;
            if (cVar != null) {
                return cVar.isValid(charSequence);
            }
            return true;
        }
    }

    public interface b {
        CharSequence fixText(CharSequence charSequence);
    }

    public interface c {
        boolean isValid(CharSequence charSequence);
    }

    @l01(requireAll = false, value = {"android:onItemSelected", "android:onNothingSelected"})
    public static void setOnItemSelectedListener(AutoCompleteTextView autoCompleteTextView, kh.a aVar, kh.c cVar) {
        if (aVar == null && cVar == null) {
            autoCompleteTextView.setOnItemSelectedListener(null);
        } else {
            autoCompleteTextView.setOnItemSelectedListener(new kh.b(aVar, cVar, null));
        }
    }

    @l01(requireAll = false, value = {"android:fixText", "android:isValid"})
    public static void setValidator(AutoCompleteTextView autoCompleteTextView, b bVar, c cVar) {
        if (bVar == null && cVar == null) {
            autoCompleteTextView.setValidator(null);
        } else {
            autoCompleteTextView.setValidator(new a(cVar, bVar));
        }
    }
}
