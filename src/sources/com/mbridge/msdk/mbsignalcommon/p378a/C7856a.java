package com.mbridge.msdk.mbsignalcommon.p378a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: H5ReportManager.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.a.a */
/* loaded from: classes3.dex */
public class C7856a {

    /* renamed from: c */
    private static final String f21847c = "a";

    /* renamed from: d */
    private String f21850d = "handlerNativeResult";

    /* renamed from: a */
    int f21848a = 0;

    /* renamed from: b */
    int f21849b = 1;

    /* compiled from: H5ReportManager.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.a.a$a */
    private static final class a {

        /* renamed from: a */
        private static C7856a f21852a = new C7856a();
    }

    /* renamed from: a */
    public static C7856a m27005a() {
        return a.f21852a;
    }

    /* renamed from: a */
    public final void m27008a(Object obj, String str, JSONArray jSONArray, int i2) {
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
            C7712aa.m26192a(f21847c, th.getMessage());
            m27006a(this.f21849b, "exception: " + th.getMessage(), obj);
        }
        if (jSONArray == null) {
            m27006a(this.f21849b, "called reporter failed, params empty", obj);
            return;
        }
        int length = jSONArray.length();
        if (length == 0) {
            m27006a(this.f21849b, "called reporter failed, params empty", obj);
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
                    stringBuffer = stringBuffer.append(optJSONObject12.optString(C7198a.h.f17580W)).append(C7198a.i.f17663b).append(optJSONObject12.opt("value")).append(C7198a.i.f17665c);
                }
                i4++;
            }
            JSONObject optJSONObject13 = jSONArray.optJSONObject(i3);
            if (optJSONObject13 != null) {
                stringBuffer = stringBuffer.append(optJSONObject13.optString(C7198a.h.f17580W)).append(C7198a.i.f17663b).append(optJSONObject13.opt("value"));
            }
            String stringBuffer2 = stringBuffer.toString();
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g != null && !TextUtils.isEmpty(stringBuffer2)) {
                try {
                    new C7687a(m25238g).post(0, C7658d.m25828a().f20754a, C7701q.m26125a(stringBuffer2, m25238g), new AbstractC7688b() { // from class: com.mbridge.msdk.mbsignalcommon.a.a.1
                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onSuccess(String str2) {
                            C7712aa.m26198d(C7856a.f21847c, str2);
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onFailed(String str2) {
                            C7712aa.m26198d(C7856a.f21847c, str2);
                        }
                    });
                } catch (Exception e2) {
                    C7712aa.m26198d(f21847c, e2.getMessage());
                }
            }
            m27006a(this.f21848a, "called reporter success", obj);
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
                Context m25238g2 = C7535b.m25216d().m25238g();
                if (m25238g2 != null) {
                    C7555q.m25390a(C7546h.m25341a(m25238g2)).m25392a(new C7601n(string, i5, i6, i7, i8, string2, string3, i9, string4, i10, str3));
                }
            } catch (Throwable th2) {
                C7712aa.m26192a(f21847c, th2.getMessage());
            }
        }
        m27006a(this.f21848a, "called reporter success", obj);
        return;
        C7712aa.m26192a(f21847c, th.getMessage());
        m27006a(this.f21849b, "exception: " + th.getMessage(), obj);
    }

    /* renamed from: a */
    private void m27006a(int i2, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put("message", str);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            C7712aa.m26192a(f21847c, e2.getMessage());
        } catch (Throwable th) {
            C7712aa.m26192a(f21847c, th.getMessage());
        }
    }
}
