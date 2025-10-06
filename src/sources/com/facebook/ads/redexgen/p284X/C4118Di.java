package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.facebook.ads.redexgen.X.Di */
/* loaded from: assets/audience_network.dex */
public final class C4118Di implements InterfaceC5328XT, InterfaceC38959m, InterfaceC38939k {
    public static byte[] A0O;
    public static String[] A0P = {"lFtWnCG46R5C0jFE4zUJTczpshBUtUUT", "lFOjdTcG38zZaGgojgc5eL5kqXnhZEZM", "wiGcXWoorOPZSjIllCfsaL8Ty45qvpEz", "HHU7rub9nESY9ymWNpU", "JQeT3oVWTWkCraIQT5Bxb1arMPILFYIY", "gEu", "Qio0MMI", "OwWxnbSWAOR1YegRtIWYLQC56lcDaoDA"};
    public float A00;
    public int A01;
    public int A02;
    public Surface A03;
    public SurfaceHolder A04;
    public TextureView A05;
    public Format A06;
    public Format A07;
    public C3920AB A08;
    public C3965Au A09;
    public C3965Au A0A;
    public InterfaceC4170EY A0B;
    public List<C4227FV> A0C;
    public boolean A0D;
    public final Handler A0E;
    public final InterfaceC5328XT A0F;
    public final SurfaceHolderCallbackC5326XR A0G;
    public final C5324XP A0H;
    public final CopyOnWriteArraySet<InterfaceC3936AR> A0I;
    public final CopyOnWriteArraySet<InterfaceC4093DH> A0J;
    public final CopyOnWriteArraySet<InterfaceC4231FZ> A0K;
    public final CopyOnWriteArraySet<InterfaceC4399IL> A0L;
    public final CopyOnWriteArraySet<InterfaceC4390IC> A0M;
    public final InterfaceC5327XS[] A0N;

    public static String A07(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0O, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 43);
        }
        return new String(copyOfRange);
    }

    public static void A0F() {
        A0O = new byte[]{126, -108, -104, -101, -105, -112, 112, -93, -102, 123, -105, -116, -92, -112, -99, -101, -67, -70, -82, -87, -85, -83, -100, -83, -64, -68, -67, -70, -83, -108, -79, -69, -68, -83, -74, -83, -70, 104, -87, -76, -70, -83, -87, -84, -63, 104, -67, -74, -69, -83, -68, 104, -73, -70, 104, -70, -83, -72, -76, -87, -85, -83, -84, 118};
    }

    static {
        A0F();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C4118Di(InterfaceC39039u interfaceC39039u, AbstractC4283GR abstractC4283GR, InterfaceC38829Z interfaceC38829Z, InterfaceC3989BK<C5305X6> interfaceC3989BK) {
        this(interfaceC39039u, abstractC4283GR, interfaceC38829Z, interfaceC3989BK, new C3909A0());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C4118Di(InterfaceC39039u interfaceC39039u, AbstractC4283GR abstractC4283GR, InterfaceC38829Z interfaceC38829Z, InterfaceC3989BK<C5305X6> interfaceC3989BK, C3909A0 c3909a0) {
        this(interfaceC39039u, abstractC4283GR, interfaceC38829Z, interfaceC3989BK, c3909a0, InterfaceC4339HL.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C4118Di(InterfaceC39039u interfaceC39039u, AbstractC4283GR abstractC4283GR, InterfaceC38829Z interfaceC38829Z, InterfaceC3989BK<C5305X6> interfaceC3989BK, C3909A0 c3909a0, InterfaceC4339HL interfaceC4339HL) {
        SurfaceHolderCallbackC5326XR surfaceHolderCallbackC5326XR = new SurfaceHolderCallbackC5326XR(this);
        this.A0G = surfaceHolderCallbackC5326XR;
        this.A0M = new CopyOnWriteArraySet<>();
        this.A0K = new CopyOnWriteArraySet<>();
        this.A0J = new CopyOnWriteArraySet<>();
        CopyOnWriteArraySet<InterfaceC4399IL> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.A0L = copyOnWriteArraySet;
        CopyOnWriteArraySet<InterfaceC3936AR> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
        this.A0I = copyOnWriteArraySet2;
        Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.A0E = handler;
        InterfaceC5327XS[] A4h = interfaceC39039u.A4h(handler, surfaceHolderCallbackC5326XR, surfaceHolderCallbackC5326XR, surfaceHolderCallbackC5326XR, surfaceHolderCallbackC5326XR, interfaceC3989BK);
        this.A0N = A4h;
        this.A00 = 1.0f;
        this.A01 = 0;
        this.A08 = C3920AB.A04;
        this.A02 = 1;
        this.A0C = Collections.emptyList();
        C4120Dk A02 = A02(A4h, abstractC4283GR, interfaceC38829Z, interfaceC4339HL);
        this.A0F = A02;
        C5324XP A00 = c3909a0.A00(A02, interfaceC4339HL);
        this.A0H = A00;
        A3M(A00);
        copyOnWriteArraySet.add(A00);
        copyOnWriteArraySet2.add(A00);
        A0I(A00);
        if (interfaceC3989BK instanceof C5309XA) {
            ((C5309XA) interfaceC3989BK).A04(handler, A00);
        }
    }

    private final C4120Dk A02(InterfaceC5327XS[] interfaceC5327XSArr, AbstractC4283GR abstractC4283GR, InterfaceC38829Z interfaceC38829Z, InterfaceC4339HL interfaceC4339HL) {
        return new C4120Dk(interfaceC5327XSArr, abstractC4283GR, interfaceC38829Z, interfaceC4339HL);
    }

    private void A0E() {
        TextureView textureView = this.A05;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.A0G) {
                Log.w(A07(0, 15, 0), A07(15, 49, 29));
            } else {
                this.A05.setSurfaceTextureListener(null);
            }
            this.A05 = null;
        }
        SurfaceHolder surfaceHolder = this.A04;
        String[] strArr = A0P;
        if (strArr[6].length() != strArr[5].length()) {
            String[] strArr2 = A0P;
            strArr2[1] = "ra3xydJ7kWhmMtg1TaM66w1JFa1gUTH7";
            strArr2[7] = "B2AnWPBfK4McGvg4VvevfKURx5PgHrL6";
            if (surfaceHolder != null) {
                SurfaceHolderCallbackC5326XR surfaceHolderCallbackC5326XR = this.A0G;
                if (A0P[3].length() != 30) {
                    A0P[2] = "TkNVmSJ94eiWQtufXtm52Md27gR86DeI";
                    surfaceHolder.removeCallback(surfaceHolderCallbackC5326XR);
                    this.A04 = null;
                    return;
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC5327XS interfaceC5327XS : this.A0N) {
            if (interfaceC5327XS.A83() == 2) {
                arrayList.add(this.A0F.A4b(interfaceC5327XS).A06(1).A07(surface).A05());
            }
        }
        Surface surface2 = this.A03;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C38999q) it.next()).A0C();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.A0D) {
                this.A03.release();
            }
        }
        this.A03 = surface;
        this.A0D = z;
    }

    private final void A0I(InterfaceC4093DH interfaceC4093DH) {
        this.A0J.add(interfaceC4093DH);
    }

    public final int A0J() {
        return this.A01;
    }

    public final Format A0K() {
        return this.A06;
    }

    public final Format A0L() {
        return this.A07;
    }

    public final void A0M() {
        AFp(false);
    }

    public final void A0N(float f2) {
        this.A00 = f2;
        for (InterfaceC5327XS interfaceC5327XS : this.A0N) {
            if (interfaceC5327XS.A83() == 1) {
                this.A0F.A4b(interfaceC5327XS).A06(2).A07(Float.valueOf(f2)).A05();
            }
        }
    }

    public final void A0O(Surface surface) {
        A0E();
        A0G(surface, false);
    }

    public final void A0P(InterfaceC4170EY interfaceC4170EY) {
        ADv(interfaceC4170EY, true, true);
    }

    public final void A0Q(InterfaceC4390IC interfaceC4390IC) {
        this.A0M.add(interfaceC4390IC);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final void A3M(InterfaceC38919i interfaceC38919i) {
        this.A0F.A3M(interfaceC38919i);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5328XT
    public final C38999q A4b(InterfaceC38989p interfaceC38989p) {
        return this.A0F.A4b(interfaceC38989p);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final int A66() {
        return this.A0F.A66();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final long A67() {
        return this.A0F.A67();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final long A6S() {
        return this.A0F.A6S();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final int A6U() {
        return this.A0F.A6U();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final int A6V() {
        return this.A0F.A6V();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final long A6X() {
        return this.A0F.A6X();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final AbstractC39089z A6Z() {
        return this.A0F.A6Z();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final int A6a() {
        return this.A0F.A6a();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final long A6j() {
        return this.A0F.A6j();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final boolean A7Y() {
        return this.A0F.A7Y();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5328XT
    public final void ADv(InterfaceC4170EY interfaceC4170EY, boolean z, boolean z2) {
        InterfaceC4170EY interfaceC4170EY2 = this.A0B;
        if (interfaceC4170EY2 != interfaceC4170EY) {
            if (interfaceC4170EY2 != null) {
                interfaceC4170EY2.AEX(this.A0H);
                String[] strArr = A0P;
                if (strArr[4].charAt(10) == strArr[0].charAt(10)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0P;
                strArr2[1] = "neQjHr0c3Z22xWgcFsXV6yKpgIjCxRiM";
                strArr2[7] = "AZ8qNXqb66h1W9gn2ceQeQQ6zfm9Ofoh";
                this.A0H.A07();
            }
            Handler handler = this.A0E;
            if (A0P[3].length() == 30) {
                throw new RuntimeException();
            }
            A0P[2] = "hi3Z2rNIRXiwDW9NFTlP7K1BOJYRm9rY";
            interfaceC4170EY.A3K(handler, this.A0H);
            this.A0B = interfaceC4170EY;
        }
        this.A0F.ADv(interfaceC4170EY, z, z2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final void AEO() {
        this.A0F.AEO();
        A0E();
        Surface surface = this.A03;
        if (surface != null) {
            if (this.A0D) {
                surface.release();
            }
            this.A03 = null;
        }
        InterfaceC4170EY interfaceC4170EY = this.A0B;
        String[] strArr = A0P;
        if (strArr[6].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0P;
        strArr2[1] = "3XPFavn3G5vCuxghg4tFItjGBt49wsdt";
        strArr2[7] = "vQrNoD9lPBn1b9gsSKOopZ1BvxRWCtpJ";
        if (interfaceC4170EY != null) {
            interfaceC4170EY.AEX(this.A0H);
        }
        this.A0C = Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final void AEy(long j2) {
        this.A0H.A06();
        this.A0F.AEy(j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final void AEz() {
        this.A0H.A06();
        this.A0F.AEz();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final void AFO(boolean z) {
        this.A0F.AFO(z);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38969n
    public final void AFp(boolean z) {
        this.A0F.AFp(z);
        InterfaceC4170EY interfaceC4170EY = this.A0B;
        if (interfaceC4170EY != null) {
            interfaceC4170EY.AEX(this.A0H);
            this.A0B = null;
            this.A0H.A07();
        }
        this.A0C = Collections.emptyList();
    }
}
