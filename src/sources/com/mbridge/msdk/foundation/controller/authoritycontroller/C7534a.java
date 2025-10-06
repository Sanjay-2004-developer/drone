package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.SharedPreferencesOnSharedPreferenceChangeListenerC7537d;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SDKAuthorityController.java */
/* renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.a */
/* loaded from: classes3.dex */
public class C7534a {

    /* renamed from: b */
    private static volatile C7534a f20166b = null;

    /* renamed from: e */
    private static boolean f20167e = true;

    /* renamed from: f */
    private static boolean f20168f = true;

    /* renamed from: h */
    private SharedPreferencesOnSharedPreferenceChangeListenerC7537d f20173h;

    /* renamed from: a */
    public ArrayList<String> f20169a = new ArrayList<>();

    /* renamed from: d */
    private int f20171d = 3;

    /* renamed from: g */
    private String f20172g = "";

    /* renamed from: c */
    private AuthorityInfoBean f20170c = new AuthorityInfoBean();

    private C7534a() {
        try {
            if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_GENERAL_DATA).equals("")) {
                this.f20170c.m25185b(1);
            }
            if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_DEVICE_ID).equals("")) {
                this.f20170c.m25186c(1);
            }
            if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_SERIAL_ID).equals("")) {
                this.f20170c.m25187d(1);
            }
            if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_OTHER).equals("")) {
                this.f20170c.m25188e(1);
            }
            this.f20169a.add(MBridgeConstans.AUTHORITY_GENERAL_DATA);
            this.f20169a.add(MBridgeConstans.AUTHORITY_DEVICE_ID);
            this.f20169a.add(MBridgeConstans.AUTHORITY_SERIAL_ID);
            this.f20169a.add(MBridgeConstans.AUTHORITY_OTHER);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static C7534a m25189a() {
        if (f20166b == null) {
            synchronized (C7534a.class) {
                if (f20166b == null) {
                    f20166b = new C7534a();
                }
            }
        }
        return f20166b;
    }

    /* renamed from: a */
    public final void m25204a(String str, int i2) {
        if (this.f20170c != null) {
            if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                this.f20170c.m25185b(i2);
                return;
            }
            if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                this.f20170c.m25186c(i2);
                return;
            }
            if (str.equals(MBridgeConstans.AUTHORITY_ALL_INFO)) {
                this.f20170c.m25184a(i2);
            } else if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
                this.f20170c.m25187d(i2);
            } else if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
                this.f20170c.m25188e(i2);
            }
        }
    }

    /* renamed from: b */
    public final AuthorityInfoBean m25206b() {
        AuthorityInfoBean authorityInfoBean = this.f20170c;
        return authorityInfoBean != null ? authorityInfoBean : new AuthorityInfoBean().m25184a(1);
    }

    /* renamed from: b */
    private int m25194b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String m25072b = C7525a.m25066a().m25072b(str);
                if (TextUtils.isEmpty(m25072b)) {
                    return 0;
                }
                return Integer.parseInt(m25072b);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("SDKAuthorityController", e2.getMessage());
        }
        return 0;
    }

    /* renamed from: c */
    private int m25196c(String str) {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return m24393b.m24248H();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return m24393b.m24249I();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
            return m24393b.m24247G();
        }
        return -1;
    }

    /* renamed from: a */
    public final boolean m25205a(String str) {
        boolean z;
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
            z = true;
        } else {
            z = false;
        }
        int m24250J = m24393b.m24250J();
        boolean z2 = m24250J != 0 ? m24250J == 1 && m25196c(str) == 1 : m25194b(str) == 1 && m25196c(str) == 1;
        if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
            z2 = m25194b(str) == 1;
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) && m25189a().f20171d == 2) {
            return (m24393b.m24273aB() || z || m25194b(str) != 1) ? false : true;
        }
        return z2;
    }

    /* renamed from: c */
    public final String m25208c() {
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < this.f20169a.size(); i2++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("keyname", String.valueOf(this.f20169a.get(i2)));
                jSONObject.put("client_status", m25194b(this.f20169a.get(i2)));
                jSONObject.put("server_status", m25196c(this.f20169a.get(i2)));
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: a */
    public final void m25202a(int i2) {
        if (this.f20170c != null) {
            m25197c(i2);
        }
    }

    /* renamed from: a */
    public final void m25203a(final Context context, final OnCompletionListener onCompletionListener) {
        if (onCompletionListener != null) {
            C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.authoritycontroller.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C7534a.this.m25190a(context);
                    onCompletionListener.onCompletion();
                }
            });
        } else {
            m25190a(context);
        }
    }

    /* renamed from: d */
    public final boolean m25209d() {
        int i2 = this.f20171d;
        return i2 == 1 || i2 == 3;
    }

    /* renamed from: b */
    public final void m25207b(int i2) {
        C7525a.m25066a().m25068a(MBridgeConstans.AUTHORITY_DNT, i2);
    }

    /* renamed from: e */
    public final int m25210e() {
        return C7525a.m25066a().m25071b(MBridgeConstans.AUTHORITY_COPPA, 0);
    }

    /* renamed from: f */
    public final int m25211f() {
        return this.f20171d;
    }

    /* renamed from: c */
    private void m25197c(int i2) {
        this.f20171d = i2 != 1 ? 2 : 1;
    }

    /* renamed from: g */
    public static boolean m25199g() {
        return f20167e;
    }

    /* renamed from: a */
    public static void m25193a(boolean z) {
        f20167e = z;
    }

    /* renamed from: h */
    public static boolean m25200h() {
        return f20168f;
    }

    /* renamed from: b */
    public static void m25195b(boolean z) {
        f20168f = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25190a(Context context) {
        try {
            if (this.f20173h == null) {
                SharedPreferencesOnSharedPreferenceChangeListenerC7537d sharedPreferencesOnSharedPreferenceChangeListenerC7537d = new SharedPreferencesOnSharedPreferenceChangeListenerC7537d(context);
                this.f20173h = sharedPreferencesOnSharedPreferenceChangeListenerC7537d;
                sharedPreferencesOnSharedPreferenceChangeListenerC7537d.m25260a(new SharedPreferencesOnSharedPreferenceChangeListenerC7537d.a() { // from class: com.mbridge.msdk.foundation.controller.authoritycontroller.a.2
                    @Override // com.mbridge.msdk.foundation.controller.SharedPreferencesOnSharedPreferenceChangeListenerC7537d.a
                    /* renamed from: a */
                    public final void mo25213a() {
                        C7534a.this.m25201j();
                    }
                });
            }
            m25201j();
        } catch (Throwable th) {
            C7712aa.m26198d("SDKAuthorityController", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m25201j() {
        boolean m25261b = this.f20173h.m25261b();
        m25198d(this.f20173h.m25259a());
        m25197c(m25261b ? 1 : 2);
        this.f20170c.m25186c(m25261b ? 1 : 0);
    }

    /* renamed from: d */
    private void m25198d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f20172g = str;
    }

    /* renamed from: i */
    public final String m25212i() {
        return this.f20172g;
    }
}
