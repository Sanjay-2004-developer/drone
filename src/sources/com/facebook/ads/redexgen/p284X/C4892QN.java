package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.QN */
/* loaded from: assets/audience_network.dex */
public final class C4892QN {
    public static C4892QN A09;
    public static byte[] A0A;
    public static final DownloadAction.Deserializer[] A0B;
    public C4134Dy A00;
    public InterfaceC4320H2 A01;
    public File A02;
    public boolean A03;
    public final C5370Y9 A06;
    public final InterfaceC4127Dr A07;
    public final Handler A04 = new Handler(Looper.getMainLooper());
    public final SparseArray<C4890QL> A05 = new SparseArray<>();
    public final Runnable A08 = new RunnableC4889QK(this);

    public static String A07(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0A, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 103);
        }
        return new String(copyOfRange);
    }

    public static void A0C() {
        A0A = new byte[]{-103, -69, -14, -19, -34, -20, -77, -103, -69, -3, 20, 15, 0, 14, -69, -24, 19, 27, 18, 16, 19, 5, 8, 9, 8, -46, -60, -9, 24, 5, 24, 9, -34, -60, 27, 72, 72, 69, 72, 4, -10, 41, 74, 55, 74, 59, 16, -10, -44, -31, -13, -21, 33, 36, 46, 55, -19, 33, 35, 52, 41, 47, 46, 51, -40, -37, -27, -18, -92, -37, -26, -18, -27, -29, -26, -40, -37, -22, 33, 36, 51, -40, -42, -40, -35, -38};
    }

    static {
        A0C();
        A0B = new DownloadAction.Deserializer[]{C5229Vp.A03};
    }

    public C4892QN(C5370Y9 c5370y9, C4134Dy c4134Dy) {
        C4460JM c4460jm = new C4460JM(this);
        this.A07 = c4460jm;
        this.A06 = c5370y9;
        if (c4134Dy != null) {
            this.A00 = c4134Dy;
            c4134Dy.A0Q(c4460jm);
        }
        A01().A0P();
    }

    private synchronized C4134Dy A01() {
        if (this.A00 == null) {
            C4134Dy c4134Dy = new C4134Dy(new C4139E3(A03(), A02()), 10, 5, new File(A06(), A07(52, 12, 89)), A0B);
            this.A00 = c4134Dy;
            c4134Dy.A0Q(this.A07);
        }
        return this.A00;
    }

    private C34572P A02() {
        return new C34572P(A07(78, 3, 89), null);
    }

    private final synchronized InterfaceC4320H2 A03() {
        if (this.A01 == null) {
            this.A01 = new C5174Uw(new File(A06(), A07(64, 14, 16)), new C3957Am(C4403IP.A0P(this.A06)));
        }
        return this.A01;
    }

    public static C5177Uz A04(C5194VG c5194vg, InterfaceC4320H2 interfaceC4320H2) {
        return new C5177Uz(interfaceC4320H2, c5194vg, new C5190VC(), null, 2, null);
    }

    public static synchronized C4892QN A05(C5370Y9 c5370y9) {
        C4892QN c4892qn;
        synchronized (C4892QN.class) {
            if (A09 == null) {
                A09 = new C4892QN(c5370y9, null);
            }
            c4892qn = A09;
        }
        return c4892qn;
    }

    private File A06() {
        if (this.A02 == null) {
            this.A02 = this.A06.getCacheDir();
        }
        return this.A02;
    }

    public static String A08(C5370Y9 c5370y9, Uri uri) {
        try {
            if (!C4403IP.A1U(c5370y9)) {
                return null;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e2) {
            c5370y9.A07().A9M(A07(81, 5, 14), C37847x.A0u, new C37857y(e2));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        for (C4133Dx c4133Dx : A01().A0S()) {
            int taskId = c4133Dx.A02;
            C4890QL c4890ql = this.A05.get(taskId);
            if (c4890ql != null) {
                int i2 = c4133Dx.A01;
                if (i2 == 2 || c4133Dx.A03 > c4890ql.A00) {
                    String str = A07(15, 19, 61) + i2 + A07(0, 8, 18) + c4133Dx.A03;
                    c4890ql.A01.AB7(c4890ql.A02);
                    this.A05.remove(taskId);
                } else if (i2 == 4 || i2 == 3) {
                    String str2 = A07(34, 14, 111) + i2;
                    c4890ql.A01.ABJ(c4133Dx.A05);
                    this.A05.remove(taskId);
                }
            }
            String str3 = A07(48, 4, 25) + taskId + A07(8, 7, 52) + c4133Dx.A03;
        }
    }

    private void A0A() {
        if (!this.A03) {
            this.A03 = true;
            this.A04.post(this.A08);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        this.A04.removeCallbacks(this.A08);
        this.A03 = false;
    }

    public final C5177Uz A0F(Context context) {
        return A04(new C5194VG(context, (InterfaceC4316Gy<? super InterfaceC4294Gc>) null, A02()), A03());
    }

    public final void A0G(Uri uri, InterfaceC4891QM interfaceC4891QM, long j2) {
        String A08 = A08(this.A06, uri);
        if (A08 == null) {
            A08 = uri.toString();
        }
        boolean A0H = A0H(A08);
        this.A05.put(A01().A0O(new C5229Vp(uri, false, null, A08)), new C4890QL(interfaceC4891QM, j2, A0H, null));
        A0A();
    }

    public final boolean A0H(String str) {
        return A03().A6B(str, 0L, 1L) > 0;
    }
}
