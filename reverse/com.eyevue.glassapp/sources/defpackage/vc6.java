package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n+ 2 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 3 Synchronization.jvm.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n420#2:433\n421#2,9:435\n420#2:444\n421#2,7:446\n428#2,2:454\n26#3:434\n26#3:445\n1#4:453\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n*L\n189#1:433\n189#1:435,9\n205#1:444\n205#1:446,7\n205#1:454,2\n189#1:434\n205#1:445\n*E\n"})
public final class vc6 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final zvb<List<fc6>, Object> firstImmediatelyAvailable(List<? extends fc6> list, iwg iwgVar, ma0 ma0Var, wfc wfcVar, gm6<? super iwg, ? extends Object> gm6Var) {
        Object objLoadBlocking;
        Object objM3125constructorimpl;
        int size = list.size();
        List listMutableListOf = null;
        for (int i = 0; i < size; i++) {
            fc6 fc6Var = list.get(i);
            int iMo1789getLoadingStrategyPKNRLFQ = fc6Var.mo1789getLoadingStrategyPKNRLFQ();
            wc6.a aVar = wc6.b;
            if (wc6.m5017equalsimpl0(iMo1789getLoadingStrategyPKNRLFQ, aVar.m5022getBlockingPKNRLFQ())) {
                synchronized (ma0Var.d) {
                    try {
                        ma0.b bVar = new ma0.b(fc6Var, wfcVar.getCacheKey());
                        ma0.a aVar2 = (ma0.a) ma0Var.b.get(bVar);
                        if (aVar2 == null) {
                            aVar2 = (ma0.a) ma0Var.c.get(bVar);
                        }
                        if (aVar2 != null) {
                            objLoadBlocking = aVar2.m3252unboximpl();
                        } else {
                            u1h u1hVar = u1h.a;
                            try {
                                objLoadBlocking = wfcVar.loadBlocking(fc6Var);
                                ma0.put$default(ma0Var, fc6Var, wfcVar, objLoadBlocking, false, 8, null);
                            } catch (Exception e) {
                                throw new IllegalStateException("Unable to load font " + fc6Var, e);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objLoadBlocking != null) {
                    return rtg.to(listMutableListOf, pd6.m3852synthesizeTypefaceFxwP2eA(iwgVar.m2339getFontSynthesisGVVA2EU(), objLoadBlocking, fc6Var, iwgVar.getFontWeight(), iwgVar.m2338getFontStyle_LCdwA()));
                }
                throw new IllegalStateException("Unable to load font " + fc6Var);
            }
            if (wc6.m5017equalsimpl0(iMo1789getLoadingStrategyPKNRLFQ, aVar.m5023getOptionalLocalPKNRLFQ())) {
                synchronized (ma0Var.d) {
                    try {
                        ma0.b bVar2 = new ma0.b(fc6Var, wfcVar.getCacheKey());
                        ma0.a aVar3 = (ma0.a) ma0Var.b.get(bVar2);
                        if (aVar3 == null) {
                            aVar3 = (ma0.a) ma0Var.c.get(bVar2);
                        }
                        if (aVar3 != null) {
                            objM3125constructorimpl = aVar3.m3252unboximpl();
                        } else {
                            u1h u1hVar2 = u1h.a;
                            try {
                                lpd.a aVar4 = lpd.b;
                                objM3125constructorimpl = lpd.m3125constructorimpl(wfcVar.loadBlocking(fc6Var));
                            } catch (Throwable th2) {
                                lpd.a aVar5 = lpd.b;
                                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th2));
                            }
                            if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
                                objM3125constructorimpl = null;
                            }
                            ma0.put$default(ma0Var, fc6Var, wfcVar, objM3125constructorimpl, false, 8, null);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (objM3125constructorimpl != null) {
                    return rtg.to(listMutableListOf, pd6.m3852synthesizeTypefaceFxwP2eA(iwgVar.m2339getFontSynthesisGVVA2EU(), objM3125constructorimpl, fc6Var, iwgVar.getFontWeight(), iwgVar.m2338getFontStyle_LCdwA()));
                }
            } else {
                if (!wc6.m5017equalsimpl0(iMo1789getLoadingStrategyPKNRLFQ, aVar.m5021getAsyncPKNRLFQ())) {
                    throw new IllegalStateException("Unknown font type " + fc6Var);
                }
                ma0.a aVarM3244get1ASDuI8 = ma0Var.m3244get1ASDuI8(fc6Var, wfcVar);
                if (aVarM3244get1ASDuI8 != null) {
                    if (!ma0.a.m3250isPermanentFailureimpl(aVarM3244get1ASDuI8.m3252unboximpl()) && aVarM3244get1ASDuI8.m3252unboximpl() != null) {
                        return rtg.to(listMutableListOf, pd6.m3852synthesizeTypefaceFxwP2eA(iwgVar.m2339getFontSynthesisGVVA2EU(), aVarM3244get1ASDuI8.m3252unboximpl(), fc6Var, iwgVar.getFontWeight(), iwgVar.m2338getFontStyle_LCdwA()));
                    }
                } else if (listMutableListOf == null) {
                    listMutableListOf = t82.mutableListOf(fc6Var);
                } else {
                    listMutableListOf.add(fc6Var);
                }
            }
        }
        return rtg.to(listMutableListOf, gm6Var.invoke(iwgVar));
    }
}
