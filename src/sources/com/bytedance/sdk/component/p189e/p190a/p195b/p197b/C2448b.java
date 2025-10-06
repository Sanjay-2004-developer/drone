package com.bytedance.sdk.component.p189e.p190a.p195b.p197b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2429f;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2430g;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import java.util.Iterator;
import java.util.List;

/* compiled from: OverSeasEventProviderImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.b.b.b */
/* loaded from: classes2.dex */
public class C2448b {

    /* renamed from: a */
    public static InterfaceC2477g f8398a;

    /* renamed from: a */
    public int m12950a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    /* renamed from: a */
    public int m12951a(Uri uri, String str, String[] strArr) {
        return 0;
    }

    /* renamed from: a */
    public Cursor m12952a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    /* renamed from: a */
    public Uri m12953a(Uri uri, ContentValues contentValues) {
        return null;
    }

    /* renamed from: c */
    public String m12955c() {
        return "ad_log_event";
    }

    /* renamed from: d */
    public void m12956d() {
    }

    /* renamed from: a */
    public static InterfaceC2477g m12943a(Context context) {
        try {
            C2457c.m13041a("getResolver");
            if (f8398a == null) {
                f8398a = C2480i.m13173g().m13201p().mo13133l();
            }
        } catch (Exception unused) {
        }
        return f8398a;
    }

    /* renamed from: a */
    public static void m12944a() {
        C2457c.m13041a("EventProviderImpl#start");
        if (C2480i.m13173g().m13192f() == null) {
            return;
        }
        try {
            InterfaceC2477g m12943a = m12943a(C2480i.m13173g().m13192f());
            if (m12943a != null) {
                Uri parse = Uri.parse(m12949e() + "adLogStart");
                C2457c.m13041a("EventProviderImpl#gettype");
                m12943a.mo13161a(parse);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m12948b() {
        if (C2480i.m13173g().m13192f() == null) {
            return;
        }
        try {
            InterfaceC2477g m12943a = m12943a(C2480i.m13173g().m13192f());
            if (m12943a != null) {
                m12943a.mo13161a(Uri.parse(m12949e() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m12945a(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null) {
            return;
        }
        try {
            C2457c.m13041a("dispatch event getResolver before");
            InterfaceC2477g m12943a = m12943a(C2480i.m13173g().m13192f());
            C2457c.m13041a("dispatch event getResolver end");
            if (m12943a != null) {
                Uri parse = Uri.parse(m12949e() + "adLogDispatch?event=" + C2429f.m12841a(interfaceC2459a.mo13085f()));
                C2457c.m13041a("dispatch event getType:");
                m12943a.mo13161a(parse);
                C2457c.m13041a("dispatch event getType end ");
            }
        } catch (Throwable th) {
            C2457c.m13047d("dispatch event Throwable:" + th.toString());
        }
    }

    /* renamed from: a */
    public static void m12947a(String str, List<String> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(C2429f.m12841a(it.next()));
                sb.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(C2429f.m12841a(sb.toString())) + "&replace=" + String.valueOf(z);
            InterfaceC2477g m12943a = m12943a(C2480i.m13173g().m13192f());
            if (m12943a != null) {
                m12943a.mo13161a(Uri.parse(m12949e() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m12946a(String str) {
        if (C2480i.m13173g().m13201p().mo13128g() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            InterfaceC2477g m12943a = m12943a(C2480i.m13173g().m13192f());
            if (m12943a != null) {
                m12943a.mo13161a(Uri.parse(m12949e() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private static String m12949e() {
        return C2430g.f8304b + "/ad_log_event/";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x003c, code lost:
    
        if (r0.equals("adLogStop") == false) goto L4;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m12954a(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r0 = "OverSeasEventProviderImpl#gettype()"
            com.bytedance.sdk.component.p189e.p190a.p199c.C2457c.m13041a(r0)
            java.lang.String r0 = r9.getPath()
            java.lang.String r1 = "/"
            java.lang.String[] r0 = r0.split(r1)
            r1 = 2
            r0 = r0[r1]
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = 0
            r4 = -1
            switch(r2) {
                case -482705237: goto L4a;
                case -171493183: goto L3f;
                case 964299715: goto L36;
                case 1025736635: goto L2b;
                case 1131732929: goto L20;
                default: goto L1e;
            }
        L1e:
            r1 = -1
            goto L54
        L20:
            java.lang.String r1 = "trackAdUrl"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            goto L1e
        L29:
            r1 = 4
            goto L54
        L2b:
            java.lang.String r1 = "adLogDispatch"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L34
            goto L1e
        L34:
            r1 = 3
            goto L54
        L36:
            java.lang.String r2 = "adLogStop"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L54
            goto L1e
        L3f:
            java.lang.String r1 = "adLogStart"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L48
            goto L1e
        L48:
            r1 = 1
            goto L54
        L4a:
            java.lang.String r1 = "trackAdFailed"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L53
            goto L1e
        L53:
            r1 = 0
        L54:
            java.lang.String r0 = "did"
            r2 = 0
            java.lang.String r4 = "EventProviderImpl"
            switch(r1) {
                case 0: goto Le5;
                case 1: goto Ld8;
                case 2: goto Lcb;
                case 3: goto Laa;
                case 4: goto L5e;
                default: goto L5c;
            }
        L5c:
            goto Lf0
        L5e:
            java.lang.String r1 = "dispatch FUN_TRACK_URL"
            com.bytedance.sdk.component.p189e.p190a.p199c.C2457c.m13042a(r4, r1)
            java.lang.String r0 = r9.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = "replace"
            java.lang.String r1 = r9.getQueryParameter(r1)     // Catch: java.lang.Throwable -> Lf0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> Lf0
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r4 = "track"
            java.lang.String r9 = r9.getQueryParameter(r4)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r9 = com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2429f.m12842b(r9)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r4 = ","
            java.lang.String[] r9 = r9.split(r4)     // Catch: java.lang.Throwable -> Lf0
            int r4 = r9.length     // Catch: java.lang.Throwable -> Lf0
            if (r4 <= 0) goto Lf0
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lf0
            r4.<init>()     // Catch: java.lang.Throwable -> Lf0
            int r5 = r9.length     // Catch: java.lang.Throwable -> Lf0
        L8e:
            if (r3 >= r5) goto La2
            r6 = r9[r3]     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r6 = com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2429f.m12842b(r6)     // Catch: java.lang.Throwable -> Lf0
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> Lf0
            if (r7 != 0) goto L9f
            r4.add(r6)     // Catch: java.lang.Throwable -> Lf0
        L9f:
            int r3 = r3 + 1
            goto L8e
        La2:
            com.bytedance.sdk.component.e.a.f.b r9 = com.bytedance.sdk.component.p189e.p190a.p204f.C2471a.m13137a()     // Catch: java.lang.Throwable -> Lf0
            r9.mo13139a(r0, r4, r1, r2)     // Catch: java.lang.Throwable -> Lf0
            goto Lf0
        Laa:
            java.lang.String r0 = "dispatch FUN_AD_EVENT_DISPATCH"
            com.bytedance.sdk.component.p189e.p190a.p199c.C2457c.m13042a(r4, r0)
            java.lang.String r0 = "event"
            java.lang.String r9 = r9.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto Lf0
            java.lang.String r9 = com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2429f.m12842b(r9)
            com.bytedance.sdk.component.e.a.d.a r9 = com.bytedance.sdk.component.p189e.p190a.p200d.p201a.C2460a.m13090c(r9)
            if (r9 == 0) goto Lf0
            com.bytedance.sdk.component.e.a.d r0 = com.bytedance.sdk.component.p189e.p190a.C2458d.f8464a
            r0.m13065a(r9)
            goto Lf0
        Lcb:
            java.lang.String r9 = "====ad event function will be stop===="
            com.bytedance.sdk.component.p189e.p190a.p199c.C2457c.m13042a(r4, r9)
            com.bytedance.sdk.component.e.a.i r9 = com.bytedance.sdk.component.p189e.p190a.C2480i.m13173g()
            r9.m13196k()
            goto Lf0
        Ld8:
            java.lang.String r9 = "EventProviderImpl====ad event function will be start===="
            com.bytedance.sdk.component.p189e.p190a.p199c.C2457c.m13041a(r9)
            com.bytedance.sdk.component.e.a.i r9 = com.bytedance.sdk.component.p189e.p190a.C2480i.m13173g()
            r9.m13194i()
            goto Lf0
        Le5:
            java.lang.String r9 = r9.getQueryParameter(r0)
            com.bytedance.sdk.component.e.a.f.b r0 = com.bytedance.sdk.component.p189e.p190a.p204f.C2471a.m13137a()
            r0.mo13138a(r9)
        Lf0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p189e.p190a.p195b.p197b.C2448b.m12954a(android.net.Uri):java.lang.String");
    }
}
