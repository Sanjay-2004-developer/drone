package com.iab.omid.library.vungle.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.vungle.adsession.OutputDeviceStatus;
import com.iab.omid.library.vungle.internal.C6798e;
import com.iab.omid.library.vungle.walking.C6820a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.utils.c */
/* loaded from: classes3.dex */
public class C6811c {

    /* renamed from: a */
    private static WindowManager f14494a;

    /* renamed from: b */
    private static String[] f14495b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f14496c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.vungle.utils.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14497a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f14497a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.vungle.utils.c$b */
    private static class b {

        /* renamed from: a */
        final float f14498a;

        /* renamed from: b */
        final float f14499b;

        b(float f2, float f3) {
            this.f14498a = f2;
            this.f14499b = f3;
        }
    }

    /* renamed from: a */
    static float m20400a(int i2) {
        return i2 / f14496c;
    }

    /* renamed from: a */
    private static b m20401a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f14494a != null) {
            Point point = new Point(0, 0);
            f14494a.getDefaultDisplay().getRealSize(point);
            f2 = m20400a(point.x);
            f3 = m20400a(point.y);
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        return new b(f2, f3);
    }

    /* renamed from: a */
    public static JSONObject m20402a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m20400a(i2));
            jSONObject.put("y", m20400a(i3));
            jSONObject.put("width", m20400a(i4));
            jSONObject.put("height", m20400a(i5));
        } catch (JSONException e2) {
            C6812d.m20422a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m20403a(Context context) {
        if (context != null) {
            f14496c = context.getResources().getDisplayMetrics().density;
            f14494a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m20404a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m20410a(outputDeviceStatus));
        } catch (JSONException e2) {
            C6812d.m20422a("Error with setting output device status", e2);
        }
    }

    /* renamed from: a */
    public static void m20405a(JSONObject jSONObject, C6820a.a aVar) {
        C6798e m20480a = aVar.m20480a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m20482b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m20480a.m20332d());
            jSONObject.put("friendlyObstructionPurpose", m20480a.m20330b());
            jSONObject.put("friendlyObstructionReason", m20480a.m20329a());
        } catch (JSONException e2) {
            C6812d.m20422a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m20406a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e2) {
            C6812d.m20422a("Error with setting has window focus", e2);
        }
    }

    /* renamed from: a */
    public static void m20407a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6812d.m20422a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m20408a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            C6812d.m20422a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m20409a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m20410a(OutputDeviceStatus outputDeviceStatus) {
        return a.f14497a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m20411a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m20412b(JSONObject jSONObject) {
        b m20401a = m20401a(jSONObject);
        try {
            jSONObject.put("width", m20401a.f14498a);
            jSONObject.put("height", m20401a.f14499b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m20413b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6812d.m20422a("Error with setting not visible reason", e2);
        }
    }

    /* renamed from: b */
    private static boolean m20414b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m20411a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (!m20420h(optJSONArray.optJSONObject(i2), optJSONArray2.optJSONObject(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m20415c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m20411a(optJSONArray, optJSONArray2)) {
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
    private static boolean m20416d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m20417e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m20418f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f14495b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m20419g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m20420h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m20418f(jSONObject, jSONObject2) && m20419g(jSONObject, jSONObject2) && m20417e(jSONObject, jSONObject2) && m20416d(jSONObject, jSONObject2) && m20415c(jSONObject, jSONObject2) && m20414b(jSONObject, jSONObject2);
    }
}
