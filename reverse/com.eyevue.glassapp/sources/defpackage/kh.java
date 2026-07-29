package defpackage;

import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:onItemClick", method = "setOnItemClickListener", type = AdapterView.class), @r01(attribute = "android:onItemLongClick", method = "setOnItemLongClickListener", type = AdapterView.class)})
@w18({@v18(attribute = "android:selectedItemPosition", type = AdapterView.class), @v18(attribute = "android:selection", event = "android:selectedItemPositionAttrChanged", method = "getSelectedItemPosition", type = AdapterView.class)})
@fpd({fpd.a.LIBRARY})
public class kh {

    public interface a {
        void onItemSelected(AdapterView<?> adapterView, View view, int i, long j);
    }

    public static class b implements AdapterView.OnItemSelectedListener {
        public final a a;
        public final c b;
        public final u18 c;

        public b(a aVar, c cVar, u18 u18Var) {
            this.a = aVar;
            this.b = cVar;
            this.c = u18Var;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.onItemSelected(adapterView, view, i, j);
            }
            u18 u18Var = this.c;
            if (u18Var != null) {
                u18Var.onChange();
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
            c cVar = this.b;
            if (cVar != null) {
                cVar.onNothingSelected(adapterView);
            }
            u18 u18Var = this.c;
            if (u18Var != null) {
                u18Var.onChange();
            }
        }
    }

    public interface c {
        void onNothingSelected(AdapterView<?> adapterView);
    }

    @l01(requireAll = false, value = {"android:onItemSelected", "android:onNothingSelected", "android:selectedItemPositionAttrChanged"})
    public static void setOnItemSelectedListener(AdapterView adapterView, a aVar, c cVar, u18 u18Var) {
        if (aVar == null && cVar == null && u18Var == null) {
            adapterView.setOnItemSelectedListener(null);
        } else {
            adapterView.setOnItemSelectedListener(new b(aVar, cVar, u18Var));
        }
    }

    @l01({"android:selectedItemPosition"})
    public static void setSelectedItemPosition(AdapterView adapterView, int i) {
        if (adapterView.getSelectedItemPosition() != i) {
            adapterView.setSelection(i);
        }
    }

    @l01({"android:selection"})
    public static void setSelection(AdapterView adapterView, int i) {
        setSelectedItemPosition(adapterView, i);
    }

    @l01({"android:selection", "android:adapter"})
    public static void setSelection(AdapterView adapterView, int i, Adapter adapter) {
        setSelectedItemPosition(adapterView, i, adapter);
    }

    @l01({"android:selectedItemPosition", "android:adapter"})
    public static void setSelectedItemPosition(AdapterView adapterView, int i, Adapter adapter) {
        if (adapter != adapterView.getAdapter()) {
            adapterView.setAdapter(adapter);
            adapterView.setSelection(i);
        } else if (adapterView.getSelectedItemPosition() != i) {
            adapterView.setSelection(i);
        }
    }
}
