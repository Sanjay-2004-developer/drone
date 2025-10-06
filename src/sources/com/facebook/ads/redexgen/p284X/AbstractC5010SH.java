package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.SH */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5010SH extends FrameLayout implements InterfaceC4615Lu {
    public static String[] A0D = {"2Xyaln6pEv", "U0a3JqFqqkDVhXbmlhDLXicSxteMexx", "xzpI97Jg3aS17fwtqg1jZWsfReheMZxV", "0HUxaz9ggnFIA", "Uunhkc3", "kqN9", "fWeU9xYsODnan54TmlbSL1hNy6Lef7fu", "qbKhPFfRzVPGu"};
    public static final RelativeLayout.LayoutParams A0E = new RelativeLayout.LayoutParams(-1, -1);
    public boolean A00;
    public final AbstractC5510aS A01;
    public final C37026Q A02;
    public final C5371YA A03;
    public final InterfaceC4419If A04;
    public final C4427In A05;
    public final C4582LN A06;
    public final AbstractC4613Ls A07;
    public final InterfaceC4614Lt A08;
    public final InterfaceC4643MM A09;
    public final C4906Qb A0A;
    public final ViewOnSystemUiVisibilityChangeListenerC4577LI A0B;
    public final AbstractC4905Qa A0C;

    public abstract void A0Q();

    public abstract void A0S(C36345J c36345j);

    public abstract boolean A0T();

    public AbstractC5010SH(C5371YA c5371ya, InterfaceC4643MM interfaceC4643MM, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, C37026Q c37026q, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya);
        C5014SL c5014sl = new C5014SL(this);
        this.A0C = c5014sl;
        this.A06 = new C4582LN();
        this.A00 = false;
        this.A03 = c5371ya;
        this.A09 = interfaceC4643MM;
        this.A04 = interfaceC4419If;
        this.A01 = abstractC5510aS;
        this.A02 = c37026q;
        this.A08 = interfaceC4614Lt;
        this.A05 = new C4427In(abstractC5510aS.A11(), interfaceC4419If);
        C4906Qb c4906Qb = new C4906Qb(this, 1, new WeakReference(c5014sl), c5371ya);
        this.A0A = c4906Qb;
        c4906Qb.A0W(abstractC5510aS.A0C());
        c4906Qb.A0X(abstractC5510aS.A0D());
        this.A07 = A0N();
        ViewOnSystemUiVisibilityChangeListenerC4577LI viewOnSystemUiVisibilityChangeListenerC4577LI = new ViewOnSystemUiVisibilityChangeListenerC4577LI(this);
        this.A0B = viewOnSystemUiVisibilityChangeListenerC4577LI;
        viewOnSystemUiVisibilityChangeListenerC4577LI.A05(EnumC4576LH.A03);
    }

    private FullScreenAdToolbar A0N() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A03, this.A08, this.A05, 1, this.A01.A0p());
        fullScreenAdToolbar.setFullscreen(true);
        int A03 = this.A01.A0v().A0D().A03();
        fullScreenAdToolbar.setPageDetails(this.A01.A0z(), this.A01.A11(), A03, this.A01.A10());
        fullScreenAdToolbar.A06(this.A01.A0u().A01(), ViewOnClickListenerC5058T3.A08(this.A01));
        if (A03 < 0) {
            C33831D A0v = this.A01.A0v();
            int unskippableSeconds = A0D[4].length();
            if (unskippableSeconds == 31) {
                throw new RuntimeException();
            }
            A0D[5] = "3phQ";
            if (A0v.A0M()) {
                fullScreenAdToolbar.setToolbarActionMode(4);
            }
        }
        fullScreenAdToolbar.setToolbarListener(new C5011SI(this));
        return fullScreenAdToolbar;
    }

    private void A0O() {
        if (this.A01.A0v().A0P()) {
            C4810P3 A0B = new C4808P1(this.A03, this.A01.A0v().A0E(), this.A01.A0z()).A08(this.A01.A0u().A01()).A0B();
            C4429Ip.A04(A0B, this.A05, EnumC4426Im.A0U);
            addView(A0B, A0E);
            A0B.A04(new C5012SJ(this));
            return;
        }
        A0Q();
    }

    public final void A0P() {
        if (!this.A00) {
            this.A0A.A0U();
            this.A00 = true;
        }
    }

    public final void A0R(int i2, AbstractRunnableC4507K8 abstractRunnableC4507K8) {
        new C4546Kn(i2, new C5013SK(this, i2, abstractRunnableC4507K8)).A08();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        this.A08.A3Q(this, A0E);
        A0S(c36345j);
        A0O();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public String getCurrentClientToken() {
        return this.A01.A11();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onDestroy() {
        this.A0B.A03();
        if (!TextUtils.isEmpty(this.A01.A11())) {
            this.A04.A9J(this.A01.A11(), new C4704NL().A03(this.A0A).A02(this.A06).A05());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A06.A06(this.A03, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC4614Lt interfaceC4614Lt) {
    }

    public void setUpFullscreenMode(boolean z) {
        EnumC4576LH enumC4576LH;
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (z) {
            enumC4576LH = EnumC4576LH.A04;
        } else {
            enumC4576LH = EnumC4576LH.A03;
        }
        this.A0B.A05(enumC4576LH);
    }
}
