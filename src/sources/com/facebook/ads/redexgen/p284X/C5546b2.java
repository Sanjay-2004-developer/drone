package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.b2 */
/* loaded from: assets/audience_network.dex */
public class C5546b2 implements InterfaceC33370S {
    public static byte[] A08;
    public static String[] A09 = {"nHMpSWMsnsV7ze4k7TMdpo8w7eAhh5yl", "NZIGXtqvLJqJvnsqDFZQPtZx", "Ad1TvQCscaWcF7stMWLl9lRlqQAvL", "Ujq4dS9mEeqxvShJwD8UISSMYbM", "6D9", "oL3lqgBhSNj2gXyheQdgS3kbnnn96fNg", "3X2AVVUyUAfxSvaFg1Rh03BQkiDduKF9", "x5OfLFoNyht1tsSSgvPC5bYcCNR"};
    public final C5544b0 A00;
    public final AtomicReference<String> A06 = new AtomicReference<>();
    public final AtomicReference<String> A05 = new AtomicReference<>();
    public final AtomicReference<String> A04 = new AtomicReference<>();
    public final AtomicReference<EnumC33480d> A07 = new AtomicReference<>();
    public final AtomicInteger A02 = new AtomicInteger(-1);
    public final UUID A01 = UUID.randomUUID();
    public final AtomicInteger A03 = new AtomicInteger(1);

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 95);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{5, 22, 13, 13, 6, 15, 60, 109, 126, 101, 101, 110, 103, 84, 120, 110, 122};
        String[] strArr = A09;
        if (strArr[7].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        A09[2] = "yQ17NavN7ZSoq7zHySEgN4tR7loqT";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final void A03(JSONObject jSONObject) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            try {
                jSONObject.put(A00(7, 10, 84), this.A03.getAndIncrement());
            } catch (Throwable th) {
                C4499K0.A00(th, this);
                return;
            }
        } catch (JSONException unused) {
        }
        InterfaceC33430Y.A0G.A04(this.A01).A02(jSONObject);
        String str = this.A06.get();
        if (!TextUtils.isEmpty(str)) {
            InterfaceC33430Y.A0V.A04(str).A02(jSONObject);
        }
        String str2 = this.A05.get();
        if (!TextUtils.isEmpty(str2)) {
            InterfaceC33430Y.A0U.A04(str2).A02(jSONObject);
        }
        String str3 = this.A04.get();
        if (!TextUtils.isEmpty(str3)) {
            InterfaceC33430Y.A0T.A04(str3).A02(jSONObject);
        }
        EnumC33480d enumC33480d = this.A07.get();
        if (enumC33480d != null) {
            InterfaceC33430Y.A0F.A04(enumC33480d).A02(jSONObject);
        }
        int i2 = this.A02.get();
        if (i2 != -1) {
            InterfaceC33430Y.A0H.A04(Integer.valueOf(i2)).A02(jSONObject);
        }
    }

    static {
        A01();
    }

    public C5546b2(C5544b0 c5544b0) {
        this.A00 = c5544b0;
    }

    private void A02(int i2, String str) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(A00(0, 7, 60) + InterfaceC33430Y.A0S.getName(), str);
            } catch (JSONException unused) {
            }
            A03(jSONObject);
            this.A00.A00().A9b(i2, jSONObject);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    public final void A04(EnumC33390U type, C33420X... params) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (C33420X c33420x : params) {
                c33420x.A02(jSONObject);
            }
            A03(jSONObject);
            this.A00.A00().A9O(type, jSONObject);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2Y(String str, int reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0X, InterfaceC33430Y.A0L.A04(Integer.valueOf(reason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2Z(String objectHash) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0Y, InterfaceC33430Y.A0P.A04(objectHash));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2a(String objectHash) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0Z, InterfaceC33430Y.A0P.A04(objectHash));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2b(String objectHash) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0a, InterfaceC33430Y.A0P.A04(objectHash));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2c(String objectHash) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0b, InterfaceC33430Y.A0P.A04(objectHash));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2d(String objectHash) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0c, InterfaceC33430Y.A0P.A04(objectHash));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2e(String objectHash) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0d, InterfaceC33430Y.A0P.A04(objectHash));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2f() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0o, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2g() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A11, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2h(boolean listenerSet) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0f, InterfaceC33430Y.A01.A04(Boolean.valueOf(listenerSet)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2i(long loadTimeMs, int errorCode, String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A13, InterfaceC33430Y.A0I.A04(Integer.valueOf(errorCode)), InterfaceC33430Y.A0Q.A04(errorMessage), InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2j() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A15, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2k() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A14, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2l() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A16, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2m(long loadTimeMs) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A17, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2n(EnumC33350Q reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2G, InterfaceC33430Y.A00.A04(reason));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2o(String placementType, String placementId) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A05.set(placementType);
            this.A04.set(placementId);
            A04(EnumC33390U.A0g, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2p() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0h, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2q() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0i, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2r(long loadTimeMs, int errorCode, String errorMessage, boolean isPublic) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0j, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)), InterfaceC33430Y.A0I.A04(Integer.valueOf(errorCode)), InterfaceC33430Y.A0Q.A04(errorMessage), InterfaceC33430Y.A09.A04(Boolean.valueOf(isPublic)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2s(long loadTimeMs) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0k, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2t(boolean result) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1E, InterfaceC33430Y.A0E.A04(Boolean.valueOf(result)));
        } catch (Throwable th) {
            String[] strArr = A09;
            if (strArr[7].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            A09[6] = "gK8mXYwR0ckPpFtcTSNh6868pPwacmBZ";
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2u() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1F, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2v(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1K, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2w() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1L, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2x() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1M, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2y() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1N, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A2z(int funnelVideoPauseReason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1O, InterfaceC33430Y.A0L.A04(Integer.valueOf(funnelVideoPauseReason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A30() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1P, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A31() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1S, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A32() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1Q, new C33420X[0]);
        } catch (Throwable th) {
            if (A09[6].charAt(19) != 'h') {
                throw new RuntimeException();
            }
            A09[6] = "TXE2cMU86vxtF7wI18ThzZXaU0uTRMLS";
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A33(int reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1R, InterfaceC33430Y.A0L.A04(Integer.valueOf(reason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A34() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1T, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A35(String uri) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1U, InterfaceC33430Y.A0S.A04(uri));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A36() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1V, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A37() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1W, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A38() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1X, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A39() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1Y, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3A(int funnelVideoStartReason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1Z, InterfaceC33430Y.A0L.A04(Integer.valueOf(funnelVideoStartReason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3B() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1a, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3C(int reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1b, InterfaceC33430Y.A0L.A04(Integer.valueOf(reason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3D() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2I, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[4].length() != 3) {
                throw new RuntimeException();
            }
            A09[6] = "VZoNBueTz9dHgRCK2oHhqd2tucTd08Xg";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3E() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2J, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3F(EnumC33350Q reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2F, InterfaceC33430Y.A00.A04(reason));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3G(int reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2H, InterfaceC33430Y.A0M.A04(Integer.valueOf(reason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A3H() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2K, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A42(long loadTimeMs) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0m, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[0].charAt(15) != 'k') {
                throw new RuntimeException();
            }
            A09[1] = "iGvSb1Hz3BIwYRP6JXvlZVW4";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A43(long loadTimeMs, int chainedAdIndex) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0m, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)), InterfaceC33430Y.A0H.A04(Integer.valueOf(chainedAdIndex)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A44(long loadTimeMs) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0n, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A45(long loadTimeMs, int chainedAdIndex) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0n, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)), InterfaceC33430Y.A0H.A04(Integer.valueOf(chainedAdIndex)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A48(int reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0R, InterfaceC33430Y.A0L.A04(Integer.valueOf(reason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[2].length() != 29) {
                throw new RuntimeException();
            }
            A09[6] = "as8OMIQESYoL9XAyTG1hWJch2Dcqj1Tr";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A49() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0S, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4A() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0T, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4B() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0U, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4C() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0V, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4D() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0W, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4H() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0p, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4m() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0q, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4n() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0u, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4o(boolean isInvalidated) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0l, InterfaceC33430Y.A08.A04(Boolean.valueOf(isInvalidated)));
        } catch (Throwable th) {
            if (A09[1].length() == 19) {
                throw new RuntimeException();
            }
            A09[5] = "sws4bQbg9GprWoTPEe05ZlT1gMn94mHS";
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4p(int errorCode, String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0v, InterfaceC33430Y.A0I.A04(Integer.valueOf(errorCode)), InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4q(boolean hasBid) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0t, InterfaceC33430Y.A03.A04(Boolean.valueOf(hasBid)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4r() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0x, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4s() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0y, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4t() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A0z, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A4u() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A10, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5A() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1f, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5B(String message) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1g, InterfaceC33430Y.A0S.A04(message));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5C() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1h, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5D() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1i, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5E() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1j, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5F(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1k, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5G(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1l, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5H(String message) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1m, InterfaceC33430Y.A0S.A04(message));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5I(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1o, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5J() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1p, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5K(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1q, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5L(long loadTimeMs) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1r, InterfaceC33430Y.A0O.A04(Long.valueOf(loadTimeMs)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A5M(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1s, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8U() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1u, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8V(boolean isDisabledByGK) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1v, InterfaceC33430Y.A07.A04(Boolean.valueOf(isDisabledByGK)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8W() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1w, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8X(String error) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1x, InterfaceC33430Y.A0Q.A04(error));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8Y() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1y, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8Z() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1z, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A8a(String exception) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A20, InterfaceC33430Y.A0R.A04(exception));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9K(int code, String message) {
        if (C4499K0.A02(this) || code < 11000 || code > 11099) {
            return;
        }
        try {
            A02(code, message);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9Q(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1t, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9j(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2D, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9k(int isLeftTopHalf) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2C, InterfaceC33430Y.A0J.A04(Integer.valueOf(isLeftTopHalf)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[4].length() != 3) {
                throw new RuntimeException();
            }
            A09[2] = "KlgjxsUm6vsXx05HcBIzngY4X5Kok";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9l(boolean isSplitScreenSupportedInApp, boolean isSplitScreenFlagAdded) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2E, InterfaceC33430Y.A0B.A04(Boolean.valueOf(isSplitScreenSupportedInApp)), InterfaceC33430Y.A0A.A04(Boolean.valueOf(isSplitScreenFlagAdded)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9s() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2M, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9t() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2L, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9u(String falseReasonMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2N, InterfaceC33430Y.A0W.A04(falseReasonMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9v() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2O, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void A9w() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2P, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AA7(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A18, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AA8(int reason) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A19, InterfaceC33430Y.A0M.A04(Integer.valueOf(reason)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[4].length() != 3) {
                throw new RuntimeException();
            }
            A09[1] = "n4mJfQKCjkVGyNTXc44lq1NfZCr";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AA9() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A23, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AAA() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A24, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AAB() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A25, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AAD() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1A, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[5].charAt(28) == 'u') {
                throw new RuntimeException();
            }
            A09[0] = "A3lONLTCXWx4KhpkbRCT5RNlo5C8otzX";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void ADA(int actionMode) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1G, InterfaceC33430Y.A0K.A04(Integer.valueOf(actionMode)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AEM(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1C, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AEN() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1D, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AFB(int index) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A02.set(index);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AFS(String requestId) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A06.set(requestId);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AFV(EnumC33480d viewType) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A07.set(viewType);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AG8() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1I, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AG9() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1c, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGD() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2Q, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGE(int code, String message) {
        if (C4499K0.A02(this) || code < 12000 || code > 12099) {
            return;
        }
        try {
            A02(code, message);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGF() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2R, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGG() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2S, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGH() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2T, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGI(boolean callIgnored) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2U, InterfaceC33430Y.A02.A04(Boolean.valueOf(callIgnored)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGJ() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2V, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGK() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2W, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGL(int errorCode, String message) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2X, InterfaceC33430Y.A0I.A04(Integer.valueOf(errorCode)), InterfaceC33430Y.A0Q.A04(message));
        } catch (Throwable th) {
            if (A09[0].charAt(15) != 'k') {
                throw new RuntimeException();
            }
            A09[2] = "2PKYVe8Qgwv7j3CDJ6bxblARvZgyh";
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGM(boolean hasWebview) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2Y, InterfaceC33430Y.A06.A04(Boolean.valueOf(hasWebview)));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGN() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2Z, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGO(String error) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2a, InterfaceC33430Y.A0Q.A04(error));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGP(int i2, String error) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2b, InterfaceC33430Y.A0Q.A04(error));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[6].charAt(19) != 'h') {
                throw new RuntimeException();
            }
            String[] strArr = A09;
            strArr[7] = "5qwGvT3tjlGxlYjcZrXYRuOycIv";
            strArr[3] = "UEyDz1QZjBltnQnS2IeC3S3ns7y";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGQ() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2c, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGR(int visibility) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A2d, InterfaceC33430Y.A0N.A04(Integer.valueOf(visibility)));
        } catch (Throwable th) {
            String[] strArr = A09;
            if (strArr[7].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            A09[2] = "bm6dbMytZvpqzg8D3QKVLEJHQj3Ec";
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGW(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1d, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void AGX(String errorMessage) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1e, InterfaceC33430Y.A0Q.A04(errorMessage));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A09[1].length() == 19) {
                throw new RuntimeException();
            }
            A09[5] = "ivuB5Sydf2jbsPKu7So7nbx7xRGWOHbH";
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final String getId() {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            return this.A01.toString();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33370S
    public final void unregisterView() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A04(EnumC33390U.A1H, new C33420X[0]);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
