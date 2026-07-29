package defpackage;

import android.util.Log;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,143:1\n151#2,3:144\n33#2,4:147\n154#2,2:151\n38#2:153\n156#2:154\n37#3,2:155\n26#4:157\n26#4:158\n26#4:159\n26#4:160\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n*L\n94#1:144,3\n94#1:147,4\n94#1:151,2\n94#1:153\n94#1:154\n94#1:155,2\n107#1:157\n108#1:158\n109#1:159\n110#1:160\n*E\n"})
public final class ro {
    @smd(26)
    @o55
    public static final void performAutofill(@dza po poVar, @dza SparseArray<AutofillValue> sparseArray) {
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValue = sparseArray.get(iKeyAt);
            rk0 rk0Var = rk0.a;
            if (rk0Var.isText(autofillValue)) {
                poVar.getAutofillTree().performAutofill(iKeyAt, rk0Var.textValue(autofillValue).toString());
            } else {
                if (rk0Var.isDate(autofillValue)) {
                    throw new bza("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (rk0Var.isList(autofillValue)) {
                    throw new bza("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (rk0Var.isToggle(autofillValue)) {
                    throw new bza("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    @smd(26)
    @o55
    public static final void populateViewStructure(@dza po poVar, @dza ViewStructure viewStructure) {
        int iAddChildCount = qk0.a.addChildCount(viewStructure, poVar.getAutofillTree().getChildren().size());
        for (Map.Entry<Integer, vk0> entry : poVar.getAutofillTree().getChildren().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            vk0 value = entry.getValue();
            qk0 qk0Var = qk0.a;
            ViewStructure viewStructureNewChild = qk0Var.newChild(viewStructure, iAddChildCount);
            if (viewStructureNewChild != null) {
                rk0 rk0Var = rk0.a;
                AutofillId autofillId = rk0Var.getAutofillId(viewStructure);
                t08.checkNotNull(autofillId);
                rk0Var.setAutofillId(viewStructureNewChild, autofillId, iIntValue);
                qk0Var.setId(viewStructureNewChild, iIntValue, poVar.getView().getContext().getPackageName(), null, null);
                rk0Var.setAutofillType(viewStructureNewChild, kv2.b.m2996getTextA48pgw8());
                List<xk0> autofillTypes = value.getAutofillTypes();
                ArrayList arrayList = new ArrayList(autofillTypes.size());
                int size = autofillTypes.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(qo.getAndroidType(autofillTypes.get(i)));
                }
                rk0Var.setAutofillHints(viewStructureNewChild, (String[]) arrayList.toArray(new String[0]));
                ocd boundingBox = value.getBoundingBox();
                if (boundingBox == null) {
                    Log.w("Autofill Warning", "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? ");
                } else {
                    int iRound = Math.round(boundingBox.getLeft());
                    int iRound2 = Math.round(boundingBox.getTop());
                    int iRound3 = Math.round(boundingBox.getRight());
                    qk0.a.setDimens(viewStructureNewChild, iRound, iRound2, 0, 0, iRound3 - iRound, Math.round(boundingBox.getBottom()) - iRound2);
                }
            }
            iAddChildCount++;
        }
    }
}
