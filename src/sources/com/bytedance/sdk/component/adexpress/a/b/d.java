package com.bytedance.sdk.component.adexpress.a.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: TmplDbHelper.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static int f2397a = 20;

    /* renamed from: b, reason: collision with root package name */
    private static volatile d f2398b;

    /* renamed from: d, reason: collision with root package name */
    private final Object f2400d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private LruCache<String, com.bytedance.sdk.component.adexpress.a.c.b> f2401e = new LruCache<String, com.bytedance.sdk.component.adexpress.a.c.b>(f2397a) { // from class: com.bytedance.sdk.component.adexpress.a.b.d.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.a.c.b bVar) {
            return 1;
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private Set<String> f2399c = Collections.synchronizedSet(new HashSet());

    public static String c() {
        return "CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)";
    }

    public static void a(int i2) {
        f2397a = i2;
    }

    public static d a() {
        if (f2398b == null) {
            synchronized (d.class) {
                if (f2398b == null) {
                    f2398b = new d();
                }
            }
        }
        return f2398b;
    }

    private d() {
    }

    com.bytedance.sdk.component.adexpress.a.c.b a(String str) {
        com.bytedance.sdk.component.adexpress.a.c.b bVar;
        com.bytedance.sdk.component.adexpress.a.c.b a2;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.a.a.a.a().b() == null) {
            return null;
        }
        synchronized (this.f2400d) {
            bVar = this.f2401e.get(String.valueOf(str));
        }
        if (bVar != null) {
            return bVar;
        }
        Cursor a3 = com.bytedance.sdk.component.adexpress.a.a.a.a().b().a("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (a3 != null) {
            try {
                if (a3.moveToFirst()) {
                    do {
                        String string = a3.getString(a3.getColumnIndex("rit"));
                        String string2 = a3.getString(a3.getColumnIndex("id"));
                        String string3 = a3.getString(a3.getColumnIndex("md5"));
                        String string4 = a3.getString(a3.getColumnIndex("url"));
                        String string5 = a3.getString(a3.getColumnIndex("data"));
                        a2 = new com.bytedance.sdk.component.adexpress.a.c.b().a(string).b(string2).c(string3).d(string4).e(string5).f(a3.getString(a3.getColumnIndex("version"))).a(Long.valueOf(a3.getLong(a3.getColumnIndex("update_time"))));
                        synchronized (this.f2400d) {
                            this.f2401e.put(string2, a2);
                        }
                        this.f2399c.add(string2);
                    } while (a3.moveToNext());
                    return a2;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    Set<String> b(String str) {
        if (!TextUtils.isEmpty(str) && com.bytedance.sdk.component.adexpress.a.a.a.a().b() != null) {
            HashSet hashSet = new HashSet();
            Cursor a2 = com.bytedance.sdk.component.adexpress.a.a.a.a().b().a("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            try {
                if (a2 != null) {
                    try {
                        if (a2.moveToFirst()) {
                            do {
                                hashSet.add(a2.getString(a2.getColumnIndex("id")));
                            } while (a2.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e2) {
                        Log.e("TmplDbHelper", "", e2);
                    }
                }
            } finally {
                a2.close();
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if (r1 == null) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.util.List<com.bytedance.sdk.component.adexpress.a.c.b> b() {
        /*
            r10 = this;
            com.bytedance.sdk.component.adexpress.a.a.a r0 = com.bytedance.sdk.component.adexpress.a.a.a.a()
            com.bytedance.sdk.component.adexpress.a.a.b r0 = r0.b()
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.bytedance.sdk.component.adexpress.a.a.a r1 = com.bytedance.sdk.component.adexpress.a.a.a.a()
            com.bytedance.sdk.component.adexpress.a.a.b r2 = r1.b()
            java.lang.String r3 = "template_diff_new"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r2.a(r3, r4, r5, r6, r7, r8, r9)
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
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r9.a(r2)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.b(r3)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.c(r4)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.d(r5)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.e(r6)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.f(r7)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.sdk.component.adexpress.a.c.b r2 = r2.a(r8)     // Catch: java.lang.Throwable -> Lbe
            r0.add(r2)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r2 = r10.f2400d     // Catch: java.lang.Throwable -> Lbe
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Lbe
            android.util.LruCache<java.lang.String, com.bytedance.sdk.component.adexpress.a.c.b> r4 = r10.f2401e     // Catch: java.lang.Throwable -> Lb5
            int r5 = r0.size()     // Catch: java.lang.Throwable -> Lb5
            int r5 = r5 + (-1)
            java.lang.Object r5 = r0.get(r5)     // Catch: java.lang.Throwable -> Lb5
            r4.put(r3, r5)     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb5
            java.util.Set<java.lang.String> r2 = r10.f2399c     // Catch: java.lang.Throwable -> Lbe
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
            com.bytedance.sdk.component.utils.l.c(r3, r4, r2)     // Catch: java.lang.Throwable -> Lc9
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.a.b.d.b():java.util.List");
    }

    void a(com.bytedance.sdk.component.adexpress.a.c.b bVar) {
        if (bVar == null || com.bytedance.sdk.component.adexpress.a.a.a.a().b() == null || TextUtils.isEmpty(bVar.b())) {
            return;
        }
        Cursor a2 = com.bytedance.sdk.component.adexpress.a.a.a.a().b().a("template_diff_new", null, "id=?", new String[]{bVar.b()}, null, null, null);
        boolean z = a2 != null && a2.getCount() > 0;
        if (a2 != null) {
            try {
                a2.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", bVar.a());
        contentValues.put("id", bVar.b());
        contentValues.put("md5", bVar.c());
        contentValues.put("url", bVar.d());
        contentValues.put("data", bVar.e());
        contentValues.put("version", bVar.f());
        contentValues.put("update_time", bVar.g());
        if (z) {
            com.bytedance.sdk.component.adexpress.a.a.a.a().b().a("template_diff_new", contentValues, "id=?", new String[]{bVar.b()});
        } else {
            com.bytedance.sdk.component.adexpress.a.a.a.a().b().a("template_diff_new", contentValues);
        }
        synchronized (this.f2400d) {
            this.f2401e.put(bVar.b(), bVar);
        }
        this.f2399c.add(bVar.b());
    }

    void a(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.a.a.a.a().b() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                c(strArr[i2]);
                com.bytedance.sdk.component.adexpress.a.a.a.a().b().a("template_diff_new", "id=?", new String[]{strArr[i2]});
            }
        }
    }

    private void c(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.a.c.b> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.f2401e) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.f2400d) {
            this.f2401e.remove(str);
        }
    }
}
