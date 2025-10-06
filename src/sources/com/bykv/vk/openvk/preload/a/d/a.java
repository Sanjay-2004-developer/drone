package com.bykv.vk.openvk.preload.a.d;

import com.bykv.vk.openvk.preload.a.b.a.e;
import com.bykv.vk.openvk.preload.a.b.f;
import com.bykv.vk.openvk.preload.a.p;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: JsonReader.java */
/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: c, reason: collision with root package name */
    private final Reader f1939c;

    /* renamed from: i, reason: collision with root package name */
    private long f1945i;

    /* renamed from: j, reason: collision with root package name */
    private int f1946j;

    /* renamed from: k, reason: collision with root package name */
    private String f1947k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f1948l;

    /* renamed from: n, reason: collision with root package name */
    private String[] f1950n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f1951o;

    /* renamed from: a, reason: collision with root package name */
    public boolean f1937a = false;

    /* renamed from: d, reason: collision with root package name */
    private final char[] f1940d = new char[1024];

    /* renamed from: e, reason: collision with root package name */
    private int f1941e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f1942f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f1943g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f1944h = 0;

    /* renamed from: b, reason: collision with root package name */
    int f1938b = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f1949m = 0 + 1;

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f1948l = iArr;
        iArr[0] = 6;
        this.f1950n = new String[32];
        this.f1951o = new int[32];
        this.f1939c = reader;
    }

    public void a() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 3) {
            a(1);
            this.f1951o[this.f1949m - 1] = 0;
            this.f1938b = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + f() + r());
        }
    }

    public void b() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 4) {
            int i3 = this.f1949m - 1;
            this.f1949m = i3;
            int[] iArr = this.f1951o;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.f1938b = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + f() + r());
    }

    public void c() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 1) {
            a(3);
            this.f1938b = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + f() + r());
        }
    }

    public void d() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 2) {
            int i3 = this.f1949m - 1;
            this.f1949m = i3;
            this.f1950n[i3] = null;
            int[] iArr = this.f1951o;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.f1938b = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + f() + r());
    }

    public boolean e() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        return (i2 == 2 || i2 == 4) ? false : true;
    }

    public b f() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        switch (i2) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    final int q() throws IOException {
        int a2;
        int[] iArr = this.f1948l;
        int i2 = this.f1949m;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else if (i3 == 2) {
            int a3 = a(true);
            if (a3 != 44) {
                if (a3 != 59) {
                    if (a3 == 93) {
                        this.f1938b = 4;
                        return 4;
                    }
                    throw b("Unterminated array");
                }
                u();
            }
        } else {
            if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5 && (a2 = a(true)) != 44) {
                    if (a2 != 59) {
                        if (a2 == 125) {
                            this.f1938b = 2;
                            return 2;
                        }
                        throw b("Unterminated object");
                    }
                    u();
                }
                int a4 = a(true);
                if (a4 == 34) {
                    this.f1938b = 13;
                    return 13;
                }
                if (a4 == 39) {
                    u();
                    this.f1938b = 12;
                    return 12;
                }
                if (a4 == 125) {
                    if (i3 != 5) {
                        this.f1938b = 2;
                        return 2;
                    }
                    throw b("Expected name");
                }
                u();
                this.f1941e--;
                if (a((char) a4)) {
                    this.f1938b = 14;
                    return 14;
                }
                throw b("Expected name");
            }
            if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int a5 = a(true);
                if (a5 != 58) {
                    if (a5 == 61) {
                        u();
                        if (this.f1941e < this.f1942f || b(1)) {
                            char[] cArr = this.f1940d;
                            int i4 = this.f1941e;
                            if (cArr[i4] == '>') {
                                this.f1941e = i4 + 1;
                            }
                        }
                    } else {
                        throw b("Expected ':'");
                    }
                }
            } else if (i3 == 6) {
                if (this.f1937a) {
                    x();
                }
                this.f1948l[this.f1949m - 1] = 7;
            } else if (i3 == 7) {
                if (a(false) == -1) {
                    this.f1938b = 17;
                    return 17;
                }
                u();
                this.f1941e--;
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int a6 = a(true);
        if (a6 == 34) {
            this.f1938b = 9;
            return 9;
        }
        if (a6 == 39) {
            u();
            this.f1938b = 8;
            return 8;
        }
        if (a6 != 44 && a6 != 59) {
            if (a6 == 91) {
                this.f1938b = 3;
                return 3;
            }
            if (a6 != 93) {
                if (a6 == 123) {
                    this.f1938b = 1;
                    return 1;
                }
                this.f1941e--;
                int g2 = g();
                if (g2 != 0) {
                    return g2;
                }
                int s2 = s();
                if (s2 != 0) {
                    return s2;
                }
                if (!a(this.f1940d[this.f1941e])) {
                    throw b("Expected value");
                }
                u();
                this.f1938b = 10;
                return 10;
            }
            if (i3 == 1) {
                this.f1938b = 4;
                return 4;
            }
        }
        if (i3 == 1 || i3 == 2) {
            u();
            this.f1941e--;
            this.f1938b = 7;
            return 7;
        }
        throw b("Unexpected value");
    }

    private int g() throws IOException {
        String str;
        String str2;
        int i2;
        char c2 = this.f1940d[this.f1941e];
        if (c2 == 't' || c2 == 'T') {
            str = com.ironsource.mediationsdk.metadata.a.f10009e;
            str2 = "TRUE";
            i2 = 5;
        } else if (c2 == 'f' || c2 == 'F') {
            str = "false";
            str2 = "FALSE";
            i2 = 6;
        } else {
            if (c2 != 'n' && c2 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i2 = 7;
        }
        int length = str.length();
        for (int i3 = 1; i3 < length; i3++) {
            if (this.f1941e + i3 >= this.f1942f && !b(i3 + 1)) {
                return 0;
            }
            char c3 = this.f1940d[this.f1941e + i3];
            if (c3 != str.charAt(i3) && c3 != str2.charAt(i3)) {
                return 0;
            }
        }
        if ((this.f1941e + length < this.f1942f || b(length + 1)) && a(this.f1940d[this.f1941e + length])) {
            return 0;
        }
        this.f1941e += length;
        this.f1938b = i2;
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0097, code lost:
    
        if (r9 != 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0099, code lost:
    
        if (r10 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009f, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a1, code lost:
    
        if (r13 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a7, code lost:
    
        if (r11 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a9, code lost:
    
        if (r13 != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if (r13 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ae, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00af, code lost:
    
        r18.f1945i = r11;
        r18.f1941e += r8;
        r18.f1938b = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ba, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bb, code lost:
    
        if (r9 == 2) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00be, code lost:
    
        if (r9 == 4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c1, code lost:
    
        if (r9 != 7) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c4, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c6, code lost:
    
        r18.f1946j = r8;
        r18.f1938b = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cc, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0093, code lost:
    
        if (a(r14) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0095, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int s() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.a.s():int");
    }

    private boolean a(char c2) throws IOException {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        u();
        return false;
    }

    public String h() throws IOException {
        String b2;
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 14) {
            b2 = t();
        } else if (i2 == 12) {
            b2 = b('\'');
        } else if (i2 == 13) {
            b2 = b('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + f() + r());
        }
        this.f1938b = 0;
        this.f1950n[this.f1949m - 1] = b2;
        return b2;
    }

    public String i() throws IOException {
        String str;
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 10) {
            str = t();
        } else if (i2 == 8) {
            str = b('\'');
        } else if (i2 == 9) {
            str = b('\"');
        } else if (i2 == 11) {
            str = this.f1947k;
            this.f1947k = null;
        } else if (i2 == 15) {
            str = Long.toString(this.f1945i);
        } else if (i2 == 16) {
            str = new String(this.f1940d, this.f1941e, this.f1946j);
            this.f1941e += this.f1946j;
        } else {
            throw new IllegalStateException("Expected a string but was " + f() + r());
        }
        this.f1938b = 0;
        int[] iArr = this.f1951o;
        int i3 = this.f1949m - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }

    public boolean j() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 5) {
            this.f1938b = 0;
            int[] iArr = this.f1951o;
            int i3 = this.f1949m - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (i2 == 6) {
            this.f1938b = 0;
            int[] iArr2 = this.f1951o;
            int i4 = this.f1949m - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + f() + r());
    }

    public void k() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 7) {
            this.f1938b = 0;
            int[] iArr = this.f1951o;
            int i3 = this.f1949m - 1;
            iArr[i3] = iArr[i3] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + f() + r());
    }

    public double l() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 15) {
            this.f1938b = 0;
            int[] iArr = this.f1951o;
            int i3 = this.f1949m - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f1945i;
        }
        if (i2 == 16) {
            this.f1947k = new String(this.f1940d, this.f1941e, this.f1946j);
            this.f1941e += this.f1946j;
        } else if (i2 == 8 || i2 == 9) {
            this.f1947k = b(i2 == 8 ? '\'' : '\"');
        } else if (i2 == 10) {
            this.f1947k = t();
        } else if (i2 != 11) {
            throw new IllegalStateException("Expected a double but was " + f() + r());
        }
        this.f1938b = 11;
        double parseDouble = Double.parseDouble(this.f1947k);
        if (!this.f1937a && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new d("JSON forbids NaN and infinities: " + parseDouble + r());
        }
        this.f1947k = null;
        this.f1938b = 0;
        int[] iArr2 = this.f1951o;
        int i4 = this.f1949m - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return parseDouble;
    }

    public long m() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 15) {
            this.f1938b = 0;
            int[] iArr = this.f1951o;
            int i3 = this.f1949m - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f1945i;
        }
        if (i2 == 16) {
            this.f1947k = new String(this.f1940d, this.f1941e, this.f1946j);
            this.f1941e += this.f1946j;
        } else if (i2 == 8 || i2 == 9 || i2 == 10) {
            if (i2 == 10) {
                this.f1947k = t();
            } else {
                this.f1947k = b(i2 == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f1947k);
                this.f1938b = 0;
                int[] iArr2 = this.f1951o;
                int i4 = this.f1949m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + f() + r());
        }
        this.f1938b = 11;
        double parseDouble = Double.parseDouble(this.f1947k);
        long j2 = (long) parseDouble;
        if (j2 != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f1947k + r());
        }
        this.f1947k = null;
        this.f1938b = 0;
        int[] iArr3 = this.f1951o;
        int i5 = this.f1949m - 1;
        iArr3[i5] = iArr3[i5] + 1;
        return j2;
    }

    private String b(char c2) throws IOException {
        char[] cArr = this.f1940d;
        StringBuilder sb = null;
        while (true) {
            int i2 = this.f1941e;
            int i3 = this.f1942f;
            int i4 = i2;
            while (true) {
                if (i4 < i3) {
                    int i5 = i4 + 1;
                    char c3 = cArr[i4];
                    if (c3 == c2) {
                        this.f1941e = i5;
                        int i6 = (i5 - i2) - 1;
                        if (sb == null) {
                            return new String(cArr, i2, i6);
                        }
                        sb.append(cArr, i2, i6);
                        return sb.toString();
                    }
                    if (c3 == '\\') {
                        this.f1941e = i5;
                        int i7 = (i5 - i2) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i7 + 1) * 2, 16));
                        }
                        sb.append(cArr, i2, i7);
                        sb.append(w());
                    } else {
                        if (c3 == '\n') {
                            this.f1943g++;
                            this.f1944h = i5;
                        }
                        i4 = i5;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i4 - i2) * 2, 16));
                    }
                    sb.append(cArr, i2, i4 - i2);
                    this.f1941e = i4;
                    if (!b(1)) {
                        throw b("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        u();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String t() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f1941e
            int r4 = r3 + r2
            int r5 = r6.f1942f
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f1940d
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.u()
            goto L5c
        L4e:
            char[] r3 = r6.f1940d
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.b(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f1940d
            int r4 = r6.f1941e
            r0.append(r3, r4, r2)
            int r3 = r6.f1941e
            int r3 = r3 + r2
            r6.f1941e = r3
            r2 = 1
            boolean r2 = r6.b(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f1940d
            int r3 = r6.f1941e
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f1940d
            int r3 = r6.f1941e
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f1941e
            int r2 = r2 + r1
            r6.f1941e = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.a.t():java.lang.String");
    }

    private void c(char c2) throws IOException {
        char[] cArr = this.f1940d;
        while (true) {
            int i2 = this.f1941e;
            int i3 = this.f1942f;
            while (true) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    char c3 = cArr[i2];
                    if (c3 == c2) {
                        this.f1941e = i4;
                        return;
                    }
                    if (c3 == '\\') {
                        this.f1941e = i4;
                        w();
                        break;
                    } else {
                        if (c3 == '\n') {
                            this.f1943g++;
                            this.f1944h = i4;
                        }
                        i2 = i4;
                    }
                } else {
                    this.f1941e = i2;
                    if (!b(1)) {
                        throw b("Unterminated string");
                    }
                }
            }
        }
    }

    public int n() throws IOException {
        int i2 = this.f1938b;
        if (i2 == 0) {
            i2 = q();
        }
        if (i2 == 15) {
            long j2 = this.f1945i;
            int i3 = (int) j2;
            if (j2 != i3) {
                throw new NumberFormatException("Expected an int but was " + this.f1945i + r());
            }
            this.f1938b = 0;
            int[] iArr = this.f1951o;
            int i4 = this.f1949m - 1;
            iArr[i4] = iArr[i4] + 1;
            return i3;
        }
        if (i2 == 16) {
            this.f1947k = new String(this.f1940d, this.f1941e, this.f1946j);
            this.f1941e += this.f1946j;
        } else if (i2 == 8 || i2 == 9 || i2 == 10) {
            if (i2 == 10) {
                this.f1947k = t();
            } else {
                this.f1947k = b(i2 == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f1947k);
                this.f1938b = 0;
                int[] iArr2 = this.f1951o;
                int i5 = this.f1949m - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + f() + r());
        }
        this.f1938b = 11;
        double parseDouble = Double.parseDouble(this.f1947k);
        int i6 = (int) parseDouble;
        if (i6 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f1947k + r());
        }
        this.f1947k = null;
        this.f1938b = 0;
        int[] iArr3 = this.f1951o;
        int i7 = this.f1949m - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1938b = 0;
        this.f1948l[0] = 8;
        this.f1949m = 1;
        this.f1939c.close();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x009d. Please report as an issue. */
    public void o() throws IOException {
        int i2 = 0;
        do {
            int i3 = this.f1938b;
            if (i3 == 0) {
                i3 = q();
            }
            if (i3 == 3) {
                a(1);
            } else if (i3 == 1) {
                a(3);
            } else {
                if (i3 == 4) {
                    this.f1949m--;
                } else if (i3 == 2) {
                    this.f1949m--;
                } else {
                    if (i3 == 14 || i3 == 10) {
                        do {
                            int i4 = 0;
                            while (true) {
                                int i5 = this.f1941e;
                                if (i5 + i4 < this.f1942f) {
                                    char c2 = this.f1940d[i5 + i4];
                                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                                        if (c2 != '#') {
                                            if (c2 != ',') {
                                                if (c2 != '/' && c2 != '=') {
                                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                                        if (c2 != ';') {
                                                            switch (c2) {
                                                                case '[':
                                                                case ']':
                                                                    break;
                                                                case '\\':
                                                                    break;
                                                                default:
                                                                    i4++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    this.f1941e = i5 + i4;
                                }
                            }
                            u();
                            this.f1941e += i4;
                        } while (b(1));
                    } else if (i3 == 8 || i3 == 12) {
                        c('\'');
                    } else if (i3 == 9 || i3 == 13) {
                        c('\"');
                    } else if (i3 == 16) {
                        this.f1941e += this.f1946j;
                    }
                    this.f1938b = 0;
                }
                i2--;
                this.f1938b = 0;
            }
            i2++;
            this.f1938b = 0;
        } while (i2 != 0);
        int[] iArr = this.f1951o;
        int i6 = this.f1949m;
        int i7 = i6 - 1;
        iArr[i7] = iArr[i7] + 1;
        this.f1950n[i6 - 1] = "null";
    }

    private void a(int i2) {
        int i3 = this.f1949m;
        int[] iArr = this.f1948l;
        if (i3 == iArr.length) {
            int i4 = i3 * 2;
            this.f1948l = Arrays.copyOf(iArr, i4);
            this.f1951o = Arrays.copyOf(this.f1951o, i4);
            this.f1950n = (String[]) Arrays.copyOf(this.f1950n, i4);
        }
        int[] iArr2 = this.f1948l;
        int i5 = this.f1949m;
        this.f1949m = i5 + 1;
        iArr2[i5] = i2;
    }

    private boolean b(int i2) throws IOException {
        int i3;
        int i4;
        char[] cArr = this.f1940d;
        int i5 = this.f1944h;
        int i6 = this.f1941e;
        this.f1944h = i5 - i6;
        int i7 = this.f1942f;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.f1942f = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.f1942f = 0;
        }
        this.f1941e = 0;
        do {
            Reader reader = this.f1939c;
            int i9 = this.f1942f;
            int read = reader.read(cArr, i9, cArr.length - i9);
            if (read == -1) {
                return false;
            }
            i3 = this.f1942f + read;
            this.f1942f = i3;
            if (this.f1943g == 0 && (i4 = this.f1944h) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.f1941e++;
                this.f1944h = i4 + 1;
                i2++;
            }
        } while (i3 < i2);
        return true;
    }

    private int a(boolean z) throws IOException {
        char[] cArr = this.f1940d;
        int i2 = this.f1941e;
        int i3 = this.f1942f;
        while (true) {
            if (i2 == i3) {
                this.f1941e = i2;
                if (!b(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + r());
                }
                i2 = this.f1941e;
                i3 = this.f1942f;
            }
            int i4 = i2 + 1;
            char c2 = cArr[i2];
            if (c2 == '\n') {
                this.f1943g++;
                this.f1944h = i4;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.f1941e = i4;
                    if (i4 == i3) {
                        this.f1941e = i4 - 1;
                        boolean b2 = b(2);
                        this.f1941e++;
                        if (!b2) {
                            return c2;
                        }
                    }
                    u();
                    int i5 = this.f1941e;
                    char c3 = cArr[i5];
                    if (c3 == '*') {
                        this.f1941e = i5 + 1;
                        if (!a("*/")) {
                            throw b("Unterminated comment");
                        }
                        i2 = this.f1941e + 2;
                        i3 = this.f1942f;
                    } else {
                        if (c3 != '/') {
                            return c2;
                        }
                        this.f1941e = i5 + 1;
                        v();
                        i2 = this.f1941e;
                        i3 = this.f1942f;
                    }
                } else if (c2 == '#') {
                    this.f1941e = i4;
                    u();
                    v();
                    i2 = this.f1941e;
                    i3 = this.f1942f;
                } else {
                    this.f1941e = i4;
                    return c2;
                }
            }
            i2 = i4;
        }
    }

    private void u() throws IOException {
        if (!this.f1937a) {
            throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void v() throws IOException {
        char c2;
        do {
            if (this.f1941e >= this.f1942f && !b(1)) {
                return;
            }
            char[] cArr = this.f1940d;
            int i2 = this.f1941e;
            int i3 = i2 + 1;
            this.f1941e = i3;
            c2 = cArr[i2];
            if (c2 == '\n') {
                this.f1943g++;
                this.f1944h = i3;
                return;
            }
        } while (c2 != '\r');
    }

    private boolean a(String str) throws IOException {
        int i2;
        int length = str.length();
        while (true) {
            if (this.f1941e + length > this.f1942f && !b(length)) {
                return false;
            }
            char[] cArr = this.f1940d;
            int i3 = this.f1941e;
            if (cArr[i3] != '\n') {
                while (i2 < length) {
                    i2 = this.f1940d[this.f1941e + i2] == str.charAt(i2) ? i2 + 1 : 0;
                }
                return true;
            }
            this.f1943g++;
            this.f1944h = i3 + 1;
            this.f1941e++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + r();
    }

    final String r() {
        return " at line " + (this.f1943g + 1) + " column " + ((this.f1941e - this.f1944h) + 1) + " path " + p();
    }

    public String p() {
        StringBuilder sb = new StringBuilder("$");
        int i2 = this.f1949m;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f1948l[i3];
            if (i4 == 1 || i4 == 2) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.f1951o[i3]);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append('.');
                String str = this.f1950n[i3];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    private char w() throws IOException {
        int i2;
        int i3;
        if (this.f1941e == this.f1942f && !b(1)) {
            throw b("Unterminated escape sequence");
        }
        char[] cArr = this.f1940d;
        int i4 = this.f1941e;
        int i5 = i4 + 1;
        this.f1941e = i5;
        char c2 = cArr[i4];
        if (c2 == '\n') {
            this.f1943g++;
            this.f1944h = i5;
        } else if (c2 != '\"' && c2 != '\'' && c2 != '/' && c2 != '\\') {
            if (c2 == 'b') {
                return '\b';
            }
            if (c2 == 'f') {
                return '\f';
            }
            if (c2 == 'n') {
                return '\n';
            }
            if (c2 == 'r') {
                return '\r';
            }
            if (c2 == 't') {
                return '\t';
            }
            if (c2 == 'u') {
                if (i5 + 4 > this.f1942f && !b(4)) {
                    throw b("Unterminated escape sequence");
                }
                int i6 = this.f1941e;
                int i7 = i6 + 4;
                char c3 = 0;
                while (i6 < i7) {
                    char c4 = this.f1940d[i6];
                    char c5 = (char) (c3 << 4);
                    if (c4 < '0' || c4 > '9') {
                        if (c4 >= 'a' && c4 <= 'f') {
                            i2 = c4 - 'a';
                        } else {
                            if (c4 < 'A' || c4 > 'F') {
                                throw new NumberFormatException("\\u".concat(new String(this.f1940d, this.f1941e, 4)));
                            }
                            i2 = c4 - 'A';
                        }
                        i3 = i2 + 10;
                    } else {
                        i3 = c4 - '0';
                    }
                    c3 = (char) (c5 + i3);
                    i6++;
                }
                this.f1941e += 4;
                return c3;
            }
            throw b("Invalid escape sequence");
        }
        return c2;
    }

    private IOException b(String str) throws IOException {
        throw new d(str + r());
    }

    private void x() throws IOException {
        a(true);
        int i2 = this.f1941e - 1;
        this.f1941e = i2;
        if (i2 + 5 <= this.f1942f || b(5)) {
            char[] cArr = this.f1940d;
            if (cArr[i2] == ')' && cArr[i2 + 1] == ']' && cArr[i2 + 2] == '}' && cArr[i2 + 3] == '\'' && cArr[i2 + 4] == '\n') {
                this.f1941e += 5;
            }
        }
    }

    static {
        f.f1891a = new f() { // from class: com.bykv.vk.openvk.preload.a.d.a.1
            @Override // com.bykv.vk.openvk.preload.a.b.f
            public final void a(a aVar) throws IOException {
                if (aVar instanceof e) {
                    e eVar = (e) aVar;
                    eVar.a(b.NAME);
                    Map.Entry entry = (Map.Entry) ((Iterator) eVar.g()).next();
                    eVar.a(entry.getValue());
                    eVar.a(new p((String) entry.getKey()));
                    return;
                }
                int i2 = aVar.f1938b;
                if (i2 == 0) {
                    i2 = aVar.q();
                }
                if (i2 == 13) {
                    aVar.f1938b = 9;
                    return;
                }
                if (i2 == 12) {
                    aVar.f1938b = 8;
                } else {
                    if (i2 == 14) {
                        aVar.f1938b = 10;
                        return;
                    }
                    throw new IllegalStateException("Expected a name but was " + aVar.f() + aVar.r());
                }
            }
        };
    }
}
