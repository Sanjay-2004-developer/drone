package com.iab.omid.library.bytedance2.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.bytedance2.adsession.OutputDeviceStatus;
import com.iab.omid.library.bytedance2.internal.C6660e;
import com.iab.omid.library.bytedance2.walking.C6682a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.utils.c */
/* loaded from: classes3.dex */
public class C6673c {

    /* renamed from: a */
    private static WindowManager f14116a;

    /* renamed from: b */
    private static String[] f14117b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f14118c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.bytedance2.utils.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14119a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f14119a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.bytedance2.utils.c$b */
    private static class b {

        /* renamed from: a */
        final float f14120a;

        /* renamed from: b */
        final float f14121b;

        b(float f2, float f3) {
            this.f14120a = f2;
            this.f14121b = f3;
        }
    }

    /* renamed from: a */
    static float m19695a(int i2) {
        return i2 / f14118c;
    }

    /* renamed from: a */
    private static b m19696a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f14116a != null) {
            Point point = new Point(0, 0);
            f14116a.getDefaultDisplay().getRealSize(point);
            f2 = m19695a(point.x);
            f3 = m19695a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new b(f2, f3);
    }

    /* renamed from: a */
    public static JSONObject m19697a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m19695a(i2));
            jSONObject.put("y", m19695a(i3));
            jSONObject.put("width", m19695a(i4));
            jSONObject.put("height", m19695a(i5));
        } catch (JSONException e2) {
            C6674d.m19717a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m19698a(Context context) {
        if (context != null) {
            f14118c = context.getResources().getDisplayMetrics().density;
            f14116a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m19699a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m19705a(outputDeviceStatus));
        } catch (JSONException e2) {
            C6674d.m19717a("Error with setting output device status", e2);
        }
    }

    /* renamed from: a */
    public static void m19700a(JSONObject jSONObject, C6682a.a aVar) {
        C6660e m19775a = aVar.m19775a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m19777b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m19775a.m19627d());
            jSONObject.put("friendlyObstructionPurpose", m19775a.m19625b());
            jSONObject.put("friendlyObstructionReason", m19775a.m19624a());
        } catch (JSONException e2) {
            C6674d.m19717a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m19701a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6674d.m19717a("Error with setting has window focus", e2);
        }
    }

    /* renamed from: a */
    public static void m19702a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6674d.m19717a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m19703a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6674d.m19717a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m19704a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m19705a(OutputDeviceStatus outputDeviceStatus) {
        return a.f14119a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m19706a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m19707b(JSONObject jSONObject) {
        b m19696a = m19696a(jSONObject);
        try {
            jSONObject.put("width", m19696a.f14120a);
            jSONObject.put("height", m19696a.f14121b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m19708b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6674d.m19717a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    private static boolean m19709b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19706a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m19715h(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m19710c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19706a(optJSONArray, optJSONArray2)) {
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
    private static boolean m19711d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m19712e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m19713f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f14117b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m19714g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m19715h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m19713f(jSONObject, jSONObject2) && m19714g(jSONObject, jSONObject2) && m19712e(jSONObject, jSONObject2) && m19711d(jSONObject, jSONObject2) && m19710c(jSONObject, jSONObject2) && m19709b(jSONObject, jSONObject2);
    }
}
