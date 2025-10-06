package com.iab.omid.library.amazon.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.amazon.adsession.OutputDeviceStatus;
import com.iab.omid.library.amazon.internal.C6514e;
import com.iab.omid.library.amazon.walking.C6536a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.utils.c */
/* loaded from: classes3.dex */
public class C6527c {

    /* renamed from: a */
    private static WindowManager f13683a;

    /* renamed from: b */
    private static String[] f13684b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f13685c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.amazon.utils.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13686a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f13686a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.amazon.utils.c$b */
    private static class b {

        /* renamed from: a */
        final float f13687a;

        /* renamed from: b */
        final float f13688b;

        b(float f2, float f3) {
            this.f13687a = f2;
            this.f13688b = f3;
        }
    }

    /* renamed from: a */
    static float m19112a(int i2) {
        return i2 / f13685c;
    }

    /* renamed from: a */
    private static b m19113a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f13683a != null) {
            Point point = new Point(0, 0);
            f13683a.getDefaultDisplay().getRealSize(point);
            f2 = m19112a(point.x);
            f3 = m19112a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new b(f2, f3);
    }

    /* renamed from: a */
    public static JSONObject m19114a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m19112a(i2));
            jSONObject.put("y", m19112a(i3));
            jSONObject.put("width", m19112a(i4));
            jSONObject.put("height", m19112a(i5));
        } catch (JSONException e2) {
            C6528d.m19134a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m19115a(Context context) {
        if (context != null) {
            f13685c = context.getResources().getDisplayMetrics().density;
            f13683a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m19116a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m19122a(outputDeviceStatus));
        } catch (JSONException e2) {
            C6528d.m19134a("Error with setting output device status", e2);
        }
    }

    /* renamed from: a */
    public static void m19117a(JSONObject jSONObject, C6536a.a aVar) {
        C6514e m19192a = aVar.m19192a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m19194b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m19192a.m19044d());
            jSONObject.put("friendlyObstructionPurpose", m19192a.m19042b());
            jSONObject.put("friendlyObstructionReason", m19192a.m19041a());
        } catch (JSONException e2) {
            C6528d.m19134a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m19118a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6528d.m19134a("Error with setting has window focus", e2);
        }
    }

    /* renamed from: a */
    public static void m19119a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6528d.m19134a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m19120a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6528d.m19134a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m19121a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m19122a(OutputDeviceStatus outputDeviceStatus) {
        return a.f13686a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m19123a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m19124b(JSONObject jSONObject) {
        b m19113a = m19113a(jSONObject);
        try {
            jSONObject.put("width", m19113a.f13687a);
            jSONObject.put("height", m19113a.f13688b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m19125b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6528d.m19134a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    private static boolean m19126b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19123a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m19132h(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m19127c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19123a(optJSONArray, optJSONArray2)) {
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
    private static boolean m19128d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m19129e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m19130f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f13684b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m19131g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m19132h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m19130f(jSONObject, jSONObject2) && m19131g(jSONObject, jSONObject2) && m19129e(jSONObject, jSONObject2) && m19128d(jSONObject, jSONObject2) && m19127c(jSONObject, jSONObject2) && m19126b(jSONObject, jSONObject2);
    }
}
