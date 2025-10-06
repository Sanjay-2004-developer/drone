package com.facebook.ads.redexgen.p284X;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Oc */
/* loaded from: assets/audience_network.dex */
public class C4783Oc extends WebChromeClient {
    public static byte[] A01;
    public final /* synthetic */ C4788Oh A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 107);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-41, -44, -39, -48, -71, -32, -40, -51, -48, -35, 83, 75, 89, 89, 71, 77, 75, 68, 64, 70, 67, 52, 54, 26, 53};
    }

    public C4783Oc(C4788Oh c4788Oh) {
        this.A00 = c4788Oh;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C4427In c4427In;
        C4775OU c4775ou;
        C5371YA c5371ya;
        if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(A00(10, 7, 123), consoleMessage.message());
                jSONObject.put(A00(0, 10, 0), consoleMessage.lineNumber());
                jSONObject.put(A00(17, 8, 102), consoleMessage.sourceId());
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            c4427In = this.A00.A0D;
            c4427In.A04(EnumC4426Im.A0N, null);
            c4775ou = this.A00.A0E;
            c4775ou.A04(C37847x.A14, jSONObject2);
            c5371ya = this.A00.A0B;
            c5371ya.A0E().A5F(jSONObject2);
        }
        return super.onConsoleMessage(consoleMessage);
    }
}
