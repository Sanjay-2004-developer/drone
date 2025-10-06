package sg.bigo.ads.controller.j;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f19262a;

    /* renamed from: b, reason: collision with root package name */
    public String f19263b;

    /* renamed from: c, reason: collision with root package name */
    public String f19264c;

    /* renamed from: d, reason: collision with root package name */
    public Map<String, Object> f19265d;

    public a(String str) {
        a(str);
    }

    private void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f19264c = jSONObject.optString("data");
            this.f19262a = jSONObject.optInt("code");
            this.f19263b = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            r.a(jSONObject.optInt("timestamp", 0));
            this.f19265d = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.equals("data", next) && !TextUtils.equals("code", next) && !TextUtils.equals(NotificationCompat.CATEGORY_MESSAGE, next)) {
                    this.f19265d.put(next, jSONObject.opt(next));
                }
            }
        } catch (JSONException unused) {
            this.f19264c = "";
            this.f19262a = 1005;
            this.f19263b = "Invalid response.";
        }
    }

    public final boolean a() {
        return this.f19262a == 1;
    }
}
