package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class x7d implements nd7 {
    public final od7 a;

    public class a implements ed7<Integer, u0b> {
        public a() {
        }

        @Override // defpackage.ed7
        public int hasResult(u0b u0bVar) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public Integer handleResult(u0b u0bVar) {
            if (u0bVar == null || u0bVar.getResponse() == 0) {
                return 7;
            }
            return Integer.valueOf(((x0b) u0bVar.getResponse()).getFlag());
        }
    }

    public class b implements ed7<ci5, qt6> {
        public b() {
        }

        @Override // defpackage.ed7
        public int hasResult(qt6 qt6Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public ci5 handleResult(qt6 qt6Var) {
            if (qt6Var == null || qt6Var.getResponse() == 0) {
                return new ci5(0, 0);
            }
            a5h a5hVar = (a5h) qt6Var.getResponse();
            return new ci5(a5hVar.getUpdateFileFlagOffset(), a5hVar.getUpdateFileFlagLen());
        }
    }

    public class c implements ed7<Integer, rr7> {
        public c() {
        }

        @Override // defpackage.ed7
        public int hasResult(rr7 rr7Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public Integer handleResult(rr7 rr7Var) {
            if (rr7Var == null || rr7Var.getResponse() == 0) {
                return 1;
            }
            return Integer.valueOf(((tr7) rr7Var.getResponse()).getCanUpdateFlag());
        }
    }

    public class d implements ed7<Integer, cv4> {
        public d() {
        }

        @Override // defpackage.ed7
        public int hasResult(cv4 cv4Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public Integer handleResult(cv4 cv4Var) {
            if (cv4Var == null || cv4Var.getResponse() == 0) {
                return 7;
            }
            return Integer.valueOf(((dv4) cv4Var.getResponse()).getCanUpdateFlag());
        }
    }

    public class e implements ed7<Integer, l15> {
        public e() {
        }

        @Override // defpackage.ed7
        public int hasResult(l15 l15Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public Integer handleResult(l15 l15Var) {
            if (l15Var == null || l15Var.getResponse() == 0) {
                return 1;
            }
            return Integer.valueOf(((m15) l15Var.getResponse()).getResult());
        }
    }

    public class f implements ed7<Integer, hq5> {
        public f() {
        }

        @Override // defpackage.ed7
        public int hasResult(hq5 hq5Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public Integer handleResult(hq5 hq5Var) {
            if (hq5Var == null || hq5Var.getResponse() == 0) {
                return 1;
            }
            return Integer.valueOf(((iq5) hq5Var.getResponse()).getResult());
        }
    }

    public x7d(od7 od7Var) {
        if (od7Var == null) {
            throw new NullPointerException("BluetoothOTAManager can not be null.");
        }
        this.a = od7Var;
    }

    private <T extends sb2<? extends ar0, ? extends nc2>> void a(T t, vb2<T> vb2Var) {
        od7 od7Var = this.a;
        od7Var.sendCommandAsync(od7Var.getTargetDevice(), t, this.a.getBluetoothOption().getTimeoutMs(), vb2Var);
    }

    public static ep0 convertCmdE2Error(int i) {
        switch (i) {
            case 1:
                return q2b.buildError(16386);
            case 2:
                return q2b.buildError(pw4.u);
            case 3:
                return q2b.buildError(pw4.D);
            case 4:
                return q2b.buildError(pw4.E);
            case 5:
                return q2b.buildError(pw4.F);
            case 6:
                return q2b.buildError(pw4.K);
            case 7:
                return q2b.buildError(pw4.L);
            default:
                return q2b.buildError(pw4.s, i, "Unknown Error : " + oc2.formatInt(i));
        }
    }

    public static ep0 convertCmdE6Error(int i) {
        switch (i) {
            case 1:
                return q2b.buildError(pw4.w);
            case 2:
                return q2b.buildError(pw4.s, "Device return update failed.");
            case 3:
                return q2b.buildError(pw4.x);
            case 4:
                return q2b.buildError(pw4.u);
            case 5:
                return q2b.buildError(pw4.y);
            case 6:
                return q2b.buildError(pw4.A);
            case 7:
                return q2b.buildError(pw4.B);
            case 8:
                return q2b.buildError(pw4.C);
            case 9:
                return q2b.buildError(pw4.G);
            default:
                return q2b.buildError(pw4.H, i, "Device returned to an unknown code : " + oc2.formatInt(i));
        }
    }

    @Override // defpackage.nd7
    public void changeCommunicationWay(int i, int i2, qc7<Integer> qc7Var) {
        a(new u0b(new w0b(i, i2)), new y32("changeCommunicationWay", qc7Var, new a()));
    }

    @Override // defpackage.nd7
    public void enterUpdateMode(qc7<Integer> qc7Var) {
        a(new cv4(), new y32("enterUpdateMode", qc7Var, new d()));
    }

    @Override // defpackage.nd7
    public void exitUpdateMode(qc7<Integer> qc7Var) {
        a(new l15(), new y32("exitUpdateMode", qc7Var, new e()));
    }

    @Override // defpackage.nd7
    public void inquiryDeviceCanOTA(byte[] bArr, qc7<Integer> qc7Var) {
        a(new rr7(new sr7(bArr)), new y32("inquiryDeviceCanOTA", qc7Var, new c()));
    }

    @Override // defpackage.nd7
    public void queryUpdateResult(qc7<Integer> qc7Var) {
        a(new hq5(), new y32("queryUpdateResult", qc7Var, new f()));
    }

    @Override // defpackage.nd7
    public void readUpgradeFileFlag(qc7<ci5> qc7Var) {
        a(new qt6(), new y32("readUpgradeFileFlag", qc7Var, new b()));
    }

    @Override // defpackage.nd7
    public void rebootDevice(qc7<Boolean> qc7Var) {
        a(new x9d(new y9d(0)), new x32("rebootDevice", qc7Var));
    }

    @Override // defpackage.nd7
    public <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandResponse(T t, vb2<T> vb2Var) {
        od7 od7Var = this.a;
        od7Var.sendCommandResponse(od7Var.getTargetDevice(), t, vb2Var);
    }

    @Override // defpackage.nd7
    public void stopADVInfo(qc7<Boolean> qc7Var) {
        a(tb2.buildStopDeviceNotifyADVInfoCmd(), new x32("stopADVInfo", qc7Var));
    }

    @Override // defpackage.nd7
    public <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandResponse(T t) {
        sendCommandResponse(t, null);
    }
}
