package com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2426c;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2444a;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2455a;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2456b;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p201a.C2460a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AdEventRepoImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.a.a */
/* loaded from: classes2.dex */
public class C2418a extends AbstractC2420c {

    /* renamed from: a */
    protected List<String> f8285a;

    /* renamed from: c */
    private final Context f8286c;

    /* renamed from: d */
    private C2463a f8287d;

    /* renamed from: c */
    public byte mo12796c() {
        return (byte) 2;
    }

    /* renamed from: d */
    public byte mo12797d() {
        return (byte) 0;
    }

    public C2418a(Context context, C2463a c2463a) {
        super(context);
        this.f8285a = new ArrayList();
        this.f8286c = context;
        this.f8287d = c2463a;
        if (c2463a == null) {
            this.f8287d = C2463a.m13099c();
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m12789a() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.m12803e()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            java.lang.String r3 = r10.mo12794b()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2426c.m12827a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2418a.m12789a():int");
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.AbstractC2420c
    /* renamed from: b */
    public String mo12794b() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        if (m13189d != null) {
            return m13189d.mo12836b();
        }
        return null;
    }

    /* renamed from: a */
    public List<InterfaceC2459a> m12790a(int i2, String str) {
        String str2;
        Cursor m12827a;
        long m12865a = C2444a.m12865a(i2, m12803e());
        C2457c.m13045c("" + mo12794b() + " query db max :" + m12865a + " limit:" + i2);
        if (m12865a <= 0) {
            m12865a = 1;
        } else if (m12865a > 100) {
            m12865a = 100;
        }
        String str3 = str + " DESC limit " + m12865a;
        ArrayList arrayList = new ArrayList();
        this.f8285a.clear();
        if (C2455a.m13030d() && mo12797d() == 3) {
            str2 = "id";
            m12827a = C2426c.m12827a(m12803e(), mo12794b(), new String[]{"id", "value", "encrypt", "channel"}, null, null, null, null, str3);
        } else {
            str2 = "id";
            m12827a = C2426c.m12827a(m12803e(), mo12794b(), new String[]{str2, "value", "encrypt"}, null, null, null, null, str3);
        }
        Cursor cursor = m12827a;
        if (cursor != null) {
            try {
                InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str2));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i3 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i4 = (C2455a.m13030d() && mo12797d() == 3) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i3 == 1) {
                            string2 = m13201p.mo13117a(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            C2457c.m13041a("log_show_query : value is null");
                            this.f8285a.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            C2460a c2460a = new C2460a(string, jSONObject);
                            c2460a.mo13072a(mo12797d());
                            c2460a.mo13078b(mo12796c());
                            if (C2455a.m13030d() && mo12797d() == 3) {
                                try {
                                    c2460a.mo13073a(i4);
                                } catch (Throwable th) {
                                    th = th;
                                    C2457c.m13047d(th.getMessage());
                                }
                            }
                            C2455a.m13019a(jSONObject, c2460a);
                            arrayList.add(c2460a);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (cursor != null) {
                    try {
                        cursor.close();
                        if (!this.f8285a.isEmpty()) {
                            m12792a(this.f8285a);
                            this.f8285a.clear();
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th3) {
                if (cursor != null) {
                    try {
                        cursor.close();
                        if (!this.f8285a.isEmpty()) {
                            m12792a(this.f8285a);
                            this.f8285a.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
                throw th3;
            }
        }
        C2457c.m13045c("" + mo12794b() + " query db actually size :" + arrayList.size());
        return arrayList;
    }

    /* renamed from: a */
    public List<InterfaceC2459a> m12791a(String str) {
        C2463a c2463a = this.f8287d;
        if (c2463a == null) {
            return new ArrayList();
        }
        return m12790a(c2463a.m13103b(), str);
    }

    /* renamed from: a */
    protected void m12792a(List<String> list) {
        C2457c.m13042a("PADLT", mo12794b() + " adevent repo delete: " + list.size());
        C2426c.m12828a(m12803e(), "DELETE FROM " + mo12794b() + " WHERE " + m12787a("id", list, 1000, true));
        C2456b.m13040a(C2453d.f8438d.m12897Y(), list.size());
        m12801c(list);
    }

    /* renamed from: b */
    public void m12795b(List<InterfaceC2459a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (InterfaceC2459a interfaceC2459a : list) {
            linkedList.add(interfaceC2459a.mo13081c());
            C2455a.m13038j(interfaceC2459a);
        }
        C2457c.m13042a("PADLT", mo12794b() + " adevent repo delete: " + linkedList.size());
        C2426c.m12828a(m12803e(), "DELETE FROM " + mo12794b() + " WHERE " + m12787a("id", linkedList, 1000, true));
        m12801c(linkedList);
    }

    /* renamed from: a */
    public boolean m12793a(int i2) {
        if (this.f8287d == null) {
            return false;
        }
        int m12789a = m12789a();
        int m13102a = this.f8287d.m13102a();
        C2457c.m13045c("" + mo12794b() + " check dbCount:" + m12789a + " MaxCacheCount:" + m13102a + " message:" + i2);
        return (C2455a.m13027c() && (i2 == 1 || i2 == 2)) ? m12789a >= 1 : m12789a >= m13102a;
    }

    /* renamed from: b */
    public static String m12788b(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* renamed from: a */
    private static String m12787a(String str, List<?> list, int i2, boolean z) {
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
            String m12786a = m12786a(TextUtils.join("','", list.subList(i5, Math.min(i5 + min, size))), "");
            if (i4 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(m12786a);
            sb.append("')");
        }
        return m12786a(sb.toString(), str + str2 + "('')");
    }

    /* renamed from: a */
    private static String m12786a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
