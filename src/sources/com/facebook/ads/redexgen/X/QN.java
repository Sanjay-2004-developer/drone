package com.facebook.ads.redexgen.X;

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

/* loaded from: assets/audience_network.dex */
public final class QN {
    public static QN A09;
    public static byte[] A0A;
    public static final DownloadAction.Deserializer[] A0B;
    public C0703Dy A00;
    public H2 A01;
    public File A02;
    public boolean A03;
    public final Y9 A06;
    public final InterfaceC0696Dr A07;
    public final Handler A04 = new Handler(Looper.getMainLooper());
    public final SparseArray<QL> A05 = new SparseArray<>();
    public final Runnable A08 = new QK(this);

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
        A0B = new DownloadAction.Deserializer[]{C1154Vp.A03};
    }

    public QN(Y9 y9, C0703Dy c0703Dy) {
        JM jm = new JM(this);
        this.A07 = jm;
        this.A06 = y9;
        if (c0703Dy != null) {
            this.A00 = c0703Dy;
            c0703Dy.A0Q(jm);
        }
        A01().A0P();
    }

    private synchronized C0703Dy A01() {
        if (this.A00 == null) {
            C0703Dy c0703Dy = new C0703Dy(new E3(A03(), A02()), 10, 5, new File(A06(), A07(52, 12, 89)), A0B);
            this.A00 = c0703Dy;
            c0703Dy.A0Q(this.A07);
        }
        return this.A00;
    }

    private C2P A02() {
        return new C2P(A07(78, 3, 89), null);
    }

    private final synchronized H2 A03() {
        if (this.A01 == null) {
            this.A01 = new C1135Uw(new File(A06(), A07(64, 14, 16)), new C0632Am(IP.A0P(this.A06)));
        }
        return this.A01;
    }

    public static C1138Uz A04(VG vg, H2 h2) {
        return new C1138Uz(h2, vg, new VC(), null, 2, null);
    }

    public static synchronized QN A05(Y9 y9) {
        QN qn;
        synchronized (QN.class) {
            if (A09 == null) {
                A09 = new QN(y9, null);
            }
            qn = A09;
        }
        return qn;
    }

    private File A06() {
        if (this.A02 == null) {
            this.A02 = this.A06.getCacheDir();
        }
        return this.A02;
    }

    public static String A08(Y9 y9, Uri uri) {
        try {
            if (!IP.A1U(y9)) {
                return null;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e2) {
            y9.A07().A9M(A07(81, 5, 14), C05677x.A0u, new C05687y(e2));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        for (C0702Dx c0702Dx : A01().A0S()) {
            int taskId = c0702Dx.A02;
            QL ql = this.A05.get(taskId);
            if (ql != null) {
                int i2 = c0702Dx.A01;
                if (i2 == 2 || c0702Dx.A03 > ql.A00) {
                    String str = A07(15, 19, 61) + i2 + A07(0, 8, 18) + c0702Dx.A03;
                    ql.A01.AB7(ql.A02);
                    this.A05.remove(taskId);
                } else if (i2 == 4 || i2 == 3) {
                    String str2 = A07(34, 14, 111) + i2;
                    ql.A01.ABJ(c0702Dx.A05);
                    this.A05.remove(taskId);
                }
            }
            String str3 = A07(48, 4, 25) + taskId + A07(8, 7, 52) + c0702Dx.A03;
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

    public final C1138Uz A0F(Context context) {
        return A04(new VG(context, (InterfaceC0779Gy<? super InterfaceC0759Gc>) null, A02()), A03());
    }

    public final void A0G(Uri uri, QM qm, long j2) {
        String A08 = A08(this.A06, uri);
        if (A08 == null) {
            A08 = uri.toString();
        }
        boolean A0H = A0H(A08);
        this.A05.put(A01().A0O(new C1154Vp(uri, false, null, A08)), new QL(qm, j2, A0H, null));
        A0A();
    }

    public final boolean A0H(String str) {
        return A03().A6B(str, 0L, 1L) > 0;
    }
}
