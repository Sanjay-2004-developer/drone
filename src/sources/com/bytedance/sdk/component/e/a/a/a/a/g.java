package com.bytedance.sdk.component.e.a.a.a.a;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: StatsLogEventRepoImpl.java */
/* loaded from: classes2.dex */
public class g extends c {

    /* renamed from: a, reason: collision with root package name */
    protected List<String> f3637a;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3638c;

    public byte a() {
        return (byte) 1;
    }

    public byte c() {
        return (byte) 2;
    }

    public g(Context context, com.bytedance.sdk.component.e.a.d.b.a aVar) {
        super(context);
        this.f3637a = new ArrayList();
        this.f3638c = aVar;
        if (aVar == null) {
            this.f3638c = com.bytedance.sdk.component.e.a.d.b.a.c();
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.a.a.c
    public String b() {
        return i.g().d().d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r0 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int d() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.e()     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = r10.b()     // Catch: java.lang.Throwable -> L28
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L28
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.e.a.a.a.c.a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L22
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L28
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L28
        L22:
            if (r0 == 0) goto L2b
        L24:
            r0.close()     // Catch: java.lang.Exception -> L2b
            goto L2b
        L28:
            if (r0 == 0) goto L2b
            goto L24
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.e.a.a.a.a.g.d():int");
    }

    public List<com.bytedance.sdk.component.e.a.d.a> a(int i2, String str) {
        long a2 = com.bytedance.sdk.component.e.a.b.a.a(i2, e());
        if (a2 <= 0) {
            a2 = 1;
        } else if (a2 > 100) {
            a2 = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.f3637a.clear();
        Cursor a3 = com.bytedance.sdk.component.e.a.a.a.c.a(e(), b(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + a2);
        if (a3 != null) {
            while (a3.moveToNext()) {
                try {
                    try {
                        String string = a3.getString(a3.getColumnIndex("id"));
                        String string2 = a3.getString(a3.getColumnIndex("value"));
                        if (a3.getInt(a3.getColumnIndex("encrypt")) == 1) {
                            string2 = i.g().p().a(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.f3637a.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.e.a.d.a.a aVar = new com.bytedance.sdk.component.e.a.d.a.a(string, new JSONObject(string2));
                            aVar.b(c());
                            aVar.a(a());
                            arrayList.add(aVar);
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    if (a3 != null) {
                        try {
                            a3.close();
                            if (!this.f3637a.isEmpty()) {
                                a(this.f3637a);
                                this.f3637a.clear();
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
            if (a3 != null) {
                try {
                    a3.close();
                    if (!this.f3637a.isEmpty()) {
                        a(this.f3637a);
                        this.f3637a.clear();
                    }
                } catch (Exception unused3) {
                }
            }
        }
        return arrayList;
    }

    protected void a(List<String> list) {
        com.bytedance.sdk.component.e.a.c.c.a("PADLT", b() + " stats repo delete: " + list.size());
        com.bytedance.sdk.component.e.a.a.a.c.a(e(), "DELETE FROM " + b() + " WHERE " + a("id", list, 1000, true));
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.Y(), list.size());
        c(list);
    }

    public List<com.bytedance.sdk.component.e.a.d.a> b(String str) {
        com.bytedance.sdk.component.e.a.d.b.a aVar = this.f3638c;
        if (aVar == null) {
            return new ArrayList();
        }
        return a(aVar.b(), str);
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
        com.bytedance.sdk.component.e.a.c.c.a("PADLT", b() + " stats repo delete: " + linkedList.size());
        com.bytedance.sdk.component.e.a.a.a.c.a(e(), "DELETE FROM " + b() + " WHERE " + a("id", linkedList, 1000, true));
        c(linkedList);
    }

    public boolean a(int i2) {
        return this.f3638c != null && d() >= this.f3638c.a();
    }

    public static String c(String str) {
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
