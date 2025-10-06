package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.AL */
/* loaded from: assets/audience_network.dex */
public class RunnableC3930AL implements Runnable {
    public static String[] A04 = {"FXI4YPweIufH3Pt2An4AzMiMJMICZW4T", "uwvDtUMtk5NfKP9ISDY7iI5dkoZYElca", "3X9Yz5oufkrzgSJKyyhGKrZukSdK4yin", "Yyt42t4P0aykOIe72Ke5sVEmhn6MxEuH", "iz4LAshm3lVaCmxiMFM9N835TW", "enfPo4zUqzsZuoLany8d1dcV5BB2cq5H", "laUDRm8UQKJHJcnNtldnOXq4xoZsd", "Oq3t3KRhK9K1doVwJCKt6wwkK0YNCaoI"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C3935AQ A02;
    public final /* synthetic */ String A03;

    public RunnableC3930AL(C3935AQ c3935aq, String str, long j2, long j3) {
        this.A02 = c3935aq;
        this.A03 = str;
        this.A01 = j2;
        this.A00 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3936AR interfaceC3936AR;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC3936AR = this.A02.A01;
            interfaceC3936AR.AAZ(this.A03, this.A01, this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            String[] strArr = A04;
            if (strArr[4].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A04[2] = "joW0YYt26OTJgtzaB2B3ZwKbOgOTkTMY";
        }
    }
}
