package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class oz3 {
    public static final boolean j = true;
    public ju2 a;
    public ju2 d;
    public boolean b = true;
    public boolean c = true;
    public ArrayList<nrh> e = new ArrayList<>();
    public ArrayList<pud> f = new ArrayList<>();
    public wt0.b g = null;
    public wt0.a h = new wt0.a();
    public ArrayList<pud> i = new ArrayList<>();

    public oz3(ju2 ju2Var) {
        this.a = ju2Var;
        this.d = ju2Var;
    }

    private void applyGroup(pz3 pz3Var, int i, int i2, pz3 pz3Var2, ArrayList<pud> arrayList, pud pudVar) {
        nrh nrhVar = pz3Var.d;
        if (nrhVar.c == null) {
            ju2 ju2Var = this.a;
            if (nrhVar == ju2Var.e || nrhVar == ju2Var.f) {
                return;
            }
            if (pudVar == null) {
                pudVar = new pud(nrhVar, i2);
                arrayList.add(pudVar);
            }
            nrhVar.c = pudVar;
            pudVar.add(nrhVar);
            for (jz3 jz3Var : nrhVar.h.k) {
                if (jz3Var instanceof pz3) {
                    applyGroup((pz3) jz3Var, i, 0, pz3Var2, arrayList, pudVar);
                }
            }
            for (jz3 jz3Var2 : nrhVar.i.k) {
                if (jz3Var2 instanceof pz3) {
                    applyGroup((pz3) jz3Var2, i, 1, pz3Var2, arrayList, pudVar);
                }
            }
            if (i == 1 && (nrhVar instanceof mdh)) {
                for (jz3 jz3Var3 : ((mdh) nrhVar).k.k) {
                    if (jz3Var3 instanceof pz3) {
                        applyGroup((pz3) jz3Var3, i, 2, pz3Var2, arrayList, pudVar);
                    }
                }
            }
            for (pz3 pz3Var3 : nrhVar.h.l) {
                if (pz3Var3 == pz3Var2) {
                    pudVar.b = true;
                }
                applyGroup(pz3Var3, i, 0, pz3Var2, arrayList, pudVar);
            }
            for (pz3 pz3Var4 : nrhVar.i.l) {
                if (pz3Var4 == pz3Var2) {
                    pudVar.b = true;
                }
                applyGroup(pz3Var4, i, 1, pz3Var2, arrayList, pudVar);
            }
            if (i == 1 && (nrhVar instanceof mdh)) {
                Iterator<pz3> it = ((mdh) nrhVar).k.l.iterator();
                while (it.hasNext()) {
                    applyGroup(it.next(), i, 2, pz3Var2, arrayList, pudVar);
                }
            }
        }
    }

    private boolean basicMeasureWidgets(ju2 ju2Var) {
        int width;
        iu2.b bVar;
        int height;
        iu2.b bVar2;
        iu2.b bVar3;
        iu2.b bVar4;
        for (iu2 iu2Var : ju2Var.A1) {
            iu2.b[] bVarArr = iu2Var.b0;
            iu2.b bVar5 = bVarArr[0];
            iu2.b bVar6 = bVarArr[1];
            if (iu2Var.getVisibility() == 8) {
                iu2Var.a = true;
            } else {
                if (iu2Var.B < 1.0f && bVar5 == iu2.b.MATCH_CONSTRAINT) {
                    iu2Var.w = 2;
                }
                if (iu2Var.E < 1.0f && bVar6 == iu2.b.MATCH_CONSTRAINT) {
                    iu2Var.x = 2;
                }
                if (iu2Var.getDimensionRatio() > 0.0f) {
                    iu2.b bVar7 = iu2.b.MATCH_CONSTRAINT;
                    if (bVar5 == bVar7 && (bVar6 == iu2.b.WRAP_CONTENT || bVar6 == iu2.b.FIXED)) {
                        iu2Var.w = 3;
                    } else if (bVar6 == bVar7 && (bVar5 == iu2.b.WRAP_CONTENT || bVar5 == iu2.b.FIXED)) {
                        iu2Var.x = 3;
                    } else if (bVar5 == bVar7 && bVar6 == bVar7) {
                        if (iu2Var.w == 0) {
                            iu2Var.w = 3;
                        }
                        if (iu2Var.x == 0) {
                            iu2Var.x = 3;
                        }
                    }
                }
                iu2.b bVar8 = iu2.b.MATCH_CONSTRAINT;
                if (bVar5 == bVar8 && iu2Var.w == 1 && (iu2Var.Q.f == null || iu2Var.S.f == null)) {
                    bVar5 = iu2.b.WRAP_CONTENT;
                }
                iu2.b bVar9 = bVar5;
                if (bVar6 == bVar8 && iu2Var.x == 1 && (iu2Var.R.f == null || iu2Var.T.f == null)) {
                    bVar6 = iu2.b.WRAP_CONTENT;
                }
                iu2.b bVar10 = bVar6;
                a97 a97Var = iu2Var.e;
                a97Var.d = bVar9;
                int i = iu2Var.w;
                a97Var.a = i;
                mdh mdhVar = iu2Var.f;
                mdhVar.d = bVar10;
                int i2 = iu2Var.x;
                mdhVar.a = i2;
                iu2.b bVar11 = iu2.b.MATCH_PARENT;
                if ((bVar9 == bVar11 || bVar9 == iu2.b.FIXED || bVar9 == iu2.b.WRAP_CONTENT) && (bVar10 == bVar11 || bVar10 == iu2.b.FIXED || bVar10 == iu2.b.WRAP_CONTENT)) {
                    int width2 = iu2Var.getWidth();
                    if (bVar9 == bVar11) {
                        width = (ju2Var.getWidth() - iu2Var.Q.g) - iu2Var.S.g;
                        bVar = iu2.b.FIXED;
                    } else {
                        width = width2;
                        bVar = bVar9;
                    }
                    int height2 = iu2Var.getHeight();
                    if (bVar10 == bVar11) {
                        height = (ju2Var.getHeight() - iu2Var.R.g) - iu2Var.T.g;
                        bVar2 = iu2.b.FIXED;
                    } else {
                        height = height2;
                        bVar2 = bVar10;
                    }
                    measure(iu2Var, bVar, width, bVar2, height);
                    iu2Var.e.e.resolve(iu2Var.getWidth());
                    iu2Var.f.e.resolve(iu2Var.getHeight());
                    iu2Var.a = true;
                } else {
                    if (bVar9 == bVar8 && (bVar10 == (bVar4 = iu2.b.WRAP_CONTENT) || bVar10 == iu2.b.FIXED)) {
                        if (i == 3) {
                            if (bVar10 == bVar4) {
                                measure(iu2Var, bVar4, 0, bVar4, 0);
                            }
                            int height3 = iu2Var.getHeight();
                            int i3 = (int) ((height3 * iu2Var.f0) + 0.5f);
                            iu2.b bVar12 = iu2.b.FIXED;
                            measure(iu2Var, bVar12, i3, bVar12, height3);
                            iu2Var.e.e.resolve(iu2Var.getWidth());
                            iu2Var.f.e.resolve(iu2Var.getHeight());
                            iu2Var.a = true;
                        } else if (i == 1) {
                            measure(iu2Var, bVar4, 0, bVar10, 0);
                            iu2Var.e.e.m = iu2Var.getWidth();
                        } else if (i == 2) {
                            iu2.b bVar13 = ju2Var.b0[0];
                            iu2.b bVar14 = iu2.b.FIXED;
                            if (bVar13 == bVar14 || bVar13 == bVar11) {
                                measure(iu2Var, bVar14, (int) ((iu2Var.B * ju2Var.getWidth()) + 0.5f), bVar10, iu2Var.getHeight());
                                iu2Var.e.e.resolve(iu2Var.getWidth());
                                iu2Var.f.e.resolve(iu2Var.getHeight());
                                iu2Var.a = true;
                            }
                        } else {
                            cu2[] cu2VarArr = iu2Var.Y;
                            if (cu2VarArr[0].f == null || cu2VarArr[1].f == null) {
                                measure(iu2Var, bVar4, 0, bVar10, 0);
                                iu2Var.e.e.resolve(iu2Var.getWidth());
                                iu2Var.f.e.resolve(iu2Var.getHeight());
                                iu2Var.a = true;
                            }
                        }
                    }
                    if (bVar10 == bVar8 && (bVar9 == (bVar3 = iu2.b.WRAP_CONTENT) || bVar9 == iu2.b.FIXED)) {
                        if (i2 == 3) {
                            if (bVar9 == bVar3) {
                                measure(iu2Var, bVar3, 0, bVar3, 0);
                            }
                            int width3 = iu2Var.getWidth();
                            float f = iu2Var.f0;
                            if (iu2Var.getDimensionRatioSide() == -1) {
                                f = 1.0f / f;
                            }
                            iu2.b bVar15 = iu2.b.FIXED;
                            measure(iu2Var, bVar15, width3, bVar15, (int) ((width3 * f) + 0.5f));
                            iu2Var.e.e.resolve(iu2Var.getWidth());
                            iu2Var.f.e.resolve(iu2Var.getHeight());
                            iu2Var.a = true;
                        } else if (i2 == 1) {
                            measure(iu2Var, bVar9, 0, bVar3, 0);
                            iu2Var.f.e.m = iu2Var.getHeight();
                        } else if (i2 == 2) {
                            iu2.b bVar16 = ju2Var.b0[1];
                            iu2.b bVar17 = iu2.b.FIXED;
                            if (bVar16 == bVar17 || bVar16 == bVar11) {
                                measure(iu2Var, bVar9, iu2Var.getWidth(), bVar17, (int) ((iu2Var.E * ju2Var.getHeight()) + 0.5f));
                                iu2Var.e.e.resolve(iu2Var.getWidth());
                                iu2Var.f.e.resolve(iu2Var.getHeight());
                                iu2Var.a = true;
                            }
                        } else {
                            cu2[] cu2VarArr2 = iu2Var.Y;
                            if (cu2VarArr2[2].f == null || cu2VarArr2[3].f == null) {
                                measure(iu2Var, bVar3, 0, bVar10, 0);
                                iu2Var.e.e.resolve(iu2Var.getWidth());
                                iu2Var.f.e.resolve(iu2Var.getHeight());
                                iu2Var.a = true;
                            }
                        }
                    }
                    if (bVar9 == bVar8 && bVar10 == bVar8) {
                        if (i == 1 || i2 == 1) {
                            iu2.b bVar18 = iu2.b.WRAP_CONTENT;
                            measure(iu2Var, bVar18, 0, bVar18, 0);
                            iu2Var.e.e.m = iu2Var.getWidth();
                            iu2Var.f.e.m = iu2Var.getHeight();
                        } else if (i2 == 2 && i == 2) {
                            iu2.b[] bVarArr2 = ju2Var.b0;
                            iu2.b bVar19 = bVarArr2[0];
                            iu2.b bVar20 = iu2.b.FIXED;
                            if (bVar19 == bVar20 && bVarArr2[1] == bVar20) {
                                measure(iu2Var, bVar20, (int) ((iu2Var.B * ju2Var.getWidth()) + 0.5f), bVar20, (int) ((iu2Var.E * ju2Var.getHeight()) + 0.5f));
                                iu2Var.e.e.resolve(iu2Var.getWidth());
                                iu2Var.f.e.resolve(iu2Var.getHeight());
                                iu2Var.a = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private int computeWrap(ju2 ju2Var, int i) {
        int size = this.i.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, this.i.get(i2).computeWrapSize(ju2Var, i));
        }
        return (int) jMax;
    }

    private void displayGraph() {
        Iterator<nrh> it = this.e.iterator();
        String strGenerateDisplayGraph = "digraph {\n";
        while (it.hasNext()) {
            strGenerateDisplayGraph = generateDisplayGraph(it.next(), strGenerateDisplayGraph);
        }
        String str = strGenerateDisplayGraph + "\n}\n";
        System.out.println("content:<<\n" + str + "\n>>");
    }

    private void findGroup(nrh nrhVar, int i, ArrayList<pud> arrayList) {
        for (jz3 jz3Var : nrhVar.h.k) {
            if (jz3Var instanceof pz3) {
                applyGroup((pz3) jz3Var, i, 0, nrhVar.i, arrayList, null);
            } else if (jz3Var instanceof nrh) {
                applyGroup(((nrh) jz3Var).h, i, 0, nrhVar.i, arrayList, null);
            }
        }
        for (jz3 jz3Var2 : nrhVar.i.k) {
            if (jz3Var2 instanceof pz3) {
                applyGroup((pz3) jz3Var2, i, 1, nrhVar.h, arrayList, null);
            } else if (jz3Var2 instanceof nrh) {
                applyGroup(((nrh) jz3Var2).i, i, 1, nrhVar.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (jz3 jz3Var3 : ((mdh) nrhVar).k.k) {
                if (jz3Var3 instanceof pz3) {
                    applyGroup((pz3) jz3Var3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    private String generateChainDisplayGraph(sr1 sr1Var, String str) {
        int i = sr1Var.f;
        StringBuilder sb = new StringBuilder("subgraph ");
        sb.append("cluster_");
        sb.append(sr1Var.b.getDebugName());
        if (i == 0) {
            sb.append("_h");
        } else {
            sb.append("_v");
        }
        sb.append(" {\n");
        String strGenerateDisplayGraph = "";
        for (nrh nrhVar : sr1Var.k) {
            sb.append(nrhVar.b.getDebugName());
            if (i == 0) {
                sb.append("_HORIZONTAL");
            } else {
                sb.append("_VERTICAL");
            }
            sb.append(";\n");
            strGenerateDisplayGraph = generateDisplayGraph(nrhVar, strGenerateDisplayGraph);
        }
        sb.append("}\n");
        return str + strGenerateDisplayGraph + ((Object) sb);
    }

    private String generateDisplayGraph(nrh nrhVar, String str) {
        boolean z;
        pz3 pz3Var = nrhVar.h;
        pz3 pz3Var2 = nrhVar.i;
        StringBuilder sb = new StringBuilder(str);
        if (!(nrhVar instanceof f77) && pz3Var.k.isEmpty() && (pz3Var2.k.isEmpty() && pz3Var.l.isEmpty()) && pz3Var2.l.isEmpty()) {
            return str;
        }
        sb.append(nodeDefinition(nrhVar));
        boolean zIsCenteredConnection = isCenteredConnection(pz3Var, pz3Var2);
        String strGenerateDisplayNode = generateDisplayNode(pz3Var2, zIsCenteredConnection, generateDisplayNode(pz3Var, zIsCenteredConnection, str));
        boolean z2 = nrhVar instanceof mdh;
        if (z2) {
            strGenerateDisplayNode = generateDisplayNode(((mdh) nrhVar).k, zIsCenteredConnection, strGenerateDisplayNode);
        }
        if ((nrhVar instanceof a97) || (((z = nrhVar instanceof sr1)) && ((sr1) nrhVar).f == 0)) {
            iu2.b horizontalDimensionBehaviour = nrhVar.b.getHorizontalDimensionBehaviour();
            if (horizontalDimensionBehaviour == iu2.b.FIXED || horizontalDimensionBehaviour == iu2.b.WRAP_CONTENT) {
                if (!pz3Var.l.isEmpty() && pz3Var2.l.isEmpty()) {
                    sb.append("\n");
                    sb.append(pz3Var2.name());
                    sb.append(" -> ");
                    sb.append(pz3Var.name());
                    sb.append("\n");
                } else if (pz3Var.l.isEmpty() && !pz3Var2.l.isEmpty()) {
                    sb.append("\n");
                    sb.append(pz3Var.name());
                    sb.append(" -> ");
                    sb.append(pz3Var2.name());
                    sb.append("\n");
                }
            } else if (horizontalDimensionBehaviour == iu2.b.MATCH_CONSTRAINT && nrhVar.b.getDimensionRatio() > 0.0f) {
                sb.append("\n");
                sb.append(nrhVar.b.getDebugName());
                sb.append("_HORIZONTAL -> ");
                sb.append(nrhVar.b.getDebugName());
                sb.append("_VERTICAL;\n");
            }
        } else if (z2 || (z && ((sr1) nrhVar).f == 1)) {
            iu2.b verticalDimensionBehaviour = nrhVar.b.getVerticalDimensionBehaviour();
            if (verticalDimensionBehaviour == iu2.b.FIXED || verticalDimensionBehaviour == iu2.b.WRAP_CONTENT) {
                if (!pz3Var.l.isEmpty() && pz3Var2.l.isEmpty()) {
                    sb.append("\n");
                    sb.append(pz3Var2.name());
                    sb.append(" -> ");
                    sb.append(pz3Var.name());
                    sb.append("\n");
                } else if (pz3Var.l.isEmpty() && !pz3Var2.l.isEmpty()) {
                    sb.append("\n");
                    sb.append(pz3Var.name());
                    sb.append(" -> ");
                    sb.append(pz3Var2.name());
                    sb.append("\n");
                }
            } else if (verticalDimensionBehaviour == iu2.b.MATCH_CONSTRAINT && nrhVar.b.getDimensionRatio() > 0.0f) {
                sb.append("\n");
                sb.append(nrhVar.b.getDebugName());
                sb.append("_VERTICAL -> ");
                sb.append(nrhVar.b.getDebugName());
                sb.append("_HORIZONTAL;\n");
            }
        }
        return nrhVar instanceof sr1 ? generateChainDisplayGraph((sr1) nrhVar, strGenerateDisplayNode) : sb.toString();
    }

    private String generateDisplayNode(pz3 pz3Var, boolean z, String str) {
        StringBuilder sb = new StringBuilder(str);
        for (pz3 pz3Var2 : pz3Var.l) {
            String str2 = ("\n" + pz3Var.name()) + " -> " + pz3Var2.name();
            if (pz3Var.f > 0 || z || (pz3Var.d instanceof f77)) {
                String str3 = str2 + "[";
                if (pz3Var.f > 0) {
                    str3 = str3 + "label=\"" + pz3Var.f + "\"";
                    if (z) {
                        str3 = str3 + ",";
                    }
                }
                if (z) {
                    str3 = str3 + " style=dashed ";
                }
                if (pz3Var.d instanceof f77) {
                    str3 = str3 + " style=bold,color=gray ";
                }
                str2 = str3 + "]";
            }
            sb.append(str2 + "\n");
        }
        return sb.toString();
    }

    private boolean isCenteredConnection(pz3 pz3Var, pz3 pz3Var2) {
        Iterator<pz3> it = pz3Var.l.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() != pz3Var2) {
                i++;
            }
        }
        Iterator<pz3> it2 = pz3Var2.l.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            if (it2.next() != pz3Var) {
                i2++;
            }
        }
        return i > 0 && i2 > 0;
    }

    private void measure(iu2 iu2Var, iu2.b bVar, int i, iu2.b bVar2, int i2) {
        wt0.a aVar = this.h;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.g.measure(iu2Var, aVar);
        iu2Var.setWidth(this.h.e);
        iu2Var.setHeight(this.h.f);
        iu2Var.setHasBaseline(this.h.h);
        iu2Var.setBaselineDistance(this.h.g);
    }

    private String nodeDefinition(nrh nrhVar) {
        boolean z = nrhVar instanceof mdh;
        String debugName = nrhVar.b.getDebugName();
        StringBuilder sb = new StringBuilder(debugName);
        iu2 iu2Var = nrhVar.b;
        iu2.b horizontalDimensionBehaviour = !z ? iu2Var.getHorizontalDimensionBehaviour() : iu2Var.getVerticalDimensionBehaviour();
        pud pudVar = nrhVar.c;
        if (z) {
            sb.append("_VERTICAL");
        } else {
            sb.append("_HORIZONTAL");
        }
        sb.append(" [shape=none, label=<");
        sb.append("<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">");
        sb.append("  <TR>");
        if (z) {
            sb.append("    <TD ");
            if (nrhVar.h.j) {
                sb.append(" BGCOLOR=\"green\"");
            }
            sb.append(" PORT=\"TOP\" BORDER=\"1\">T</TD>");
        } else {
            sb.append("    <TD ");
            if (nrhVar.h.j) {
                sb.append(" BGCOLOR=\"green\"");
            }
            sb.append(" PORT=\"LEFT\" BORDER=\"1\">L</TD>");
        }
        sb.append("    <TD BORDER=\"1\" ");
        boolean z2 = nrhVar.e.j;
        if (z2 && !nrhVar.b.a) {
            sb.append(" BGCOLOR=\"green\" ");
        } else if (z2) {
            sb.append(" BGCOLOR=\"lightgray\" ");
        } else if (nrhVar.b.a) {
            sb.append(" BGCOLOR=\"yellow\" ");
        }
        if (horizontalDimensionBehaviour == iu2.b.MATCH_CONSTRAINT) {
            sb.append("style=\"dashed\"");
        }
        sb.append(">");
        sb.append(debugName);
        if (pudVar != null) {
            sb.append(" [");
            sb.append(pudVar.f + 1);
            sb.append(rc4.b);
            sb.append(pud.k);
            sb.append("]");
        }
        sb.append(" </TD>");
        if (z) {
            sb.append("    <TD ");
            if (((mdh) nrhVar).k.j) {
                sb.append(" BGCOLOR=\"green\"");
            }
            sb.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>");
            sb.append("    <TD ");
            if (nrhVar.i.j) {
                sb.append(" BGCOLOR=\"green\"");
            }
            sb.append(" PORT=\"BOTTOM\" BORDER=\"1\">B</TD>");
        } else {
            sb.append("    <TD ");
            if (nrhVar.i.j) {
                sb.append(" BGCOLOR=\"green\"");
            }
            sb.append(" PORT=\"RIGHT\" BORDER=\"1\">R</TD>");
        }
        sb.append("  </TR></TABLE>");
        sb.append(">];\n");
        return sb.toString();
    }

    public void buildGraph() {
        buildGraph(this.e);
        this.i.clear();
        pud.k = 0;
        findGroup(this.a.e, 0, this.i);
        findGroup(this.a.f, 1, this.i);
        this.b = false;
    }

    public void defineTerminalWidgets(iu2.b bVar, iu2.b bVar2) {
        if (this.b) {
            buildGraph();
            boolean z = false;
            for (iu2 iu2Var : this.a.A1) {
                boolean[] zArr = iu2Var.g;
                zArr[0] = true;
                zArr[1] = true;
                if (iu2Var instanceof ao0) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            for (pud pudVar : this.i) {
                iu2.b bVar3 = iu2.b.WRAP_CONTENT;
                pudVar.defineTerminalWidgets(bVar == bVar3, bVar2 == bVar3);
            }
        }
    }

    public boolean directMeasure(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.b || this.c) {
            for (iu2 iu2Var : this.a.A1) {
                iu2Var.ensureWidgetRuns();
                iu2Var.a = false;
                iu2Var.e.h();
                iu2Var.f.h();
            }
            this.a.ensureWidgetRuns();
            ju2 ju2Var = this.a;
            ju2Var.a = false;
            ju2Var.e.h();
            this.a.f.h();
            this.c = false;
        }
        if (basicMeasureWidgets(this.d)) {
            return false;
        }
        this.a.setX(0);
        this.a.setY(0);
        iu2.b dimensionBehaviour = this.a.getDimensionBehaviour(0);
        iu2.b dimensionBehaviour2 = this.a.getDimensionBehaviour(1);
        if (this.b) {
            buildGraph();
        }
        int x = this.a.getX();
        int y = this.a.getY();
        this.a.e.h.resolve(x);
        this.a.f.h.resolve(y);
        measureWidgets();
        iu2.b bVar = iu2.b.WRAP_CONTENT;
        if (dimensionBehaviour == bVar || dimensionBehaviour2 == bVar) {
            if (z) {
                Iterator<nrh> it = this.e.iterator();
                while (it.hasNext()) {
                    if (!it.next().i()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && dimensionBehaviour == iu2.b.WRAP_CONTENT) {
                this.a.setHorizontalDimensionBehaviour(iu2.b.FIXED);
                ju2 ju2Var2 = this.a;
                ju2Var2.setWidth(computeWrap(ju2Var2, 0));
                ju2 ju2Var3 = this.a;
                ju2Var3.e.e.resolve(ju2Var3.getWidth());
            }
            if (z && dimensionBehaviour2 == iu2.b.WRAP_CONTENT) {
                this.a.setVerticalDimensionBehaviour(iu2.b.FIXED);
                ju2 ju2Var4 = this.a;
                ju2Var4.setHeight(computeWrap(ju2Var4, 1));
                ju2 ju2Var5 = this.a;
                ju2Var5.f.e.resolve(ju2Var5.getHeight());
            }
        }
        ju2 ju2Var6 = this.a;
        iu2.b bVar2 = ju2Var6.b0[0];
        iu2.b bVar3 = iu2.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == iu2.b.MATCH_PARENT) {
            int width = ju2Var6.getWidth() + x;
            this.a.e.i.resolve(width);
            this.a.e.e.resolve(width - x);
            measureWidgets();
            ju2 ju2Var7 = this.a;
            iu2.b bVar4 = ju2Var7.b0[1];
            if (bVar4 == bVar3 || bVar4 == iu2.b.MATCH_PARENT) {
                int height = ju2Var7.getHeight() + y;
                this.a.f.i.resolve(height);
                this.a.f.e.resolve(height - y);
            }
            measureWidgets();
            z2 = true;
        } else {
            z2 = false;
        }
        for (nrh nrhVar : this.e) {
            if (nrhVar.b != this.a || nrhVar.g) {
                nrhVar.applyToWidget();
            }
        }
        for (nrh nrhVar2 : this.e) {
            if (z2 || nrhVar2.b != this.a) {
                if (!nrhVar2.h.j || ((!nrhVar2.i.j && !(nrhVar2 instanceof b17)) || (!nrhVar2.e.j && !(nrhVar2 instanceof sr1) && !(nrhVar2 instanceof b17)))) {
                    this.a.setHorizontalDimensionBehaviour(dimensionBehaviour);
                    this.a.setVerticalDimensionBehaviour(dimensionBehaviour2);
                    return z3;
                }
            }
        }
        z3 = true;
        this.a.setHorizontalDimensionBehaviour(dimensionBehaviour);
        this.a.setVerticalDimensionBehaviour(dimensionBehaviour2);
        return z3;
    }

    public boolean directMeasureSetup(boolean z) {
        if (this.b) {
            for (iu2 iu2Var : this.a.A1) {
                iu2Var.ensureWidgetRuns();
                iu2Var.a = false;
                a97 a97Var = iu2Var.e;
                a97Var.e.j = false;
                a97Var.g = false;
                a97Var.h();
                mdh mdhVar = iu2Var.f;
                mdhVar.e.j = false;
                mdhVar.g = false;
                mdhVar.h();
            }
            this.a.ensureWidgetRuns();
            ju2 ju2Var = this.a;
            ju2Var.a = false;
            a97 a97Var2 = ju2Var.e;
            a97Var2.e.j = false;
            a97Var2.g = false;
            a97Var2.h();
            mdh mdhVar2 = this.a.f;
            mdhVar2.e.j = false;
            mdhVar2.g = false;
            mdhVar2.h();
            buildGraph();
        }
        if (basicMeasureWidgets(this.d)) {
            return false;
        }
        this.a.setX(0);
        this.a.setY(0);
        this.a.e.h.resolve(0);
        this.a.f.h.resolve(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean directMeasureWithOrientation(boolean z, int i) {
        boolean z2;
        iu2.b bVar;
        boolean z3 = false;
        iu2.b dimensionBehaviour = this.a.getDimensionBehaviour(0);
        iu2.b dimensionBehaviour2 = this.a.getDimensionBehaviour(1);
        int x = this.a.getX();
        int y = this.a.getY();
        if (z && (dimensionBehaviour == (bVar = iu2.b.WRAP_CONTENT) || dimensionBehaviour2 == bVar)) {
            for (nrh nrhVar : this.e) {
                if (nrhVar.f == i && !nrhVar.i()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && dimensionBehaviour == iu2.b.WRAP_CONTENT) {
                    this.a.setHorizontalDimensionBehaviour(iu2.b.FIXED);
                    ju2 ju2Var = this.a;
                    ju2Var.setWidth(computeWrap(ju2Var, 0));
                    ju2 ju2Var2 = this.a;
                    ju2Var2.e.e.resolve(ju2Var2.getWidth());
                }
            } else if (z && dimensionBehaviour2 == iu2.b.WRAP_CONTENT) {
                this.a.setVerticalDimensionBehaviour(iu2.b.FIXED);
                ju2 ju2Var3 = this.a;
                ju2Var3.setHeight(computeWrap(ju2Var3, 1));
                ju2 ju2Var4 = this.a;
                ju2Var4.f.e.resolve(ju2Var4.getHeight());
            }
        }
        if (i == 0) {
            ju2 ju2Var5 = this.a;
            iu2.b bVar2 = ju2Var5.b0[0];
            if (bVar2 == iu2.b.FIXED || bVar2 == iu2.b.MATCH_PARENT) {
                int width = ju2Var5.getWidth() + x;
                this.a.e.i.resolve(width);
                this.a.e.e.resolve(width - x);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            ju2 ju2Var6 = this.a;
            iu2.b bVar3 = ju2Var6.b0[1];
            if (bVar3 == iu2.b.FIXED || bVar3 == iu2.b.MATCH_PARENT) {
                int height = ju2Var6.getHeight() + y;
                this.a.f.i.resolve(height);
                this.a.f.e.resolve(height - y);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        measureWidgets();
        for (nrh nrhVar2 : this.e) {
            if (nrhVar2.f == i && (nrhVar2.b != this.a || nrhVar2.g)) {
                nrhVar2.applyToWidget();
            }
        }
        for (nrh nrhVar3 : this.e) {
            if (nrhVar3.f == i && (z2 || nrhVar3.b != this.a)) {
                if (!nrhVar3.h.j || !nrhVar3.i.j || (!(nrhVar3 instanceof sr1) && !nrhVar3.e.j)) {
                    this.a.setHorizontalDimensionBehaviour(dimensionBehaviour);
                    this.a.setVerticalDimensionBehaviour(dimensionBehaviour2);
                    return z3;
                }
            }
        }
        z3 = true;
        this.a.setHorizontalDimensionBehaviour(dimensionBehaviour);
        this.a.setVerticalDimensionBehaviour(dimensionBehaviour2);
        return z3;
    }

    public void invalidateGraph() {
        this.b = true;
    }

    public void invalidateMeasures() {
        this.c = true;
    }

    public void measureWidgets() {
        c64 c64Var;
        for (iu2 iu2Var : this.a.A1) {
            if (!iu2Var.a) {
                iu2.b[] bVarArr = iu2Var.b0;
                boolean z = false;
                iu2.b bVar = bVarArr[0];
                iu2.b bVar2 = bVarArr[1];
                int i = iu2Var.w;
                int i2 = iu2Var.x;
                iu2.b bVar3 = iu2.b.WRAP_CONTENT;
                boolean z2 = bVar == bVar3 || (bVar == iu2.b.MATCH_CONSTRAINT && i == 1);
                if (bVar2 == bVar3 || (bVar2 == iu2.b.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                c64 c64Var2 = iu2Var.e.e;
                boolean z3 = c64Var2.j;
                c64 c64Var3 = iu2Var.f.e;
                boolean z4 = c64Var3.j;
                if (z3 && z4) {
                    iu2.b bVar4 = iu2.b.FIXED;
                    measure(iu2Var, bVar4, c64Var2.g, bVar4, c64Var3.g);
                    iu2Var.a = true;
                } else if (z3 && z) {
                    measure(iu2Var, iu2.b.FIXED, c64Var2.g, bVar3, c64Var3.g);
                    if (bVar2 == iu2.b.MATCH_CONSTRAINT) {
                        iu2Var.f.e.m = iu2Var.getHeight();
                    } else {
                        iu2Var.f.e.resolve(iu2Var.getHeight());
                        iu2Var.a = true;
                    }
                } else if (z4 && z2) {
                    measure(iu2Var, bVar3, c64Var2.g, iu2.b.FIXED, c64Var3.g);
                    if (bVar == iu2.b.MATCH_CONSTRAINT) {
                        iu2Var.e.e.m = iu2Var.getWidth();
                    } else {
                        iu2Var.e.e.resolve(iu2Var.getWidth());
                        iu2Var.a = true;
                    }
                }
                if (iu2Var.a && (c64Var = iu2Var.f.l) != null) {
                    c64Var.resolve(iu2Var.getBaselineDistance());
                }
            }
        }
    }

    public void setMeasurer(wt0.b bVar) {
        this.g = bVar;
    }

    public void buildGraph(ArrayList<nrh> arrayList) {
        arrayList.clear();
        this.d.e.d();
        this.d.f.d();
        arrayList.add(this.d.e);
        arrayList.add(this.d.f);
        HashSet hashSet = null;
        for (iu2 iu2Var : this.d.A1) {
            if (iu2Var instanceof a17) {
                arrayList.add(new b17(iu2Var));
            } else {
                if (iu2Var.isInHorizontalChain()) {
                    if (iu2Var.c == null) {
                        iu2Var.c = new sr1(iu2Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(iu2Var.c);
                } else {
                    arrayList.add(iu2Var.e);
                }
                if (iu2Var.isInVerticalChain()) {
                    if (iu2Var.d == null) {
                        iu2Var.d = new sr1(iu2Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(iu2Var.d);
                } else {
                    arrayList.add(iu2Var.f);
                }
                if (iu2Var instanceof g77) {
                    arrayList.add(new f77(iu2Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<nrh> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        for (nrh nrhVar : arrayList) {
            if (nrhVar.b != this.d) {
                nrhVar.c();
            }
        }
    }
}
