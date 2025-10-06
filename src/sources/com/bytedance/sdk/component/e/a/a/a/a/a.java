package com.bytedance.sdk.component.e.a.a.a.a;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AdEventRepoImpl.java */
/* loaded from: classes2.dex */
public class a extends c {

    /* renamed from: a, reason: collision with root package name */
    protected List<String> f3629a;

    /* renamed from: c, reason: collision with root package name */
    private final Context f3630c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3631d;

    public byte c() {
        return (byte) 2;
    }

    public byte d() {
        return (byte) 0;
    }

    public a(Context context, com.bytedance.sdk.component.e.a.d.b.a aVar) {
        super(context);
        this.f3629a = new ArrayList();
        this.f3630c = context;
        this.f3631d = aVar;
        if (aVar == null) {
            this.f3631d = com.bytedance.sdk.component.e.a.d.b.a.c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (r0 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r0 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.e()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            java.lang.String r3 = r10.b()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.e.a.a.a.c.a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            if (r0 == 0) goto L22
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
        L22:
            if (r0 == 0) goto L32
        L24:
            r0.close()     // Catch: java.lang.Exception -> L32
            goto L32
        L28:
            r1 = move-exception
            if (r0 == 0) goto L2e
            r0.close()     // Catch: java.lang.Exception -> L2e
        L2e:
            throw r1
        L2f:
            if (r0 == 0) goto L32
            goto L24
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.e.a.a.a.a.a.a():int");
    }

    @Override // com.bytedance.sdk.component.e.a.a.a.a.c
    public String b() {
        com.bytedance.sdk.component.e.a.a.e d2 = i.g().d();
        if (d2 != null) {
            return d2.b();
        }
        return null;
    }

    public List<com.bytedance.sdk.component.e.a.d.a> a(int i2, String str) {
        String str2;
        Cursor a2;
        long a3 = com.bytedance.sdk.component.e.a.b.a.a(i2, e());
        com.bytedance.sdk.component.e.a.c.c.c("" + b() + " query db max :" + a3 + " limit:" + i2);
        if (a3 <= 0) {
            a3 = 1;
        } else if (a3 > 100) {
            a3 = 100;
        }
        String str3 = str + " DESC limit " + a3;
        ArrayList arrayList = new ArrayList();
        this.f3629a.clear();
        if (com.bytedance.sdk.component.e.a.c.a.d() && d() == 3) {
            str2 = "id";
            a2 = com.bytedance.sdk.component.e.a.a.a.c.a(e(), b(), new String[]{"id", "value", "encrypt", "channel"}, null, null, null, null, str3);
        } else {
            str2 = "id";
            a2 = com.bytedance.sdk.component.e.a.a.a.c.a(e(), b(), new String[]{str2, "value", "encrypt"}, null, null, null, null, str3);
        }
        Cursor cursor = a2;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.e.a.f p2 = i.g().p();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str2));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i3 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i4 = (com.bytedance.sdk.component.e.a.c.a.d() && d() == 3) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i3 == 1) {
                            string2 = p2.a(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            com.bytedance.sdk.component.e.a.c.c.a("log_show_query : value is null");
                            this.f3629a.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.e.a.d.a.a aVar = new com.bytedance.sdk.component.e.a.d.a.a(string, jSONObject);
                            aVar.a(d());
                            aVar.b(c());
                            if (com.bytedance.sdk.component.e.a.c.a.d() && d() == 3) {
                                try {
                                    aVar.a(i4);
                                } catch (Throwable th) {
                                    th = th;
                                    com.bytedance.sdk.component.e.a.c.c.d(th.getMessage());
                                }
                            }
                            com.bytedance.sdk.component.e.a.c.a.a(jSONObject, aVar);
                            arrayList.add(aVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (cursor != null) {
                    try {
                        cursor.close();
                        if (!this.f3629a.isEmpty()) {
                            a(this.f3629a);
                            this.f3629a.clear();
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th3) {
                if (cursor != null) {
                    try {
                        cursor.close();
                        if (!this.f3629a.isEmpty()) {
                            a(this.f3629a);
                            this.f3629a.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
                throw th3;
            }
        }
        com.bytedance.sdk.component.e.a.c.c.c("" + b() + " query db actually size :" + arrayList.size());
        return arrayList;
    }

    public List<com.bytedance.sdk.component.e.a.d.a> a(String str) {
        com.bytedance.sdk.component.e.a.d.b.a aVar = this.f3631d;
        if (aVar == null) {
            return new ArrayList();
        }
        return a(aVar.b(), str);
    }

    protected void a(List<String> list) {
        com.bytedance.sdk.component.e.a.c.c.a("PADLT", b() + " adevent repo delete: " + list.size());
        com.bytedance.sdk.component.e.a.a.a.c.a(e(), "DELETE FROM " + b() + " WHERE " + a("id", list, 1000, true));
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.Y(), list.size());
        c(list);
    }

    public void b(List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.e.a.d.a aVar : list) {
            linkedList.add(aVar.c());
            com.bytedance.sdk.component.e.a.c.a.j(aVar);
        }
        com.bytedance.sdk.component.e.a.c.c.a("PADLT", b() + " adevent repo delete: " + linkedList.size());
        com.bytedance.sdk.component.e.a.a.a.c.a(e(), "DELETE FROM " + b() + " WHERE " + a("id", linkedList, 1000, true));
        c(linkedList);
    }

    public boolean a(int i2) {
        if (this.f3631d == null) {
            return false;
        }
        int a2 = a();
        int a3 = this.f3631d.a();
        com.bytedance.sdk.component.e.a.c.c.c("" + b() + " check dbCount:" + a2 + " MaxCacheCount:" + a3 + " message:" + i2);
        return (com.bytedance.sdk.component.e.a.c.a.c() && (i2 == 1 || i2 == 2)) ? a2 >= 1 : a2 >= a3;
    }

    public static String b(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    private static String a(String str, List<?> list, int i2, boolean z) {
        int i3;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int min = Math.min(i2, 1000);
        int size = list.size();
        if (size % min == 0) {
            i3 = size / min;
        } else {
            i3 = (size / min) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * min;
            String a2 = a(TextUtils.join("','", list.subList(i5, Math.min(i5 + min, size))), "");
            if (i4 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(a2);
            sb.append("')");
        }
        return a(sb.toString(), str + str2 + "('')");
    }

    private static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
