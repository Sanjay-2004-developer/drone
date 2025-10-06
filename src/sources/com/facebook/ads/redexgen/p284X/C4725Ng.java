package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.facebook.ads.RewardData;

/* renamed from: com.facebook.ads.redexgen.X.Ng */
/* loaded from: assets/audience_network.dex */
public final class C4725Ng extends FrameLayout {
    public static String[] A07 = {"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};
    public AbstractC4613Ls A00;
    public final AbstractC5510aS A01;
    public final C5371YA A02;
    public final InterfaceC4614Lt A03;
    public final InterfaceC4724Nf A04;
    public final C4964RX A05;
    public final View[] A06;

    public C4725Ng(C4744Nz c4744Nz, AbstractC5510aS abstractC5510aS, C4964RX c4964rx, C4475Jb c4475Jb, AbstractC4710NR abstractC4710NR, InterfaceC4614Lt interfaceC4614Lt, InterfaceC4724Nf interfaceC4724Nf) {
        this(c4744Nz, abstractC5510aS, c4964rx, interfaceC4614Lt, interfaceC4724Nf, c4475Jb, abstractC4710NR);
    }

    public C4725Ng(C4744Nz c4744Nz, AbstractC5510aS abstractC5510aS, C4964RX c4964rx, InterfaceC4614Lt interfaceC4614Lt, InterfaceC4724Nf interfaceC4724Nf, View... viewArr) {
        this(c4744Nz.A05(), c4744Nz.A08(), abstractC5510aS, c4964rx, interfaceC4614Lt, interfaceC4724Nf, viewArr);
    }

    public C4725Ng(C5371YA c5371ya, AbstractC4613Ls abstractC4613Ls, AbstractC5510aS abstractC5510aS, C4964RX c4964rx, InterfaceC4614Lt interfaceC4614Lt, InterfaceC4724Nf interfaceC4724Nf, View... viewArr) {
        super(c5371ya);
        this.A02 = c5371ya;
        this.A00 = abstractC4613Ls;
        this.A01 = abstractC5510aS;
        this.A06 = viewArr;
        this.A03 = interfaceC4614Lt;
        this.A05 = c4964rx;
        this.A04 = interfaceC4724Nf;
        A03();
    }

    private void A03() {
        String title;
        RewardData A0J = this.A01.A0J();
        if (A0J == null) {
            title = this.A01.A0y().A05();
        } else {
            title = this.A01.A0y().A06(A0J.getCurrency(), A0J.getQuantity());
        }
        C4624M3 c4624m3 = new C4624M3(this.A02, -1, ViewCompat.MEASURED_STATE_MASK, title, null, this.A01.A0y().A04(), this.A01.A0y().A03(), C4599Le.A01(EnumC4598Ld.REWARD_ICON));
        c4624m3.A02.setOnClickListener(new ViewOnClickListenerC4722Nd(this));
        c4624m3.A01.setOnClickListener(new ViewOnClickListenerC4723Ne(this));
        addView(c4624m3, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        C4964RX c4964rx = this.A05;
        if (c4964rx != null) {
            c4964rx.A0a(EnumC4847Pe.A07);
        }
        this.A04.AAS();
        if (!this.A01.A0v().A0O()) {
            this.A01.A14(this.A03);
        }
    }

    public final void A07(ViewGroup viewGroup) {
        C4964RX c4964rx = this.A05;
        if (c4964rx != null && !c4964rx.A0j()) {
            this.A05.A0f(false, false, 11);
            C4590LV.A0N(this.A05, 4);
        }
        AbstractC4613Ls abstractC4613Ls = this.A00;
        String[] strArr = A07;
        if (strArr[7].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A07[0] = "vGH3jzSu";
        if (abstractC4613Ls != null) {
            C4590LV.A0H(abstractC4613Ls);
        }
        for (View view : this.A06) {
            view.clearAnimation();
            C4590LV.A0N(view, 4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        viewGroup.addView(this, layoutParams);
        this.A04.AC0();
    }
}
