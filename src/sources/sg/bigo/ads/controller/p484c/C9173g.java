package sg.bigo.ads.controller.p484c;

import android.graphics.Rect;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: sg.bigo.ads.controller.c.g */
/* loaded from: classes4.dex */
public final class C9173g {

    /* renamed from: a */
    private Rect f26827a;

    /* renamed from: b */
    private final int f26828b = 2;

    public C9173g(JSONObject jSONObject) {
        String optString = jSONObject.optString("start_coordinate");
        String optString2 = jSONObject.optString("end_coordinate");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return;
        }
        String[] split = optString.split(",");
        String[] split2 = optString2.split(",");
        if (split.length == 2 && split2.length == 2) {
            try {
                int parseFloat = (int) (Float.parseFloat(split[0]) * 1000.0f);
                int parseFloat2 = (int) (Float.parseFloat(split2[0]) * 1000.0f);
                int parseFloat3 = (int) (Float.parseFloat(split[1]) * 1000.0f);
                int parseFloat4 = (int) (Float.parseFloat(split2[1]) * 1000.0f);
                this.f26827a = new Rect(Math.min(parseFloat, parseFloat2), Math.min(parseFloat3, parseFloat4), Math.max(parseFloat, parseFloat2), Math.max(parseFloat3, parseFloat4));
            } catch (NumberFormatException unused) {
            }
        }
    }
}
