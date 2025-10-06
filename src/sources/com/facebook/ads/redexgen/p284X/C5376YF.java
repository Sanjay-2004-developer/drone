package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.YF */
/* loaded from: assets/audience_network.dex */
public class C5376YF extends AbstractRunnableC4507K8 {
    public final /* synthetic */ InterfaceC36946I A00;
    public final /* synthetic */ C36956J A01;
    public final /* synthetic */ C37026Q A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public C5376YF(C37026Q c37026q, ArrayList arrayList, C36956J c36956j, InterfaceC36946I interfaceC36946I, ArrayList arrayList2) {
        this.A02 = c37026q;
        this.A03 = arrayList;
        this.A01 = c36956j;
        this.A00 = interfaceC36946I;
        this.A04 = arrayList2;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        AtomicBoolean A0D;
        C37537S c37537s;
        Handler handler;
        C37537S c37537s2;
        long j2;
        long j3;
        long j4;
        long j5;
        A0D = C37026Q.A0D(this.A03);
        c37537s = this.A02.A04;
        if (c37537s instanceof C5371YA) {
            c37537s2 = this.A02.A04;
            C5371YA c5371ya = (C5371YA) c37537s2;
            if (this.A01.A00 == -1) {
                if (A0D.get()) {
                    InterfaceC33370S A0E = c5371ya.A0E();
                    j5 = this.A02.A00;
                    A0E.A44(C4581LM.A01(j5));
                } else {
                    InterfaceC33370S A0E2 = c5371ya.A0E();
                    j4 = this.A02.A00;
                    A0E2.A42(C4581LM.A01(j4));
                }
            } else if (A0D.get()) {
                InterfaceC33370S A0E3 = c5371ya.A0E();
                j3 = this.A02.A00;
                A0E3.A45(C4581LM.A01(j3), this.A01.A00);
            } else {
                InterfaceC33370S A0E4 = c5371ya.A0E();
                j2 = this.A02.A00;
                A0E4.A43(C4581LM.A01(j2), this.A01.A00);
            }
        }
        handler = this.A02.A02;
        handler.post(new C5377YG(this, A0D));
        C37026Q.A0D(this.A04);
    }
}
