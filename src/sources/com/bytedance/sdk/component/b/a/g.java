package com.bytedance.sdk.component.b.a;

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
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    private static final char[] f3318d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    final String f3319a;

    /* renamed from: b, reason: collision with root package name */
    final String f3320b;

    /* renamed from: c, reason: collision with root package name */
    final int f3321c;

    /* renamed from: e, reason: collision with root package name */
    private final String f3322e;

    /* renamed from: f, reason: collision with root package name */
    private final String f3323f;

    /* renamed from: g, reason: collision with root package name */
    private final List<String> f3324g;

    /* renamed from: h, reason: collision with root package name */
    private final List<String> f3325h;

    /* renamed from: i, reason: collision with root package name */
    private final String f3326i;

    /* renamed from: j, reason: collision with root package name */
    private final String f3327j;

    g(a aVar) {
        this.f3319a = aVar.f3328a;
        this.f3322e = a(aVar.f3329b, false);
        this.f3323f = a(aVar.f3330c, false);
        this.f3320b = aVar.f3331d;
        this.f3321c = aVar.a();
        this.f3324g = a(aVar.f3333f, false);
        this.f3325h = aVar.f3334g != null ? a(aVar.f3334g, true) : null;
        this.f3326i = aVar.f3335h != null ? a(aVar.f3335h, false) : null;
        this.f3327j = aVar.toString();
    }

    public URL a() {
        try {
            return new URL(this.f3327j);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String b() {
        if (this.f3322e.isEmpty()) {
            return "";
        }
        int length = this.f3319a.length() + 3;
        String str = this.f3327j;
        return this.f3327j.substring(length, com.bytedance.sdk.component.b.a.b.i.a(str, length, str.length(), ":@"));
    }

    public String c() {
        if (this.f3323f.isEmpty()) {
            return "";
        }
        return this.f3327j.substring(this.f3327j.indexOf(58, this.f3319a.length() + 3) + 1, this.f3327j.indexOf(64));
    }

    public static int a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    static void a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append(list.get(i2));
        }
    }

    public List<String> d() {
        int indexOf = this.f3327j.indexOf(47, this.f3319a.length() + 3);
        String str = this.f3327j;
        int a2 = com.bytedance.sdk.component.b.a.b.i.a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a2) {
            int i2 = indexOf + 1;
            int a3 = com.bytedance.sdk.component.b.a.b.i.a(this.f3327j, i2, a2, '/');
            arrayList.add(this.f3327j.substring(i2, a3));
            indexOf = a3;
        }
        return arrayList;
    }

    public String e() {
        if (this.f3325h == null) {
            return null;
        }
        int indexOf = this.f3327j.indexOf(63) + 1;
        String str = this.f3327j;
        return this.f3327j.substring(indexOf, com.bytedance.sdk.component.b.a.b.i.a(str, indexOf, str.length(), '#'));
    }

    static void b(StringBuilder sb, List<String> list) {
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

    static List<String> b(String str) {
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

    public static g c(String str) {
        a aVar = new a();
        if (aVar.a((g) null, str) == a.EnumC0117a.SUCCESS) {
            return aVar.b();
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && ((g) obj).f3327j.equals(this.f3327j);
    }

    public int hashCode() {
        return this.f3327j.hashCode();
    }

    public String toString() {
        return this.f3327j;
    }

    /* compiled from: HttpUrl.java */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        String f3328a;

        /* renamed from: d, reason: collision with root package name */
        String f3331d;

        /* renamed from: f, reason: collision with root package name */
        final List<String> f3333f;

        /* renamed from: g, reason: collision with root package name */
        List<String> f3334g;

        /* renamed from: h, reason: collision with root package name */
        String f3335h;

        /* renamed from: b, reason: collision with root package name */
        String f3329b = "";

        /* renamed from: c, reason: collision with root package name */
        String f3330c = "";

        /* renamed from: e, reason: collision with root package name */
        int f3332e = -1;

        /* compiled from: HttpUrl.java */
        /* renamed from: com.bytedance.sdk.component.b.a.g$a$a, reason: collision with other inner class name */
        enum EnumC0117a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f3333f = arrayList;
            arrayList.add("");
        }

        public a a(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.f3328a = "http";
            } else if (str.equalsIgnoreCase("https")) {
                this.f3328a = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
            return this;
        }

        public a b(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String e2 = e(str, 0, str.length());
            if (e2 == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            this.f3331d = e2;
            return this;
        }

        int a() {
            int i2 = this.f3332e;
            return i2 != -1 ? i2 : g.a(this.f3328a);
        }

        public a c(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegments == null");
            }
            return a(str, true);
        }

        private a a(String str, boolean z) {
            int i2 = 0;
            do {
                int a2 = com.bytedance.sdk.component.b.a.b.i.a(str, i2, str.length(), "/\\");
                a(str, i2, a2, a2 < str.length(), z);
                i2 = a2 + 1;
            } while (i2 <= str.length());
            return this;
        }

        public a d(String str) {
            this.f3334g = str != null ? g.b(g.a(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f3334g == null) {
                this.f3334g = new ArrayList();
            }
            this.f3334g.add(g.a(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
            this.f3334g.add(str2 != null ? g.a(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
            return this;
        }

        public g b() {
            if (this.f3328a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f3331d == null) {
                throw new IllegalStateException("host == null");
            }
            return new g(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f3328a);
            sb.append("://");
            if (!this.f3329b.isEmpty() || !this.f3330c.isEmpty()) {
                sb.append(this.f3329b);
                if (!this.f3330c.isEmpty()) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(this.f3330c);
                }
                sb.append('@');
            }
            if (this.f3331d.indexOf(58) != -1) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.f3331d);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(this.f3331d);
            }
            int a2 = a();
            if (a2 != g.a(this.f3328a)) {
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(a2);
            }
            g.a(sb, this.f3333f);
            if (this.f3334g != null) {
                sb.append('?');
                g.b(sb, this.f3334g);
            }
            if (this.f3335h != null) {
                sb.append('#');
                sb.append(this.f3335h);
            }
            return sb.toString();
        }

        EnumC0117a a(g gVar, String str) {
            int a2;
            int i2;
            int a3 = com.bytedance.sdk.component.b.a.b.i.a(str, 0, str.length());
            int b2 = com.bytedance.sdk.component.b.a.b.i.b(str, a3, str.length());
            if (b(str, a3, b2) != -1) {
                if (str.regionMatches(true, a3, "https:", 0, 6)) {
                    this.f3328a = "https";
                    a3 += 6;
                } else if (str.regionMatches(true, a3, "http:", 0, 5)) {
                    this.f3328a = "http";
                    a3 += 5;
                } else {
                    return EnumC0117a.UNSUPPORTED_SCHEME;
                }
            } else if (gVar != null) {
                this.f3328a = gVar.f3319a;
            } else {
                return EnumC0117a.MISSING_SCHEME;
            }
            int c2 = c(str, a3, b2);
            char c3 = '?';
            char c4 = '#';
            if (c2 >= 2 || gVar == null || !gVar.f3319a.equals(this.f3328a)) {
                int i3 = a3 + c2;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a2 = com.bytedance.sdk.component.b.a.b.i.a(str, i3, b2, "@/\\?#");
                    char charAt = a2 != b2 ? str.charAt(a2) : (char) 65535;
                    if (charAt == 65535 || charAt == c4 || charAt == '/' || charAt == '\\' || charAt == c3) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int a4 = com.bytedance.sdk.component.b.a.b.i.a(str, i3, a2, AbstractJsonLexerKt.COLON);
                            i2 = a2;
                            String a5 = g.a(str, i3, a4, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                a5 = this.f3329b + "%40" + a5;
                            }
                            this.f3329b = a5;
                            if (a4 != i2) {
                                this.f3330c = g.a(str, a4 + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i2 = a2;
                            this.f3330c += "%40" + g.a(str, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i3 = i2 + 1;
                    }
                    c3 = '?';
                    c4 = '#';
                }
                int d2 = d(str, i3, a2);
                int i4 = d2 + 1;
                if (i4 < a2) {
                    this.f3331d = e(str, i3, d2);
                    int f2 = f(str, i4, a2);
                    this.f3332e = f2;
                    if (f2 == -1) {
                        return EnumC0117a.INVALID_PORT;
                    }
                } else {
                    this.f3331d = e(str, i3, d2);
                    this.f3332e = g.a(this.f3328a);
                }
                if (this.f3331d == null) {
                    return EnumC0117a.INVALID_HOST;
                }
                a3 = a2;
            } else {
                this.f3329b = gVar.b();
                this.f3330c = gVar.c();
                this.f3331d = gVar.f3320b;
                this.f3332e = gVar.f3321c;
                this.f3333f.clear();
                this.f3333f.addAll(gVar.d());
                if (a3 == b2 || str.charAt(a3) == '#') {
                    d(gVar.e());
                }
            }
            int a6 = com.bytedance.sdk.component.b.a.b.i.a(str, a3, b2, "?#");
            a(str, a3, a6);
            if (a6 < b2 && str.charAt(a6) == '?') {
                int a7 = com.bytedance.sdk.component.b.a.b.i.a(str, a6, b2, '#');
                this.f3334g = g.b(g.a(str, a6 + 1, a7, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                a6 = a7;
            }
            if (a6 < b2 && str.charAt(a6) == '#') {
                this.f3335h = g.a(str, 1 + a6, b2, "", true, false, false, false, null);
            }
            return EnumC0117a.SUCCESS;
        }

        private void a(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char charAt = str.charAt(i2);
            if (charAt == '/' || charAt == '\\') {
                this.f3333f.clear();
                this.f3333f.add("");
                i2++;
            } else {
                List<String> list = this.f3333f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i4 = i2;
                if (i4 >= i3) {
                    return;
                }
                i2 = com.bytedance.sdk.component.b.a.b.i.a(str, i4, i3, "/\\");
                boolean z = i2 < i3;
                a(str, i4, i2, z, true);
                if (z) {
                    i2++;
                }
            }
        }

        private void a(String str, int i2, int i3, boolean z, boolean z2) {
            String a2 = g.a(str, i2, i3, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, true, null);
            if (e(a2)) {
                return;
            }
            if (f(a2)) {
                c();
                return;
            }
            if (this.f3333f.get(r11.size() - 1).isEmpty()) {
                this.f3333f.set(r11.size() - 1, a2);
            } else {
                this.f3333f.add(a2);
            }
            if (z) {
                this.f3333f.add("");
            }
        }

        private boolean e(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean f(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void c() {
            if (this.f3333f.remove(r0.size() - 1).isEmpty() && !this.f3333f.isEmpty()) {
                this.f3333f.set(r0.size() - 1, "");
            } else {
                this.f3333f.add("");
            }
        }

        private static int b(String str, int i2, int i3) {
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

        private static int c(String str, int i2, int i3) {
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

        private static int d(String str, int i2, int i3) {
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

        private static String e(String str, int i2, int i3) {
            return com.bytedance.sdk.component.b.a.b.i.a(g.a(str, i2, i3, false));
        }

        private static int f(String str, int i2, int i3) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(g.a(str, i2, i3, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }
    }

    static String a(String str, boolean z) {
        return a(str, 0, str.length(), z);
    }

    private List<String> a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            String str = list.get(i2);
            arrayList.add(str != null ? a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String a(String str, int i2, int i3, boolean z) {
        for (int i4 = i2; i4 < i3; i4++) {
            char charAt = str.charAt(i4);
            if (charAt == '%' || (charAt == '+' && z)) {
                com.bytedance.sdk.component.b.a.b.a aVar = new com.bytedance.sdk.component.b.a.b.a();
                aVar.a(str, i2, i4);
                a(aVar, str, i4, i3, z);
                return aVar.c();
            }
        }
        return str.substring(i2, i3);
    }

    static void a(com.bytedance.sdk.component.b.a.b.a aVar, String str, int i2, int i3, boolean z) {
        int i4;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt == 37 && (i4 = i2 + 2) < i3) {
                int a2 = com.bytedance.sdk.component.b.a.b.i.a(str.charAt(i2 + 1));
                int a3 = com.bytedance.sdk.component.b.a.b.i.a(str.charAt(i4));
                if (a2 != -1 && a3 != -1) {
                    aVar.b((a2 << 4) + a3);
                    i2 = i4;
                }
                aVar.a(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    aVar.b(32);
                }
                aVar.a(codePointAt);
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    static boolean a(String str, int i2, int i3) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && com.bytedance.sdk.component.b.a.b.i.a(str.charAt(i2 + 1)) != -1 && com.bytedance.sdk.component.b.a.b.i.a(str.charAt(i4)) != -1;
    }

    static String a(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i4 = i2;
        while (i4 < i3) {
            int codePointAt = str.codePointAt(i4);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || a(str, i4, i3)))) && (codePointAt != 43 || !z3))) {
                    i4 += Character.charCount(codePointAt);
                }
            }
            com.bytedance.sdk.component.b.a.b.a aVar = new com.bytedance.sdk.component.b.a.b.a();
            aVar.a(str, i2, i4);
            a(aVar, str, i4, i3, str2, z, z2, z3, z4, charset);
            return aVar.c();
        }
        return str.substring(i2, i3);
    }

    static void a(com.bytedance.sdk.component.b.a.b.a aVar, String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.b.a.b.a aVar2 = null;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    aVar.a(z ? "+" : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !a(str, i2, i3)))))) {
                    if (aVar2 == null) {
                        aVar2 = new com.bytedance.sdk.component.b.a.b.a();
                    }
                    if (charset == null || charset.equals(com.bytedance.sdk.component.b.a.b.i.f3312a)) {
                        aVar2.a(codePointAt);
                    } else {
                        aVar2.a(str, i2, Character.charCount(codePointAt) + i2, charset);
                    }
                    while (!aVar2.a()) {
                        int b2 = aVar2.b() & 255;
                        aVar.b(37);
                        char[] cArr = f3318d;
                        aVar.b((int) cArr[(b2 >> 4) & 15]);
                        aVar.b((int) cArr[b2 & 15]);
                    }
                } else {
                    aVar.a(codePointAt);
                }
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
