package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class afe {
    public static final /* synthetic */ pc8<Object>[] a = {sdd.mutableProperty1(new wpa(afe.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), sdd.mutableProperty1(new wpa(afe.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), sdd.mutableProperty1(new wpa(afe.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), sdd.mutableProperty1(new wpa(afe.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), sdd.mutableProperty1(new wpa(afe.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), sdd.mutableProperty1(new wpa(afe.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), sdd.mutableProperty1(new wpa(afe.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), sdd.mutableProperty1(new wpa(afe.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1)), sdd.mutableProperty1(new wpa(afe.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), sdd.mutableProperty1(new wpa(afe.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), sdd.mutableProperty1(new wpa(afe.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), sdd.mutableProperty1(new wpa(afe.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), sdd.mutableProperty1(new wpa(afe.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), sdd.mutableProperty1(new wpa(afe.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), sdd.mutableProperty1(new wpa(afe.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), sdd.mutableProperty1(new wpa(afe.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), sdd.mutableProperty1(new wpa(afe.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), sdd.mutableProperty1(new wpa(afe.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), sdd.mutableProperty1(new wpa(afe.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), sdd.mutableProperty1(new wpa(afe.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), sdd.mutableProperty1(new wpa(afe.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), sdd.mutableProperty1(new wpa(afe.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), sdd.mutableProperty1(new wpa(afe.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), sdd.mutableProperty1(new wpa(afe.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), sdd.mutableProperty1(new wpa(afe.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), sdd.mutableProperty1(new wpa(afe.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt$ActionPropertyKey$1\n*L\n1#1,1617:1\n*E\n"})
    public static final class a<T> extends ah8 implements wm6<e6<T>, e6<T>, e6<T>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final e6<T> invoke(@k1b e6<T> e6Var, @dza e6<T> e6Var2) {
            String label;
            km6 action;
            if (e6Var == null || (label = e6Var.getLabel()) == null) {
                label = e6Var2.getLabel();
            }
            if (e6Var == null || (action = e6Var.getAction()) == null) {
                action = e6Var2.getAction();
            }
            return new e6<>(label, action);
        }
    }

    public static final class b extends ah8 implements gm6<List<Float>, Boolean> {
        public final /* synthetic */ dm6<Float> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(dm6<Float> dm6Var) {
            super(1);
            this.a = dm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza List<Float> list) {
            boolean z;
            Float fInvoke = this.a.invoke();
            if (fInvoke == null) {
                z = false;
            } else {
                list.add(fInvoke);
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    static {
        yee yeeVar = yee.a;
        yeeVar.getStateDescription();
        yeeVar.getProgressBarRangeInfo();
        yeeVar.getPaneTitle();
        yeeVar.getLiveRegion();
        yeeVar.getFocused();
        yeeVar.getIsTraversalGroup();
        yeeVar.getIsTraversalGroup();
        yeeVar.getContentType$ui_release();
        yeeVar.getContentDataType$ui_release();
        yeeVar.getTraversalIndex();
        yeeVar.getHorizontalScrollAxisRange();
        yeeVar.getVerticalScrollAxisRange();
        yeeVar.getRole();
        yeeVar.getTestTag();
        yeeVar.getTextSubstitution();
        yeeVar.getIsShowingTextSubstitution();
        yeeVar.getEditableText();
        yeeVar.getTextSelectionRange();
        yeeVar.getImeAction();
        yeeVar.getSelected();
        yeeVar.getCollectionInfo();
        yeeVar.getCollectionItemInfo();
        yeeVar.getToggleableState();
        yeeVar.getIsEditable();
        yeeVar.getMaxTextLength();
        lee.a.getCustomActions();
    }

    @dza
    public static final <T> cfe<T> AccessibilityKey(@dza String str) {
        return new cfe<>(str, true);
    }

    private static final <T extends km6<? extends Boolean>> cfe<e6<T>> ActionPropertyKey(String str) {
        return AccessibilityKey(str, a.a);
    }

    public static final void clearTextSubstitution(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getClearTextSubstitution(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void clearTextSubstitution$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        clearTextSubstitution(dfeVar, str, dm6Var);
    }

    public static final void collapse(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getCollapse(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void collapse$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        collapse(dfeVar, str, dm6Var);
    }

    public static final void copyText(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getCopyText(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void copyText$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        copyText(dfeVar, str, dm6Var);
    }

    public static final void cutText(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getCutText(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void cutText$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        cutText(dfeVar, str, dm6Var);
    }

    public static final void dialog(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getIsDialog(), u1h.a);
    }

    public static final void disabled(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getDisabled(), u1h.a);
    }

    public static final void dismiss(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getDismiss(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void dismiss$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        dismiss(dfeVar, str, dm6Var);
    }

    public static final void error(@dza dfe dfeVar, @dza String str) {
        dfeVar.set(yee.a.getError(), str);
    }

    public static final void expand(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getExpand(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void expand$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        expand(dfeVar, str, dm6Var);
    }

    @dza
    public static final e82 getCollectionInfo(@dza dfe dfeVar) {
        return yee.a.getCollectionInfo().getValue(dfeVar, a[20]);
    }

    @dza
    public static final g82 getCollectionItemInfo(@dza dfe dfeVar) {
        return yee.a.getCollectionItemInfo().getValue(dfeVar, a[21]);
    }

    public static final int getContentDataType(@dza dfe dfeVar) {
        return yee.a.getContentDataType$ui_release().getValue(dfeVar, a[8]).m2991unboximpl();
    }

    @dza
    public static final String getContentDescription(@dza dfe dfeVar) {
        return (String) throwSemanticsGetNotSupported();
    }

    @dza
    public static final vw2 getContentType(@dza dfe dfeVar) {
        return yee.a.getContentType$ui_release().getValue(dfeVar, a[7]);
    }

    @dza
    public static final List<pa3> getCustomActions(@dza dfe dfeVar) {
        return lee.a.getCustomActions().getValue(dfeVar, a[25]);
    }

    @dza
    public static final iz getEditableText(@dza dfe dfeVar) {
        return yee.a.getEditableText().getValue(dfeVar, a[16]);
    }

    public static final boolean getFocused(@dza dfe dfeVar) {
        return yee.a.getFocused().getValue(dfeVar, a[4]).booleanValue();
    }

    @dza
    public static final p8e getHorizontalScrollAxisRange(@dza dfe dfeVar) {
        return yee.a.getHorizontalScrollAxisRange().getValue(dfeVar, a[10]);
    }

    @qz3(message = "Pass the ImeAction to onImeAction instead.")
    public static final int getImeAction(@dza dfe dfeVar) {
        return yee.a.getImeAction().getValue(dfeVar, a[18]).m4348unboximpl();
    }

    @qz3(message = "Pass the ImeAction to onImeAction instead.")
    public static /* synthetic */ void getImeAction$annotations(dfe dfeVar) {
    }

    public static final int getLiveRegion(@dza dfe dfeVar) {
        return yee.a.getLiveRegion().getValue(dfeVar, a[3]).m5156unboximpl();
    }

    public static final int getMaxTextLength(@dza dfe dfeVar) {
        return yee.a.getMaxTextLength().getValue(dfeVar, a[24]).intValue();
    }

    @dza
    public static final String getPaneTitle(@dza dfe dfeVar) {
        return yee.a.getPaneTitle().getValue(dfeVar, a[2]);
    }

    @dza
    public static final nwc getProgressBarRangeInfo(@dza dfe dfeVar) {
        return yee.a.getProgressBarRangeInfo().getValue(dfeVar, a[1]);
    }

    public static final int getRole(@dza dfe dfeVar) {
        return yee.a.getRole().getValue(dfeVar, a[12]).m770unboximpl();
    }

    public static final void getScrollViewportLength(@dza dfe dfeVar, @k1b String str, @dza dm6<Float> dm6Var) {
        dfeVar.set(lee.a.getGetScrollViewportLength(), new e6(str, new b(dm6Var)));
    }

    public static /* synthetic */ void getScrollViewportLength$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        getScrollViewportLength(dfeVar, str, dm6Var);
    }

    public static final boolean getSelected(@dza dfe dfeVar) {
        return yee.a.getSelected().getValue(dfeVar, a[19]).booleanValue();
    }

    @dza
    public static final String getStateDescription(@dza dfe dfeVar) {
        return yee.a.getStateDescription().getValue(dfeVar, a[0]);
    }

    @dza
    public static final String getTestTag(@dza dfe dfeVar) {
        return yee.a.getTestTag().getValue(dfeVar, a[13]);
    }

    @dza
    public static final iz getText(@dza dfe dfeVar) {
        return (iz) throwSemanticsGetNotSupported();
    }

    public static final void getTextLayoutResult(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super List<d5g>, Boolean> gm6Var) {
        dfeVar.set(lee.a.getGetTextLayoutResult(), new e6(str, gm6Var));
    }

    public static /* synthetic */ void getTextLayoutResult$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        getTextLayoutResult(dfeVar, str, gm6Var);
    }

    public static final long getTextSelectionRange(@dza dfe dfeVar) {
        return yee.a.getTextSelectionRange().getValue(dfeVar, a[17]).m1557unboximpl();
    }

    @dza
    public static final iz getTextSubstitution(@dza dfe dfeVar) {
        return yee.a.getTextSubstitution().getValue(dfeVar, a[14]);
    }

    @dza
    public static final ydg getToggleableState(@dza dfe dfeVar) {
        return yee.a.getToggleableState().getValue(dfeVar, a[22]);
    }

    public static final float getTraversalIndex(@dza dfe dfeVar) {
        return yee.a.getTraversalIndex().getValue(dfeVar, a[9]).floatValue();
    }

    @dza
    public static final p8e getVerticalScrollAxisRange(@dza dfe dfeVar) {
        return yee.a.getVerticalScrollAxisRange().getValue(dfeVar, a[11]);
    }

    public static final void heading(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getHeading(), u1h.a);
    }

    public static final void indexForKey(@dza dfe dfeVar, @dza gm6<Object, Integer> gm6Var) {
        dfeVar.set(yee.a.getIndexForKey(), gm6Var);
    }

    public static final void insertTextAtCursor(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super iz, Boolean> gm6Var) {
        dfeVar.set(lee.a.getInsertTextAtCursor(), new e6(str, gm6Var));
    }

    public static /* synthetic */ void insertTextAtCursor$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        insertTextAtCursor(dfeVar, str, gm6Var);
    }

    @o55
    public static final void invisibleToUser(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getInvisibleToUser(), u1h.a);
    }

    public static final boolean isContainer(@dza dfe dfeVar) {
        return yee.a.getIsTraversalGroup().getValue(dfeVar, a[5]).booleanValue();
    }

    @qz3(message = "Use `isTraversalGroup` instead.", replaceWith = @bkd(expression = "isTraversalGroup", imports = {}))
    public static /* synthetic */ void isContainer$annotations(dfe dfeVar) {
    }

    public static final boolean isEditable(@dza dfe dfeVar) {
        return yee.a.getIsEditable().getValue(dfeVar, a[23]).booleanValue();
    }

    public static final boolean isShowingTextSubstitution(@dza dfe dfeVar) {
        return yee.a.getIsShowingTextSubstitution().getValue(dfeVar, a[15]).booleanValue();
    }

    public static final boolean isTraversalGroup(@dza dfe dfeVar) {
        return yee.a.getIsTraversalGroup().getValue(dfeVar, a[6]).booleanValue();
    }

    public static final void onAutofillText(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super iz, Boolean> gm6Var) {
        dfeVar.set(lee.a.getOnAutofillText$ui_release(), new e6(str, gm6Var));
    }

    public static /* synthetic */ void onAutofillText$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        onAutofillText(dfeVar, str, gm6Var);
    }

    public static final void onClick(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getOnClick(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void onClick$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        onClick(dfeVar, str, dm6Var);
    }

    /* JADX INFO: renamed from: onImeAction-9UiTYpY, reason: not valid java name */
    public static final void m122onImeAction9UiTYpY(@dza dfe dfeVar, int i, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(yee.a.getImeAction(), sj7.m4342boximpl(i));
        dfeVar.set(lee.a.getOnImeAction(), new e6(str, dm6Var));
    }

    /* JADX INFO: renamed from: onImeAction-9UiTYpY$default, reason: not valid java name */
    public static /* synthetic */ void m123onImeAction9UiTYpY$default(dfe dfeVar, int i, String str, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        m122onImeAction9UiTYpY(dfeVar, i, str, dm6Var);
    }

    public static final void onLongClick(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getOnLongClick(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void onLongClick$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        onLongClick(dfeVar, str, dm6Var);
    }

    public static final void pageDown(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getPageDown(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void pageDown$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        pageDown(dfeVar, str, dm6Var);
    }

    public static final void pageLeft(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getPageLeft(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void pageLeft$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        pageLeft(dfeVar, str, dm6Var);
    }

    public static final void pageRight(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getPageRight(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void pageRight$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        pageRight(dfeVar, str, dm6Var);
    }

    public static final void pageUp(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getPageUp(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void pageUp$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        pageUp(dfeVar, str, dm6Var);
    }

    public static final void password(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getPassword(), u1h.a);
    }

    public static final void pasteText(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getPasteText(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void pasteText$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        pasteText(dfeVar, str, dm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Use `SemanticsPropertyReceiver.onImeAction` instead.", replaceWith = @bkd(expression = "onImeAction(imeActionType = ImeAction.Default, label = label, action = action)", imports = {"androidx.compose.ui.semantics.onImeAction", "androidx.compose.ui.text.input.ImeAction"}))
    public static final void performImeAction(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getOnImeAction(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void performImeAction$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        performImeAction(dfeVar, str, dm6Var);
    }

    public static final void popup(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getIsPopup(), u1h.a);
    }

    public static final void requestFocus(@dza dfe dfeVar, @k1b String str, @k1b dm6<Boolean> dm6Var) {
        dfeVar.set(lee.a.getRequestFocus(), new e6(str, dm6Var));
    }

    public static /* synthetic */ void requestFocus$default(dfe dfeVar, String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        requestFocus(dfeVar, str, dm6Var);
    }

    public static final void scrollBy(@dza dfe dfeVar, @k1b String str, @k1b wm6<? super Float, ? super Float, Boolean> wm6Var) {
        dfeVar.set(lee.a.getScrollBy(), new e6(str, wm6Var));
    }

    public static /* synthetic */ void scrollBy$default(dfe dfeVar, String str, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        scrollBy(dfeVar, str, wm6Var);
    }

    public static final void scrollByOffset(@dza dfe dfeVar, @dza wm6<? super kib, ? super uy2<? super kib>, ? extends Object> wm6Var) {
        dfeVar.set(lee.a.getScrollByOffset(), wm6Var);
    }

    public static final void scrollToIndex(@dza dfe dfeVar, @k1b String str, @dza gm6<? super Integer, Boolean> gm6Var) {
        dfeVar.set(lee.a.getScrollToIndex(), new e6(str, gm6Var));
    }

    public static /* synthetic */ void scrollToIndex$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        scrollToIndex(dfeVar, str, gm6Var);
    }

    public static final void selectableGroup(@dza dfe dfeVar) {
        dfeVar.set(yee.a.getSelectableGroup(), u1h.a);
    }

    public static final void setCollectionInfo(@dza dfe dfeVar, @dza e82 e82Var) {
        yee.a.getCollectionInfo().setValue(dfeVar, a[20], e82Var);
    }

    public static final void setCollectionItemInfo(@dza dfe dfeVar, @dza g82 g82Var) {
        yee.a.getCollectionItemInfo().setValue(dfeVar, a[21], g82Var);
    }

    public static final void setContainer(@dza dfe dfeVar, boolean z) {
        yee.a.getIsTraversalGroup().setValue(dfeVar, a[5], Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: setContentDataType-NTL_tik, reason: not valid java name */
    public static final void m124setContentDataTypeNTL_tik(@dza dfe dfeVar, int i) {
        yee.a.getContentDataType$ui_release().setValue(dfeVar, a[8], kv2.m2985boximpl(i));
    }

    public static final void setContentDescription(@dza dfe dfeVar, @dza String str) {
        dfeVar.set(yee.a.getContentDescription(), s82.listOf(str));
    }

    public static final void setContentType(@dza dfe dfeVar, @dza vw2 vw2Var) {
        yee.a.getContentType$ui_release().setValue(dfeVar, a[7], vw2Var);
    }

    public static final void setCustomActions(@dza dfe dfeVar, @dza List<pa3> list) {
        lee.a.getCustomActions().setValue(dfeVar, a[25], list);
    }

    public static final void setEditable(@dza dfe dfeVar, boolean z) {
        yee.a.getIsEditable().setValue(dfeVar, a[23], Boolean.valueOf(z));
    }

    public static final void setEditableText(@dza dfe dfeVar, @dza iz izVar) {
        yee.a.getEditableText().setValue(dfeVar, a[16], izVar);
    }

    public static final void setFocused(@dza dfe dfeVar, boolean z) {
        yee.a.getFocused().setValue(dfeVar, a[4], Boolean.valueOf(z));
    }

    public static final void setHorizontalScrollAxisRange(@dza dfe dfeVar, @dza p8e p8eVar) {
        yee.a.getHorizontalScrollAxisRange().setValue(dfeVar, a[10], p8eVar);
    }

    @qz3(message = "Pass the ImeAction to onImeAction instead.")
    /* JADX INFO: renamed from: setImeAction-4L7nppU, reason: not valid java name */
    public static final void m125setImeAction4L7nppU(@dza dfe dfeVar, int i) {
        yee.a.getImeAction().setValue(dfeVar, a[18], sj7.m4342boximpl(i));
    }

    /* JADX INFO: renamed from: setLiveRegion-hR3wRGc, reason: not valid java name */
    public static final void m126setLiveRegionhR3wRGc(@dza dfe dfeVar, int i) {
        yee.a.getLiveRegion().setValue(dfeVar, a[3], wy8.m5150boximpl(i));
    }

    public static final void setMaxTextLength(@dza dfe dfeVar, int i) {
        yee.a.getMaxTextLength().setValue(dfeVar, a[24], Integer.valueOf(i));
    }

    public static final void setPaneTitle(@dza dfe dfeVar, @dza String str) {
        yee.a.getPaneTitle().setValue(dfeVar, a[2], str);
    }

    public static final void setProgress(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super Float, Boolean> gm6Var) {
        dfeVar.set(lee.a.getSetProgress(), new e6(str, gm6Var));
    }

    public static /* synthetic */ void setProgress$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        setProgress(dfeVar, str, gm6Var);
    }

    public static final void setProgressBarRangeInfo(@dza dfe dfeVar, @dza nwc nwcVar) {
        yee.a.getProgressBarRangeInfo().setValue(dfeVar, a[1], nwcVar);
    }

    /* JADX INFO: renamed from: setRole-kuIjeqM, reason: not valid java name */
    public static final void m127setRolekuIjeqM(@dza dfe dfeVar, int i) {
        yee.a.getRole().setValue(dfeVar, a[12], asd.m764boximpl(i));
    }

    public static final void setSelected(@dza dfe dfeVar, boolean z) {
        yee.a.getSelected().setValue(dfeVar, a[19], Boolean.valueOf(z));
    }

    public static final void setSelection(@dza dfe dfeVar, @k1b String str, @k1b an6<? super Integer, ? super Integer, ? super Boolean, Boolean> an6Var) {
        dfeVar.set(lee.a.getSetSelection(), new e6(str, an6Var));
    }

    public static /* synthetic */ void setSelection$default(dfe dfeVar, String str, an6 an6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        setSelection(dfeVar, str, an6Var);
    }

    public static final void setShowingTextSubstitution(@dza dfe dfeVar, boolean z) {
        yee.a.getIsShowingTextSubstitution().setValue(dfeVar, a[15], Boolean.valueOf(z));
    }

    public static final void setStateDescription(@dza dfe dfeVar, @dza String str) {
        yee.a.getStateDescription().setValue(dfeVar, a[0], str);
    }

    public static final void setTestTag(@dza dfe dfeVar, @dza String str) {
        yee.a.getTestTag().setValue(dfeVar, a[13], str);
    }

    public static final void setText(@dza dfe dfeVar, @dza iz izVar) {
        dfeVar.set(yee.a.getText(), s82.listOf(izVar));
    }

    public static /* synthetic */ void setText$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        setText(dfeVar, str, gm6Var);
    }

    /* JADX INFO: renamed from: setTextSelectionRange-FDrldGo, reason: not valid java name */
    public static final void m128setTextSelectionRangeFDrldGo(@dza dfe dfeVar, long j) {
        yee.a.getTextSelectionRange().setValue(dfeVar, a[17], e6g.m1541boximpl(j));
    }

    public static final void setTextSubstitution(@dza dfe dfeVar, @dza iz izVar) {
        yee.a.getTextSubstitution().setValue(dfeVar, a[14], izVar);
    }

    public static /* synthetic */ void setTextSubstitution$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        setTextSubstitution(dfeVar, str, gm6Var);
    }

    public static final void setToggleableState(@dza dfe dfeVar, @dza ydg ydgVar) {
        yee.a.getToggleableState().setValue(dfeVar, a[22], ydgVar);
    }

    public static final void setTraversalGroup(@dza dfe dfeVar, boolean z) {
        yee.a.getIsTraversalGroup().setValue(dfeVar, a[6], Boolean.valueOf(z));
    }

    public static final void setTraversalIndex(@dza dfe dfeVar, float f) {
        yee.a.getTraversalIndex().setValue(dfeVar, a[9], Float.valueOf(f));
    }

    public static final void setVerticalScrollAxisRange(@dza dfe dfeVar, @dza p8e p8eVar) {
        yee.a.getVerticalScrollAxisRange().setValue(dfeVar, a[11], p8eVar);
    }

    public static final void showTextSubstitution(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super Boolean, Boolean> gm6Var) {
        dfeVar.set(lee.a.getShowTextSubstitution(), new e6(str, gm6Var));
    }

    public static /* synthetic */ void showTextSubstitution$default(dfe dfeVar, String str, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        showTextSubstitution(dfeVar, str, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T throwSemanticsGetNotSupported() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    @dza
    public static final <T> cfe<T> AccessibilityKey(@dza String str, @dza wm6<? super T, ? super T, ? extends T> wm6Var) {
        return new cfe<>(str, true, wm6Var);
    }

    public static final void setText(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super iz, Boolean> gm6Var) {
        dfeVar.set(lee.a.getSetText(), new e6(str, gm6Var));
    }

    public static final void setTextSubstitution(@dza dfe dfeVar, @k1b String str, @k1b gm6<? super iz, Boolean> gm6Var) {
        dfeVar.set(lee.a.getSetTextSubstitution(), new e6(str, gm6Var));
    }
}
