package com.bytedance.sdk.component.e.a.b.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.a.f;
import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.component.e.a.g;
import com.bytedance.sdk.component.e.a.i;
import java.util.Iterator;
import java.util.List;

/* compiled from: OverSeasEventProviderImpl.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static g f3702a;

    public int a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public int a(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri a(Uri uri, ContentValues contentValues) {
        return null;
    }

    public String c() {
        return "ad_log_event";
    }

    public void d() {
    }

    public static g a(Context context) {
        try {
            c.a("getResolver");
            if (f3702a == null) {
                f3702a = i.g().p().l();
            }
        } catch (Exception unused) {
        }
        return f3702a;
    }

    public static void a() {
        c.a("EventProviderImpl#start");
        if (i.g().f() == null) {
            return;
        }
        try {
            g a2 = a(i.g().f());
            if (a2 != null) {
                Uri parse = Uri.parse(e() + "adLogStart");
                c.a("EventProviderImpl#gettype");
                a2.a(parse);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b() {
        if (i.g().f() == null) {
            return;
        }
        try {
            g a2 = a(i.g().f());
            if (a2 != null) {
                a2.a(Uri.parse(e() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(com.bytedance.sdk.component.e.a.d.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            c.a("dispatch event getResolver before");
            g a2 = a(i.g().f());
            c.a("dispatch event getResolver end");
            if (a2 != null) {
                Uri parse = Uri.parse(e() + "adLogDispatch?event=" + f.a(aVar.f()));
                c.a("dispatch event getType:");
                a2.a(parse);
                c.a("dispatch event getType end ");
            }
        } catch (Throwable th) {
            c.d("dispatch event Throwable:" + th.toString());
        }
    }

    public static void a(String str, List<String> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(f.a(it.next()));
                sb.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(f.a(sb.toString())) + "&replace=" + String.valueOf(z);
            g a2 = a(i.g().f());
            if (a2 != null) {
                a2.a(Uri.parse(e() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        if (i.g().p().g() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            g a2 = a(i.g().f());
            if (a2 != null) {
                a2.a(Uri.parse(e() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    private static String e() {
        return com.bytedance.sdk.component.e.a.a.a.g.f3648b + "/ad_log_event/";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x003c, code lost:
    
        if (r0.equals("adLogStop") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r0 = "OverSeasEventProviderImpl#gettype()"
            com.bytedance.sdk.component.e.a.c.c.a(r0)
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
            com.bytedance.sdk.component.e.a.c.c.a(r4, r1)
            java.lang.String r0 = r9.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = "replace"
            java.lang.String r1 = r9.getQueryParameter(r1)     // Catch: java.lang.Throwable -> Lf0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> Lf0
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r4 = "track"
            java.lang.String r9 = r9.getQueryParameter(r4)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r9 = com.bytedance.sdk.component.e.a.a.a.f.b(r9)     // Catch: java.lang.Throwable -> Lf0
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
            java.lang.String r6 = com.bytedance.sdk.component.e.a.a.a.f.b(r6)     // Catch: java.lang.Throwable -> Lf0
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> Lf0
            if (r7 != 0) goto L9f
            r4.add(r6)     // Catch: java.lang.Throwable -> Lf0
        L9f:
            int r3 = r3 + 1
            goto L8e
        La2:
            com.bytedance.sdk.component.e.a.f.b r9 = com.bytedance.sdk.component.e.a.f.a.a()     // Catch: java.lang.Throwable -> Lf0
            r9.a(r0, r4, r1, r2)     // Catch: java.lang.Throwable -> Lf0
            goto Lf0
        Laa:
            java.lang.String r0 = "dispatch FUN_AD_EVENT_DISPATCH"
            com.bytedance.sdk.component.e.a.c.c.a(r4, r0)
            java.lang.String r0 = "event"
            java.lang.String r9 = r9.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto Lf0
            java.lang.String r9 = com.bytedance.sdk.component.e.a.a.a.f.b(r9)
            com.bytedance.sdk.component.e.a.d.a r9 = com.bytedance.sdk.component.e.a.d.a.a.c(r9)
            if (r9 == 0) goto Lf0
            com.bytedance.sdk.component.e.a.d r0 = com.bytedance.sdk.component.e.a.d.f3766a
            r0.a(r9)
            goto Lf0
        Lcb:
            java.lang.String r9 = "====ad event function will be stop===="
            com.bytedance.sdk.component.e.a.c.c.a(r4, r9)
            com.bytedance.sdk.component.e.a.i r9 = com.bytedance.sdk.component.e.a.i.g()
            r9.k()
            goto Lf0
        Ld8:
            java.lang.String r9 = "EventProviderImpl====ad event function will be start===="
            com.bytedance.sdk.component.e.a.c.c.a(r9)
            com.bytedance.sdk.component.e.a.i r9 = com.bytedance.sdk.component.e.a.i.g()
            r9.i()
            goto Lf0
        Le5:
            java.lang.String r9 = r9.getQueryParameter(r0)
            com.bytedance.sdk.component.e.a.f.b r0 = com.bytedance.sdk.component.e.a.f.a.a()
            r0.a(r9)
        Lf0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.e.a.b.b.b.a(android.net.Uri):java.lang.String");
    }
}
