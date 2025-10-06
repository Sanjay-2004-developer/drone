package sg.bigo.ads.controller.p491j;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.C9133r;

/* renamed from: sg.bigo.ads.controller.j.a */
/* loaded from: classes4.dex */
public final class C9219a {

    /* renamed from: a */
    public int f27126a;

    /* renamed from: b */
    public String f27127b;

    /* renamed from: c */
    public String f27128c;

    /* renamed from: d */
    public Map<String, Object> f27129d;

    public C9219a(String str) {
        m30990a(str);
    }

    /* renamed from: a */
    private void m30990a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f27128c = jSONObject.optString("data");
            this.f27126a = jSONObject.optInt("code");
            this.f27127b = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            C9133r.m30799a(jSONObject.optInt("timestamp", 0));
            this.f27129d = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.equals("data", next) && !TextUtils.equals("code", next) && !TextUtils.equals(NotificationCompat.CATEGORY_MESSAGE, next)) {
                    this.f27129d.put(next, jSONObject.opt(next));
                }
            }
        } catch (JSONException unused) {
            this.f27128c = "";
            this.f27126a = 1005;
            this.f27127b = "Invalid response.";
        }
    }

    /* renamed from: a */
    public final boolean m30991a() {
        return this.f27126a == 1;
    }
}
