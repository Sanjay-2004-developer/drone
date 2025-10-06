package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.RX */
/* loaded from: assets/audience_network.dex */
public class C4964RX extends RelativeLayout implements InterfaceC4904QZ, InterfaceC4845Pc, InterfaceC4902QX {
    public static byte[] A0E;
    public static String[] A0F = {"bTF0mPynjITMPKd7AWnGFE0wjuUHqGk", "NLuteA0O4hImypGMVaagZ7KROvpQko", "vHIsSgA1dNPe0TxNLDw8T5r", "Tu3OEd7", "fTm", "FLX2LFKD3Z9kyRG7iyj3Ajj18EKg1", "ES7oyLysdjBWPeOJZDQ9P8Sn", "e8"};
    public static final C4765OK A0G;
    public static final C4640MJ A0H;
    public static final C4634MD A0I;
    public static final C4588LT A0J;
    public static final C4583LO A0K;
    public static final C4544Kl A0L;
    public static final C4518KJ A0M;
    public static final C4515KG A0N;
    public int A00;
    public C4427In A01;
    public C4849Pg A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Handler A07;
    public final Handler A08;
    public final View.OnTouchListener A09;
    public final C5371YA A0A;
    public final C38218Z<AbstractC38228a, C38208Y> A0B;
    public final List<InterfaceC4853Pk> A0C;
    public final InterfaceC4901QW A0D;

    public static String A0F(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 103);
        }
        return new String(copyOfRange);
    }

    public static void A0I() {
        byte[] bArr = {4, 87, 73, 71, 4, 88, 83, 88, 69, 80, 4, 91, 69, 88, 71, 76, 4, 88, 77, 81, 73, 38, 88, 85, 85, 72, 81, 87, 79, 92, 3, 68, 87, 3};
        if (A0F[6].length() != 24) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[5] = "dnbQEbQJ0095hjHrUlDt4BBpkj0Wp";
        strArr[7] = "GI";
        A0E = bArr;
    }

    static {
        A0I();
        A0I = new C4634MD();
        A0G = new C4765OK();
        A0J = new C4588LT();
        A0K = new C4583LO();
        A0H = new C4640MJ();
        A0L = new C4544Kl();
        A0N = new C4515KG();
        A0M = new C4518KJ();
    }

    public C4964RX(C5371YA c5371ya) {
        super(c5371ya);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C38218Z<>();
        this.A05 = true;
        this.A00 = 200;
        this.A09 = new ViewOnTouchListenerC4844Pb(this);
        this.A0A = c5371ya;
        if (A0S(c5371ya)) {
            this.A0D = new TextureViewSurfaceTextureListenerC4425Il(c5371ya);
        } else {
            this.A0D = new TextureViewSurfaceTextureListenerC4423Ij(c5371ya);
        }
        A0G();
    }

    public C4964RX(C5371YA c5371ya, AttributeSet attributeSet) {
        super(c5371ya, attributeSet);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C38218Z<>();
        this.A05 = true;
        this.A00 = 200;
        this.A09 = new ViewOnTouchListenerC4844Pb(this);
        this.A0A = c5371ya;
        if (A0S(c5371ya)) {
            this.A0D = new TextureViewSurfaceTextureListenerC4425Il(c5371ya, attributeSet);
        } else {
            this.A0D = new TextureViewSurfaceTextureListenerC4423Ij(c5371ya, attributeSet);
        }
        A0G();
    }

    public C4964RX(C5371YA c5371ya, AttributeSet attributeSet, int i2) {
        super(c5371ya, attributeSet, i2);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C38218Z<>();
        this.A05 = true;
        this.A00 = 200;
        this.A09 = new ViewOnTouchListenerC4844Pb(this);
        this.A0A = c5371ya;
        if (A0S(c5371ya)) {
            this.A0D = new TextureViewSurfaceTextureListenerC4425Il(c5371ya, attributeSet, i2);
        } else {
            this.A0D = new TextureViewSurfaceTextureListenerC4423Ij(c5371ya, attributeSet, i2);
        }
        A0G();
    }

    public static /* synthetic */ C4634MD A0C() {
        C4634MD c4634md = A0I;
        if (A0F[0].length() != 31) {
            throw new RuntimeException();
        }
        A0F[6] = "XnBln0F0zo0j2g49JSScdoR2";
        return c4634md;
    }

    private void A0G() {
        this.A06 = C4403IP.A0p(this.A0A);
        this.A0A.A0E().A2y();
        this.A0D.setRequestedVolume(1.0f);
        this.A0D.setVideoStateChangeListener(this);
        this.A02 = new C4849Pg(this.A0A, this.A0D);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
        setOnTouchListener(this.A09);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H() {
        this.A07.postDelayed(new C4968Rb(this), this.A00);
    }

    private final void A0J() {
        for (InterfaceC4853Pk plugin : this.A0C) {
            if (plugin instanceof AbstractC4840PX) {
                A0Q((AbstractC4840PX) plugin);
            }
            plugin.A9D(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(int i2) {
        if (C4403IP.A0t(this.A0A)) {
            Toast.makeText(this.A0A, A0F(21, 13, 124) + (i2 / 1000.0f) + A0F(0, 21, 125), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L(EnumC4426Im enumC4426Im) {
        C4427In c4427In = this.A01;
        if (c4427In == null) {
            return;
        }
        c4427In.A04(enumC4426Im, null);
    }

    private void A0P(InterfaceC4853Pk interfaceC4853Pk) {
        if (interfaceC4853Pk instanceof AbstractC4840PX) {
            A0R((AbstractC4840PX) interfaceC4853Pk);
        }
        interfaceC4853Pk.AG0(this);
    }

    private void A0Q(AbstractC4840PX abstractC4840PX) {
        if (abstractC4840PX.getParent() == null) {
            if (abstractC4840PX instanceof C37176j) {
                this.A02.A00(abstractC4840PX);
            } else {
                addView(abstractC4840PX);
            }
        }
    }

    private void A0R(AbstractC4840PX abstractC4840PX) {
        if (abstractC4840PX instanceof C37176j) {
            this.A02.A01(abstractC4840PX);
        } else {
            C4590LV.A0J(abstractC4840PX);
        }
    }

    private boolean A0S(C5371YA c5371ya) {
        return C4403IP.A2O(c5371ya, C4888QJ.A03());
    }

    public final void A0V() {
        this.A0D.setVideoStateChangeListener(null);
        this.A0D.destroy();
    }

    public final void A0W() {
        if (A0i()) {
            return;
        }
        this.A0D.A8G();
    }

    public final void A0X() {
        Iterator<InterfaceC4853Pk> it = this.A0C.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A0F[0].length() != 31) {
                throw new RuntimeException();
            }
            A0F[0] = "GYUlZXdJo7nruMh2UHaMalRUd7rYm0D";
            if (hasNext) {
                A0P(it.next());
            } else {
                this.A0C.clear();
                String[] strArr = A0F;
                if (strArr[4].length() != strArr[3].length()) {
                    String[] strArr2 = A0F;
                    strArr2[4] = "dBG";
                    strArr2[3] = "pEPub8w";
                    return;
                }
                return;
            }
        }
    }

    public final void A0Y(int i2) {
        this.A07.removeCallbacksAndMessages(null);
        this.A0D.seekTo(i2);
    }

    public final void A0Z(int i2) {
        this.A0D.AFo(i2);
    }

    public final void A0a(EnumC4847Pe enumC4847Pe) {
        C4965RY c4965ry = new C4965RY(this);
        if (this.A06) {
            ExecutorC4584LP.A00(c4965ry);
        } else {
            Handler handler = this.A08;
            if (A0F[6].length() != 24) {
                throw new RuntimeException();
            }
            A0F[6] = "kK0l9LoMdPIpLA2D0gOeof4W";
            handler.post(c4965ry);
        }
        this.A0D.AFc(enumC4847Pe.A02());
    }

    public final void A0b(EnumC4852Pj enumC4852Pj, int i2) {
        if (this.A03 && this.A0D.getState() == EnumC4903QY.A06) {
            this.A03 = false;
        }
        this.A0D.AFh(enumC4852Pj, i2);
    }

    public final void A0c(InterfaceC4853Pk interfaceC4853Pk) {
        this.A0C.add(interfaceC4853Pk);
    }

    public final void A0d(InterfaceC4853Pk interfaceC4853Pk) {
        this.A0C.remove(interfaceC4853Pk);
        A0P(interfaceC4853Pk);
    }

    public final void A0e(boolean z, int i2) {
        if (A0i()) {
            return;
        }
        this.A0D.ADk(z, i2);
    }

    public final void A0f(boolean z, boolean z2, int i2) {
        this.A05 = z2;
        A0e(z, i2);
    }

    public final boolean A0g() {
        return this.A0D.A8R();
    }

    public final boolean A0h() {
        return getVolume() == 0.0f;
    }

    public final boolean A0i() {
        return getState() == EnumC4903QY.A05;
    }

    public final boolean A0j() {
        return A0i() && this.A0D.A8z();
    }

    public final boolean A0k() {
        return getState() == EnumC4903QY.A0A;
    }

    public final boolean A0l() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4845Pc
    public final boolean A8r() {
        return A0S(this.A0A);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4845Pc
    public final boolean A8u() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4904QZ
    public final void ABQ(final long j2, final long j3, final long j4, final float f2) {
        if (!C4403IP.A1Y(this.A0A)) {
            return;
        }
        this.A0B.A02(new AbstractC4815P8(j2, j3, j4, f2) { // from class: com.facebook.ads.redexgen.X.73
        });
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4904QZ
    public final void AC1() {
        A0e(true, 4);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4904QZ
    public final void AC2() {
        A0b(EnumC4852Pj.A04, 6);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4904QZ
    public final void ACs(int i2, int i3) {
        C4966RZ c4966rz = new C4966RZ(this, i2, i3);
        if (this.A06) {
            ExecutorC4584LP.A00(c4966rz);
        } else {
            this.A08.post(c4966rz);
        }
        A0H();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4904QZ
    public final void ADX(EnumC4903QY enumC4903QY) {
        int currentPositionInMillis = getCurrentPositionInMillis();
        int currentPositionMS = getDuration();
        C4967Ra c4967Ra = new C4967Ra(this, enumC4903QY, currentPositionInMillis, currentPositionMS);
        if (this.A06) {
            ExecutorC4584LP.A00(c4967Ra);
        } else {
            this.A08.post(c4967Ra);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4845Pc
    public int getCurrentPositionInMillis() {
        return this.A0D.getCurrentPosition();
    }

    public int getDuration() {
        return this.A0D.getDuration();
    }

    public C38218Z<AbstractC38228a, C38208Y> getEventBus() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4845Pc
    public long getInitialBufferTime() {
        return this.A0D.getInitialBufferTime();
    }

    public EnumC4903QY getState() {
        return this.A0D.getState();
    }

    public Handler getStateHandler() {
        return this.A08;
    }

    public TextureView getTextureView() {
        return (TextureView) this.A0D;
    }

    public int getVideoHeight() {
        return this.A0D.getVideoHeight();
    }

    public View getVideoImplView() {
        return this.A0D.getView();
    }

    public int getVideoProgressReportIntervalMs() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4845Pc
    public EnumC4852Pj getVideoStartReason() {
        return this.A0D.getStartReason();
    }

    public View getVideoView() {
        return this.A02;
    }

    public int getVideoWidth() {
        return this.A0D.getVideoWidth();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4845Pc
    public float getVolume() {
        return this.A0D.getVolume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.A0B.A02(A0M);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.A0B.A02(A0N);
        super.onDetachedFromWindow();
    }

    public void setControlsAnchorView(View view) {
        InterfaceC4901QW interfaceC4901QW = this.A0D;
        if (interfaceC4901QW != null) {
            interfaceC4901QW.setControlsAnchorView(view);
        }
    }

    public void setFunnelLoggingHandler(C4427In c4427In) {
        this.A01 = c4427In;
    }

    public void setIsFullScreen(boolean z) {
        this.A04 = z;
        this.A0D.setFullScreen(z);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setVideoMPD(String str) {
        this.A0D.setVideoMPD(str);
    }

    public void setVideoProgressReportIntervalMs(int i2) {
        this.A00 = i2;
    }

    public void setVideoURI(Uri uri) {
        if (uri == null) {
            A0X();
        } else {
            A0J();
            this.A0D.setup(uri);
        }
        this.A03 = false;
    }

    public void setVideoURI(String str) {
        this.A0A.A0E().A35(str);
        setVideoURI(str != null ? C4535Kc.A00(str) : null);
    }

    public void setVolume(float f2) {
        if (f2 == 1.0f) {
            A0L(EnumC4426Im.A0f);
            this.A0A.A0E().A39();
        } else {
            A0L(EnumC4426Im.A0e);
            this.A0A.A0E().A38();
        }
        this.A0D.setRequestedVolume(f2);
        C38218Z<AbstractC38228a, C38208Y> eventBus = getEventBus();
        if (A0F[2].length() == 19) {
            throw new RuntimeException();
        }
        A0F[2] = "etD2zaPMct9y2wbR2YehsJmmTem";
        eventBus.A02(A0L);
    }
}
