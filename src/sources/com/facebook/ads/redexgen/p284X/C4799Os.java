package com.facebook.ads.redexgen.p284X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Os */
/* loaded from: assets/audience_network.dex */
public final class C4799Os {
    public static byte[] A08;
    public WeakReference<C4788Oh> A00;
    public WeakReference<InterfaceC5024SV> A01 = new WeakReference<>(null);
    public boolean A02 = false;
    public final C5371YA A03;
    public final C4775OU A04;
    public final String A05;
    public final String A06;
    public final WeakReference<InterfaceC4419If> A07;

    static {
        A09();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 116);
        }
        return new String(copyOfRange);
    }

    public static void A09() {
        A08 = new byte[]{44, 56, 54, 54, 42, 55, 45, 10, 11, 12, 7, 27, 18, 26, Utf8.REPLACEMENT_BYTE, 78, 71, 58, -29, -14, -21, -21, -30, -23, -36, -32, -20, -31, -30, 12, 27, 20, 20, 11, 18, 5, 19, 11, 25, 25, 7, 13, 11, -37, -22, -29, -29, -38, -31, -44, -23, -18, -27, -38, -23, -29, -9, 52, 53, 36, 46, 41, 90, 75, 95, 93, 79, 78, 44, 99, Utf8.REPLACEMENT_BYTE, 93, 79, 92, 57, 58, 39, 56, 58, 43, 42, 8, Utf8.REPLACEMENT_BYTE, 27, 57, 43, 56, 83, 84, 65, 84, 69, 48, 45, 39, 6, 32, 52, -10, -31, -20, -11, -27};
    }

    public C4799Os(C5371YA c5371ya, C4788Oh c4788Oh, InterfaceC4419If interfaceC4419If, C4775OU c4775ou, String str, String str2) {
        this.A03 = c5371ya;
        this.A00 = new WeakReference<>(c4788Oh);
        this.A07 = new WeakReference<>(interfaceC4419If);
        this.A04 = c4775ou;
        this.A05 = str;
        this.A06 = str2;
    }

    public static Map<String, String> A03(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        HashMap hashMap = new HashMap();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, jSONObject.optString(next));
        }
        return hashMap;
    }

    private void A04() {
        InterfaceC5024SV uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.close();
    }

    private void A05() {
        InterfaceC5024SV uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.A8N();
    }

    private void A06() {
        InterfaceC5024SV uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.A96();
    }

    private void A07() {
        this.A03.A0E().A5A();
        this.A02 = true;
        InterfaceC5024SV uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.AFn();
        if (C4403IP.A1X(this.A03)) {
            this.A03.A0A().AB1();
        }
    }

    private void A08() {
        InterfaceC5024SV uxActionsJavascriptListener = this.A01.get();
        if (uxActionsJavascriptListener == null) {
            return;
        }
        uxActionsJavascriptListener.ABR();
    }

    private void A0A(C4788Oh c4788Oh, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences A00 = C4492Jt.A00(this.A03);
        String A01 = A01(57, 5, 81);
        String A012 = A01(0, 0, 21);
        String storageValue = jSONObject.optString(A01, A012);
        String key = jSONObject.optString(A01(54, 3, 10), A01(7, 7, 50));
        String string = A00.getString(A01(14, 4, 103) + key, A012);
        if (string != null) {
            A012 = string;
        }
        c4788Oh.A0g(storageValue, A012);
    }

    private void A0B(C4788Oh c4788Oh, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String A01 = A01(98, 5, 12);
        String A012 = A01(0, 0, 21);
        String optString = jSONObject.optString(A01, A012);
        String optString2 = jSONObject.optString(A01(57, 5, 81), A012);
        C4492Jt.A00(this.A03).edit().putString(A01(14, 4, 103) + jSONObject.optString(A01(54, 3, 10), A01(7, 7, 50)), optString).apply();
        c4788Oh.A0f(optString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(EnumC4797Oq enumC4797Oq, String str) throws JSONException {
        switch (C4796Op.A00[enumC4797Oq.ordinal()]) {
            case 1:
                A0I(new JSONObject(str));
                break;
            case 2:
                A06();
                break;
            case 3:
                A04();
                break;
            case 4:
                A07();
                break;
            case 5:
                A0K(new JSONObject(str));
                break;
            case 6:
                A0L(new JSONObject(str));
                break;
            case 7:
                if (BuildConfigApi.isDebug()) {
                }
                break;
            case 8:
                A05();
            case 9:
                this.A03.A0E().A5M(str);
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                A0D(enumC4797Oq, str);
                break;
            case 15:
                A0J(new JSONObject(str));
                break;
            case 16:
                A08();
                break;
            case 17:
                A0M(new JSONObject(str));
                break;
        }
        C4788Oh c4788Oh = this.A00.get();
        if (c4788Oh == null) {
        }
        switch (enumC4797Oq) {
            case A06:
                c4788Oh.A0S();
                break;
            case A05:
                c4788Oh.A0R();
                break;
            case A0P:
                A0B(c4788Oh, str);
                break;
            case A0L:
                A0A(c4788Oh, str);
                break;
            case A0F:
                c4788Oh.A0i(A03(new JSONObject(str)));
                break;
        }
    }

    private void A0D(EnumC4797Oq enumC4797Oq, String str) throws JSONException {
        InterfaceC5024SV interfaceC5024SV = this.A01.get();
        if (interfaceC5024SV == null) {
        }
        switch (enumC4797Oq) {
            case A0C:
                interfaceC5024SV.ABV();
                break;
            case A0N:
                interfaceC5024SV.ACx();
                break;
            case A0K:
                A0G(interfaceC5024SV, str);
                break;
            case A0J:
                A0F(interfaceC5024SV, str);
                break;
            case A0G:
                A0E(interfaceC5024SV, str);
                break;
        }
    }

    private void A0E(InterfaceC5024SV interfaceC5024SV, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String STATE_KEY = A01(87, 5, 108);
        interfaceC5024SV.AC9(jSONObject.optBoolean(STATE_KEY, false));
    }

    private void A0F(InterfaceC5024SV interfaceC5024SV, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String PAUSED_BY_USER_KEY = A01(62, 12, 118);
        interfaceC5024SV.ADS(jSONObject.optBoolean(PAUSED_BY_USER_KEY, false));
    }

    private void A0G(InterfaceC5024SV interfaceC5024SV, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String STARTED_BY_USER_KEY = A01(74, 13, 82);
        interfaceC5024SV.ADU(jSONObject.optBoolean(STARTED_BY_USER_KEY, false));
    }

    private void A0I(JSONObject jSONObject) {
        InterfaceC5024SV interfaceC5024SV = this.A01.get();
        if (interfaceC5024SV == null) {
            return;
        }
        String productUrl = jSONObject.optString(A01(0, 7, 85));
        if (TextUtils.isEmpty(productUrl)) {
            interfaceC5024SV.A8I();
        } else {
            interfaceC5024SV.A8J(productUrl);
        }
    }

    private void A0J(JSONObject jSONObject) {
        InterfaceC5024SV uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        jSONObject.optString(A01(0, 7, 85));
    }

    private void A0K(JSONObject jSONObject) {
        InterfaceC4419If interfaceC4419If = this.A07.get();
        if (interfaceC4419If == null) {
            return;
        }
        String optString = jSONObject.optString(A01(43, 11, 1));
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        new C4427In(this.A06, interfaceC4419If).A05(optString, A03(jSONObject));
    }

    private void A0L(JSONObject jSONObject) {
        int optInt = jSONObject.optInt(A01(18, 11, 9), -1);
        if (optInt == -1) {
            return;
        }
        String message = jSONObject.optString(A01(29, 14, 50));
        if (TextUtils.isEmpty(message)) {
            return;
        }
        this.A03.A0E().A9K(optInt, message);
    }

    private void A0M(JSONObject jSONObject) {
        String optString;
        InterfaceC5024SV interfaceC5024SV = this.A01.get();
        if (interfaceC5024SV == null || (optString = jSONObject.optString(A01(92, 6, 71))) == null) {
            return;
        }
        interfaceC5024SV.ADh(optString);
    }

    public final void A0N(InterfaceC5024SV interfaceC5024SV) {
        this.A01 = new WeakReference<>(interfaceC5024SV);
    }

    public final boolean A0O() {
        return this.A02;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        ExecutorC4584LP.A00(new RunnableC4795Oo(this, str));
    }
}
