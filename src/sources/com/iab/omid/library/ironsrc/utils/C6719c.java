package com.iab.omid.library.ironsrc.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.ironsrc.adsession.OutputDeviceStatus;
import com.iab.omid.library.ironsrc.internal.C6706e;
import com.iab.omid.library.ironsrc.walking.C6728a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.utils.c */
/* loaded from: classes3.dex */
public class C6719c {

    /* renamed from: a */
    private static WindowManager f14241a;

    /* renamed from: b */
    private static String[] f14242b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f14243c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.ironsrc.utils.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14244a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f14244a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.ironsrc.utils.c$b */
    private static class b {

        /* renamed from: a */
        final float f14245a;

        /* renamed from: b */
        final float f14246b;

        b(float f2, float f3) {
            this.f14245a = f2;
            this.f14246b = f3;
        }
    }

    /* renamed from: a */
    static float m19930a(int i2) {
        return i2 / f14243c;
    }

    /* renamed from: a */
    private static b m19931a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f14241a != null) {
            Point point = new Point(0, 0);
            f14241a.getDefaultDisplay().getRealSize(point);
            f2 = m19930a(point.x);
            f3 = m19930a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new b(f2, f3);
    }

    /* renamed from: a */
    public static JSONObject m19932a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m19930a(i2));
            jSONObject.put("y", m19930a(i3));
            jSONObject.put("width", m19930a(i4));
            jSONObject.put("height", m19930a(i5));
        } catch (JSONException e2) {
            C6720d.m19952a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m19933a(Context context) {
        if (context != null) {
            f14243c = context.getResources().getDisplayMetrics().density;
            f14241a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m19934a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m19940a(outputDeviceStatus));
        } catch (JSONException e2) {
            C6720d.m19952a("Error with setting output device status", e2);
        }
    }

    /* renamed from: a */
    public static void m19935a(JSONObject jSONObject, C6728a.a aVar) {
        C6706e m20010a = aVar.m20010a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m20012b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m20010a.m19862d());
            jSONObject.put("friendlyObstructionPurpose", m20010a.m19860b());
            jSONObject.put("friendlyObstructionReason", m20010a.m19859a());
        } catch (JSONException e2) {
            C6720d.m19952a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m19936a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6720d.m19952a("Error with setting has window focus", e2);
        }
    }

    /* renamed from: a */
    public static void m19937a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6720d.m19952a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m19938a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6720d.m19952a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m19939a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m19940a(OutputDeviceStatus outputDeviceStatus) {
        return a.f14244a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m19941a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m19942b(JSONObject jSONObject) {
        b m19931a = m19931a(jSONObject);
        try {
            jSONObject.put("width", m19931a.f14245a);
            jSONObject.put("height", m19931a.f14246b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m19943b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6720d.m19952a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    private static boolean m19944b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19941a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m19950h(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m19945c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m19941a(optJSONArray, optJSONArray2)) {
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
    private static boolean m19946d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m19947e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m19948f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f14242b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m19949g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m19950h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m19948f(jSONObject, jSONObject2) && m19949g(jSONObject, jSONObject2) && m19947e(jSONObject, jSONObject2) && m19946d(jSONObject, jSONObject2) && m19945c(jSONObject, jSONObject2) && m19944b(jSONObject, jSONObject2);
    }
}
