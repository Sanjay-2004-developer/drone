package com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.AbstractC2905b;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.EnumC2899a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2911a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VastXmlPullParser.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a.e */
/* loaded from: classes2.dex */
public class C2904e extends AbstractC2905b {

    /* renamed from: g */
    public static final String f11004g = null;

    public C2904e(Context context, int i2, int i3) {
        super(context, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.p246g.p247a.AbstractC2905b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.core.p246g.C2898a mo15732a(java.lang.String r6, java.util.List<com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "UTF-8"
            r1 = 0
            r5.f11016e = r1
            android.content.Context r2 = r5.f11013b
            r3 = 0
            if (r2 != 0) goto Le
            r6 = -1
            r5.f11016e = r6
            return r3
        Le:
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto L18
            r6 = -2
            r5.f11016e = r6
            return r3
        L18:
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            byte[] r6 = r6.getBytes(r0)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            org.xmlpull.v1.XmlPullParser r6 = android.util.Xml.newPullParser()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            java.lang.String r4 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r6.setFeature(r4, r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r6.setInput(r2, r0)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r6.nextTag()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            com.bytedance.sdk.openadsdk.core.g.a r6 = r5.m15721a(r6, r7)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r5.m15724a(r6)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L4a
            r2.close()     // Catch: java.io.IOException -> L3a
        L3a:
            return r6
        L3b:
            r6 = move-exception
            goto L4c
        L3d:
            r2 = r3
        L3e:
            r6 = -3
            r5.f11016e = r6     // Catch: java.lang.Throwable -> L4a
            r5.m15724a(r3)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L49
            r2.close()     // Catch: java.io.IOException -> L49
        L49:
            return r3
        L4a:
            r6 = move-exception
            r3 = r2
        L4c:
            if (r3 == 0) goto L51
            r3.close()     // Catch: java.io.IOException -> L51
        L51:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e.mo15732a(java.lang.String, java.util.List):com.bytedance.sdk.openadsdk.core.g.a");
    }

    /* renamed from: a */
    private void m15724a(C2898a c2898a) {
        if (this.f11017f == null) {
            this.f11017f = new AbstractC2905b.a();
        }
        this.f11017f.f11018a = this.f11016e;
        this.f11017f.f11019b = this.f11012a;
        if (c2898a != null) {
            this.f11017f.f11020c = c2898a.m15680a().f11089b.size() <= 0;
        }
    }

    /* renamed from: a */
    private C2898a m15721a(XmlPullParser xmlPullParser, List<C2909c> list) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, f11004g, "VAST");
        boolean z = false;
        String str = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    str = m15729b(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (m15737a(xmlPullParser.getAttributeValue(f11004g, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            }
                            if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    C2898a m15711a = C2901b.m15711a(this.f11013b, xmlPullParser, list, this.f11014c, this.f11015d);
                                    if (m15711a != null) {
                                        if (!TextUtils.isEmpty(m15711a.m15699g())) {
                                            return m15711a;
                                        }
                                        this.f11016e = -6;
                                        return null;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    C2898a m15728b = m15728b(xmlPullParser, list);
                                    if (m15728b != null) {
                                        return m15728b;
                                    }
                                } else {
                                    m15725a(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        m15725a(xmlPullParser);
                    }
                    z = true;
                } else {
                    m15725a(xmlPullParser);
                }
            }
        }
        if (!z) {
            this.f11016e = -4;
            m15730c(str);
        }
        if (this.f11016e == 0) {
            this.f11016e = -5;
        }
        return null;
    }

    /* renamed from: c */
    private void m15730c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2909c.m15757a(C2909c.m15751a(Collections.singletonList(new C2909c.a(str).m15770a()), this.f11012a > 0 ? EnumC2899a.NO_ADS_VAST_RESPONSE : EnumC2899a.UNDEFINED_ERROR, -1L, null), (C2909c.b) null);
    }

    /* compiled from: VastXmlPullParser.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a.e$a */
    static class a {

        /* renamed from: a */
        String f11005a;

        /* renamed from: b */
        C2911a.a f11006b;

        /* renamed from: c */
        C2911a.b f11007c;

        /* renamed from: d */
        String f11008d;

        /* renamed from: e */
        final List<C2909c> f11009e = new ArrayList();

        /* renamed from: f */
        final List<C2909c> f11010f = new ArrayList();

        /* renamed from: g */
        float f11011g = Float.MIN_VALUE;

        public a() {
        }

        public a(String str, C2911a.a aVar, C2911a.b bVar) {
            m15734a(str, aVar, bVar);
        }

        /* renamed from: a */
        public void m15734a(String str, C2911a.a aVar, C2911a.b bVar) {
            this.f11005a = str;
            this.f11006b = aVar;
            this.f11007c = bVar;
        }

        /* renamed from: a */
        public void m15733a(String str) {
            this.f11009e.add(new C2909c.a(str).m15770a());
        }

        /* renamed from: b */
        public void m15735b(String str) {
            this.f11010f.add(new C2909c.a(str).m15770a());
        }
    }

    /* renamed from: a */
    public static List<C2909c> m15723a(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        return m15731d(m15729b(xmlPullParser, str));
    }

    /* renamed from: b */
    public static int m15727b(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* renamed from: b */
    public static String m15729b(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        String str2;
        String str3 = f11004g;
        xmlPullParser.require(2, str3, str);
        if (xmlPullParser.next() == 4) {
            str2 = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            str2 = "";
        }
        xmlPullParser.require(3, str3, str);
        return str2;
    }

    /* renamed from: a */
    public static void m15725a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i2 = 1;
        while (i2 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    /* renamed from: a */
    public static void m15726a(XmlPullParser xmlPullParser, String str, int i2) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i2) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x008a, code lost:
    
        if (r8.equals("TrackingEvents") == false) goto L24;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.openadsdk.core.p246g.C2898a m15728b(org.xmlpull.v1.XmlPullParser r18, java.util.List<com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c> r19) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e.m15728b(org.xmlpull.v1.XmlPullParser, java.util.List):com.bytedance.sdk.openadsdk.core.g.a");
    }

    /* renamed from: a */
    private static List<C2909c> m15722a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new C2909c.a(str).m15769a(z).m15770a());
    }

    /* renamed from: d */
    private static List<C2909c> m15731d(String str) {
        return m15722a(str, false);
    }
}
