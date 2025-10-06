package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.entity.Header;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.p021a.C0847b;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.runtime.s */
/* loaded from: classes.dex */
public class C0875s {

    /* renamed from: a */
    private static C0875s f1509a;

    /* renamed from: b */
    private File f1510b;

    /* renamed from: c */
    private File f1511c;

    /* renamed from: d */
    private File f1512d;

    /* renamed from: e */
    private Context f1513e;

    /* renamed from: f */
    private a f1514f = null;

    /* renamed from: com.apm.insight.runtime.s$a */
    private static class a {

        /* renamed from: a */
        private long f1517a;

        /* renamed from: b */
        private long f1518b;

        /* renamed from: c */
        private File f1519c;

        /* renamed from: d */
        private JSONObject f1520d;

        private a(File file) {
            long parseLong;
            this.f1520d = null;
            this.f1519c = file;
            String[] split = file.getName().split("-|\\.");
            if (split.length >= 2) {
                this.f1517a = Long.parseLong(split[0]);
                parseLong = Long.parseLong(split[1]);
            } else {
                String name = file.getName();
                if (TextUtils.isEmpty(name) || name.length() < 13) {
                    return;
                }
                String substring = name.substring(0, 13);
                if (!TextUtils.isDigitsOnly(substring)) {
                    return;
                }
                parseLong = Long.parseLong(substring);
                this.f1517a = parseLong;
            }
            this.f1518b = parseLong;
        }

        /* renamed from: a */
        private String m2173a() {
            return this.f1517a + "-" + this.f1518b + ".ctx";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m2175a(long j2) {
            this.f1518b = j2;
            this.f1519c.renameTo(new File(this.f1519c.getParent(), m2173a()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public JSONObject m2178b() {
            if (this.f1520d == null) {
                try {
                    this.f1520d = new JSONObject(C0820i.m1688c(this.f1519c.getAbsolutePath()));
                } catch (Throwable unused) {
                }
                if (this.f1520d == null) {
                    this.f1520d = new JSONObject();
                }
            }
            return this.f1520d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m2179b(long j2) {
            long j3 = this.f1517a;
            if (j3 > j2 && j3 - j2 > 604800000) {
                return true;
            }
            long j4 = this.f1518b;
            if (j4 >= j2 || j2 - j4 <= 604800000) {
                return this.f1519c.lastModified() < j2 && j2 - this.f1519c.lastModified() > 604800000;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m2182c() {
            this.f1519c.delete();
        }
    }

    private C0875s(Context context) {
        File m1741c = C0826o.m1741c(context);
        if (!m1741c.exists() || (!m1741c.isDirectory() && m1741c.delete())) {
            m1741c.mkdirs();
            C0847b.m1963a();
        }
        this.f1510b = m1741c;
        this.f1511c = new File(m1741c, "did");
        this.f1512d = new File(m1741c, "device_uuid");
        this.f1513e = context;
    }

    /* renamed from: a */
    public static int m2156a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (Header.m1293c(jSONObject)) {
            return 2;
        }
        if (Header.m1293c(jSONObject2)) {
            return 0;
        }
        return (String.valueOf(jSONObject2.opt("update_version_code")).equals(String.valueOf(jSONObject.opt("update_version_code"))) && Header.m1294d(jSONObject)) ? 1 : 2;
    }

    /* renamed from: a */
    public static C0875s m2157a() {
        if (f1509a == null) {
            f1509a = new C0875s(C0790i.m1486g());
        }
        return f1509a;
    }

    /* renamed from: a */
    private void m2158a(long j2, long j3, JSONObject jSONObject, JSONArray jSONArray) {
        File file = new File(this.f1510b, "" + j2 + "-" + j3 + ".ctx");
        File file2 = new File(this.f1510b, "" + j2 + "-" + j3 + ".allData");
        try {
            C0820i.m1675a(file, jSONObject, false);
            C0820i.m1674a(file2, jSONArray, false);
            this.f1514f = new a(file);
        } catch (IOException e2) {
            C0761c.m1259a().m1267a("NPTH_CATCH", e2);
        }
    }

    /* renamed from: c */
    private a m2159c() {
        if (this.f1514f == null) {
            m2162d(".ctx");
        }
        return this.f1514f;
    }

    /* renamed from: c */
    private void m2160c(long j2) {
        try {
            ArrayList<a> m2162d = m2162d("");
            if (m2162d.size() <= 6) {
                return;
            }
            Iterator<a> it = m2162d.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.m2179b(j2)) {
                    next.m2182c();
                }
            }
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }

    /* renamed from: d */
    private File m2161d(long j2) {
        Iterator<a> it = m2162d(".ctx").iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (j2 >= next.f1517a && j2 <= next.f1518b) {
                return next.f1519c;
            }
        }
        return null;
    }

    /* renamed from: d */
    private ArrayList<a> m2162d(final String str) {
        File[] listFiles = this.f1510b.listFiles(new FilenameFilter() { // from class: com.apm.insight.runtime.s.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return str2.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str2).matches();
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (listFiles == null) {
            return arrayList;
        }
        C0828q.m1772a((Object) ("foundRuntimeContextFiles " + listFiles.length));
        a aVar = null;
        for (File file : listFiles) {
            try {
                a aVar2 = new a(file);
                arrayList.add(aVar2);
                if (this.f1514f == null) {
                    if (".ctx".equals(str)) {
                        if (aVar != null && aVar2.f1518b < aVar.f1518b) {
                        }
                        aVar = aVar2;
                    }
                }
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
        if (this.f1514f == null && aVar != null) {
            this.f1514f = aVar;
        }
        return arrayList;
    }

    /* renamed from: e */
    private File m2163e(long j2) {
        Iterator<a> it = m2162d(".allData").iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (j2 >= next.f1517a && j2 <= next.f1518b) {
                return next.f1519c;
            }
        }
        return null;
    }

    /* renamed from: f */
    private File m2164f(long j2) {
        Iterator<a> it = m2162d(".ctx").iterator();
        a aVar = null;
        while (it.hasNext()) {
            a next = it.next();
            if (aVar == null || Math.abs(aVar.f1518b - j2) > Math.abs(next.f1518b - j2)) {
                aVar = next;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f1519c;
    }

    /* renamed from: g */
    private File m2165g(long j2) {
        Iterator<a> it = m2162d(".allData").iterator();
        a aVar = null;
        while (it.hasNext()) {
            a next = it.next();
            if (aVar == null || Math.abs(aVar.f1518b - j2) > Math.abs(next.f1518b - j2)) {
                aVar = next;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f1519c;
    }

    /* renamed from: a */
    public String m2166a(String str) {
        try {
            return C0820i.m1688c(this.f1512d.getAbsolutePath());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    public JSONObject m2167a(long j2) {
        boolean z;
        String str;
        File m2161d = m2161d(j2);
        if (m2161d == null) {
            m2161d = m2164f(j2);
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = null;
        if (m2161d != null) {
            try {
                str = C0820i.m1688c(m2161d.getAbsolutePath());
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    th = th;
                    C0761c.m1259a().m1267a("NPTH_CATCH", new IOException("content :" + str, th));
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("unauthentic_version", 1);
                        } catch (JSONException e2) {
                            C0761c.m1259a().m1267a("NPTH_CATCH", e2);
                        }
                    }
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
                str = null;
            }
        }
        if (jSONObject != null && z) {
            jSONObject.put("unauthentic_version", 1);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m2168a(Map<String, Object> map, JSONArray jSONArray) {
        JSONObject m1303a = Header.m1285a(this.f1513e).m1303a(map);
        if (Header.m1293c(m1303a)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        a m2159c = m2159c();
        if (m2159c == null) {
            m2158a(currentTimeMillis, currentTimeMillis, m1303a, jSONArray);
            return;
        }
        int m2156a = m2156a(m2159c.m2178b(), m1303a);
        if (m2156a == 1) {
            m2158a(m2159c.f1517a, currentTimeMillis, m1303a, jSONArray);
            C0820i.m1680a(m2159c.f1519c);
        } else if (m2156a == 2) {
            m2158a(currentTimeMillis, currentTimeMillis, m1303a, jSONArray);
        } else if (m2156a == 3) {
            m2159c.m2175a(currentTimeMillis);
        }
        m2160c(currentTimeMillis);
    }

    /* renamed from: b */
    protected String m2169b() {
        try {
            return C0820i.m1688c(this.f1511c.getAbsolutePath());
        } catch (Throwable unused) {
            return "0";
        }
    }

    /* renamed from: b */
    public JSONArray m2170b(long j2) {
        String str;
        File m2163e = m2163e(j2);
        if (m2163e == null) {
            m2163e = m2165g(j2);
        }
        if (m2163e == null) {
            return null;
        }
        try {
            str = C0820i.m1688c(m2163e.getAbsolutePath());
            try {
                return new JSONArray(str);
            } catch (Throwable th) {
                th = th;
                C0761c.m1259a().m1267a("NPTH_CATCH", new IOException("content :" + str, th));
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    /* renamed from: b */
    protected void m2171b(String str) {
        try {
            C0820i.m1672a(this.f1511c, str, false);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m2172c(String str) {
        try {
            C0820i.m1672a(this.f1512d, str, false);
        } catch (Throwable unused) {
        }
    }
}
