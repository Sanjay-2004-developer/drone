package com.bytedance.sdk.component.p173b.p174a;

import com.bytedance.sdk.component.p173b.p174a.p177b.C2323a;
import com.bytedance.sdk.component.p173b.p174a.p177b.C2331i;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* compiled from: HttpUrl.java */
/* renamed from: com.bytedance.sdk.component.b.a.g */
/* loaded from: classes2.dex */
public final class C2336g {

    /* renamed from: d */
    private static final char[] f7960d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    final String f7961a;

    /* renamed from: b */
    final String f7962b;

    /* renamed from: c */
    final int f7963c;

    /* renamed from: e */
    private final String f7964e;

    /* renamed from: f */
    private final String f7965f;

    /* renamed from: g */
    private final List<String> f7966g;

    /* renamed from: h */
    private final List<String> f7967h;

    /* renamed from: i */
    private final String f7968i;

    /* renamed from: j */
    private final String f7969j;

    C2336g(a aVar) {
        this.f7961a = aVar.f7970a;
        this.f7964e = m12396a(aVar.f7971b, false);
        this.f7965f = m12396a(aVar.f7972c, false);
        this.f7962b = aVar.f7973d;
        this.f7963c = aVar.m12421a();
        this.f7966g = m12397a(aVar.f7975f, false);
        this.f7967h = aVar.f7976g != null ? m12397a(aVar.f7976g, true) : null;
        this.f7968i = aVar.f7977h != null ? m12396a(aVar.f7977h, false) : null;
        this.f7969j = aVar.toString();
    }

    /* renamed from: a */
    public URL m12405a() {
        try {
            return new URL(this.f7969j);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: b */
    public String m12406b() {
        if (this.f7964e.isEmpty()) {
            return "";
        }
        int length = this.f7961a.length() + 3;
        String str = this.f7969j;
        return this.f7969j.substring(length, C2331i.m12378a(str, length, str.length(), ":@"));
    }

    /* renamed from: c */
    public String m12407c() {
        if (this.f7965f.isEmpty()) {
            return "";
        }
        return this.f7969j.substring(this.f7969j.indexOf(58, this.f7961a.length() + 3) + 1, this.f7969j.indexOf(64));
    }

    /* renamed from: a */
    public static int m12392a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: a */
    static void m12400a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append(list.get(i2));
        }
    }

    /* renamed from: d */
    public List<String> m12408d() {
        int indexOf = this.f7969j.indexOf(47, this.f7961a.length() + 3);
        String str = this.f7969j;
        int m12378a = C2331i.m12378a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < m12378a) {
            int i2 = indexOf + 1;
            int m12377a = C2331i.m12377a(this.f7969j, i2, m12378a, '/');
            arrayList.add(this.f7969j.substring(i2, m12377a));
            indexOf = m12377a;
        }
        return arrayList;
    }

    /* renamed from: e */
    public String m12409e() {
        if (this.f7967h == null) {
            return null;
        }
        int indexOf = this.f7969j.indexOf(63) + 1;
        String str = this.f7969j;
        return this.f7969j.substring(indexOf, C2331i.m12377a(str, indexOf, str.length(), '#'));
    }

    /* renamed from: b */
    static void m12403b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            String str = list.get(i2);
            String str2 = list.get(i2 + 1);
            if (i2 > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: b */
    static List<String> m12402b(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int indexOf = str.indexOf(38, i2);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i2);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i2, indexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i2, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i2 = indexOf + 1;
        }
        return arrayList;
    }

    /* renamed from: c */
    public static C2336g m12404c(String str) {
        a aVar = new a();
        if (aVar.m12422a((C2336g) null, str) == a.EnumC9435a.SUCCESS) {
            return aVar.m12426b();
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2336g) && ((C2336g) obj).f7969j.equals(this.f7969j);
    }

    public int hashCode() {
        return this.f7969j.hashCode();
    }

    public String toString() {
        return this.f7969j;
    }

    /* compiled from: HttpUrl.java */
    /* renamed from: com.bytedance.sdk.component.b.a.g$a */
    public static final class a {

        /* renamed from: a */
        String f7970a;

        /* renamed from: d */
        String f7973d;

        /* renamed from: f */
        final List<String> f7975f;

        /* renamed from: g */
        List<String> f7976g;

        /* renamed from: h */
        String f7977h;

        /* renamed from: b */
        String f7971b = "";

        /* renamed from: c */
        String f7972c = "";

        /* renamed from: e */
        int f7974e = -1;

        /* compiled from: HttpUrl.java */
        /* renamed from: com.bytedance.sdk.component.b.a.g$a$a, reason: collision with other inner class name */
        enum EnumC9435a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f7975f = arrayList;
            arrayList.add("");
        }

        /* renamed from: a */
        public a m12423a(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.f7970a = "http";
            } else if (str.equalsIgnoreCase("https")) {
                this.f7970a = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
            return this;
        }

        /* renamed from: b */
        public a m12425b(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String m12417e = m12417e(str, 0, str.length());
            if (m12417e == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            this.f7973d = m12417e;
            return this;
        }

        /* renamed from: a */
        int m12421a() {
            int i2 = this.f7974e;
            return i2 != -1 ? i2 : C2336g.m12392a(this.f7970a);
        }

        /* renamed from: c */
        public a m12427c(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegments == null");
            }
            return m12410a(str, true);
        }

        /* renamed from: a */
        private a m12410a(String str, boolean z) {
            int i2 = 0;
            do {
                int m12378a = C2331i.m12378a(str, i2, str.length(), "/\\");
                m12412a(str, i2, m12378a, m12378a < str.length(), z);
                i2 = m12378a + 1;
            } while (i2 <= str.length());
            return this;
        }

        /* renamed from: d */
        public a m12428d(String str) {
            this.f7976g = str != null ? C2336g.m12402b(C2336g.m12395a(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        /* renamed from: a */
        public a m12424a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f7976g == null) {
                this.f7976g = new ArrayList();
            }
            this.f7976g.add(C2336g.m12395a(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
            this.f7976g.add(str2 != null ? C2336g.m12395a(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
            return this;
        }

        /* renamed from: b */
        public C2336g m12426b() {
            if (this.f7970a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f7973d == null) {
                throw new IllegalStateException("host == null");
            }
            return new C2336g(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f7970a);
            sb.append("://");
            if (!this.f7971b.isEmpty() || !this.f7972c.isEmpty()) {
                sb.append(this.f7971b);
                if (!this.f7972c.isEmpty()) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(this.f7972c);
                }
                sb.append('@');
            }
            if (this.f7973d.indexOf(58) != -1) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.f7973d);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(this.f7973d);
            }
            int m12421a = m12421a();
            if (m12421a != C2336g.m12392a(this.f7970a)) {
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(m12421a);
            }
            C2336g.m12400a(sb, this.f7975f);
            if (this.f7976g != null) {
                sb.append('?');
                C2336g.m12403b(sb, this.f7976g);
            }
            if (this.f7977h != null) {
                sb.append('#');
                sb.append(this.f7977h);
            }
            return sb.toString();
        }

        /* renamed from: a */
        EnumC9435a m12422a(C2336g c2336g, String str) {
            int m12378a;
            int i2;
            int m12376a = C2331i.m12376a(str, 0, str.length());
            int m12384b = C2331i.m12384b(str, m12376a, str.length());
            if (m12413b(str, m12376a, m12384b) != -1) {
                if (str.regionMatches(true, m12376a, "https:", 0, 6)) {
                    this.f7970a = "https";
                    m12376a += 6;
                } else if (str.regionMatches(true, m12376a, "http:", 0, 5)) {
                    this.f7970a = "http";
                    m12376a += 5;
                } else {
                    return EnumC9435a.UNSUPPORTED_SCHEME;
                }
            } else if (c2336g != null) {
                this.f7970a = c2336g.f7961a;
            } else {
                return EnumC9435a.MISSING_SCHEME;
            }
            int m12414c = m12414c(str, m12376a, m12384b);
            char c2 = '?';
            char c3 = '#';
            if (m12414c >= 2 || c2336g == null || !c2336g.f7961a.equals(this.f7970a)) {
                int i3 = m12376a + m12414c;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    m12378a = C2331i.m12378a(str, i3, m12384b, "@/\\?#");
                    char charAt = m12378a != m12384b ? str.charAt(m12378a) : (char) 65535;
                    if (charAt == 65535 || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int m12377a = C2331i.m12377a(str, i3, m12378a, AbstractJsonLexerKt.COLON);
                            i2 = m12378a;
                            String m12393a = C2336g.m12393a(str, i3, m12377a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                m12393a = this.f7971b + "%40" + m12393a;
                            }
                            this.f7971b = m12393a;
                            if (m12377a != i2) {
                                this.f7972c = C2336g.m12393a(str, m12377a + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i2 = m12378a;
                            this.f7972c += "%40" + C2336g.m12393a(str, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i3 = i2 + 1;
                    }
                    c2 = '?';
                    c3 = '#';
                }
                int m12416d = m12416d(str, i3, m12378a);
                int i4 = m12416d + 1;
                if (i4 < m12378a) {
                    this.f7973d = m12417e(str, i3, m12416d);
                    int m12419f = m12419f(str, i4, m12378a);
                    this.f7974e = m12419f;
                    if (m12419f == -1) {
                        return EnumC9435a.INVALID_PORT;
                    }
                } else {
                    this.f7973d = m12417e(str, i3, m12416d);
                    this.f7974e = C2336g.m12392a(this.f7970a);
                }
                if (this.f7973d == null) {
                    return EnumC9435a.INVALID_HOST;
                }
                m12376a = m12378a;
            } else {
                this.f7971b = c2336g.m12406b();
                this.f7972c = c2336g.m12407c();
                this.f7973d = c2336g.f7962b;
                this.f7974e = c2336g.f7963c;
                this.f7975f.clear();
                this.f7975f.addAll(c2336g.m12408d());
                if (m12376a == m12384b || str.charAt(m12376a) == '#') {
                    m12428d(c2336g.m12409e());
                }
            }
            int m12378a2 = C2331i.m12378a(str, m12376a, m12384b, "?#");
            m12411a(str, m12376a, m12378a2);
            if (m12378a2 < m12384b && str.charAt(m12378a2) == '?') {
                int m12377a2 = C2331i.m12377a(str, m12378a2, m12384b, '#');
                this.f7976g = C2336g.m12402b(C2336g.m12393a(str, m12378a2 + 1, m12377a2, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                m12378a2 = m12377a2;
            }
            if (m12378a2 < m12384b && str.charAt(m12378a2) == '#') {
                this.f7977h = C2336g.m12393a(str, 1 + m12378a2, m12384b, "", true, false, false, false, null);
            }
            return EnumC9435a.SUCCESS;
        }

        /* renamed from: a */
        private void m12411a(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char charAt = str.charAt(i2);
            if (charAt == '/' || charAt == '\\') {
                this.f7975f.clear();
                this.f7975f.add("");
                i2++;
            } else {
                List<String> list = this.f7975f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i4 = i2;
                if (i4 >= i3) {
                    return;
                }
                i2 = C2331i.m12378a(str, i4, i3, "/\\");
                boolean z = i2 < i3;
                m12412a(str, i4, i2, z, true);
                if (z) {
                    i2++;
                }
            }
        }

        /* renamed from: a */
        private void m12412a(String str, int i2, int i3, boolean z, boolean z2) {
            String m12393a = C2336g.m12393a(str, i2, i3, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, true, null);
            if (m12418e(m12393a)) {
                return;
            }
            if (m12420f(m12393a)) {
                m12415c();
                return;
            }
            if (this.f7975f.get(r11.size() - 1).isEmpty()) {
                this.f7975f.set(r11.size() - 1, m12393a);
            } else {
                this.f7975f.add(m12393a);
            }
            if (z) {
                this.f7975f.add("");
            }
        }

        /* renamed from: e */
        private boolean m12418e(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: f */
        private boolean m12420f(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: c */
        private void m12415c() {
            if (this.f7975f.remove(r0.size() - 1).isEmpty() && !this.f7975f.isEmpty()) {
                this.f7975f.set(r0.size() - 1, "");
            } else {
                this.f7975f.add("");
            }
        }

        /* renamed from: b */
        private static int m12413b(String str, int i2, int i3) {
            if (i3 - i2 < 2) {
                return -1;
            }
            char charAt = str.charAt(i2);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i2++;
                    if (i2 >= i3) {
                        break;
                    }
                    char charAt2 = str.charAt(i2);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* renamed from: c */
        private static int m12414c(String str, int i2, int i3) {
            int i4 = 0;
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i4++;
                i2++;
            }
            return i4;
        }

        /* renamed from: d */
        private static int m12416d(String str, int i2, int i3) {
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt == ':') {
                    return i2;
                }
                if (charAt == '[') {
                    do {
                        i2++;
                        if (i2 < i3) {
                        }
                    } while (str.charAt(i2) != ']');
                }
                i2++;
            }
            return i3;
        }

        /* renamed from: e */
        private static String m12417e(String str, int i2, int i3) {
            return C2331i.m12379a(C2336g.m12394a(str, i2, i3, false));
        }

        /* renamed from: f */
        private static int m12419f(String str, int i2, int i3) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(C2336g.m12393a(str, i2, i3, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }
    }

    /* renamed from: a */
    static String m12396a(String str, boolean z) {
        return m12394a(str, 0, str.length(), z);
    }

    /* renamed from: a */
    private List<String> m12397a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            String str = list.get(i2);
            arrayList.add(str != null ? m12396a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    static String m12394a(String str, int i2, int i3, boolean z) {
        for (int i4 = i2; i4 < i3; i4++) {
            char charAt = str.charAt(i4);
            if (charAt == '%' || (charAt == '+' && z)) {
                C2323a c2323a = new C2323a();
                c2323a.m12342a(str, i2, i4);
                m12399a(c2323a, str, i4, i3, z);
                return c2323a.m12353c();
            }
        }
        return str.substring(i2, i3);
    }

    /* renamed from: a */
    static void m12399a(C2323a c2323a, String str, int i2, int i3, boolean z) {
        int i4;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt == 37 && (i4 = i2 + 2) < i3) {
                int m12375a = C2331i.m12375a(str.charAt(i2 + 1));
                int m12375a2 = C2331i.m12375a(str.charAt(i4));
                if (m12375a != -1 && m12375a2 != -1) {
                    c2323a.m12349b((m12375a << 4) + m12375a2);
                    i2 = i4;
                }
                c2323a.m12340a(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    c2323a.m12349b(32);
                }
                c2323a.m12340a(codePointAt);
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    static boolean m12401a(String str, int i2, int i3) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && C2331i.m12375a(str.charAt(i2 + 1)) != -1 && C2331i.m12375a(str.charAt(i4)) != -1;
    }

    /* renamed from: a */
    static String m12393a(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i4 = i2;
        while (i4 < i3) {
            int codePointAt = str.codePointAt(i4);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || m12401a(str, i4, i3)))) && (codePointAt != 43 || !z3))) {
                    i4 += Character.charCount(codePointAt);
                }
            }
            C2323a c2323a = new C2323a();
            c2323a.m12342a(str, i2, i4);
            m12398a(c2323a, str, i4, i3, str2, z, z2, z3, z4, charset);
            return c2323a.m12353c();
        }
        return str.substring(i2, i3);
    }

    /* renamed from: a */
    static void m12398a(C2323a c2323a, String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        C2323a c2323a2 = null;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    c2323a.m12341a(z ? "+" : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !m12401a(str, i2, i3)))))) {
                    if (c2323a2 == null) {
                        c2323a2 = new C2323a();
                    }
                    if (charset == null || charset.equals(C2331i.f7954a)) {
                        c2323a2.m12340a(codePointAt);
                    } else {
                        c2323a2.m12343a(str, i2, Character.charCount(codePointAt) + i2, charset);
                    }
                    while (!c2323a2.m12346a()) {
                        int m12348b = c2323a2.m12348b() & 255;
                        c2323a.m12349b(37);
                        char[] cArr = f7960d;
                        c2323a.m12349b((int) cArr[(m12348b >> 4) & 15]);
                        c2323a.m12349b((int) cArr[m12348b & 15]);
                    }
                } else {
                    c2323a.m12340a(codePointAt);
                }
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    static String m12395a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m12393a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
