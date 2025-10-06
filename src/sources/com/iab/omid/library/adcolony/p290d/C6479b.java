package com.iab.omid.library.adcolony.p290d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.adcolony.p288b.C6469c;
import com.iab.omid.library.adcolony.walking.C6492a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.d.b */
/* loaded from: classes3.dex */
public class C6479b {

    /* renamed from: b */
    private static WindowManager f13545b;

    /* renamed from: c */
    private static String[] f13546c = {"x", "y", "width", "height"};

    /* renamed from: a */
    static float f13544a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.adcolony.d.b$a */
    private static class a {

        /* renamed from: a */
        final float f13547a;

        /* renamed from: b */
        final float f13548b;

        a(float f2, float f3) {
            this.f13547a = f2;
            this.f13548b = f3;
        }
    }

    /* renamed from: a */
    static float m18859a(int i2) {
        return i2 / f13544a;
    }

    /* renamed from: a */
    public static JSONObject m18860a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m18859a(i2));
            jSONObject.put("y", m18859a(i3));
            jSONObject.put("width", m18859a(i4));
            jSONObject.put("height", m18859a(i5));
        } catch (JSONException e2) {
            C6480c.m18878a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m18861a(Context context) {
        if (context != null) {
            f13544a = context.getResources().getDisplayMetrics().density;
            f13545b = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m18862a(JSONObject jSONObject) {
        a m18869b = m18869b(jSONObject);
        try {
            jSONObject.put("width", m18869b.f13547a);
            jSONObject.put("height", m18869b.f13548b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m18863a(JSONObject jSONObject, C6492a.a aVar) {
        C6469c m18957a = aVar.m18957a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m18959b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m18957a.m18812b());
            jSONObject.put("friendlyObstructionPurpose", m18957a.m18813c());
            jSONObject.put("friendlyObstructionReason", m18957a.m18814d());
        } catch (JSONException e2) {
            C6480c.m18878a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m18864a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6480c.m18878a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: a */
    public static void m18865a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6480c.m18878a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m18866a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6480c.m18878a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m18867a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m18868a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    private static a m18869b(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f13545b != null) {
            Point point = new Point(0, 0);
            f13545b.getDefaultDisplay().getRealSize(point);
            f2 = m18859a(point.x);
            f3 = m18859a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new a(f2, f3);
    }

    /* renamed from: b */
    public static void m18870b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6480c.m18878a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    public static boolean m18871b(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m18872c(jSONObject, jSONObject2) && m18874e(jSONObject, jSONObject2) && m18873d(jSONObject, jSONObject2) && m18875f(jSONObject, jSONObject2) && m18876g(jSONObject, jSONObject2);
    }

    /* renamed from: c */
    private static boolean m18872c(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f13546c) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private static boolean m18873d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m18874e(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: f */
    private static boolean m18875f(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m18868a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!optJSONArray.optString(i2, "").equals(optJSONArray2.optString(i2, ""))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m18876g(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m18868a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m18871b(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }
}
