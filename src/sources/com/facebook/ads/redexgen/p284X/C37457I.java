package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.7I */
/* loaded from: assets/audience_network.dex */
public final class C37457I extends AbstractC5094Td implements InterfaceC4824PH {
    public static byte[] A0N;
    public static String[] A0O = {"jpfQHsJU1lQWxp7CXlwdVdxcmzkEjD3g", "zEjz0M8mBGIlVid6uM60nN2wm9TWrUGD", "N1PpSZkKdQQSk7AxXPBdtL04F7CB9SRH", "NsCDsqdLjA318x1fHEY8u0Kcg9miAoAi", "WmIcjMDFfLwNDk", "", "Zb94j8IQkKLdVAKFmXIR3eGQpuAhW41l", "pxOHyfKHQ8aixQeNEjeruqZzDXsiYM9P"};
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public int A00;
    public int A01;
    public int A02;
    public RelativeLayout A03;
    public C4198F0 A04;
    public C37026Q A05;
    public C34562O A06;
    public AbstractC4710NR A07;
    public C4726Nh A08;
    public C4993S0 A09;
    public AbstractC4905Qa A0A;
    public C4906Qb A0B;
    public String A0C;
    public List<C4819PC> A0D;
    public final int A0E;
    public final C33921M A0F;
    public final C5371YA A0G;
    public final C4582LN A0H;
    public final InterfaceC4614Lt A0I;
    public final C4744Nz A0J;
    public final C4825PI A0K;
    public final C4825PI A0L;
    public final C4475Jb A0M;

    public static String A07(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0N, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = (copyOfRange[i5] - i4) - 14;
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            copyOfRange[i5] = (byte) i6;
        }
        return new String(copyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0B() {
        int min;
        int i2;
        int i3;
        int i4 = getResources().getConfiguration().orientation;
        int i5 = C4553Ku.A03.widthPixels;
        int i6 = C4553Ku.A03.heightPixels;
        if (i4 == 1) {
            min = Math.min(i5 - (A0Q * 4), i6 / 2);
            i2 = (i5 - min) / 8;
            i3 = i2 * 4;
            this.A0K.setVisibility(8);
            this.A0L.setVisibility(8);
        } else {
            min = Math.min(i6, i5);
            i2 = (i5 - min) / 2;
            i3 = i2;
            A09();
        }
        C34562O c34562o = this.A06;
        if (c34562o == null) {
            Log.e(A07(61, 17, 7), A07(0, 28, 11));
            onDestroy();
            return;
        }
        C4992Rz fullscreenCarouselRecyclerViewAdapter = c34562o.getFullscreenCarouselRecyclerViewAdapter();
        if (fullscreenCarouselRecyclerViewAdapter != null) {
            fullscreenCarouselRecyclerViewAdapter.A0F(min, i2, i3);
            fullscreenCarouselRecyclerViewAdapter.A06();
        }
    }

    public static void A0C() {
        byte[] bArr = {94, -117, -117, -120, -117, 57, 124, -117, 126, 122, -115, -126, -121, Byte.MIN_VALUE, 57, 124, 122, -117, -120, -114, -116, 126, -123, 57, -113, -126, 126, -112, 89, -122, -122, -125, -122, 52, -117, 124, 125, Byte.MIN_VALUE, 121, 52, 119, 117, -122, -125, -119, -121, 121, Byte.MIN_VALUE, 52, 119, 117, -122, 120, 52, 119, 124, 117, -126, 123, 121, 66, 91, 87, 86, -118, 121, 126, 122, -125, 120, 122, 99, 122, -119, -116, -124, -121, Byte.MIN_VALUE, -97, -94, -99, -94, -97, -78, -97, -99, -96, -77, -84, -94, -86, -93, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -32, -17, -86, -27, -22, -16, -31, -18, -17, -16, -27, -16, -27, -35, -24, -86, -33, -24, -27, -33, -25, -31, -32};
        if (A0O[0].charAt(17) == 'P') {
            throw new RuntimeException();
        }
        A0O[0] = "0pXVmbGKHAzIVbBBK7Eyv6Mrdc2f0VIY";
        A0N = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final void A0E(int i2, Bundle bundle) {
        boolean z = i2 == 1;
        this.A03 = new RelativeLayout(getContext());
        C5054Sz c5054Sz = new C5054Sz(this.A0G, 0, this.A0D.get(0).A03().A0E().A00() == EnumC33881I.A05, this.A0F, super.A0A.A0v().A0F().A06(), A07(92, 37, 110), getAdEventManager(), this.A0I, this.A0B, this.A0H, super.A0A.A0x());
        this.A07 = c5054Sz;
        c5054Sz.A0C(z ? 1 : 0);
        this.A03.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A0A = new C4991Ry(this);
        C4906Qb c4906Qb = new C4906Qb(this, 1, new WeakReference(this.A0A), this.A0G);
        this.A0B = c4906Qb;
        c4906Qb.A0W(this.A01);
        this.A0B.A0X(this.A02);
        C34562O c34562o = new C34562O(this.A0G);
        this.A06 = c34562o;
        C4590LV.A0K(c34562o);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.A09 = new C4993S0(this.A06, i2, this.A0D, this.A0B, bundle);
        if (this.A0C != null) {
            this.A06.setAdapter(new C4992Rz(this.A0G, this.A0D, this.A04, super.A0C, this.A05, this.A0B, this.A0H, getAudienceNetworkListener(), this.A0C, this.A09, this.A0M, super.A0E));
            A0B();
        } else {
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            Log.e(A07(61, 17, 7), A07(0, 28, 11));
            onDestroy();
        }
        A0G(this.A09);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        if (C4403IP.A1X(this.A0G)) {
            InterfaceC4431Ir A0A = this.A0G.A0A();
            C34562O c34562o2 = this.A06;
            String A11 = super.A0A.A11();
            if (A0O[4].length() == 17) {
                throw new RuntimeException();
            }
            A0O[5] = "";
            A0A.AGA(c34562o2, A11, false);
        }
        this.A03.addView(this.A06, layoutParams);
        A0A();
        this.A03.addView(this.A08);
        this.A07.setTitleMaxLines(3);
        this.A07.A0A();
        this.A07.A09();
        this.A03.addView(this.A07, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        int i3 = A0P;
        layoutParams3.width = i3;
        layoutParams3.height = i3;
        int i4 = A0Q;
        layoutParams3.setMargins(i4, 0, 0, 0);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        layoutParams4.width = i3;
        layoutParams4.height = i3;
        layoutParams4.setMargins(0, 0, i4, 0);
        this.A03.addView(this.A0K, layoutParams3);
        this.A03.addView(this.A0L, layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        this.A03.addView(this.A0M, layoutParams5);
        A0W(this.A03, true, i2);
        removeView(findViewById(C4734Np.A00));
        if (C4403IP.A2H(this.A0G)) {
            C4590LV.A0M(this, -1);
        } else {
            C4734Np.A00(this.A0J.A05(), this, this.A04.A0v().A0D().A07());
        }
        if (this.A0C != null) {
            this.A07.setInfo(this.A04.A0v().A0E(), this.A04.A0v().A0F(), this.A0C, super.A0A.A0z().A01(), null);
        }
    }

    static {
        A0C();
        A0Q = (int) (C4553Ku.A02 * 8.0f);
        A0R = (int) (C4553Ku.A02 * 8.0f);
        A0S = (int) (C4553Ku.A02 * 12.0f);
        A0P = (int) (C4553Ku.A02 * 42.0f);
    }

    public C37457I(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, C37026Q c37026q, InterfaceC4614Lt interfaceC4614Lt, C4198F0 c4198f0) {
        super(c5371ya, interfaceC4419If, interfaceC4614Lt, c4198f0);
        C4582LN c4582ln = new C4582LN();
        this.A0H = c4582ln;
        this.A00 = -1;
        this.A05 = c37026q;
        this.A0G = c5371ya;
        this.A0I = interfaceC4614Lt;
        this.A0E = super.A0A.A13().size();
        this.A0M = new C4475Jb(c5371ya);
        this.A0L = new C4825PI(c5371ya, EnumC4823PG.A04, this);
        this.A0K = new C4825PI(c5371ya, EnumC4823PG.A03, this);
        this.A0J = new C4743Ny(c5371ya, interfaceC4419If, getAudienceNetworkListener(), this.A04, null, this.A0B, c4582ln).A0H(super.A0E).A0K();
        this.A0F = c4198f0.A0u().A01();
        if (C4403IP.A1m(c5371ya)) {
            super.A0E.setProgressSpinnerInvisible(true);
        }
    }

    private void A09() {
        if (this.A00 > 0) {
            this.A0K.setVisibility(0);
        } else {
            this.A0K.setVisibility(8);
        }
        if (this.A00 != this.A0E - 1) {
            C4825PI c4825pi = this.A0L;
            String[] strArr = A0O;
            if (strArr[7].charAt(14) == strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            A0O[0] = "6a52QfyEa3IWfhbHGHqjZ8J10HxaoQoC";
            c4825pi.setVisibility(0);
            return;
        }
        this.A0L.setVisibility(8);
    }

    private void A0A() {
        if (this.A08 != null && this.A06 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (getResources().getConfiguration().orientation == 1) {
                layoutParams.addRule(3, this.A06.getId());
                layoutParams.setMargins(0, A0Q, 0, 0);
            } else {
                layoutParams.addRule(12);
                layoutParams.setMargins(0, 0, 0, A0Q);
            }
            layoutParams.addRule(14);
            this.A08.setLayoutParams(layoutParams);
        }
    }

    private final void A0D() {
        C34562O c34562o = this.A06;
        if (c34562o != null) {
            c34562o.removeAllViews();
            this.A06 = null;
        }
        C4726Nh c4726Nh = this.A08;
        if (c4726Nh != null) {
            c4726Nh.removeAllViews();
            this.A08 = null;
        }
        RelativeLayout relativeLayout = this.A03;
        if (A0O[5].length() != 0) {
            throw new RuntimeException();
        }
        A0O[5] = "";
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    private void A0F(C4198F0 c4198f0) {
        this.A04 = c4198f0;
        this.A0C = c4198f0.A11();
        this.A01 = this.A04.A0C();
        this.A02 = this.A04.A0D();
        List<C33831D> A13 = this.A04.A13();
        List<AdInfo> adInfoList = new ArrayList<>(A13.size());
        this.A0D = adInfoList;
        for (int i2 = 0; i2 < A13.size(); i2++) {
            C33831D c33831d = A13.get(i2);
            List<C4819PC> list = this.A0D;
            int i3 = A13.size();
            list.add(new C4819PC(i2, i3, c33831d));
        }
    }

    private void A0G(C4993S0 c4993s0) {
        new C4150EE().A0G(this.A06);
        c4993s0.A0Z(new C4990Rx(this));
        C4726Nh c4726Nh = new C4726Nh(this.A0G, super.A05.A01(), this.A0D.size());
        this.A08 = c4726Nh;
        C4590LV.A0K(c4726Nh);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0R);
        layoutParams.setMargins(0, A0S, 0, 0);
        this.A08.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5094Td
    public final boolean A0c() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        C4198F0 dataBundle = (C4198F0) intent.getSerializableExtra(A07(78, 14, 48));
        A0X(c36345j);
        if (dataBundle != null) {
            A0F(dataBundle);
        }
        A0E(c36345j.A0J().getResources().getConfiguration().orientation, bundle);
        c36345j.A0N(new C4989Rw(this, c36345j));
        int A03 = super.A0A.A0v().A0D().A03();
        if (A03 > 0) {
            A0V(A03);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5094Td, com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
        super.ACJ(z);
        C4993S0 c4993s0 = this.A09;
        if (c4993s0 != null) {
            c4993s0.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5094Td, com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
        super.ACj(z);
        C4993S0 c4993s0 = this.A09;
        if (c4993s0 != null) {
            c4993s0.A0R();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4824PH
    public final void AD6(EnumC4823PG enumC4823PG) {
        int i2;
        C34562O c34562o = this.A06;
        if (c34562o != null) {
            C5434ZC layoutManager = c34562o.getLayoutManager();
            if (enumC4823PG == EnumC4823PG.A03) {
                int i3 = this.A00;
                i2 = i3 <= 0 ? 0 : i3 - 1;
                layoutManager.A21(this.A06, new C36064r(), i2);
            } else {
                int i4 = this.A00;
                int i5 = this.A0E;
                i2 = i4 >= i5 + (-1) ? i5 - 1 : i4 + 1;
                layoutManager.A21(this.A06, new C36064r(), i2);
            }
            setUpLayoutForCardAtIndex(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
        C4993S0 c4993s0 = this.A09;
        if (c4993s0 != null) {
            c4993s0.A0X(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5094Td
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bundle savedInstanceState = new Bundle();
        AEt(savedInstanceState);
        super.onConfigurationChanged(configuration);
        A0B();
        C34562O c34562o = this.A06;
        if (c34562o != null && this.A09 != null) {
            c34562o.getLayoutManager().A1t(Math.max(this.A00, 0));
            this.A09.A0U(Math.max(this.A00, 0));
        }
        A0A();
        AbstractC4710NR abstractC4710NR = this.A07;
        if (abstractC4710NR != null) {
            abstractC4710NR.A0C(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5094Td, com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        super.onDestroy();
        if (C4403IP.A1X(this.A0G)) {
            InterfaceC4431Ir A0A = this.A0G.A0A();
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[4] = "nCvA44nJ0TVVJ";
            A0A.AFz(this.A06);
        }
        if (!TextUtils.isEmpty(this.A0C)) {
            super.A0C.A9J(this.A0C, new C4704NL().A03(this.A0B).A02(this.A0H).A05());
        }
        A0D();
        this.A0B.A0V();
        this.A0B = null;
        this.A0A = null;
        this.A0D = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0H.A06(this.A0G, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    private void setAdDetailsToolBarClickListener(int i2) {
        InterfaceC4617Lw interfaceC4617Lw;
        if (this.A06 == null || !C4403IP.A0z(this.A0J.A05()) || i2 < 0 || this.A06.getAdapter() == null) {
            return;
        }
        C34562O c34562o = this.A06;
        String[] strArr = A0O;
        if (strArr[3].charAt(28) == strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[7] = "L2Q99TOJcURMOBK7mibMWk3Gkyoj0cp8";
        strArr2[1] = "bh6RAua9XdYQzRZgXDnYUJ30pnvEuGys";
        if (i2 >= c34562o.getAdapter().A0D() || (interfaceC4617Lw = (InterfaceC4617Lw) this.A06.A1F(i2)) == null) {
            return;
        }
        interfaceC4617Lw.AF7();
        interfaceC4617Lw.AF5(this.A07);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setUpLayoutForCardAtIndex(int r12) {
        /*
            r11 = this;
            com.facebook.ads.redexgen.X.Nh r0 = r11.A08
            if (r0 == 0) goto L7
            r0.A00(r12)
        L7:
            com.facebook.ads.redexgen.X.F0 r0 = r11.A04
            com.facebook.ads.redexgen.X.1D r4 = r0.A0w(r12)
            if (r4 == 0) goto L81
            int r0 = r11.A00
            if (r0 == r12) goto L81
            r11.A00 = r12
            android.content.res.Resources r0 = r11.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r1 = r0.orientation
            r0 = 2
            if (r1 != r0) goto L25
            r11.A09()
        L25:
            int r0 = com.facebook.ads.redexgen.p284X.C4734Np.A00
            android.view.View r0 = r11.findViewById(r0)
            r11.removeView(r0)
            com.facebook.ads.redexgen.X.YA r0 = r11.A0G
            boolean r0 = com.facebook.ads.redexgen.p284X.C4403IP.A2H(r0)
            if (r0 == 0) goto La6
            r0 = -1
            com.facebook.ads.redexgen.p284X.C4590LV.A0M(r11, r0)
        L3a:
            java.lang.String r0 = r11.A0C
            if (r0 == 0) goto L58
            com.facebook.ads.redexgen.X.NR r5 = r11.A07
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C37457I.A0O
            r0 = 0
            r1 = r1[r0]
            r0 = 17
            char r1 = r1.charAt(r0)
            r0 = 80
            if (r1 == r0) goto Lb8
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C37457I.A0O
            java.lang.String r1 = "kFih28rpO37RepskuaJrvvoNb65qRIkh"
            r0 = 6
            r2[r0] = r1
            if (r5 != 0) goto L8a
        L58:
            r2 = 61
            r1 = 17
            r0 = 7
            java.lang.String r3 = A07(r2, r1, r0)
            r2 = 28
            r1 = 33
            r0 = 6
            java.lang.String r0 = A07(r2, r1, r0)
            android.util.Log.e(r3, r0)
        L6d:
            com.facebook.ads.redexgen.X.1G r0 = r4.A0D()
            java.lang.String r0 = r0.A08()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L82
            com.facebook.ads.redexgen.X.Jb r1 = r11.A0M
            r0 = 0
            r1.setVisibility(r0)
        L81:
            return
        L82:
            com.facebook.ads.redexgen.X.Jb r1 = r11.A0M
            r0 = 8
            r1.setVisibility(r0)
            goto L81
        L8a:
            com.facebook.ads.redexgen.X.1K r6 = r4.A0E()
            com.facebook.ads.redexgen.X.1N r7 = r4.A0F()
            java.lang.String r8 = r11.A0C
            com.facebook.ads.redexgen.X.aS r0 = r11.A0A
            com.facebook.ads.redexgen.X.1X r0 = r0.A0z()
            java.lang.String r9 = r0.A01()
            r10 = 0
            r5.setInfo(r6, r7, r8, r9, r10)
            r11.setAdDetailsToolBarClickListener(r12)
            goto L6d
        La6:
            com.facebook.ads.redexgen.X.Nz r0 = r11.A0J
            com.facebook.ads.redexgen.X.YA r1 = r0.A05()
            com.facebook.ads.redexgen.X.1G r0 = r4.A0D()
            java.lang.String r0 = r0.A07()
            com.facebook.ads.redexgen.p284X.C4734Np.A00(r1, r11, r0)
            goto L3a
        Lb8:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C37457I.setUpLayoutForCardAtIndex(int):void");
    }
}
