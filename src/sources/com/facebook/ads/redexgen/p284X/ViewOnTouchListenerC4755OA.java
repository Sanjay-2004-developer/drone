package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.OA */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC4755OA implements View.OnTouchListener {
    public static byte[] A01;
    public static String[] A02 = {"IWk7s29a8CW3vlleHCDfAgE1s7GaPrN3", "GotOGy6JfY2C1poOz", "x44JkRqxpQdN5pJ4eQtPel4KzpxiNC69", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "k9cdUP", "QJZej3OaVhi0ilgrZ4I0rwFZFutNGTLV", "rZG0Brknx8nKyFnDp5S4OHtWYrbyN", "xZOvT4LNrEJqThSUBKywP"};
    public final /* synthetic */ C5040Sl A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 74);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{69, 67, 85, 66, 111, 83, 92, 89, 83, 91, 111, 89, 81, 82, 41, 47, 57, 46, 3, 55, 57, 37, 44, Base64.padSymbol, 56, 3, Utf8.REPLACEMENT_BYTE, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 3, 53, Base64.padSymbol, 62};
    }

    static {
        A01();
    }

    public ViewOnTouchListenerC4755OA(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int i2;
        boolean z2;
        InputMethodManager inputMethodManager;
        InputMethodManager inputMethodManager2;
        switch (motionEvent.getActionMasked()) {
            case 0:
                z2 = this.A00.A0S;
                if (!z2) {
                    inputMethodManager = this.A00.A0B;
                    if (inputMethodManager != null) {
                        inputMethodManager2 = this.A00.A0B;
                        if (inputMethodManager2.isAcceptingText()) {
                            this.A00.A0S = true;
                            this.A00.A0e(A00(14, 21, 22));
                            break;
                        }
                    }
                }
                break;
            case 1:
                C5040Sl.A05(this.A00);
                z = this.A00.A0R;
                if (!z) {
                    i2 = this.A00.A08;
                    if (i2 >= 5) {
                        this.A00.A0R = true;
                        this.A00.A0e(A00(0, 14, 122));
                        break;
                    }
                }
                break;
        }
        String[] strArr = A02;
        if (strArr[5].charAt(7) != strArr[0].charAt(7)) {
            throw new RuntimeException();
        }
        A02[7] = "cX8Lo";
        return false;
    }
}
