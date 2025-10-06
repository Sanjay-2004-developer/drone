package com.bytedance.sdk.component.adexpress.p160a.p162b;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2146b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: TmplDbHelper.java */
/* renamed from: com.bytedance.sdk.component.adexpress.a.b.d */
/* loaded from: classes2.dex */
public class C2142d {

    /* renamed from: a */
    public static int f6931a = 20;

    /* renamed from: b */
    private static volatile C2142d f6932b;

    /* renamed from: d */
    private final Object f6934d = new Object();

    /* renamed from: e */
    private LruCache<String, C2146b> f6935e = new LruCache<String, C2146b>(f6931a) { // from class: com.bytedance.sdk.component.adexpress.a.b.d.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, C2146b c2146b) {
            return 1;
        }
    };

    /* renamed from: c */
    private Set<String> f6933c = Collections.synchronizedSet(new HashSet());

    /* renamed from: c */
    public static String m11273c() {
        return "CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)";
    }

    /* renamed from: a */
    public static void m11272a(int i2) {
        f6931a = i2;
    }

    /* renamed from: a */
    public static C2142d m11271a() {
        if (f6932b == null) {
            synchronized (C2142d.class) {
                if (f6932b == null) {
                    f6932b = new C2142d();
                }
            }
        }
        return f6932b;
    }

    private C2142d() {
    }

    /* renamed from: a */
    C2146b m11275a(String str) {
        C2146b c2146b;
        C2146b m11326a;
        if (TextUtils.isEmpty(str) || C2135a.m11206a().m11211b() == null) {
            return null;
        }
        synchronized (this.f6934d) {
            c2146b = this.f6935e.get(String.valueOf(str));
        }
        if (c2146b != null) {
            return c2146b;
        }
        Cursor mo11217a = C2135a.m11206a().m11211b().mo11217a("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (mo11217a != null) {
            try {
                if (mo11217a.moveToFirst()) {
                    do {
                        String string = mo11217a.getString(mo11217a.getColumnIndex("rit"));
                        String string2 = mo11217a.getString(mo11217a.getColumnIndex("id"));
                        String string3 = mo11217a.getString(mo11217a.getColumnIndex("md5"));
                        String string4 = mo11217a.getString(mo11217a.getColumnIndex("url"));
                        String string5 = mo11217a.getString(mo11217a.getColumnIndex("data"));
                        m11326a = new C2146b().m11327a(string).m11329b(string2).m11331c(string3).m11333d(string4).m11335e(string5).m11337f(mo11217a.getString(mo11217a.getColumnIndex("version"))).m11326a(Long.valueOf(mo11217a.getLong(mo11217a.getColumnIndex("update_time"))));
                        synchronized (this.f6934d) {
                            this.f6935e.put(string2, m11326a);
                        }
                        this.f6933c.add(string2);
                    } while (mo11217a.moveToNext());
                    return m11326a;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    Set<String> m11279b(String str) {
        if (!TextUtils.isEmpty(str) && C2135a.m11206a().m11211b() != null) {
            HashSet hashSet = new HashSet();
            Cursor mo11217a = C2135a.m11206a().m11211b().mo11217a("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            try {
                if (mo11217a != null) {
                    try {
                        if (mo11217a.moveToFirst()) {
                            do {
                                hashSet.add(mo11217a.getString(mo11217a.getColumnIndex("id")));
                            } while (mo11217a.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e2) {
                        Log.e("TmplDbHelper", "", e2);
                    }
                }
            } finally {
                mo11217a.close();
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if (r1 == null) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.util.List<com.bytedance.sdk.component.adexpress.p160a.p163c.C2146b> m11278b() {
        /*
            r10 = this;
            com.bytedance.sdk.component.adexpress.a.a.a r0 = com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a.m11206a()
            com.bytedance.sdk.component.adexpress.a.a.b r0 = r0.m11211b()
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.bytedance.sdk.component.adexpress.a.a.a r1 = com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a.m11206a()
            com.bytedance.sdk.component.adexpress.a.a.b r2 = r1.m11211b()
            java.lang.String r3 = "template_diff_new"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r2.mo11217a(r3, r4, r5, r6, r7, r8, r9)
            if (r1 == 0) goto Ld0
        L27:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> Lbe
            if (r2 == 0) goto Lb8
            java.lang.String r2 = "rit"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r3 = "id"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = "md5"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r5 = "url"
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r5 = r1.getString(r5)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r6 = "data"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r6 = r1.getString(r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r7 = "version"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r7 = r1.getString(r7)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r8 = "update_time"
            int r8 = r1.getColumnIndex(r8)     // Catch: java.lang.Throwable -> Lbe
            long r8 = r1.getLong(r8)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r9 = new com.bytedance.sdk.component.adexpress.a.c.b     // Catch: java.lang.Throwable -> Lbe
            r9.<init>()     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r9.m11327a(r2)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.m11329b(r3)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.m11331c(r4)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.m11333d(r5)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.m11335e(r6)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.m11337f(r7)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.m11326a(r8)     // Catch: java.lang.Throwable -> Lbe
            r0.add(r2)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r2 = r10.f6934d     // Catch: java.lang.Throwable -> Lbe
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Lbe
            android.util.LruCache<java.lang.String, com.bytedance.sdk.component.adexpress.a.c.b> r4 = r10.f6935e     // Catch: java.lang.Throwable -> Lb5
            int r5 = r0.size()     // Catch: java.lang.Throwable -> Lb5
            int r5 = r5 + (-1)
            java.lang.Object r5 = r0.get(r5)     // Catch: java.lang.Throwable -> Lb5
            r4.put(r3, r5)     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb5
            java.util.Set<java.lang.String> r2 = r10.f6933c     // Catch: java.lang.Throwable -> Lbe
            r2.add(r3)     // Catch: java.lang.Throwable -> Lbe
            goto L27
        Lb5:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb5
            throw r3     // Catch: java.lang.Throwable -> Lbe
        Lb8:
            if (r1 == 0) goto Ld0
        Lba:
            r1.close()
            goto Ld0
        Lbe:
            r2 = move-exception
            java.lang.String r3 = "TmplDbHelper"
            java.lang.String r4 = "getTemplate error"
            com.bytedance.sdk.component.utils.C2528l.m13483c(r3, r4, r2)     // Catch: java.lang.Throwable -> Lc9
            if (r1 == 0) goto Ld0
            goto Lba
        Lc9:
            r0 = move-exception
            if (r1 == 0) goto Lcf
            r1.close()
        Lcf:
            throw r0
        Ld0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.p160a.p162b.C2142d.m11278b():java.util.List");
    }

    /* renamed from: a */
    void m11276a(C2146b c2146b) {
        if (c2146b == null || C2135a.m11206a().m11211b() == null || TextUtils.isEmpty(c2146b.m11330b())) {
            return;
        }
        Cursor mo11217a = C2135a.m11206a().m11211b().mo11217a("template_diff_new", null, "id=?", new String[]{c2146b.m11330b()}, null, null, null);
        boolean z = mo11217a != null && mo11217a.getCount() > 0;
        if (mo11217a != null) {
            try {
                mo11217a.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", c2146b.m11328a());
        contentValues.put("id", c2146b.m11330b());
        contentValues.put("md5", c2146b.m11332c());
        contentValues.put("url", c2146b.m11334d());
        contentValues.put("data", c2146b.m11336e());
        contentValues.put("version", c2146b.m11338f());
        contentValues.put("update_time", c2146b.m11339g());
        if (z) {
            C2135a.m11206a().m11211b().mo11215a("template_diff_new", contentValues, "id=?", new String[]{c2146b.m11330b()});
        } else {
            C2135a.m11206a().m11211b().mo11218a("template_diff_new", contentValues);
        }
        synchronized (this.f6934d) {
            this.f6935e.put(c2146b.m11330b(), c2146b);
        }
        this.f6933c.add(c2146b.m11330b());
    }

    /* renamed from: a */
    void m11277a(Set<String> set) {
        if (set == null || set.isEmpty() || C2135a.m11206a().m11211b() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                m11274c(strArr[i2]);
                C2135a.m11206a().m11211b().mo11216a("template_diff_new", "id=?", new String[]{strArr[i2]});
            }
        }
    }

    /* renamed from: c */
    private void m11274c(String str) {
        LruCache<String, C2146b> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.f6935e) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.f6934d) {
            this.f6935e.remove(str);
        }
    }
}
