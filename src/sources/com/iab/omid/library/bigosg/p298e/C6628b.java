package com.iab.omid.library.bigosg.p298e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.bigosg.p296c.C6619c;
import com.iab.omid.library.bigosg.p301h.C6644b;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.e.b */
/* loaded from: classes3.dex */
public final class C6628b {

    /* renamed from: b */
    private static WindowManager f13981b;

    /* renamed from: c */
    private static String[] f13982c = {"x", "y", "width", "height"};

    /* renamed from: a */
    static float f13980a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.bigosg.e.b$a */
    static class a {

        /* renamed from: a */
        final float f13983a;

        /* renamed from: b */
        final float f13984b;

        a(float f2, float f3) {
            this.f13983a = f2;
            this.f13984b = f3;
        }
    }

    /* renamed from: a */
    public static JSONObject m19508a(int i2, int i3, int i4, int i5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i2 / f13980a);
            jSONObject.put("y", i3 / f13980a);
            jSONObject.put("width", i4 / f13980a);
            jSONObject.put("height", i5 / f13980a);
        } catch (JSONException e2) {
            C6629c.m19519a("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m19509a(Context context) {
        if (context != null) {
            f13980a = context.getResources().getDisplayMetrics().density;
            f13981b = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: a */
    public static void m19510a(JSONObject jSONObject) {
        float f2;
        float f3;
        if (f13981b != null) {
            f13981b.getDefaultDisplay().getRealSize(new Point(0, 0));
            f2 = r0.x / f13980a;
            f3 = r0.y / f13980a;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        a aVar = new a(f2, f3);
        try {
            jSONObject.put("width", aVar.f13983a);
            jSONObject.put("height", aVar.f13984b);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    public static void m19511a(JSONObject jSONObject, C6644b.a aVar) {
        C6619c c6619c = aVar.f14029a;
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.f14030b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c6619c.f13961b);
            jSONObject.put("friendlyObstructionPurpose", c6619c.f13962c);
            jSONObject.put("friendlyObstructionReason", c6619c.f13963d);
        } catch (JSONException e2) {
            C6629c.m19519a("Error with setting friendly obstruction", e2);
        }
    }

    /* renamed from: a */
    public static void m19512a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e2) {
            C6629c.m19519a("Error with setting ad session id", e2);
        }
    }

    /* renamed from: a */
    public static void m19513a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e2) {
            C6629c.m19519a("JSONException during JSONObject.put for name [" + str + C7198a.i.f17669e, e2);
        }
    }

    /* renamed from: a */
    public static void m19514a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                jSONObject.put("childViews", optJSONArray);
            }
            optJSONArray.put(jSONObject2);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    private static boolean m19515a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* renamed from: b */
    public static void m19516b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e2) {
            C6629c.m19519a("Error with setting not visible reason", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m19517b(org.json.JSONObject r10, org.json.JSONObject r11) {
        /*
            r0 = 1
            if (r10 != 0) goto L6
            if (r11 != 0) goto L6
            return r0
        L6:
            r1 = 0
            if (r10 == 0) goto La0
            if (r11 != 0) goto Ld
            goto La0
        Ld:
            java.lang.String[] r2 = com.iab.omid.library.bigosg.p298e.C6628b.f13982c
            int r3 = r2.length
            r4 = 0
        L11:
            if (r4 >= r3) goto L26
            r5 = r2[r4]
            double r6 = r10.optDouble(r5)
            double r8 = r11.optDouble(r5)
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 == 0) goto L23
            r2 = 0
            goto L27
        L23:
            int r4 = r4 + 1
            goto L11
        L26:
            r2 = 1
        L27:
            if (r2 == 0) goto La0
            java.lang.String r2 = "adSessionId"
            java.lang.String r3 = ""
            java.lang.String r4 = r10.optString(r2, r3)
            java.lang.String r2 = r11.optString(r2, r3)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto La0
            java.lang.String r2 = "isFriendlyObstructionFor"
            org.json.JSONArray r4 = r10.optJSONArray(r2)
            org.json.JSONArray r2 = r11.optJSONArray(r2)
            if (r4 != 0) goto L49
            if (r2 == 0) goto L6a
        L49:
            boolean r5 = m19515a(r4, r2)
            if (r5 != 0) goto L51
        L4f:
            r2 = 0
            goto L6b
        L51:
            r5 = 0
        L52:
            int r6 = r4.length()
            if (r5 >= r6) goto L6a
            java.lang.String r6 = r4.optString(r5, r3)
            java.lang.String r7 = r2.optString(r5, r3)
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L67
            goto L4f
        L67:
            int r5 = r5 + 1
            goto L52
        L6a:
            r2 = 1
        L6b:
            if (r2 == 0) goto La0
            java.lang.String r2 = "childViews"
            org.json.JSONArray r10 = r10.optJSONArray(r2)
            org.json.JSONArray r11 = r11.optJSONArray(r2)
            if (r10 != 0) goto L7b
            if (r11 == 0) goto L9c
        L7b:
            boolean r2 = m19515a(r10, r11)
            if (r2 != 0) goto L83
        L81:
            r10 = 0
            goto L9d
        L83:
            r2 = 0
        L84:
            int r3 = r10.length()
            if (r2 >= r3) goto L9c
            org.json.JSONObject r3 = r10.optJSONObject(r2)
            org.json.JSONObject r4 = r11.optJSONObject(r2)
            boolean r3 = m19517b(r3, r4)
            if (r3 != 0) goto L99
            goto L81
        L99:
            int r2 = r2 + 1
            goto L84
        L9c:
            r10 = 1
        L9d:
            if (r10 == 0) goto La0
            return r0
        La0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iab.omid.library.bigosg.p298e.C6628b.m19517b(org.json.JSONObject, org.json.JSONObject):boolean");
    }
}
