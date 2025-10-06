package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.controller.d;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.OnCompletionListener;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SDKAuthorityController.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f13348b = null;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f13349e = true;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f13350f = true;

    /* renamed from: h, reason: collision with root package name */
    private d f13355h;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList<String> f13351a = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    private int f13353d = 3;

    /* renamed from: g, reason: collision with root package name */
    private String f13354g = "";

    /* renamed from: c, reason: collision with root package name */
    private AuthorityInfoBean f13352c = new AuthorityInfoBean();

    private a() {
        try {
            if (com.mbridge.msdk.foundation.a.a.a.a().b(MBridgeConstans.AUTHORITY_GENERAL_DATA).equals("")) {
                this.f13352c.b(1);
            }
            if (com.mbridge.msdk.foundation.a.a.a.a().b(MBridgeConstans.AUTHORITY_DEVICE_ID).equals("")) {
                this.f13352c.c(1);
            }
            if (com.mbridge.msdk.foundation.a.a.a.a().b(MBridgeConstans.AUTHORITY_SERIAL_ID).equals("")) {
                this.f13352c.d(1);
            }
            if (com.mbridge.msdk.foundation.a.a.a.a().b(MBridgeConstans.AUTHORITY_OTHER).equals("")) {
                this.f13352c.e(1);
            }
            this.f13351a.add(MBridgeConstans.AUTHORITY_GENERAL_DATA);
            this.f13351a.add(MBridgeConstans.AUTHORITY_DEVICE_ID);
            this.f13351a.add(MBridgeConstans.AUTHORITY_SERIAL_ID);
            this.f13351a.add(MBridgeConstans.AUTHORITY_OTHER);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static a a() {
        if (f13348b == null) {
            synchronized (a.class) {
                if (f13348b == null) {
                    f13348b = new a();
                }
            }
        }
        return f13348b;
    }

    public final void a(String str, int i2) {
        if (this.f13352c != null) {
            if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                this.f13352c.b(i2);
                return;
            }
            if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                this.f13352c.c(i2);
                return;
            }
            if (str.equals(MBridgeConstans.AUTHORITY_ALL_INFO)) {
                this.f13352c.a(i2);
            } else if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
                this.f13352c.d(i2);
            } else if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
                this.f13352c.e(i2);
            }
        }
    }

    public final AuthorityInfoBean b() {
        AuthorityInfoBean authorityInfoBean = this.f13352c;
        return authorityInfoBean != null ? authorityInfoBean : new AuthorityInfoBean().a(1);
    }

    private int b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String b2 = com.mbridge.msdk.foundation.a.a.a.a().b(str);
                if (TextUtils.isEmpty(b2)) {
                    return 0;
                }
                return Integer.parseInt(b2);
            }
        } catch (Exception e2) {
            aa.d("SDKAuthorityController", e2.getMessage());
        }
        return 0;
    }

    private int c(String str) {
        e b2 = f.a().b(b.d().h());
        if (b2 == null) {
            b2 = f.a().b();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return b2.H();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return b2.I();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
            return b2.G();
        }
        return -1;
    }

    public final boolean a(String str) {
        boolean z;
        e b2 = f.a().b(b.d().h());
        if (b2 == null) {
            b2 = f.a().b();
            z = true;
        } else {
            z = false;
        }
        int J = b2.J();
        boolean z2 = J != 0 ? J == 1 && c(str) == 1 : b(str) == 1 && c(str) == 1;
        if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
            z2 = b(str) == 1;
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) && a().f13353d == 2) {
            return (b2.aB() || z || b(str) != 1) ? false : true;
        }
        return z2;
    }

    public final String c() {
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < this.f13351a.size(); i2++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("keyname", String.valueOf(this.f13351a.get(i2)));
                jSONObject.put("client_status", b(this.f13351a.get(i2)));
                jSONObject.put("server_status", c(this.f13351a.get(i2)));
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public final void a(int i2) {
        if (this.f13352c != null) {
            c(i2);
        }
    }

    public final void a(final Context context, final OnCompletionListener onCompletionListener) {
        if (onCompletionListener != null) {
            com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.authoritycontroller.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.a(context);
                    onCompletionListener.onCompletion();
                }
            });
        } else {
            a(context);
        }
    }

    public final boolean d() {
        int i2 = this.f13353d;
        return i2 == 1 || i2 == 3;
    }

    public final void b(int i2) {
        com.mbridge.msdk.foundation.a.a.a.a().a(MBridgeConstans.AUTHORITY_DNT, i2);
    }

    public final int e() {
        return com.mbridge.msdk.foundation.a.a.a.a().b(MBridgeConstans.AUTHORITY_COPPA, 0);
    }

    public final int f() {
        return this.f13353d;
    }

    private void c(int i2) {
        this.f13353d = i2 != 1 ? 2 : 1;
    }

    public static boolean g() {
        return f13349e;
    }

    public static void a(boolean z) {
        f13349e = z;
    }

    public static boolean h() {
        return f13350f;
    }

    public static void b(boolean z) {
        f13350f = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        try {
            if (this.f13355h == null) {
                d dVar = new d(context);
                this.f13355h = dVar;
                dVar.a(new d.a() { // from class: com.mbridge.msdk.foundation.controller.authoritycontroller.a.2
                    @Override // com.mbridge.msdk.foundation.controller.d.a
                    public final void a() {
                        a.this.j();
                    }
                });
            }
            j();
        } catch (Throwable th) {
            aa.d("SDKAuthorityController", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        boolean b2 = this.f13355h.b();
        d(this.f13355h.a());
        c(b2 ? 1 : 2);
        this.f13352c.c(b2 ? 1 : 0);
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f13354g = str;
    }

    public final String i() {
        return this.f13354g;
    }
}
