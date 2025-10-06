package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.a9 */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5491a9 implements InterfaceC4482Ji {
    public static byte[] A0D;
    public static String[] A0E = {"4yJhIog9RzpC9w4XHjq79o6hmz2pMXrt", "bLneqHgNlbzxjE", "P7gevZ65hMGDm5VmgpkLcWEi46YxYduR", "Pajg2XTKXpS0pN0AoGLcPnQoa2IWF6Z7", "YyJRdl3XxpBTstTmsw", "OvgbPt0JG7dlaj99kqPbJKVmb9CPKTVr", "21VbiQWRKHmC0d4xB3zoTsbqXtN2ZOxw", "Q3Y9mBD7X4l0uaedlY7FP5X0xCsXbtIX"};
    public static final Handler A0F;
    public static final C33630t A0G = null;
    public static final C4483Jj A0H = null;
    public static final String A0I;
    public InterfaceC33580o A00;
    public InterfaceC33580o A01;
    public C38028F A04;
    public C4480Jg A05;
    public AbstractC33590p A06;
    public final C34231r A07;
    public final InterfaceC4419If A08;
    public final C33630t A09;
    public final C4483Jj A0A;
    public final C5371YA A0B;
    public volatile boolean A0C;
    public long A03 = -1;
    public String A02 = null;

    public static String A06(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 8);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{75, 110, 107, 122, 126, 111, 120, 42, 110, 101, 111, 121, 42, 100, 101, 126, 42, 111, 114, 99, 121, 126, 78, 107, 110, Byte.MAX_VALUE, 123, 106, 125, 47, 102, 124, 47, 97, 122, 99, 99, 47, 39, 108, 103, 110, 102, 97, 47, 97, 96, 123, 47, 99, 96, 110, 107, 106, 107, 38, 57, 28, 25, 8, 12, 29, 10, 88, 17, 11, 88, 22, 13, 20, 20, 88, 80, 27, 16, 25, 17, 22, 29, 28, 81, 45, 8, 13, 28, 24, 9, 30, 76, 5, 31, 76, 2, 25, 0, 0, 76, 68, 2, 3, 76, 15, 4, 13, 5, 2, 69, 78, 107, 110, Byte.MAX_VALUE, 123, 106, 125, 47, 102, 124, 47, 97, 122, 99, 99, 47, 96, 97, 47, 124, 123, 110, 125, 123, 78, 107, 5, 36, 107, 38, 36, 57, 46, 107, 42, 47, 107, 40, 42, 37, 47, 34, 47, 42, Utf8.REPLACEMENT_BYTE, 46, 56, 101, 122, 95, 66, 67, 74, 13, 76, 73, 76, 93, 89, 72, 95, 13, 89, 84, 93, 72, 3, 46, 43, 111, 46, 35, Base64.padSymbol, 42, 46, 43, 54, 111, 60, 59, 46, Base64.padSymbol, 59, 42, 43, 94, 91, 76, 52, 37, 60, 26, 17, 24, 16, 23, 38, 9, 24, 11, 24, 20, 10, 76, 91, 74, 79, 90, 79, 97, 76, 68, 75, 77, 90, 14, 71, 93, 14, 64, 91, 66, 66, 38, 45, 32, 49, 58, 51, 55, 38, 39, 28, 42, 39, 122, 113, 105, 118, 109, 112, 113, 114, 122, 113, 107, Utf8.REPLACEMENT_BYTE, 118, 108, Utf8.REPLACEMENT_BYTE, 122, 114, 111, 107, 102, 38, 50, 37, 49, 53, 37, 46, 35, 57, 31, 35, 33, 48, 48, 41, 46, 39, 28, 27, 3, 20, 25, 28, 17, 85, 5, 25, 20, 22, 16, 24, 16, 27, 1, 85, 28, 27, 85, 7, 16, 6, 5, 26, 27, 6, 16, 10, 9, 7, 2, 57, 18, 15, 11, 3, 57, 11, 21, 44, 59, 47, 43, 59, 45, 42, 1, 55, 58};
    }

    public abstract void A0L();

    public abstract void A0N(InterfaceC33580o interfaceC33580o, C38028F c38028f, C38008D c38008d, C34241s c34241s);

    static {
        A07();
        C4592LX.A02();
        A0I = AbstractC5491a9.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public AbstractC5491a9(C5371YA c5371ya, C34231r c34231r) {
        this.A0B = c5371ya;
        this.A07 = c34231r;
        C4483Jj c4483Jj = A0H;
        if (c4483Jj != null) {
            this.A0A = c4483Jj;
        } else {
            this.A0A = new C4483Jj(c5371ya);
        }
        this.A0A.A0P(this);
        C33630t c33630t = A0G;
        if (c33630t != null) {
            this.A09 = c33630t;
        } else {
            this.A09 = new C33630t();
        }
        DynamicLoaderFactory.makeLoader(c5371ya).getInitApi().onAdLoadInvoked(c5371ya);
        this.A08 = c5371ya.A09();
        c5371ya.A0E().A4n();
    }

    private void A08(C5122U6 c5122u6) {
        C38028F placement = c5122u6.A00();
        if (placement == null || placement.A05() == null) {
            String A06 = A06(279, 29, 125);
            C4455JG error = new C4455JG(AdErrorType.NO_AD_PLACEMENT, A06);
            this.A0B.A0E().A4p(error.A03().getErrorCode(), A06);
            AbstractC33590p abstractC33590p = this.A06;
            if (abstractC33590p != null) {
                abstractC33590p.A0G(error);
                return;
            }
            return;
        }
        this.A04 = placement;
        this.A00 = null;
        C38028F c38028f = this.A04;
        JSONObject A0A = c38028f.A0A();
        String A062 = A06(Opcodes.MONITOREXIT, 3, 93);
        if (A0A == null) {
            C38008D A04 = c38028f.A04();
            if (!A0C(c38028f, A04)) {
                return;
            }
            if (this.A00 == null) {
                this.A0B.A07().A9M(A062, C37847x.A0a, new C37857y(A06(81, 26, 100), A04.A02()));
                ABH(C4455JG.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            C34241s loadConfig = new C34241s(A04.A04(), c38028f.A05(), this.A07.A09, c38028f.A05().A0C());
            A0N(this.A00, c38028f, A04, loadConfig);
        } else {
            ArrayList arrayList = new ArrayList();
            C38008D A042 = c38028f.A04();
            do {
                if (arrayList.isEmpty()) {
                    if (A0C(c38028f, A042)) {
                        arrayList.add(A042);
                    } else {
                        return;
                    }
                } else if (A0B(A042)) {
                    arrayList.add(A042);
                }
                A042 = c38028f.A04();
            } while (A042 != null);
            if (this.A00 == null) {
                this.A0B.A07().A9M(A062, C37847x.A0a, new C37857y(A06(56, 25, 112), ((C38008D) arrayList.get(0)).A02()));
                ABH(C4455JG.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            boolean z = false;
            try {
                if (arrayList.size() > 1 && this.A00.AFs()) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((C38008D) it.next()).A04());
                    }
                    jSONObject.put(A06(192, 3, 55), jSONArray);
                    jSONObject.put(A06(Opcodes.IFNULL, 12, 113), c38028f.A0A());
                    C34241s loadConfig2 = new C34241s(jSONObject, c38028f.A05(), this.A07.A09, c38028f.A05().A0C());
                    A0N(this.A00, c38028f, A042, loadConfig2);
                    z = true;
                }
            } catch (Exception unused) {
                z = false;
            }
            if (!z) {
                if (arrayList.isEmpty()) {
                    C4455JG A01 = C4455JG.A01(AdErrorType.NO_FILL, A06(0, 0, 73));
                    this.A0B.A0E().A4p(A01.A03().getErrorCode(), A06(133, 22, 67));
                    AbstractC33590p abstractC33590p2 = this.A06;
                    if (abstractC33590p2 != null) {
                        abstractC33590p2.A0G(A01);
                        return;
                    }
                    return;
                }
                InterfaceC33580o interfaceC33580o = this.A00;
                String[] strArr = A0E;
                if (strArr[4].length() == strArr[1].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0E;
                strArr2[0] = "F2ixlBYVHNYJB4bAHADqJrSynawwg1yM";
                strArr2[5] = "djkwyiiWLTaQwWMcVWQWfq0o8Ww2Jgo9";
                if (interfaceC33580o == null) {
                    this.A0B.A07().A9M(A062, C37847x.A0a, new C37857y(A06(22, 34, 7), ((C38008D) arrayList.get(0)).A02()));
                    ABH(C4455JG.A00(AdErrorType.INTERNAL_ERROR));
                    return;
                }
                C38008D c38008d = (C38008D) arrayList.get(0);
                A0N(this.A00, c38028f, c38008d, new C34241s(c38008d.A04(), c38028f.A05(), this.A07.A09, c38028f.A05().A0C()));
            }
        }
        C34251t.A08(this.A0B.A01(), c38028f);
    }

    private final void A09(String str, AdExperienceType adExperienceType) {
        this.A0B.A0E().A4q(str != null);
        this.A03 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 17) {
            ABH(new C4455JG(AdErrorType.API_NOT_SUPPORTED, A06(0, 0, 73)));
            return;
        }
        try {
            C4480Jg A01 = this.A07.A01(this.A0B, new C4464JQ(this.A0B, str, this.A07.A09, this.A07.A08), adExperienceType);
            this.A05 = A01;
            if (A0E[6].charAt(21) == '6') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[4] = "3q2wB1pMY3UXfOrLgu";
            strArr[1] = "CsXqAZILgfX2KA";
            this.A0A.A0O(A01);
        } catch (C4456JH e2) {
            ABH(C4455JG.A02(e2));
        }
    }

    private void A0A(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A02 = jSONObject.optString(A06(230, 12, 75));
            C33650v.A01(this.A0B).A0O(jSONObject);
        }
    }

    private boolean A0B(C38008D c38008d) {
        return (c38008d == null || c38008d.A04() == null) ? false : true;
    }

    private boolean A0C(C38028F c38028f, C38008D c38008d) {
        String A06 = A06(0, 0, 73);
        if (c38008d == null) {
            C4455JG A01 = C4455JG.A01(AdErrorType.NO_FILL, A06);
            this.A0B.A0E().A4p(A01.A03().getErrorCode(), A06(133, 22, 67));
            AbstractC33590p abstractC33590p = this.A06;
            if (abstractC33590p != null) {
                abstractC33590p.A0G(A01);
            }
            return false;
        }
        String A02 = c38008d.A02();
        InterfaceC33580o A00 = this.A09.A00(this.A0B, c38028f.A05().A0D());
        if (A00 == null) {
            this.A0B.A07().A9M(A06(Opcodes.MONITOREXIT, 3, 93), C37847x.A0a, new C37857y(A06(0, 22, 2), A02));
            ABH(C4455JG.A00(AdErrorType.INTERNAL_ERROR));
            return false;
        }
        if (this.A07.A00() != A00.A7W()) {
            C4455JG A012 = C4455JG.A01(AdErrorType.INTERNAL_ERROR, A06);
            this.A0B.A0E().A4p(A012.A03().getErrorCode(), A06(155, 19, 37));
            AbstractC33590p abstractC33590p2 = this.A06;
            if (abstractC33590p2 != null) {
                abstractC33590p2.A0G(A012);
            }
            return false;
        }
        this.A00 = A00;
        String[] strArr = A0E;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[0] = "MKxF4EMWgzzLH5X7HNcHVA2i4zdAiZz9";
        strArr2[5] = "4tfdEW2uI31voJBW941pIR5b1aNGKiQe";
        JSONObject A04 = c38008d.A04();
        if (A04 != null) {
            String optString = A04.optString(A06(DtbConstants.DEFAULT_PLAYER_WIDTH, 10, 86));
            this.A0B.A0E().AFS(optString);
            this.A0B.A0C(optString);
            C5370Y9 A002 = C37527R.A00();
            if (A002 != null) {
                A002.A0C(optString);
            }
            JSONObject dataObject = A04.optJSONObject(A06(262, 17, 72));
            A0A(dataObject);
            if (this.A05 == null) {
                String A062 = A06(242, 20, 23);
                C4455JG A013 = C4455JG.A01(AdErrorType.UNKNOWN_ERROR, A062);
                this.A0B.A0E().A4p(A013.A03().getErrorCode(), A062);
                AbstractC33590p abstractC33590p3 = this.A06;
                if (abstractC33590p3 != null) {
                    abstractC33590p3.A0G(A013);
                }
                return false;
            }
            return true;
        }
        String A063 = A06(212, 18, 38);
        C4455JG A014 = C4455JG.A01(AdErrorType.UNKNOWN_ERROR, A063);
        this.A0B.A0E().A4p(A014.A03().getErrorCode(), A063);
        AbstractC33590p abstractC33590p4 = this.A06;
        if (abstractC33590p4 != null) {
            abstractC33590p4.A0G(A014);
        }
        return false;
    }

    public final long A0D() {
        C38028F c38028f = this.A04;
        if (c38028f != null) {
            return c38028f.A03();
        }
        return -1L;
    }

    public final Handler A0E() {
        return A0F;
    }

    public AbstractC33821C A0F() {
        return ((AbstractC5514aW) this.A01).A0H();
    }

    public final C38038G A0G() {
        C38028F c38028f = this.A04;
        if (c38028f == null) {
            return null;
        }
        return c38028f.A05();
    }

    public final void A0H() {
        String A6N;
        this.A0B.A0E().A2m(C4581LM.A01(this.A03));
        InterfaceC33580o interfaceC33580o = this.A01;
        if (interfaceC33580o == null || (A6N = interfaceC33580o.A6N()) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        String A04 = C4581LM.A04(this.A03);
        String clientToken = A06(308, 12, 110);
        hashMap.put(clientToken, A04);
        new C4427In(A6N, this.A08).A04(EnumC4426Im.A08, hashMap);
    }

    public final void A0I() {
        InterfaceC33580o interfaceC33580o = this.A01;
        String A06 = A06(Opcodes.MONITOREXIT, 3, 93);
        if (interfaceC33580o == null) {
            String A062 = A06(107, 26, 7);
            this.A0B.A07().A9M(A06, C37847x.A0Q, new C37857y(A062));
            AdErrorType adErrorType = AdErrorType.INTERNAL_ERROR;
            this.A0B.A0E().A4p(adErrorType.getErrorCode(), A062);
            AbstractC33590p abstractC33590p = this.A06;
            if (abstractC33590p != null) {
                String errorMessage = adErrorType.getDefaultErrorMessage();
                abstractC33590p.A0G(C4455JG.A01(adErrorType, errorMessage));
            }
            this.A0B.A0E().A4s();
            return;
        }
        if (this.A0C) {
            String A063 = A06(Opcodes.FRETURN, 18, 71);
            this.A0B.A07().A9M(A06, C37847x.A0M, new C37857y(A063));
            AdErrorType adErrorType2 = AdErrorType.AD_ALREADY_STARTED;
            this.A0B.A0E().A4p(adErrorType2.getErrorCode(), A063);
            AbstractC33590p abstractC33590p2 = this.A06;
            if (abstractC33590p2 != null) {
                String errorMessage2 = adErrorType2.getDefaultErrorMessage();
                abstractC33590p2.A0G(C4455JG.A01(adErrorType2, errorMessage2));
            }
            this.A0B.A0E().A4r();
            return;
        }
        if (!TextUtils.isEmpty(this.A01.A6N())) {
            this.A08.A9h(this.A01.A6N());
        }
        this.A0B.A0E().A4t();
        this.A0C = true;
        A0L();
    }

    public final void A0J() {
        A0T(false);
    }

    public final void A0K() {
        if (this.A02 != null) {
            C33650v.A01(this.A0B).A0N(this.A02);
        }
    }

    public final void A0M(InterfaceC33580o interfaceC33580o) {
        if (interfaceC33580o != null) {
            interfaceC33580o.onDestroy();
        }
    }

    public final void A0O(AbstractC33590p abstractC33590p) {
        this.A06 = abstractC33590p;
    }

    public final void A0P(C34241s c34241s) {
        this.A0B.A0E().A4m();
        String clientToken = c34241s.A03().optString(A06(210, 2, 39));
        if (!TextUtils.isEmpty(clientToken)) {
            C4427In funnelLoggingHandler = new C4427In(clientToken, this.A08);
            funnelLoggingHandler.A04(EnumC4426Im.A04, null);
        }
    }

    public void A0Q(String str) {
        A09(str, null);
    }

    public final void A0R(String str) {
        A0Q(str);
    }

    public final void A0S(String str, AdExperienceType adExperienceType) {
        A09(str, adExperienceType);
    }

    public void A0T(boolean z) {
        if (!z && !this.A0C) {
            return;
        }
        this.A0B.A0E().A4u();
        A0M(this.A01);
        this.A0C = false;
    }

    public final boolean A0U() {
        C38028F c38028f = this.A04;
        return c38028f == null || c38028f.A0D();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4482Ji
    public final synchronized void ABH(C4455JG c4455jg) {
        A0E().post(new C5492aA(this, c4455jg));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4482Ji
    public final synchronized void AD5(C5122U6 c5122u6) {
        try {
            A08(c5122u6);
        } catch (Exception e2) {
            this.A0B.A07().A9M(A06(Opcodes.MONITOREXIT, 3, 93), C37847x.A0T, new C37857y(e2));
        }
    }
}
