package com.iab.omid.library.mmadbridge.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.mmadbridge.adsession.OutputDeviceStatus;
import com.iab.omid.library.mmadbridge.internal.C6752e;
import com.iab.omid.library.mmadbridge.walking.C6774a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.utils.c */
/* loaded from: classes3.dex */
public class C6765c {

    /* renamed from: a */
    private static WindowManager f14366a;

    /* renamed from: b */
    private static String[] f14367b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f14368c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.mmadbridge.utils.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14369a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f14369a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.mmadbridge.utils.c$b */
    private static class b {

        /* renamed from: a */
        final float f14370a;

        /* renamed from: b */
        final float f14371b;

        b(float f2, float f3) {
            this.f14370a = f2;
            this.f14371b = f3;
        }
    }

    /* renamed from: a */
    static float m20165a(int i2) {
        return i2 / f14368c;
    }

    /* renamed from: a */
    private static b m20166a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f14366a != null) {
            Point point = new Point(0, 0);
            f14366a.getDefaultDisplay().getRealSize(point);
            f2 = m20165a(point.x);
            f3 = m20165a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new b(f2, f3);
    }

    /* renamed from: a */
    public static JSONObject m20167a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m20165a(i2));
            jSONObject.put("y", m20165a(i3));
            jSONObject.put("width", m20165a(i4));
            jSONObject.put("height", m20165a(i5));
        } catch (JSONException e2) {
            C6766d.m20187a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m20168a(Context context) {
        if (context != null) {
            f14368c = context.getResources().getDisplayMetrics().density;
            f14366a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m20169a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m20175a(outputDeviceStatus));
        } catch (JSONException e2) {
            C6766d.m20187a("Error with setting output device status", e2);
        }
    }

    /* renamed from: a */
    public static void m20170a(JSONObject jSONObject, C6774a.a aVar) {
        C6752e m20245a = aVar.m20245a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m20247b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m20245a.m20097d());
            jSONObject.put("friendlyObstructionPurpose", m20245a.m20095b());
            jSONObject.put("friendlyObstructionReason", m20245a.m20094a());
        } catch (JSONException e2) {
            C6766d.m20187a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m20171a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6766d.m20187a("Error with setting has window focus", e2);
        }
    }

    /* renamed from: a */
    public static void m20172a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6766d.m20187a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m20173a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6766d.m20187a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m20174a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m20175a(OutputDeviceStatus outputDeviceStatus) {
        return a.f14369a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m20176a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m20177b(JSONObject jSONObject) {
        b m20166a = m20166a(jSONObject);
        try {
            jSONObject.put("width", m20166a.f14370a);
            jSONObject.put("height", m20166a.f14371b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m20178b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6766d.m20187a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    private static boolean m20179b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m20176a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m20185h(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m20180c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m20176a(optJSONArray, optJSONArray2)) {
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
    private static boolean m20181d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m20182e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m20183f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f14367b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m20184g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m20185h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m20183f(jSONObject, jSONObject2) && m20184g(jSONObject, jSONObject2) && m20182e(jSONObject, jSONObject2) && m20181d(jSONObject, jSONObject2) && m20180c(jSONObject, jSONObject2) && m20179b(jSONObject, jSONObject2);
    }
}
