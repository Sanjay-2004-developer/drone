package com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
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

/* compiled from: StatsLogEventRepoImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.a.g */
/* loaded from: classes2.dex */
public class C2424g extends AbstractC2420c {

    /* renamed from: a */
    protected List<String> f8293a;

    /* renamed from: c */
    private C2463a f8294c;

    /* renamed from: a */
    public byte mo12805a() {
        return (byte) 1;
    }

    /* renamed from: c */
    public byte mo12806c() {
        return (byte) 2;
    }

    public C2424g(Context context, C2463a c2463a) {
        super(context);
        this.f8293a = new ArrayList();
        this.f8294c = c2463a;
        if (c2463a == null) {
            this.f8294c = C2463a.m13099c();
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.AbstractC2420c
    /* renamed from: b */
    public String mo12794b() {
        return C2480i.m13173g().m13189d().mo12838d();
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
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m12816d() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.m12803e()     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = r10.mo12794b()     // Catch: java.lang.Throwable -> L28
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L28
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2426c.m12827a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L28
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2424g.m12816d():int");
    }

    /* renamed from: a */
    public List<InterfaceC2459a> m12811a(int i2, String str) {
        long m12865a = C2444a.m12865a(i2, m12803e());
        if (m12865a <= 0) {
            m12865a = 1;
        } else if (m12865a > 100) {
            m12865a = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.f8293a.clear();
        Cursor m12827a = C2426c.m12827a(m12803e(), mo12794b(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + m12865a);
        if (m12827a != null) {
            while (m12827a.moveToNext()) {
                try {
                    try {
                        String string = m12827a.getString(m12827a.getColumnIndex("id"));
                        String string2 = m12827a.getString(m12827a.getColumnIndex("value"));
                        if (m12827a.getInt(m12827a.getColumnIndex("encrypt")) == 1) {
                            string2 = C2480i.m13173g().m13201p().mo13117a(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.f8293a.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            C2460a c2460a = new C2460a(string, new JSONObject(string2));
                            c2460a.mo13078b(mo12806c());
                            c2460a.mo13072a(mo12805a());
                            arrayList.add(c2460a);
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    if (m12827a != null) {
                        try {
                            m12827a.close();
                            if (!this.f8293a.isEmpty()) {
                                m12812a(this.f8293a);
                                this.f8293a.clear();
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
            if (m12827a != null) {
                try {
                    m12827a.close();
                    if (!this.f8293a.isEmpty()) {
                        m12812a(this.f8293a);
                        this.f8293a.clear();
                    }
                } catch (Exception unused3) {
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    protected void m12812a(List<String> list) {
        C2457c.m13042a("PADLT", mo12794b() + " stats repo delete: " + list.size());
        C2426c.m12828a(m12803e(), "DELETE FROM " + mo12794b() + " WHERE " + m12809a("id", list, 1000, true));
        C2456b.m13040a(C2453d.f8438d.m12897Y(), list.size());
        m12801c(list);
    }

    /* renamed from: b */
    public List<InterfaceC2459a> m12814b(String str) {
        C2463a c2463a = this.f8294c;
        if (c2463a == null) {
            return new ArrayList();
        }
        return m12811a(c2463a.m13103b(), str);
    }

    /* renamed from: b */
    public void m12815b(List<InterfaceC2459a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (InterfaceC2459a interfaceC2459a : list) {
            linkedList.add(interfaceC2459a.mo13081c());
            C2455a.m13038j(interfaceC2459a);
        }
        C2457c.m13042a("PADLT", mo12794b() + " stats repo delete: " + linkedList.size());
        C2426c.m12828a(m12803e(), "DELETE FROM " + mo12794b() + " WHERE " + m12809a("id", linkedList, 1000, true));
        m12801c(linkedList);
    }

    /* renamed from: a */
    public boolean m12813a(int i2) {
        return this.f8294c != null && m12816d() >= this.f8294c.m13102a();
    }

    /* renamed from: c */
    public static String m12810c(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* renamed from: a */
    private static String m12809a(String str, List<?> list, int i2, boolean z) {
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
            String m12808a = m12808a(TextUtils.join("','", list.subList(i5, Math.min(i5 + min, size))), "");
            if (i4 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(m12808a);
            sb.append("')");
        }
        return m12808a(sb.toString(), str + str2 + "('')");
    }

    /* renamed from: a */
    private static String m12808a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
