package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.PM */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC4829PM implements View.OnTouchListener {
    public final /* synthetic */ C4830PN A00;

    public ViewOnTouchListenerC4829PM(C4830PN c4830pn) {
        this.A00 = c4830pn;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC4419If interfaceC4419If;
        AbstractC5510aS abstractC5510aS;
        if (motionEvent.getAction() == 1) {
            this.A00.A01 = System.currentTimeMillis();
            C4830PN.A00(this.A00);
            interfaceC4419If = this.A00.A06;
            abstractC5510aS = this.A00.A03;
            interfaceC4419If.A9Y(abstractC5510aS.A11(), new C4704NL().A03(this.A00.getViewabilityChecker()).A02(this.A00.getTouchDataRecorder()).A05());
            return false;
        }
        return false;
    }
}
