package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.sdk.analytics.omid.C7195a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.96 */
/* loaded from: assets/audience_network.dex */
public final class C385496 extends FrameLayout implements InterfaceC4615Lu, InterfaceC5024SV {
    public static byte[] A0I;
    public static String[] A0J = {"Ky6zrcoV7NYtZpO3AnBVhERgUe61TP4A", C7195a.f17333e, "MIS71VG0t7feKobdqgnq1TwubiJ1N09z", "nEwmQOfqxRkjYDAAu8TY0n89Pulsb82", "nm6mhrtocmSPL4qM7u9wOkkvqXPHcra", "ADTrDSFqqVysA22fSklmKPGMwsWvvDiN", "oNlgPu", "28CTXOUAXLtNi6XFaROwO0buCKC9QIVi"};
    public InterfaceC36325H A00;
    public C36345J A01;
    public InterfaceC4798Or A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final AbstractC5510aS A06;
    public final C5371YA A07;
    public final InterfaceC4419If A08;
    public final C4427In A09;
    public final ViewOnSystemUiVisibilityChangeListenerC4577LI A0A;
    public final C4582LN A0B;
    public final InterfaceC4614Lt A0C;
    public final InterfaceC4643MM A0D;
    public final C4780OZ A0E;
    public final C4788Oh A0F;
    public final AbstractC4905Qa A0G;
    public final C4906Qb A0H;

    public static String A0B(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0I, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 41);
        }
        return new String(copyOfRange);
    }

    public static void A0D() {
        A0I = new byte[]{-88, -43, -43, -46, -43, -125, -58, -43, -56, -60, -41, -52, -47, -54, -125, -58, -46, -47, -55, -52, -54, -125, -83, -74, -78, -79, 6, 11, 4, 12, 17, 8, 7, 2, 4, 7, -95, -90, -97, -89, -84, -93, -94, -99, -97, -94, -99, -89, -84, -94, -93, -74, -107, -102, -109, -101, -96, -105, -106, -111, -109, -106, -111, -90, -95, -90, -109, -98, -115, -110, -117, -109, -104, -113, -114, -119, -98, -109, -105, -113, -119, -99, -102, -113, -104, -98, -90, -81, -84, -90, -82, -94, -74, -78, -72, -75, -90, -88, 25, 23, 9, 22, 7, 16, 13, 7, 15};
    }

    static {
        A0D();
    }

    public C385496(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt, AbstractC5510aS abstractC5510aS, InterfaceC4643MM interfaceC4643MM, int i2) {
        super(c5371ya);
        int i3;
        this.A00 = new C5037Si(this);
        C5036Sh c5036Sh = new C5036Sh(this);
        this.A0G = c5036Sh;
        this.A03 = true;
        this.A07 = c5371ya;
        this.A08 = interfaceC4419If;
        this.A0C = interfaceC4614Lt;
        this.A06 = abstractC5510aS;
        this.A0D = interfaceC4643MM;
        C4788Oh A02 = C4789Oi.A02(abstractC5510aS.A0R());
        if (A02 == null) {
            this.A0F = new C4788Oh(c5371ya, abstractC5510aS, interfaceC4419If, i2);
            this.A04 = false;
        } else {
            this.A0F = A02;
            this.A04 = true;
        }
        C4427In A0K = this.A0F.A0K();
        this.A09 = A0K;
        this.A0B = this.A0F.A0L();
        this.A0F.A0c(new C5035Sg(this));
        C4590LV.A0G(1003, this.A0F.A0O());
        if (abstractC5510aS.A0e()) {
            i3 = 0;
            C4780OZ c4780oz = new C4780OZ(c5371ya, interfaceC4419If, abstractC5510aS, new C37026Q(c5371ya), A0K, interfaceC4614Lt, interfaceC4643MM, new C5034Sf(this));
            this.A0E = c4780oz;
            c4780oz.A0N();
            this.A0F.A0O().setOnTouchListener(new ViewOnTouchListenerC4776OV(this));
            addView(c4780oz, new FrameLayout.LayoutParams(-1, -1));
        } else {
            i3 = 0;
            this.A0E = null;
        }
        ViewGroup mediaView = getMediaView();
        C4906Qb c4906Qb = new C4906Qb(mediaView, 1, new WeakReference(c5036Sh), c5371ya);
        this.A0H = c4906Qb;
        c4906Qb.A0W(abstractC5510aS.A0C());
        c4906Qb.A0X(abstractC5510aS.A0D());
        this.A0F.A0e(c4906Qb);
        ViewOnSystemUiVisibilityChangeListenerC4577LI viewOnSystemUiVisibilityChangeListenerC4577LI = new ViewOnSystemUiVisibilityChangeListenerC4577LI(this);
        this.A0A = viewOnSystemUiVisibilityChangeListenerC4577LI;
        viewOnSystemUiVisibilityChangeListenerC4577LI.A05(EnumC4576LH.A03);
        setBackgroundColor(i3);
        if (C4403IP.A1X(c5371ya)) {
            c5371ya.A0A().AGC(mediaView, abstractC5510aS.A11(), false, false, true);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            boolean A17 = abstractC5510aS.A17();
            String A0B = A0B(68, 18, 1);
            String A0B2 = A0B(36, 16, 21);
            String A0B3 = A0B(52, 16, 9);
            String A0B4 = A0B(26, 10, 122);
            if (!A17) {
                if (C4536Kd.A05(abstractC5510aS.A0N())) {
                    jSONObject.put(A0B4, true);
                    jSONObject.put(A0B3, 2);
                    jSONObject.put(A0B2, 1);
                    jSONObject.put(A0B, abstractC5510aS.A0I());
                }
            } else {
                jSONObject.put(A0B4, true);
                jSONObject.put(A0B3, 2);
                jSONObject.put(A0B2, i3);
                jSONObject.put(A0B, abstractC5510aS.A0I());
            }
            this.A0F.A0j(jSONObject);
        } catch (JSONException unused) {
            this.A0F.A0M().A04(C37847x.A15, A0B(0, 26, 58));
        }
    }

    private void A0C() {
        C4810P3 A0B = new C4808P1(this.A07, this.A06.A0v().A0E(), this.A06.A0z()).A08(this.A06.A0u().A01()).A0B();
        addView(A0B, new FrameLayout.LayoutParams(-1, -1));
        A0B.A04(new C5032Sd(this));
    }

    private final void A0E() {
        this.A0F.A0d(this);
        if (!this.A04) {
            this.A07.A0E().A5C();
            this.A0F.A0X();
        } else {
            this.A07.A0E().A5D();
            if (this.A0F.A0k()) {
                AFn();
                C5371YA c5371ya = this.A07;
                if (A0J[6].length() != 6) {
                    throw new RuntimeException();
                }
                A0J[5] = "8j5uXfZ95rl8UwGJAIvPTgfy7qu4v9pG";
                if (C4403IP.A1X(c5371ya)) {
                    this.A07.A0A().AB1();
                }
            }
        }
        addView(this.A0F.A0O(), new FrameLayout.LayoutParams(-1, -1));
        this.A0C.A3Q(this, new RelativeLayout.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT >= 19 && this.A06.A0f()) {
            this.A0A.A05(EnumC4576LH.A04);
        }
    }

    private void A0F(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4715NW c4715nw = new C4715NW(this.A07, this.A0D.A6M(), this.A0H, this.A0B, this.A08, this.A06.A0x(), this.A0C);
        HashMap hashMap = new HashMap();
        hashMap.put(A0B(86, 12, 26), A0B(98, 9, 123));
        c4715nw.A08(this.A06.A11(), str, hashMap);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A8I() {
        A0F(this.A06.A0v().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A8J(String str) {
        A0F(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A8N() {
        this.A0C.A3z(this.A0D.A5o());
        C4837PU serverSideRewardHandler = new C4837PU(this.A07, this.A0D, this.A06.A0S(), this.A0C);
        serverSideRewardHandler.A05();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A96() {
        new Handler(Looper.getMainLooper()).post(new C5033Se(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        C4788Oh.A0B().incrementAndGet();
        c36345j.A0N(this.A00);
        this.A01 = c36345j;
        A0E();
        if (this.A06.A0v().A0P()) {
            A0C();
        } else {
            this.A0F.A0W();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ABR() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ABV() {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0P();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void AC9(boolean z) {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0R(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0S(z);
        }
        if (z) {
            this.A0F.A0Q();
        } else {
            this.A0F.A0T();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0T(z);
        }
        boolean z2 = this.A03;
        if (A0J[1].length() == 11) {
            throw new RuntimeException();
        }
        A0J[5] = "5WCDyt3aDRAQqvSthuq2O6x8YHnGvtvN";
        if (z2) {
            this.A03 = false;
        } else if (z) {
            this.A0F.A0P();
        } else {
            this.A0F.A0Y();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ACx() {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ADS(boolean z) {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0U(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ADU(boolean z) {
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0V(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ADh(String str) {
        String urlString = this.A06.A12(str);
        if (urlString == null) {
            return;
        }
        C4532KZ.A0L(new C4532KZ(), this.A07, C4535Kc.A00(urlString), this.A06.A11());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void AFn() {
        if (!this.A05) {
            this.A0H.A0U();
            this.A05 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void close() {
        C36345J c36345j = this.A01;
        if (c36345j == null) {
            return;
        }
        c36345j.finish(4);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public String getCurrentClientToken() {
        return this.A06.A11();
    }

    private ViewGroup getMediaView() {
        C4780OZ c4780oz = this.A0E;
        return c4780oz != null ? c4780oz : this.A0F.A0O();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        if (C4403IP.A1X(this.A07)) {
            this.A07.A0A().AFz(getMediaView());
        }
        C4780OZ c4780oz = this.A0E;
        if (c4780oz != null) {
            c4780oz.A0O();
        }
        this.A0A.A03();
        this.A08.A9J(this.A06.A11(), new C4704NL().A02(this.A0B).A03(this.A0H).A05());
        this.A00 = null;
        this.A02 = null;
        this.A01 = null;
        C4789Oi.A04(this.A06.A0R());
        C4788Oh.A0B().decrementAndGet();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC4614Lt interfaceC4614Lt) {
    }

    public void setRtfActionsJavascriptListener(InterfaceC4798Or interfaceC4798Or) {
        this.A02 = interfaceC4798Or;
    }
}
