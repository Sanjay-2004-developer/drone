package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.facebook.ads.redexgen.X.SD */
/* loaded from: assets/audience_network.dex */
public final class C5006SD extends FrameLayout implements InterfaceC4615Lu {
    public static byte[] A0L;
    public static String[] A0M = {"n8b1XAz0kHAkpiWEmzC3t1pF5U", "eWK394xXCAUBfgpESuKIG56NqbrNFWJq", "5CdOn8t3diym6HDjOq5Y6uNvOx4lt5g3", "HN0pIlpAYl374dQUYji0gU", "nPJn2NzIeBIJ0ob92wkGV5", "7vv965TmOe", "OL6PAd", "N5PSCRASy1"};
    public static final RelativeLayout.LayoutParams A0N;
    public int A00;
    public int A01;
    public int A02;
    public C4718NZ A03;
    public AbstractC4803Ow A04;
    public C4837PU A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C5508aQ A0A;
    public final InterfaceC36325H A0B;
    public final C37026Q A0C;
    public final C5371YA A0D;
    public final InterfaceC4419If A0E;
    public final C4427In A0F;
    public final ViewOnSystemUiVisibilityChangeListenerC4577LI A0G;
    public final InterfaceC4614Lt A0H;
    public final FullScreenAdToolbar A0I;
    public final InterfaceC4643MM A0J;
    public final ArrayList<C4806Oz> A0K;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.facebook.ads.redexgen.p284X.AbstractC4803Ow A07(boolean r23, int r24) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5006SD.A07(boolean, int):com.facebook.ads.redexgen.X.Ow");
    }

    public static String A08(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0L, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 39);
        }
        return new String(copyOfRange);
    }

    public static void A0C() {
        A0L = new byte[]{113, -64, -73, 113, -62, -27, -95};
        String[] strArr = A0M;
        if (strArr[3].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        A0M[2] = "BvaU1dA3vF4hXYIjQV5InfWnSlZ4OmYy";
    }

    static {
        A0C();
        A0N = new RelativeLayout.LayoutParams(-1, -1);
    }

    public C5006SD(C5371YA c5371ya, InterfaceC4643MM interfaceC4643MM, InterfaceC4419If interfaceC4419If, C5508aQ c5508aQ, C37026Q c37026q, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya);
        this.A0K = new ArrayList<>();
        this.A09 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = true;
        this.A02 = 1;
        this.A00 = 0;
        this.A01 = 0;
        this.A0B = new C5009SG(this);
        this.A0D = c5371ya;
        this.A0J = interfaceC4643MM;
        this.A0E = interfaceC4419If;
        this.A0A = c5508aQ;
        this.A0C = c37026q;
        this.A0H = interfaceC4614Lt;
        this.A0F = new C4427In(c5508aQ.A0t(0).A11(), interfaceC4419If);
        ViewOnSystemUiVisibilityChangeListenerC4577LI viewOnSystemUiVisibilityChangeListenerC4577LI = new ViewOnSystemUiVisibilityChangeListenerC4577LI(this);
        this.A0G = viewOnSystemUiVisibilityChangeListenerC4577LI;
        viewOnSystemUiVisibilityChangeListenerC4577LI.A05(EnumC4576LH.A03);
        this.A05 = new C4837PU(c5371ya, interfaceC4643MM, c5508aQ.A0S(), interfaceC4614Lt);
        FullScreenAdToolbar A04 = A04();
        this.A0I = A04;
        addView(A04, new FrameLayout.LayoutParams(-1, A04.getToolbarHeight()));
    }

    private int A00(int i2) {
        if (this.A0A.A11() && i2 < this.A0A.A0w().size() && i2 >= 0) {
            return this.A0A.A0w().get(i2).intValue();
        }
        return this.A0A.A0G();
    }

    public static /* synthetic */ int A01(C5006SD c5006sd, int i2) {
        int i3 = c5006sd.A01 + i2;
        c5006sd.A01 = i3;
        return i3;
    }

    private FullScreenAdToolbar A04() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A0D, this.A0H, this.A0F, 2);
        fullScreenAdToolbar.setFullscreen(true);
        fullScreenAdToolbar.setToolbarListener(new C5007SE(this));
        return fullScreenAdToolbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        boolean acted = A0R();
        if (acted) {
            this.A0D.A0E().A4D();
        }
    }

    private void A0A() {
        int i2 = this.A00;
        if (i2 > 0 && !TextUtils.isEmpty(this.A0A.A0t(i2 - 1).A11())) {
            InterfaceC4419If interfaceC4419If = this.A0E;
            String A11 = this.A0A.A0t(this.A00 - 1).A11();
            C4704NL c4704nl = new C4704NL();
            AbstractC4803Ow abstractC4803Ow = this.A04;
            C4704NL A03 = c4704nl.A03(abstractC4803Ow != null ? abstractC4803Ow.getAdViewabilityChecker() : null);
            AbstractC4803Ow abstractC4803Ow2 = this.A04;
            interfaceC4419If.A9J(A11, A03.A02(abstractC4803Ow2 != null ? abstractC4803Ow2.getTouchDataRecorder() : null).A05());
        }
    }

    private void A0B() {
        this.A0D.A0E().A4B();
        this.A07 = true;
        this.A03 = new C4718NZ(this.A0D, this.A0A, this.A0E, this.A0H, this.A0I.getToolbarHeight(), this.A02);
        C4806Oz c4806Oz = null;
        Iterator<C4806Oz> it = this.A0K.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A0M[1].charAt(22) == '6') {
                String[] strArr = A0M;
                strArr[7] = "ZPnrdglx3i";
                strArr[5] = "Z92DtyKnO3";
                if (!hasNext) {
                    break;
                }
                C4806Oz s2 = it.next();
                if (s2.A00 == C4806Oz.A06) {
                    c4806Oz = s2;
                    break;
                }
            } else {
                throw new RuntimeException();
            }
        }
        if (c4806Oz != null) {
            A0H(this.A03, c4806Oz);
        } else if (!this.A0K.isEmpty()) {
            A0H(this.A03, this.A0K.get(0));
        }
        A0P(true);
        this.A0I.setOnlyPageDetails(null);
        AbstractC4803Ow abstractC4803Ow = this.A04;
        if (abstractC4803Ow != null) {
            C4590LV.A0J(abstractC4803Ow);
            this.A04.A0K();
            this.A04 = null;
        }
        C4590LV.A0J(this.A03);
        C4590LV.A0G(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, this.A03);
        addView(this.A03, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void A0D() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        this.A0G.A05(EnumC4576LH.A04);
    }

    private synchronized void A0E() {
        this.A0H.A3z(this.A0J.A5o());
        this.A05.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(float f2) {
        float seenCurrentPosMS;
        float A00 = A00(this.A00 - 1);
        float seenCurrentPosMS2 = (this.A0A.A11() ? 0 : this.A01) + f2;
        if (A00 > 0.0f) {
            seenCurrentPosMS = seenCurrentPosMS2 / A00;
        } else {
            seenCurrentPosMS = 1.0f;
        }
        if (this.A06 && this.A0A.A11()) {
            this.A06 = false;
            this.A0I.setProgressImmediate(0.0f);
        }
        float unskippableSeconds = 100.0f * seenCurrentPosMS;
        this.A0I.setProgress(unskippableSeconds);
        if (seenCurrentPosMS >= 1.0f && !this.A09) {
            this.A09 = true;
            this.A0I.setToolbarActionMode(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(int i2) {
        this.A0D.A0E().A48(i2);
        this.A09 = true;
        A0E();
        A0A();
        this.A0H.A3z(this.A0J.A6n());
    }

    private void A0H(ViewGroup viewGroup, C4806Oz c4806Oz) {
        if (c4806Oz.A00 == C4806Oz.A06 && c4806Oz.A03 != null) {
            C4734Np.A00(this.A0D, viewGroup, c4806Oz.A03);
        } else {
            C4590LV.A0M(viewGroup, c4806Oz.A01);
        }
        this.A0I.setFullscreen(c4806Oz.A05);
        this.A0I.A06(c4806Oz.A02, c4806Oz.A04);
    }

    private void A0I(AbstractC5510aS abstractC5510aS) {
        if (A0V(abstractC5510aS)) {
            int i2 = this.A02;
            if (A0M[2].charAt(7) != '3') {
                throw new RuntimeException();
            }
            A0M[2] = "vyv5r133RkdgG8M1gH7WIgZDBjsgq9Je";
            if (i2 == 2) {
                this.A0I.setOnlyPageDetails(abstractC5510aS.A0z());
                return;
            }
        }
        this.A0I.setOnlyPageDetails(null);
    }

    private final void A0J(C36345J c36345j) {
        c36345j.A0N(this.A0B);
        int i2 = c36345j.A0J().getResources().getConfiguration().orientation;
        this.A02 = i2;
        A0Q(this.A0A.A0y(), i2);
        A0D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0P(boolean z) {
        boolean z2 = (!A0T() || A0S() || A0U()) ? false : true;
        boolean A0S = A0S();
        if (A0M[1].charAt(22) != '6') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[7] = "fhNsXNJVUA";
        strArr[5] = "wXa0tVX5fv";
        if (!A0S && !z2) {
            this.A09 = true;
            if (z) {
                this.A0I.setToolbarActionMessage(A08(0, 0, 66));
            }
            this.A0I.setToolbarActionMode(0);
            return;
        }
        this.A0I.setToolbarActionMode(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0Q(boolean z, int i2) {
        AbstractC4803Ow abstractC4803Ow = this.A04;
        if (abstractC4803Ow != null) {
            abstractC4803Ow.A0K();
            AbstractC4803Ow abstractC4803Ow2 = this.A04;
            if (A0M[1].charAt(22) != '6') {
                throw new RuntimeException();
            }
            A0M[2] = "W3TlfOl3oEXDpQnuuCTH10eCcUmU4b3A";
            abstractC4803Ow2.removeAllViews();
            C4590LV.A0J(this.A04);
        }
        if (!A0S()) {
            this.A09 = true;
            if (A0T()) {
                A0B();
                return;
            } else {
                A0G(1);
                return;
            }
        }
        if (this.A0A.A11()) {
            this.A09 = false;
            this.A0I.setProgressImmediate(0.0f);
        }
        boolean isLoaded = this.A0D.A00().A8m(this.A0A.A0t(this.A00).A11(), this.A0A.A0u());
        if (!isLoaded) {
            this.A0D.A0E().A49();
            A0G(2);
            return;
        }
        AbstractC4803Ow A07 = A07(z, i2);
        this.A04 = A07;
        setupToolbarForAd(A07);
        addView(this.A04, 0, A0N);
        this.A00++;
        this.A04.A0M();
    }

    private boolean A0R() {
        AbstractC4803Ow abstractC4803Ow;
        if (!this.A09) {
            AbstractC4803Ow abstractC4803Ow2 = this.A04;
            if (abstractC4803Ow2 == null || !abstractC4803Ow2.A0Q() || this.A0A.A0p() != 1) {
                return false;
            }
            A0Q(false, this.A02);
            return true;
        }
        if (A0S() && (abstractC4803Ow = this.A04) != null && (abstractC4803Ow.A0Q() || this.A0A.A0p() == 2)) {
            if (!this.A0A.A11()) {
                this.A08 = true;
            }
            A0Q(false, this.A02);
            return true;
        }
        AbstractC4803Ow abstractC4803Ow3 = this.A04;
        if (abstractC4803Ow3 != null && abstractC4803Ow3.A0P()) {
            this.A0I.setToolbarActionMode(0);
            this.A0D.A0E().A4C();
            this.A04.A0L();
            return true;
        }
        if (A0T() && !A0U()) {
            A0B();
            return true;
        }
        if ((this.A04 instanceof C5019SQ) && A0S()) {
            A0Q(false, this.A02);
            return true;
        }
        this.A0F.A04(EnumC4426Im.A07, null);
        A0G(4);
        return true;
    }

    private boolean A0S() {
        return this.A00 < this.A0A.A0q();
    }

    private boolean A0T() {
        return this.A0A.A0p() == 2;
    }

    private final boolean A0U() {
        return this.A07;
    }

    public static boolean A0V(AbstractC5510aS abstractC5510aS) {
        return TextUtils.isEmpty(abstractC5510aS.A0v().A0D().A08());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        this.A0H.A3Q(this, A0N);
        A0J(c36345j);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
        AbstractC4803Ow abstractC4803Ow = this.A04;
        if (abstractC4803Ow != null) {
            abstractC4803Ow.A0N(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
        AbstractC4803Ow abstractC4803Ow = this.A04;
        if (abstractC4803Ow != null) {
            abstractC4803Ow.A0O(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
    }

    public AbstractC4803Ow getContentView() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public String getCurrentClientToken() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A02 = configuration.orientation;
        AbstractC4803Ow abstractC4803Ow = this.A04;
        if (abstractC4803Ow != null) {
            abstractC4803Ow.onConfigurationChanged(configuration);
        }
        AbstractC4803Ow abstractC4803Ow2 = this.A04;
        if (abstractC4803Ow2 instanceof C5019SQ) {
            A0H(abstractC4803Ow2, abstractC4803Ow2.getFullScreenAdStyle());
            A0I(this.A04.getAdDataBundle());
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        AbstractC4803Ow abstractC4803Ow = this.A04;
        if (abstractC4803Ow != null) {
            abstractC4803Ow.A0K();
            this.A04 = null;
        }
        this.A0D.A00().A4E(this.A0A.A0u());
        this.A0G.A03();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC4614Lt interfaceC4614Lt) {
    }

    public void setServerSideRewardHandler(C4837PU c4837pu) {
        this.A05 = c4837pu;
    }

    private void setupToolbarForAd(AbstractC4803Ow abstractC4803Ow) {
        if (this.A0I == null) {
            return;
        }
        this.A06 = true;
        AbstractC5510aS A0t = this.A0A.A0t(this.A00);
        this.A0I.A09(this.A0D, A0t.A0p());
        this.A0I.A08(A0t.A0z(), A0t.A11(), A00(this.A00));
        C4806Oz fullScreenAdStyle = abstractC4803Ow.getFullScreenAdStyle();
        A0H(abstractC4803Ow, fullScreenAdStyle);
        this.A0K.add(fullScreenAdStyle);
        this.A0I.setToolbarActionMessage(A08(4, 3, 90) + (this.A00 + 1) + A08(0, 4, 42) + this.A0A.A0q());
        if (this.A08) {
            this.A0I.setToolbarActionMode(1);
        }
        A0I(A0t);
    }
}
