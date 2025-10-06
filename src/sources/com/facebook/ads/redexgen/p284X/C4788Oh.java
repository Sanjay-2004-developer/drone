package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Oh */
/* loaded from: assets/audience_network.dex */
public final class C4788Oh {
    public static byte[] A0K;
    public static final AtomicInteger A0L;
    public static final AtomicInteger A0M;
    public InterfaceC4777OW A02;
    public InterfaceC4786Of A03;
    public InterfaceC4787Og A04;
    public C4906Qb A05;
    public final int A08;
    public final AbstractC5510aS A09;
    public final C37026Q A0A;
    public final C5371YA A0B;
    public final InterfaceC4419If A0C;
    public final C4427In A0D;
    public final C4775OU A0E;
    public final C5025SW A0F;
    public final C4799Os A0G;
    public final C4800Ot A0H;
    public final String A0I;
    public final LinkedList<C4785Oe> A0J = new LinkedList<>();
    public C4582LN A01 = new C4582LN();
    public boolean A07 = true;
    public boolean A06 = false;
    public long A00 = -1;

    public static String A0A(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0K, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 2);
        }
        return new String(copyOfRange);
    }

    public static void A0D() {
        A0K = new byte[]{37, Utf8.REPLACEMENT_BYTE, 39, 56, Utf8.REPLACEMENT_BYTE, 39, 57, 13, 34, 40, 62, 35, 37, 40, 5, 34, 56, 41, 62, 42, 45, 47, 41, 5, 0, 54, 1, 20, 11, 22, 16, 13, 10, 3, 34, 13, 10, 13, 23, 12, 1, 0, 76, 67, 65, 23, 67, 77, 95, 96, 101, 83, 100, 113, 110, 115, 117, 104, 111, 102, 82, 117, 96, 115, 117, 100, 101, 41, 38, 36, 114, 38, 40, 58, 34, 55, 55, 34, 32, 43, 38, 39, 20, 21, 13, 54, 46, 10, 9, 28, 11, 0, 13, 12, 46, 26, 9, 5, 13, 44, 9, 28, 9, 84, 66, 69, 69, 82, 89, 67, 96, 97, 121, 66, 90, 48, 36, 55, 59, 51, 37, 120, 121, 86, 116, 99, 126, 97, 126, 99, 110, 71, 118, 98, 100, 114, 115, Utf8.REPLACEMENT_BYTE, 48, 50, 100, 48, 62, 44, 36, 37, 10, 40, Utf8.REPLACEMENT_BYTE, 34, Base64.padSymbol, 34, Utf8.REPLACEMENT_BYTE, 50, 25, 46, 56, 62, 38, 46, 47, 99, 108, 110, 56, 108, 98, 112, 83, 82, Byte.MAX_VALUE, 80, 83, 79, 89, 122, 73, 80, 80, 79, 95, 78, 89, 89, 82, 106, 85, 89, 75, 20, 27, 25, 79, 27, 21, 67, 66, 106, 89, 64, 64, 95, 79, 94, 73, 73, 66, 122, 69, 73, 91, 4, 11, 9, 95, 11, 5, 72, 73, 113, 70, 75, 82, 66, 117, 66, 70, 67, 15, 0, 2, 84, 0, 11, 7, 0, 2, 84, 0, 11, 7, 0, 2, 84, 0, 14, 28, 120, 121, 65, 118, 123, 98, 114, 64, 101, 126, 99, 99, 114, 121, Utf8.REPLACEMENT_BYTE, 48, 50, 100, 48, 59, 55, 48, 50, 100, 48, 62, 44, 106, 124, 122, 118, 119, 125, 70, 122, 113, 120, 119, 119, 124, 117, 20, 2, 19, 38, 18, 19, 15, 44, 2, 30, 79, 64, 66, 20, 64, 75, 64, 66, 20, 64, 78, 92, 77, 91, 74, 124, 95, 77, 91, 8, 10, Byte.MAX_VALUE, 77, 77, 91, 74, 77, 22, 25, 27, 77, 25, 18, 25, 27, 77, 25, 23, 2, 20, 5, 51, 16, 2, 20, 71, 69, 50, 30, 31, 23, 24, 22, 89, 86, 84, 2, 86, 93, 86, 84, 2, 86, 88, 57, 34, 57, 44, 33, 26, 27, 3, 56, 32, 38, 33, Utf8.REPLACEMENT_BYTE, 29, 2, 15, 14, 4, 46, 29, 14, 5, 31, 67, 76, 78, 24, 76, 71, 75, 76, 78, 24, 76, 71, 75, 76, 78, 24, 76, 66, 80, 14, 17, 29, 15, 42, 29, 25, 28, 1, 44, 23, 43, 16, 23, 15, 80, 95, 93, 11, 95, 81, 67};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A0i(Map<String, String> map) {
        String A0A = A0A(87, 16, 106);
        if (map.containsKey(A0A) && C4403IP.A1Y(this.A0B)) {
            try {
                JSONArray jSONArray = new JSONArray(map.get(A0A));
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getString(i2));
                    String string = jSONArray2.getString(0);
                    String string2 = jSONArray2.getString(1);
                    String string3 = jSONArray2.getString(2);
                    String string4 = jSONArray2.getString(3);
                    if (string != null && string2 != null && string3 != null) {
                        C4988Rv c4988Rv = new C4988Rv(this.A09.A11(), Long.parseLong(string), Long.parseLong(string2), Long.parseLong(string3));
                        c4988Rv.A06(Long.parseLong(string4));
                        arrayList.add(c4988Rv);
                    }
                }
                String A04 = C4987Ru.A04(arrayList);
                HashMap hashMap = new HashMap();
                hashMap.put(A0A(115, 6, 84), A04);
                if (A04 != null) {
                    this.A0C.A9f(this.A09.A11(), hashMap);
                }
            } catch (Exception e2) {
                this.A0B.A07().A9M(A0A(274, 14, 27), 3600, new C37857y(e2));
            }
        }
        if (map.containsKey(A0A)) {
            map.remove(A0A);
        }
        this.A0C.A9L(this.A09.A11(), new C4704NL(map).A03(this.A05).A05());
    }

    static {
        A0D();
        A0M = new AtomicInteger();
        A0L = new AtomicInteger();
    }

    public C4788Oh(C5371YA c5371ya, AbstractC5510aS abstractC5510aS, InterfaceC4419If interfaceC4419If, int i2) {
        this.A0B = c5371ya;
        this.A0C = interfaceC4419If;
        this.A09 = abstractC5510aS;
        this.A08 = i2;
        this.A0F = new C5025SW(this, c5371ya);
        C37026Q c37026q = new C37026Q(c5371ya);
        this.A0A = c37026q;
        C4427In c4427In = new C4427In(abstractC5510aS.A11(), interfaceC4419If);
        this.A0D = c4427In;
        C4775OU c4775ou = new C4775OU(abstractC5510aS.A0R(), abstractC5510aS.A0v().A0D().A08(), i2);
        this.A0E = c4775ou;
        String uuid = UUID.randomUUID().toString();
        this.A0I = uuid;
        this.A0H = C4801Ou.A00(c5371ya, abstractC5510aS.A0U(), c37026q, c4427In, c4775ou, A0H());
        this.A0G = new C4799Os(c5371ya, this, interfaceC4419If, c4775ou, uuid, abstractC5510aS.A11());
    }

    public static AtomicInteger A0B() {
        return A0L;
    }

    private void A0C() {
        A0F(new C4785Oe(A0A(288, 22, 101), new String[]{this.A0I, A0A(1, 6, 11)}));
        String assets = android.util.Base64.encodeToString(this.A0H.A05.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109));
        String assets2 = this.A0I;
        A0F(new C4785Oe(A0A(310, 26, 60), new String[]{assets, assets2}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A0E() {
        if (this.A06) {
            while (!this.A0J.isEmpty()) {
                C4785Oe poll = this.A0J.poll();
                if (poll != null) {
                    this.A0F.A05(String.format(Locale.US, poll.A00, poll.A02));
                    if (poll.A01) {
                        this.A0D.A04(EnumC4426Im.A0L, null);
                        this.A0B.A0E().A5B(poll.A00);
                    }
                }
            }
        }
    }

    private synchronized void A0F(C4785Oe c4785Oe) {
        this.A0J.offer(c4785Oe);
        A0E();
    }

    private boolean A0H() {
        return !A0I();
    }

    private boolean A0I() {
        return C4403IP.A2N(this.A0B, C4888QJ.A03());
    }

    public final C4427In A0K() {
        return this.A0D;
    }

    public final C4582LN A0L() {
        return this.A01;
    }

    public final C4775OU A0M() {
        return this.A0E;
    }

    public final InterfaceC4777OW A0N() {
        return this.A02;
    }

    public final C5025SW A0O() {
        return this.A0F;
    }

    public final void A0P() {
        A0F(new C4785Oe(A0A(23, 26, 102), new String[]{this.A0I}));
    }

    public final void A0Q() {
        A0F(new C4785Oe(A0A(49, 25, 3), new String[]{this.A0I}));
    }

    public final void A0R() {
        this.A07 = true;
    }

    public final void A0S() {
        this.A07 = false;
    }

    public final void A0T() {
        A0F(new C4785Oe(A0A(121, 23, 21), new String[]{this.A0I}));
    }

    public final void A0U() {
        A0F(new C4785Oe(A0A(Opcodes.JSR, 27, 62), new String[]{this.A0I}));
    }

    public final void A0V() {
        A0F(new C4785Oe(A0A(Opcodes.MONITOREXIT, 22, 46), new String[]{this.A0I}));
    }

    public final void A0W() {
        A0F(new C4785Oe(A0A(TTAdConstant.DEEPLINK_FALLBACK_CODE, 22, 122), new String[]{this.A0I}));
    }

    public final void A0X() {
        String str;
        if (Build.VERSION.SDK_INT > 16) {
            this.A0F.addJavascriptInterface(this.A0G, A0A(7, 16, 78));
        }
        this.A0D.A04(EnumC4426Im.A0O, null);
        if (this.A08 == 3) {
            str = this.A0H.A00;
        } else {
            str = this.A0H.A01;
        }
        this.A0F.loadUrl(str);
        this.A00 = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            String url = A0A(372, 3, 81);
            jSONObject.put(url, str);
            jSONObject.put(A0A(103, 12, 53), C4789Oi.A00());
            jSONObject.put(A0A(362, 10, 79), A0M.getAndIncrement());
            jSONObject.put(A0A(74, 13, 65), A0L);
        } catch (JSONException unused) {
        }
        this.A0B.A0E().A5H(jSONObject.toString());
        A0C();
    }

    public final void A0Y() {
        A0F(new C4785Oe(A0A(144, 24, 73), new String[]{this.A0I}));
    }

    public final void A0Z(C4582LN c4582ln) {
        this.A01 = c4582ln;
    }

    public final void A0a(InterfaceC4777OW interfaceC4777OW) {
        this.A02 = interfaceC4777OW;
    }

    public final void A0b(InterfaceC4786Of interfaceC4786Of) {
        this.A03 = interfaceC4786Of;
    }

    public final void A0c(InterfaceC4787Og interfaceC4787Og) {
        this.A04 = interfaceC4787Og;
    }

    public final void A0d(InterfaceC5024SV interfaceC5024SV) {
        this.A0G.A0N(interfaceC5024SV);
    }

    public final void A0e(C4906Qb c4906Qb) {
        this.A05 = c4906Qb;
    }

    public final void A0f(String str) {
        A0F(new C4785Oe(A0A(247, 27, 21), new String[]{this.A0I, str}));
    }

    public final void A0g(String str, String str2) {
        A0F(new C4785Oe(A0A(217, 30, 37), new String[]{this.A0I, str, str2}));
    }

    public final void A0h(String str, JSONObject jSONObject) {
        A0F(new C4785Oe(A0A(375, 29, 105), new String[]{this.A0I, str, jSONObject.toString()}, false));
    }

    public final void A0j(JSONObject jSONObject) {
        String replace = android.util.Base64.encodeToString(jSONObject.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109));
        String assets = this.A0I;
        A0F(new C4785Oe(A0A(336, 26, 115), new String[]{replace, assets}));
    }

    public final boolean A0k() {
        return this.A0G.A0O();
    }

    public final boolean A0l() {
        return this.A07;
    }
}
