package com.mbridge.msdk.mbsignalcommon.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: H5ReportManager.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    private static final String f14861c = "a";

    /* renamed from: d, reason: collision with root package name */
    private String f14864d = "handlerNativeResult";

    /* renamed from: a, reason: collision with root package name */
    int f14862a = 0;

    /* renamed from: b, reason: collision with root package name */
    int f14863b = 1;

    /* compiled from: H5ReportManager.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.a.a$a, reason: collision with other inner class name */
    private static final class C0277a {

        /* renamed from: a, reason: collision with root package name */
        private static a f14866a = new a();
    }

    public static a a() {
        return C0277a.f14866a;
    }

    public final void a(Object obj, String str, JSONArray jSONArray, int i2) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        JSONObject optJSONObject5;
        JSONObject optJSONObject6;
        JSONObject optJSONObject7;
        JSONObject optJSONObject8;
        JSONObject optJSONObject9;
        JSONObject optJSONObject10;
        JSONObject optJSONObject11;
        int i3;
        try {
        } catch (Throwable th) {
            aa.a(f14861c, th.getMessage());
            a(this.f14863b, "exception: " + th.getMessage(), obj);
        }
        if (jSONArray == null) {
            a(this.f14863b, "called reporter failed, params empty", obj);
            return;
        }
        int length = jSONArray.length();
        if (length == 0) {
            a(this.f14863b, "called reporter failed, params empty", obj);
            return;
        }
        if ("reportMessageR".equalsIgnoreCase(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            int i4 = 0;
            while (true) {
                i3 = length - 1;
                if (i4 >= i3) {
                    break;
                }
                JSONObject optJSONObject12 = jSONArray.optJSONObject(i4);
                if (optJSONObject12 != null) {
                    stringBuffer = stringBuffer.append(optJSONObject12.optString(a.h.W)).append(a.i.f11173b).append(optJSONObject12.opt("value")).append(a.i.f11174c);
                }
                i4++;
            }
            JSONObject optJSONObject13 = jSONArray.optJSONObject(i3);
            if (optJSONObject13 != null) {
                stringBuffer = stringBuffer.append(optJSONObject13.optString(a.h.W)).append(a.i.f11173b).append(optJSONObject13.opt("value"));
            }
            String stringBuffer2 = stringBuffer.toString();
            Context g2 = b.d().g();
            if (g2 != null && !TextUtils.isEmpty(stringBuffer2)) {
                try {
                    new com.mbridge.msdk.foundation.same.report.d.a(g2).post(0, d.a().f13865a, q.a(stringBuffer2, g2), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.mbsignalcommon.a.a.1
                        @Override // com.mbridge.msdk.foundation.same.report.d.b
                        public final void onSuccess(String str2) {
                            aa.d(a.f14861c, str2);
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.d.b
                        public final void onFailed(String str2) {
                            aa.d(a.f14861c, str2);
                        }
                    });
                } catch (Exception e2) {
                    aa.d(f14861c, e2.getMessage());
                }
            }
            a(this.f14862a, "called reporter success", obj);
            return;
        }
        if ("reportMessageD".equalsIgnoreCase(str)) {
            String str2 = "";
            String string = (length <= 0 || (optJSONObject11 = jSONArray.optJSONObject(0)) == null) ? "" : optJSONObject11.getString("value");
            int i5 = (length <= 1 || (optJSONObject10 = jSONArray.optJSONObject(1)) == null) ? -1 : optJSONObject10.getInt("value");
            int i6 = (length <= 2 || (optJSONObject9 = jSONArray.optJSONObject(2)) == null) ? -1 : optJSONObject9.getInt("value");
            int i7 = (length <= 3 || (optJSONObject8 = jSONArray.optJSONObject(3)) == null) ? -1 : optJSONObject8.getInt("value");
            int i8 = (length <= 4 || (optJSONObject7 = jSONArray.optJSONObject(4)) == null) ? -1 : optJSONObject7.getInt("value");
            String string2 = (length <= 5 || (optJSONObject6 = jSONArray.optJSONObject(5)) == null) ? "" : optJSONObject6.getString("value");
            String string3 = (length <= 6 || (optJSONObject5 = jSONArray.optJSONObject(6)) == null) ? "" : optJSONObject5.getString("value");
            int i9 = (length <= 7 || (optJSONObject4 = jSONArray.optJSONObject(7)) == null) ? -1 : optJSONObject4.getInt("value");
            String string4 = (length <= 8 || (optJSONObject3 = jSONArray.optJSONObject(8)) == null) ? "" : optJSONObject3.getString("value");
            int i10 = (length <= 9 || (optJSONObject2 = jSONArray.optJSONObject(9)) == null) ? -1 : optJSONObject2.getInt("value");
            if (length > 10 && (optJSONObject = jSONArray.optJSONObject(10)) != null) {
                str2 = optJSONObject.getString("value");
            }
            String str3 = str2;
            try {
                Context g3 = b.d().g();
                if (g3 != null) {
                    com.mbridge.msdk.foundation.db.q.a(h.a(g3)).a(new n(string, i5, i6, i7, i8, string2, string3, i9, string4, i10, str3));
                }
            } catch (Throwable th2) {
                aa.a(f14861c, th2.getMessage());
            }
        }
        a(this.f14862a, "called reporter success", obj);
        return;
        aa.a(f14861c, th.getMessage());
        a(this.f14863b, "exception: " + th.getMessage(), obj);
    }

    private void a(int i2, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put("message", str);
            g.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            aa.a(f14861c, e2.getMessage());
        } catch (Throwable th) {
            aa.a(f14861c, th.getMessage());
        }
    }
}
