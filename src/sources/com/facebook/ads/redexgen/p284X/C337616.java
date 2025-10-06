package com.facebook.ads.redexgen.p284X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.16 */
/* loaded from: assets/audience_network.dex */
public final class C337616 extends BroadcastReceiver {
    public static String[] A03 = {"JgmY627JJ4fVvMUsUI7dBJzvca", "2Fivc7ze9Y6M7vLBAhVCw66dd2zEUTp", "oqNyJxLxp23hnAfKGRpFUMlaCTnSy4au", "HRO7fC4J0U3bXqsrOiWljP6J940cuLTJ", "rhEs9JkkityiMJcgD18RNPKtdGmllPs6", "c8I5EiJJKjWgwuyghylYWruaZ4nXJiut", "YeKDqRnNq5JcEGU0HYsnt6sxK1D4K6hE", "zIQMBMVVQmczFglCifMrZtV9RNUhKeCf"};
    public AbstractC5514aW A00;
    public InterfaceC337515 A01;
    public String A02;

    public C337616(String str, AbstractC5514aW abstractC5514aW, InterfaceC337515 interfaceC337515) {
        this.A00 = abstractC5514aW;
        this.A01 = interfaceC337515;
        this.A02 = str;
    }

    public final IntentFilter A00() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EnumC4855Pm.A06.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A09.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A04.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A0A.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A05.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A0C.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A0B.A03(this.A02));
        intentFilter.addAction(EnumC4855Pm.A03.A03(this.A02));
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        EnumC4855Pm enumC4855Pm = EnumC4855Pm.A06;
        String action2 = this.A02;
        if (enumC4855Pm.A03(action2).equals(action)) {
            InterfaceC337515 interfaceC337515 = this.A01;
            AbstractC5514aW abstractC5514aW = this.A00;
            String action3 = A03[1];
            if (action3.length() != 11) {
                A03[0] = "z37hhVYNur1y5njE4t22VYTMbB";
                interfaceC337515.ACp(abstractC5514aW);
                return;
            }
        } else {
            EnumC4855Pm enumC4855Pm2 = EnumC4855Pm.A09;
            String action4 = this.A02;
            if (enumC4855Pm2.A03(action4).equals(action)) {
                boolean A1W = C4403IP.A1W(context);
                String[] strArr = A03;
                if (strArr[3].charAt(16) != strArr[4].charAt(16)) {
                    A03[0] = "a2nbOp8yH430aeg70B0MHQFnwN";
                    if (A1W) {
                        InterfaceC337515 interfaceC3375152 = this.A01;
                        AbstractC5514aW abstractC5514aW2 = this.A00;
                        AdError adError = AdError.AD_PRESENTATION_ERROR;
                        String[] strArr2 = A03;
                        if (strArr2[3].charAt(16) != strArr2[4].charAt(16)) {
                            String[] strArr3 = A03;
                            strArr3[2] = "Smm3aT6IchFgLH9ob00fwQqxHFnPPG6O";
                            strArr3[5] = "wzZfDEncWZ9M4YUYJFr8Gzf2lfnMb6hd";
                            interfaceC3375152.ACq(abstractC5514aW2, adError);
                            return;
                        }
                        String[] strArr4 = A03;
                        strArr4[6] = "douVyTcHxmEKv1YyJqQbVTsvWWCOpXBn";
                        strArr4[7] = "x6yn97aV8hj96Z0WREVv4HAdEeLr9VIY";
                        interfaceC3375152.ACq(abstractC5514aW2, adError);
                        return;
                    }
                    this.A01.ACq(this.A00, AdError.INTERNAL_ERROR);
                    return;
                }
            } else {
                EnumC4855Pm enumC4855Pm3 = EnumC4855Pm.A04;
                String action5 = this.A02;
                if (enumC4855Pm3.A03(action5).equals(action)) {
                    this.A01.ACm(this.A00);
                    return;
                }
                EnumC4855Pm enumC4855Pm4 = EnumC4855Pm.A0A;
                String action6 = this.A02;
                if (enumC4855Pm4.A03(action6).equals(action)) {
                    this.A01.ACo(this.A00);
                    return;
                }
                EnumC4855Pm enumC4855Pm5 = EnumC4855Pm.A05;
                String action7 = this.A02;
                if (enumC4855Pm5.A03(action7).equals(action)) {
                    this.A01.onRewardedVideoClosed();
                    return;
                }
                EnumC4855Pm enumC4855Pm6 = EnumC4855Pm.A0B;
                String action8 = this.A02;
                if (enumC4855Pm6.A03(action8).equals(action)) {
                    this.A01.ACk(this.A00);
                    return;
                }
                EnumC4855Pm enumC4855Pm7 = EnumC4855Pm.A0C;
                String action9 = this.A02;
                if (enumC4855Pm7.A03(action9).equals(action)) {
                    this.A01.ACl(this.A00);
                    return;
                }
                EnumC4855Pm enumC4855Pm8 = EnumC4855Pm.A03;
                String action10 = this.A02;
                if (!enumC4855Pm8.A03(action10).equals(action)) {
                    return;
                }
                this.A01.onRewardedVideoActivityDestroyed();
                return;
            }
        }
        throw new RuntimeException();
    }
}
