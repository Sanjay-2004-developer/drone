package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.entity.Header;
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

/* loaded from: classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static s f1337a;

    /* renamed from: b, reason: collision with root package name */
    private File f1338b;

    /* renamed from: c, reason: collision with root package name */
    private File f1339c;

    /* renamed from: d, reason: collision with root package name */
    private File f1340d;

    /* renamed from: e, reason: collision with root package name */
    private Context f1341e;

    /* renamed from: f, reason: collision with root package name */
    private a f1342f = null;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private long f1345a;

        /* renamed from: b, reason: collision with root package name */
        private long f1346b;

        /* renamed from: c, reason: collision with root package name */
        private File f1347c;

        /* renamed from: d, reason: collision with root package name */
        private JSONObject f1348d;

        private a(File file) {
            long parseLong;
            this.f1348d = null;
            this.f1347c = file;
            String[] split = file.getName().split("-|\\.");
            if (split.length >= 2) {
                this.f1345a = Long.parseLong(split[0]);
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
                this.f1345a = parseLong;
            }
            this.f1346b = parseLong;
        }

        private String a() {
            return this.f1345a + "-" + this.f1346b + ".ctx";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j2) {
            this.f1346b = j2;
            this.f1347c.renameTo(new File(this.f1347c.getParent(), a()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject b() {
            if (this.f1348d == null) {
                try {
                    this.f1348d = new JSONObject(com.apm.insight.l.i.c(this.f1347c.getAbsolutePath()));
                } catch (Throwable unused) {
                }
                if (this.f1348d == null) {
                    this.f1348d = new JSONObject();
                }
            }
            return this.f1348d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(long j2) {
            long j3 = this.f1345a;
            if (j3 > j2 && j3 - j2 > 604800000) {
                return true;
            }
            long j4 = this.f1346b;
            if (j4 >= j2 || j2 - j4 <= 604800000) {
                return this.f1347c.lastModified() < j2 && j2 - this.f1347c.lastModified() > 604800000;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            this.f1347c.delete();
        }
    }

    private s(Context context) {
        File c2 = com.apm.insight.l.o.c(context);
        if (!c2.exists() || (!c2.isDirectory() && c2.delete())) {
            c2.mkdirs();
            com.apm.insight.runtime.a.b.a();
        }
        this.f1338b = c2;
        this.f1339c = new File(c2, "did");
        this.f1340d = new File(c2, "device_uuid");
        this.f1341e = context;
    }

    public static int a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (Header.c(jSONObject)) {
            return 2;
        }
        if (Header.c(jSONObject2)) {
            return 0;
        }
        return (String.valueOf(jSONObject2.opt("update_version_code")).equals(String.valueOf(jSONObject.opt("update_version_code"))) && Header.d(jSONObject)) ? 1 : 2;
    }

    public static s a() {
        if (f1337a == null) {
            f1337a = new s(com.apm.insight.i.g());
        }
        return f1337a;
    }

    private void a(long j2, long j3, JSONObject jSONObject, JSONArray jSONArray) {
        File file = new File(this.f1338b, "" + j2 + "-" + j3 + ".ctx");
        File file2 = new File(this.f1338b, "" + j2 + "-" + j3 + ".allData");
        try {
            com.apm.insight.l.i.a(file, jSONObject, false);
            com.apm.insight.l.i.a(file2, jSONArray, false);
            this.f1342f = new a(file);
        } catch (IOException e2) {
            com.apm.insight.c.a().a("NPTH_CATCH", e2);
        }
    }

    private a c() {
        if (this.f1342f == null) {
            d(".ctx");
        }
        return this.f1342f;
    }

    private void c(long j2) {
        try {
            ArrayList<a> d2 = d("");
            if (d2.size() <= 6) {
                return;
            }
            Iterator<a> it = d2.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.b(j2)) {
                    next.c();
                }
            }
        } catch (Throwable th) {
            com.apm.insight.c.a().a("NPTH_CATCH", th);
        }
    }

    private File d(long j2) {
        Iterator<a> it = d(".ctx").iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (j2 >= next.f1345a && j2 <= next.f1346b) {
                return next.f1347c;
            }
        }
        return null;
    }

    private ArrayList<a> d(final String str) {
        File[] listFiles = this.f1338b.listFiles(new FilenameFilter() { // from class: com.apm.insight.runtime.s.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return str2.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str2).matches();
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (listFiles == null) {
            return arrayList;
        }
        com.apm.insight.l.q.a((Object) ("foundRuntimeContextFiles " + listFiles.length));
        a aVar = null;
        for (File file : listFiles) {
            try {
                a aVar2 = new a(file);
                arrayList.add(aVar2);
                if (this.f1342f == null) {
                    if (".ctx".equals(str)) {
                        if (aVar != null && aVar2.f1346b < aVar.f1346b) {
                        }
                        aVar = aVar2;
                    }
                }
            } catch (Throwable th) {
                com.apm.insight.c.a().a("NPTH_CATCH", th);
            }
        }
        if (this.f1342f == null && aVar != null) {
            this.f1342f = aVar;
        }
        return arrayList;
    }

    private File e(long j2) {
        Iterator<a> it = d(".allData").iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (j2 >= next.f1345a && j2 <= next.f1346b) {
                return next.f1347c;
            }
        }
        return null;
    }

    private File f(long j2) {
        Iterator<a> it = d(".ctx").iterator();
        a aVar = null;
        while (it.hasNext()) {
            a next = it.next();
            if (aVar == null || Math.abs(aVar.f1346b - j2) > Math.abs(next.f1346b - j2)) {
                aVar = next;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f1347c;
    }

    private File g(long j2) {
        Iterator<a> it = d(".allData").iterator();
        a aVar = null;
        while (it.hasNext()) {
            a next = it.next();
            if (aVar == null || Math.abs(aVar.f1346b - j2) > Math.abs(next.f1346b - j2)) {
                aVar = next;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f1347c;
    }

    public String a(String str) {
        try {
            return com.apm.insight.l.i.c(this.f1340d.getAbsolutePath());
        } catch (Throwable unused) {
            return str;
        }
    }

    public JSONObject a(long j2) {
        boolean z;
        String str;
        File d2 = d(j2);
        if (d2 == null) {
            d2 = f(j2);
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = null;
        if (d2 != null) {
            try {
                str = com.apm.insight.l.i.c(d2.getAbsolutePath());
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    th = th;
                    com.apm.insight.c.a().a("NPTH_CATCH", new IOException("content :" + str, th));
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("unauthentic_version", 1);
                        } catch (JSONException e2) {
                            com.apm.insight.c.a().a("NPTH_CATCH", e2);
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

    public void a(Map<String, Object> map, JSONArray jSONArray) {
        JSONObject a2 = Header.a(this.f1341e).a(map);
        if (Header.c(a2)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        a c2 = c();
        if (c2 == null) {
            a(currentTimeMillis, currentTimeMillis, a2, jSONArray);
            return;
        }
        int a3 = a(c2.b(), a2);
        if (a3 == 1) {
            a(c2.f1345a, currentTimeMillis, a2, jSONArray);
            com.apm.insight.l.i.a(c2.f1347c);
        } else if (a3 == 2) {
            a(currentTimeMillis, currentTimeMillis, a2, jSONArray);
        } else if (a3 == 3) {
            c2.a(currentTimeMillis);
        }
        c(currentTimeMillis);
    }

    protected String b() {
        try {
            return com.apm.insight.l.i.c(this.f1339c.getAbsolutePath());
        } catch (Throwable unused) {
            return "0";
        }
    }

    public JSONArray b(long j2) {
        String str;
        File e2 = e(j2);
        if (e2 == null) {
            e2 = g(j2);
        }
        if (e2 == null) {
            return null;
        }
        try {
            str = com.apm.insight.l.i.c(e2.getAbsolutePath());
            try {
                return new JSONArray(str);
            } catch (Throwable th) {
                th = th;
                com.apm.insight.c.a().a("NPTH_CATCH", new IOException("content :" + str, th));
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    protected void b(String str) {
        try {
            com.apm.insight.l.i.a(this.f1339c, str, false);
        } catch (Throwable unused) {
        }
    }

    public void c(String str) {
        try {
            com.apm.insight.l.i.a(this.f1340d, str, false);
        } catch (Throwable unused) {
        }
    }
}
