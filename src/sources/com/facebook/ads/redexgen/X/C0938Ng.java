package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.facebook.ads.RewardData;

/* renamed from: com.facebook.ads.redexgen.X.Ng, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0938Ng extends FrameLayout {
    public static String[] A07 = {"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};
    public AbstractC0898Ls A00;
    public final AbstractC1292aS A01;
    public final YA A02;
    public final InterfaceC0899Lt A03;
    public final InterfaceC0937Nf A04;
    public final RX A05;
    public final View[] A06;

    public C0938Ng(C0957Nz c0957Nz, AbstractC1292aS abstractC1292aS, RX rx, C0834Jb c0834Jb, NR nr, InterfaceC0899Lt interfaceC0899Lt, InterfaceC0937Nf interfaceC0937Nf) {
        this(c0957Nz, abstractC1292aS, rx, interfaceC0899Lt, interfaceC0937Nf, c0834Jb, nr);
    }

    public C0938Ng(C0957Nz c0957Nz, AbstractC1292aS abstractC1292aS, RX rx, InterfaceC0899Lt interfaceC0899Lt, InterfaceC0937Nf interfaceC0937Nf, View... viewArr) {
        this(c0957Nz.A05(), c0957Nz.A08(), abstractC1292aS, rx, interfaceC0899Lt, interfaceC0937Nf, viewArr);
    }

    public C0938Ng(YA ya, AbstractC0898Ls abstractC0898Ls, AbstractC1292aS abstractC1292aS, RX rx, InterfaceC0899Lt interfaceC0899Lt, InterfaceC0937Nf interfaceC0937Nf, View... viewArr) {
        super(ya);
        this.A02 = ya;
        this.A00 = abstractC0898Ls;
        this.A01 = abstractC1292aS;
        this.A06 = viewArr;
        this.A03 = interfaceC0899Lt;
        this.A05 = rx;
        this.A04 = interfaceC0937Nf;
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
        M3 m3 = new M3(this.A02, -1, ViewCompat.MEASURED_STATE_MASK, title, null, this.A01.A0y().A04(), this.A01.A0y().A03(), C0884Le.A01(EnumC0883Ld.REWARD_ICON));
        m3.A02.setOnClickListener(new ViewOnClickListenerC0935Nd(this));
        m3.A01.setOnClickListener(new ViewOnClickListenerC0936Ne(this));
        addView(m3, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        RX rx = this.A05;
        if (rx != null) {
            rx.A0a(EnumC0988Pe.A07);
        }
        this.A04.AAS();
        if (!this.A01.A0v().A0O()) {
            this.A01.A14(this.A03);
        }
    }

    public final void A07(ViewGroup viewGroup) {
        RX rx = this.A05;
        if (rx != null && !rx.A0j()) {
            this.A05.A0f(false, false, 11);
            LV.A0N(this.A05, 4);
        }
        AbstractC0898Ls abstractC0898Ls = this.A00;
        String[] strArr = A07;
        if (strArr[7].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A07[0] = "vGH3jzSu";
        if (abstractC0898Ls != null) {
            LV.A0H(abstractC0898Ls);
        }
        for (View view : this.A06) {
            view.clearAnimation();
            LV.A0N(view, 4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        viewGroup.addView(this, layoutParams);
        this.A04.AC0();
    }
}
