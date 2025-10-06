package sg.bigo.ads.controller.p481a;

import android.text.TextUtils;
import android.util.Patterns;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.controller.a.c */
/* loaded from: classes4.dex */
public final class C9149c {
    /* renamed from: a */
    public static boolean m30863a(String str) {
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf(":");
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
            return Patterns.DOMAIN_NAME.matcher(str).matches();
        }
        C9080a.m30531a(0, 3, "AntiBanUtils", "\"" + str + "\" is invalid host");
        return false;
    }

    /* renamed from: b */
    public static Map<String, String> m30864b(String str) {
        JSONArray jSONArray;
        HashMap hashMap = new HashMap();
        if (C9132q.m30789a((CharSequence) str)) {
            return hashMap;
        }
        try {
            jSONArray = new JSONArray(str);
        } catch (JSONException unused) {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return hashMap;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, "all");
                String optString2 = optJSONObject.optString("host", "");
                if (m30863a(optString2)) {
                    hashMap.put(optString, optString2);
                }
            }
        }
        return hashMap;
    }
}
