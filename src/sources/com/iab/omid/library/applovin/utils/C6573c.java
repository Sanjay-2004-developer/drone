package com.iab.omid.library.applovin.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.applovin.adsession.OutputDeviceStatus;
import com.iab.omid.library.applovin.internal.C6560e;
import com.iab.omid.library.applovin.walking.C6582a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.utils.c */
/* loaded from: classes3.dex */
public class C6573c {

    /* renamed from: a */
    private static WindowManager f13811a;

    /* renamed from: b */
    private static String[] f13812b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f13813c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.applovin.utils.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13814a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f13814a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.applovin.utils.c$b */
    private static class b {

        /* renamed from: a */
        final float f13815a;

        /* renamed from: b */
        final float f13816b;

        b(float f2, float f3) {
            this.f13815a = f2;
            this.f13816b = f3;
        }
    }

    /* renamed from: a */
    static float m19346a(int i2) {
        return i2 / f13813c;
    }

    /* renamed from: a */
    private static b m19347a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f13811a != null) {
            Point point = new Point(0, 0);
            f13811a.getDefaultDisplay().getRealSize(point);
            f2 = m19346a(point.x);
            f3 = m19346a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new b(f2, f3);
    }

    /* renamed from: a */
    public static JSONObject m19348a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m19346a(i2));
            jSONObject.put("y", m19346a(i3));
            jSONObject.put("width", m19346a(i4));
            jSONObject.put("height", m19346a(i5));
        } catch (JSONException e2) {
            C6574d.m19368a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m19349a(Context context) {
        if (context != null) {
            f13813c = context.getResources().getDisplayMetrics().density;
            f13811a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m19350a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m19356a(outputDeviceStatus));
        } catch (JSONException e2) {
            C6574d.m19368a("Error with setting output device status", e2);
        }
    }

    /* renamed from: a */
    public static void m19351a(JSONObject jSONObject, C6582a.a aVar) {
        C6560e m19426a = aVar.m19426a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m19428b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m19426a.m19279d());
            jSONObject.put("friendlyObstructionPurpose", m19426a.m19277b());
            jSONObject.put("friendlyObstructionReason", m19426a.m19276a());
        } catch (JSONException e2) {
            C6574d.m19368a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m19352a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6574d.m19368a("Error with setting has window focus", e2);
        }
    }

    /* renamed from: a */
    public static void m19353a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6574d.m19368a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m19354a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6574d.m19368a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m19355a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                jSONObject.put("childViews", optJSONArray);
            }
            optJSONArray.put(jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static boolean m19356a(OutputDeviceStatus outputDeviceStatus) {
        return a.f13814a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m19357a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m19358b(JSONObject jSONObject) {
        b m19347a = m19347a(jSONObject);
        try {
            jSONObject.put("width", m19347a.f13815a);
            jSONObject.put("height", m19347a.f13816b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m19359b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6574d.m19368a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    private static boolean m19360b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19357a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m19366h(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m19361c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19357a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!optJSONArray.optString(i2, "").equals(optJSONArray2.optString(i2, ""))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private static boolean m19362d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m19363e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m19364f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f13812b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m19365g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m19366h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m19364f(jSONObject, jSONObject2) && m19365g(jSONObject, jSONObject2) && m19363e(jSONObject, jSONObject2) && m19362d(jSONObject, jSONObject2) && m19361c(jSONObject, jSONObject2) && m19360b(jSONObject, jSONObject2);
    }
}
