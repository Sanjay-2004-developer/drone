package com.apm.insight.nativecrash;

import com.apm.insight.p020l.C0826o;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.apm.insight.nativecrash.e */
/* loaded from: classes.dex */
public class C0841e {

    /* renamed from: i */
    private static final Pattern f1384i = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* renamed from: j */
    private static final Pattern f1385j = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");

    /* renamed from: k */
    private static final Pattern f1386k = Pattern.compile("^Abort message: (.*)$");

    /* renamed from: l */
    private static final Pattern f1387l = Pattern.compile("^Crash message: (.*)$");

    /* renamed from: m */
    private static final Pattern f1388m = Pattern.compile("^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");

    /* renamed from: a */
    private String f1389a;

    /* renamed from: b */
    private String f1390b;

    /* renamed from: c */
    private String f1391c;

    /* renamed from: d */
    private String f1392d;

    /* renamed from: e */
    private String f1393e;

    /* renamed from: f */
    private String f1394f;

    /* renamed from: g */
    private String f1395g;

    /* renamed from: h */
    private Map<String, String> f1396h = new HashMap();

    public C0841e(File file) {
        m1926c(C0826o.m1738b(file));
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x018c, code lost:
    
        r12 = r3.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0190, code lost:
    
        if (r12 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0198, code lost:
    
        if (r12.contains("BuildId:") != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x019b, code lost:
    
        r12 = com.apm.insight.nativecrash.C0841e.f1388m.matcher(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a5, code lost:
    
        if (r12.find() != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a8, code lost:
    
        r0 = r12.group(1);
        r1 = r12.group(2);
        r12 = r12.group(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ba, code lost:
    
        if (r0.equals("data") == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bc, code lost:
    
        r11.f1396h.put(r1, r12);
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1926c(java.io.File r12) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.C0841e.m1926c(java.io.File):void");
    }

    /* renamed from: a */
    public String m1927a() {
        return this.f1395g;
    }

    /* renamed from: a */
    public void m1928a(File file) {
        File m1738b = C0826o.m1738b(file);
        if (m1738b.exists()) {
            m1738b.renameTo(new File(m1738b.getAbsoluteFile() + ".old"));
        }
        NativeImpl.m1844a(file);
        m1926c(C0826o.m1738b(file));
    }

    /* renamed from: b */
    public Map<String, String> m1929b() {
        return this.f1396h;
    }

    /* renamed from: b */
    public void m1930b(File file) {
        m1926c(C0826o.m1738b(file));
    }

    /* renamed from: c */
    public String m1931c() {
        StringBuilder sb = new StringBuilder();
        String str = this.f1393e;
        if (str != null) {
            sb.append(str);
        }
        String str2 = this.f1394f;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f1395g;
        if (str3 != null) {
            sb.append(str3);
        }
        return sb.toString();
    }
}
