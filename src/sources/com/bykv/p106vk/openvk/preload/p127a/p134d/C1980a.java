package com.bykv.p106vk.openvk.preload.p127a.p134d;

import com.bykv.p106vk.openvk.preload.p127a.C1995p;
import com.bykv.p106vk.openvk.preload.p127a.p129b.AbstractC1970f;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1953e;
import com.ironsource.mediationsdk.metadata.C7069a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: JsonReader.java */
/* renamed from: com.bykv.vk.openvk.preload.a.d.a */
/* loaded from: classes.dex */
public class C1980a implements Closeable {

    /* renamed from: c */
    private final Reader f6439c;

    /* renamed from: i */
    private long f6445i;

    /* renamed from: j */
    private int f6446j;

    /* renamed from: k */
    private String f6447k;

    /* renamed from: l */
    private int[] f6448l;

    /* renamed from: n */
    private String[] f6450n;

    /* renamed from: o */
    private int[] f6451o;

    /* renamed from: a */
    public boolean f6437a = false;

    /* renamed from: d */
    private final char[] f6440d = new char[1024];

    /* renamed from: e */
    private int f6441e = 0;

    /* renamed from: f */
    private int f6442f = 0;

    /* renamed from: g */
    private int f6443g = 0;

    /* renamed from: h */
    private int f6444h = 0;

    /* renamed from: b */
    int f6438b = 0;

    /* renamed from: m */
    private int f6449m = 0 + 1;

    public C1980a(Reader reader) {
        int[] iArr = new int[32];
        this.f6448l = iArr;
        iArr[0] = 6;
        this.f6450n = new String[32];
        this.f6451o = new int[32];
        this.f6439c = reader;
    }

    /* renamed from: a */
    public void mo10739a() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 3) {
            m10856a(1);
            this.f6451o[this.f6449m - 1] = 0;
            this.f6438b = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo10746f() + m10871r());
        }
    }

    /* renamed from: b */
    public void mo10742b() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 4) {
            int i3 = this.f6449m - 1;
            this.f6449m = i3;
            int[] iArr = this.f6451o;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.f6438b = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + mo10746f() + m10871r());
    }

    /* renamed from: c */
    public void mo10743c() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 1) {
            m10856a(3);
            this.f6438b = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo10746f() + m10871r());
        }
    }

    /* renamed from: d */
    public void mo10744d() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 2) {
            int i3 = this.f6449m - 1;
            this.f6449m = i3;
            this.f6450n[i3] = null;
            int[] iArr = this.f6451o;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.f6438b = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + mo10746f() + m10871r());
    }

    /* renamed from: e */
    public boolean mo10745e() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        return (i2 == 2 || i2 == 4) ? false : true;
    }

    /* renamed from: f */
    public EnumC1981b mo10746f() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        switch (i2) {
            case 1:
                return EnumC1981b.BEGIN_OBJECT;
            case 2:
                return EnumC1981b.END_OBJECT;
            case 3:
                return EnumC1981b.BEGIN_ARRAY;
            case 4:
                return EnumC1981b.END_ARRAY;
            case 5:
            case 6:
                return EnumC1981b.BOOLEAN;
            case 7:
                return EnumC1981b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC1981b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC1981b.NAME;
            case 15:
            case 16:
                return EnumC1981b.NUMBER;
            case 17:
                return EnumC1981b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: q */
    final int m10870q() throws IOException {
        int m10855a;
        int[] iArr = this.f6448l;
        int i2 = this.f6449m;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else if (i3 == 2) {
            int m10855a2 = m10855a(true);
            if (m10855a2 != 44) {
                if (m10855a2 != 59) {
                    if (m10855a2 == 93) {
                        this.f6438b = 4;
                        return 4;
                    }
                    throw m10859b("Unterminated array");
                }
                m10866u();
            }
        } else {
            if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5 && (m10855a = m10855a(true)) != 44) {
                    if (m10855a != 59) {
                        if (m10855a == 125) {
                            this.f6438b = 2;
                            return 2;
                        }
                        throw m10859b("Unterminated object");
                    }
                    m10866u();
                }
                int m10855a3 = m10855a(true);
                if (m10855a3 == 34) {
                    this.f6438b = 13;
                    return 13;
                }
                if (m10855a3 == 39) {
                    m10866u();
                    this.f6438b = 12;
                    return 12;
                }
                if (m10855a3 == 125) {
                    if (i3 != 5) {
                        this.f6438b = 2;
                        return 2;
                    }
                    throw m10859b("Expected name");
                }
                m10866u();
                this.f6441e--;
                if (m10857a((char) m10855a3)) {
                    this.f6438b = 14;
                    return 14;
                }
                throw m10859b("Expected name");
            }
            if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int m10855a4 = m10855a(true);
                if (m10855a4 != 58) {
                    if (m10855a4 == 61) {
                        m10866u();
                        if (this.f6441e < this.f6442f || m10861b(1)) {
                            char[] cArr = this.f6440d;
                            int i4 = this.f6441e;
                            if (cArr[i4] == '>') {
                                this.f6441e = i4 + 1;
                            }
                        }
                    } else {
                        throw m10859b("Expected ':'");
                    }
                }
            } else if (i3 == 6) {
                if (this.f6437a) {
                    m10869x();
                }
                this.f6448l[this.f6449m - 1] = 7;
            } else if (i3 == 7) {
                if (m10855a(false) == -1) {
                    this.f6438b = 17;
                    return 17;
                }
                m10866u();
                this.f6441e--;
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int m10855a5 = m10855a(true);
        if (m10855a5 == 34) {
            this.f6438b = 9;
            return 9;
        }
        if (m10855a5 == 39) {
            m10866u();
            this.f6438b = 8;
            return 8;
        }
        if (m10855a5 != 44 && m10855a5 != 59) {
            if (m10855a5 == 91) {
                this.f6438b = 3;
                return 3;
            }
            if (m10855a5 != 93) {
                if (m10855a5 == 123) {
                    this.f6438b = 1;
                    return 1;
                }
                this.f6441e--;
                int m10863g = m10863g();
                if (m10863g != 0) {
                    return m10863g;
                }
                int m10864s = m10864s();
                if (m10864s != 0) {
                    return m10864s;
                }
                if (!m10857a(this.f6440d[this.f6441e])) {
                    throw m10859b("Expected value");
                }
                m10866u();
                this.f6438b = 10;
                return 10;
            }
            if (i3 == 1) {
                this.f6438b = 4;
                return 4;
            }
        }
        if (i3 == 1 || i3 == 2) {
            m10866u();
            this.f6441e--;
            this.f6438b = 7;
            return 7;
        }
        throw m10859b("Unexpected value");
    }

    /* renamed from: g */
    private int m10863g() throws IOException {
        String str;
        String str2;
        int i2;
        char c2 = this.f6440d[this.f6441e];
        if (c2 == 't' || c2 == 'T') {
            str = C7069a.f16126e;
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
            if (this.f6441e + i3 >= this.f6442f && !m10861b(i3 + 1)) {
                return 0;
            }
            char c3 = this.f6440d[this.f6441e + i3];
            if (c3 != str.charAt(i3) && c3 != str2.charAt(i3)) {
                return 0;
            }
        }
        if ((this.f6441e + length < this.f6442f || m10861b(length + 1)) && m10857a(this.f6440d[this.f6441e + length])) {
            return 0;
        }
        this.f6441e += length;
        this.f6438b = i2;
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
    
        r18.f6445i = r11;
        r18.f6441e += r8;
        r18.f6438b = 15;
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
    
        r18.f6446j = r8;
        r18.f6438b = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cc, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0093, code lost:
    
        if (m10857a(r14) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0095, code lost:
    
        return 0;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int m10864s() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a.m10864s():int");
    }

    /* renamed from: a */
    private boolean m10857a(char c2) throws IOException {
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
        m10866u();
        return false;
    }

    /* renamed from: h */
    public String mo10748h() throws IOException {
        String m10860b;
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 14) {
            m10860b = m10865t();
        } else if (i2 == 12) {
            m10860b = m10860b('\'');
        } else if (i2 == 13) {
            m10860b = m10860b('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + mo10746f() + m10871r());
        }
        this.f6438b = 0;
        this.f6450n[this.f6449m - 1] = m10860b;
        return m10860b;
    }

    /* renamed from: i */
    public String mo10749i() throws IOException {
        String str;
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 10) {
            str = m10865t();
        } else if (i2 == 8) {
            str = m10860b('\'');
        } else if (i2 == 9) {
            str = m10860b('\"');
        } else if (i2 == 11) {
            str = this.f6447k;
            this.f6447k = null;
        } else if (i2 == 15) {
            str = Long.toString(this.f6445i);
        } else if (i2 == 16) {
            str = new String(this.f6440d, this.f6441e, this.f6446j);
            this.f6441e += this.f6446j;
        } else {
            throw new IllegalStateException("Expected a string but was " + mo10746f() + m10871r());
        }
        this.f6438b = 0;
        int[] iArr = this.f6451o;
        int i3 = this.f6449m - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }

    /* renamed from: j */
    public boolean mo10750j() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 5) {
            this.f6438b = 0;
            int[] iArr = this.f6451o;
            int i3 = this.f6449m - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (i2 == 6) {
            this.f6438b = 0;
            int[] iArr2 = this.f6451o;
            int i4 = this.f6449m - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + mo10746f() + m10871r());
    }

    /* renamed from: k */
    public void mo10751k() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 7) {
            this.f6438b = 0;
            int[] iArr = this.f6451o;
            int i3 = this.f6449m - 1;
            iArr[i3] = iArr[i3] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo10746f() + m10871r());
    }

    /* renamed from: l */
    public double mo10752l() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 15) {
            this.f6438b = 0;
            int[] iArr = this.f6451o;
            int i3 = this.f6449m - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f6445i;
        }
        if (i2 == 16) {
            this.f6447k = new String(this.f6440d, this.f6441e, this.f6446j);
            this.f6441e += this.f6446j;
        } else if (i2 == 8 || i2 == 9) {
            this.f6447k = m10860b(i2 == 8 ? '\'' : '\"');
        } else if (i2 == 10) {
            this.f6447k = m10865t();
        } else if (i2 != 11) {
            throw new IllegalStateException("Expected a double but was " + mo10746f() + m10871r());
        }
        this.f6438b = 11;
        double parseDouble = Double.parseDouble(this.f6447k);
        if (!this.f6437a && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new C1983d("JSON forbids NaN and infinities: " + parseDouble + m10871r());
        }
        this.f6447k = null;
        this.f6438b = 0;
        int[] iArr2 = this.f6451o;
        int i4 = this.f6449m - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return parseDouble;
    }

    /* renamed from: m */
    public long mo10753m() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 15) {
            this.f6438b = 0;
            int[] iArr = this.f6451o;
            int i3 = this.f6449m - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f6445i;
        }
        if (i2 == 16) {
            this.f6447k = new String(this.f6440d, this.f6441e, this.f6446j);
            this.f6441e += this.f6446j;
        } else if (i2 == 8 || i2 == 9 || i2 == 10) {
            if (i2 == 10) {
                this.f6447k = m10865t();
            } else {
                this.f6447k = m10860b(i2 == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f6447k);
                this.f6438b = 0;
                int[] iArr2 = this.f6451o;
                int i4 = this.f6449m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + mo10746f() + m10871r());
        }
        this.f6438b = 11;
        double parseDouble = Double.parseDouble(this.f6447k);
        long j2 = (long) parseDouble;
        if (j2 != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f6447k + m10871r());
        }
        this.f6447k = null;
        this.f6438b = 0;
        int[] iArr3 = this.f6451o;
        int i5 = this.f6449m - 1;
        iArr3[i5] = iArr3[i5] + 1;
        return j2;
    }

    /* renamed from: b */
    private String m10860b(char c2) throws IOException {
        char[] cArr = this.f6440d;
        StringBuilder sb = null;
        while (true) {
            int i2 = this.f6441e;
            int i3 = this.f6442f;
            int i4 = i2;
            while (true) {
                if (i4 < i3) {
                    int i5 = i4 + 1;
                    char c3 = cArr[i4];
                    if (c3 == c2) {
                        this.f6441e = i5;
                        int i6 = (i5 - i2) - 1;
                        if (sb == null) {
                            return new String(cArr, i2, i6);
                        }
                        sb.append(cArr, i2, i6);
                        return sb.toString();
                    }
                    if (c3 == '\\') {
                        this.f6441e = i5;
                        int i7 = (i5 - i2) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i7 + 1) * 2, 16));
                        }
                        sb.append(cArr, i2, i7);
                        sb.append(m10868w());
                    } else {
                        if (c3 == '\n') {
                            this.f6443g++;
                            this.f6444h = i5;
                        }
                        i4 = i5;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i4 - i2) * 2, 16));
                    }
                    sb.append(cArr, i2, i4 - i2);
                    this.f6441e = i4;
                    if (!m10861b(1)) {
                        throw m10859b("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        m10866u();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m10865t() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f6441e
            int r4 = r3 + r2
            int r5 = r6.f6442f
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f6440d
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
            r6.m10866u()
            goto L5c
        L4e:
            char[] r3 = r6.f6440d
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.m10861b(r3)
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
            char[] r3 = r6.f6440d
            int r4 = r6.f6441e
            r0.append(r3, r4, r2)
            int r3 = r6.f6441e
            int r3 = r3 + r2
            r6.f6441e = r3
            r2 = 1
            boolean r2 = r6.m10861b(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f6440d
            int r3 = r6.f6441e
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f6440d
            int r3 = r6.f6441e
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f6441e
            int r2 = r2 + r1
            r6.f6441e = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a.m10865t():java.lang.String");
    }

    /* renamed from: c */
    private void m10862c(char c2) throws IOException {
        char[] cArr = this.f6440d;
        while (true) {
            int i2 = this.f6441e;
            int i3 = this.f6442f;
            while (true) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    char c3 = cArr[i2];
                    if (c3 == c2) {
                        this.f6441e = i4;
                        return;
                    }
                    if (c3 == '\\') {
                        this.f6441e = i4;
                        m10868w();
                        break;
                    } else {
                        if (c3 == '\n') {
                            this.f6443g++;
                            this.f6444h = i4;
                        }
                        i2 = i4;
                    }
                } else {
                    this.f6441e = i2;
                    if (!m10861b(1)) {
                        throw m10859b("Unterminated string");
                    }
                }
            }
        }
    }

    /* renamed from: n */
    public int mo10754n() throws IOException {
        int i2 = this.f6438b;
        if (i2 == 0) {
            i2 = m10870q();
        }
        if (i2 == 15) {
            long j2 = this.f6445i;
            int i3 = (int) j2;
            if (j2 != i3) {
                throw new NumberFormatException("Expected an int but was " + this.f6445i + m10871r());
            }
            this.f6438b = 0;
            int[] iArr = this.f6451o;
            int i4 = this.f6449m - 1;
            iArr[i4] = iArr[i4] + 1;
            return i3;
        }
        if (i2 == 16) {
            this.f6447k = new String(this.f6440d, this.f6441e, this.f6446j);
            this.f6441e += this.f6446j;
        } else if (i2 == 8 || i2 == 9 || i2 == 10) {
            if (i2 == 10) {
                this.f6447k = m10865t();
            } else {
                this.f6447k = m10860b(i2 == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f6447k);
                this.f6438b = 0;
                int[] iArr2 = this.f6451o;
                int i5 = this.f6449m - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + mo10746f() + m10871r());
        }
        this.f6438b = 11;
        double parseDouble = Double.parseDouble(this.f6447k);
        int i6 = (int) parseDouble;
        if (i6 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f6447k + m10871r());
        }
        this.f6447k = null;
        this.f6438b = 0;
        int[] iArr3 = this.f6451o;
        int i7 = this.f6449m - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6438b = 0;
        this.f6448l[0] = 8;
        this.f6449m = 1;
        this.f6439c.close();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x009d. Please report as an issue. */
    /* renamed from: o */
    public void mo10755o() throws IOException {
        int i2 = 0;
        do {
            int i3 = this.f6438b;
            if (i3 == 0) {
                i3 = m10870q();
            }
            if (i3 == 3) {
                m10856a(1);
            } else if (i3 == 1) {
                m10856a(3);
            } else {
                if (i3 == 4) {
                    this.f6449m--;
                } else if (i3 == 2) {
                    this.f6449m--;
                } else {
                    if (i3 == 14 || i3 == 10) {
                        do {
                            int i4 = 0;
                            while (true) {
                                int i5 = this.f6441e;
                                if (i5 + i4 < this.f6442f) {
                                    char c2 = this.f6440d[i5 + i4];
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
                                    this.f6441e = i5 + i4;
                                }
                            }
                            m10866u();
                            this.f6441e += i4;
                        } while (m10861b(1));
                    } else if (i3 == 8 || i3 == 12) {
                        m10862c('\'');
                    } else if (i3 == 9 || i3 == 13) {
                        m10862c('\"');
                    } else if (i3 == 16) {
                        this.f6441e += this.f6446j;
                    }
                    this.f6438b = 0;
                }
                i2--;
                this.f6438b = 0;
            }
            i2++;
            this.f6438b = 0;
        } while (i2 != 0);
        int[] iArr = this.f6451o;
        int i6 = this.f6449m;
        int i7 = i6 - 1;
        iArr[i7] = iArr[i7] + 1;
        this.f6450n[i6 - 1] = "null";
    }

    /* renamed from: a */
    private void m10856a(int i2) {
        int i3 = this.f6449m;
        int[] iArr = this.f6448l;
        if (i3 == iArr.length) {
            int i4 = i3 * 2;
            this.f6448l = Arrays.copyOf(iArr, i4);
            this.f6451o = Arrays.copyOf(this.f6451o, i4);
            this.f6450n = (String[]) Arrays.copyOf(this.f6450n, i4);
        }
        int[] iArr2 = this.f6448l;
        int i5 = this.f6449m;
        this.f6449m = i5 + 1;
        iArr2[i5] = i2;
    }

    /* renamed from: b */
    private boolean m10861b(int i2) throws IOException {
        int i3;
        int i4;
        char[] cArr = this.f6440d;
        int i5 = this.f6444h;
        int i6 = this.f6441e;
        this.f6444h = i5 - i6;
        int i7 = this.f6442f;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.f6442f = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.f6442f = 0;
        }
        this.f6441e = 0;
        do {
            Reader reader = this.f6439c;
            int i9 = this.f6442f;
            int read = reader.read(cArr, i9, cArr.length - i9);
            if (read == -1) {
                return false;
            }
            i3 = this.f6442f + read;
            this.f6442f = i3;
            if (this.f6443g == 0 && (i4 = this.f6444h) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.f6441e++;
                this.f6444h = i4 + 1;
                i2++;
            }
        } while (i3 < i2);
        return true;
    }

    /* renamed from: a */
    private int m10855a(boolean z) throws IOException {
        char[] cArr = this.f6440d;
        int i2 = this.f6441e;
        int i3 = this.f6442f;
        while (true) {
            if (i2 == i3) {
                this.f6441e = i2;
                if (!m10861b(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m10871r());
                }
                i2 = this.f6441e;
                i3 = this.f6442f;
            }
            int i4 = i2 + 1;
            char c2 = cArr[i2];
            if (c2 == '\n') {
                this.f6443g++;
                this.f6444h = i4;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.f6441e = i4;
                    if (i4 == i3) {
                        this.f6441e = i4 - 1;
                        boolean m10861b = m10861b(2);
                        this.f6441e++;
                        if (!m10861b) {
                            return c2;
                        }
                    }
                    m10866u();
                    int i5 = this.f6441e;
                    char c3 = cArr[i5];
                    if (c3 == '*') {
                        this.f6441e = i5 + 1;
                        if (!m10858a("*/")) {
                            throw m10859b("Unterminated comment");
                        }
                        i2 = this.f6441e + 2;
                        i3 = this.f6442f;
                    } else {
                        if (c3 != '/') {
                            return c2;
                        }
                        this.f6441e = i5 + 1;
                        m10867v();
                        i2 = this.f6441e;
                        i3 = this.f6442f;
                    }
                } else if (c2 == '#') {
                    this.f6441e = i4;
                    m10866u();
                    m10867v();
                    i2 = this.f6441e;
                    i3 = this.f6442f;
                } else {
                    this.f6441e = i4;
                    return c2;
                }
            }
            i2 = i4;
        }
    }

    /* renamed from: u */
    private void m10866u() throws IOException {
        if (!this.f6437a) {
            throw m10859b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: v */
    private void m10867v() throws IOException {
        char c2;
        do {
            if (this.f6441e >= this.f6442f && !m10861b(1)) {
                return;
            }
            char[] cArr = this.f6440d;
            int i2 = this.f6441e;
            int i3 = i2 + 1;
            this.f6441e = i3;
            c2 = cArr[i2];
            if (c2 == '\n') {
                this.f6443g++;
                this.f6444h = i3;
                return;
            }
        } while (c2 != '\r');
    }

    /* renamed from: a */
    private boolean m10858a(String str) throws IOException {
        int i2;
        int length = str.length();
        while (true) {
            if (this.f6441e + length > this.f6442f && !m10861b(length)) {
                return false;
            }
            char[] cArr = this.f6440d;
            int i3 = this.f6441e;
            if (cArr[i3] != '\n') {
                while (i2 < length) {
                    i2 = this.f6440d[this.f6441e + i2] == str.charAt(i2) ? i2 + 1 : 0;
                }
                return true;
            }
            this.f6443g++;
            this.f6444h = i3 + 1;
            this.f6441e++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m10871r();
    }

    /* renamed from: r */
    final String m10871r() {
        return " at line " + (this.f6443g + 1) + " column " + ((this.f6441e - this.f6444h) + 1) + " path " + mo10756p();
    }

    /* renamed from: p */
    public String mo10756p() {
        StringBuilder sb = new StringBuilder("$");
        int i2 = this.f6449m;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f6448l[i3];
            if (i4 == 1 || i4 == 2) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.f6451o[i3]);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append('.');
                String str = this.f6450n[i3];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: w */
    private char m10868w() throws IOException {
        int i2;
        int i3;
        if (this.f6441e == this.f6442f && !m10861b(1)) {
            throw m10859b("Unterminated escape sequence");
        }
        char[] cArr = this.f6440d;
        int i4 = this.f6441e;
        int i5 = i4 + 1;
        this.f6441e = i5;
        char c2 = cArr[i4];
        if (c2 == '\n') {
            this.f6443g++;
            this.f6444h = i5;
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
                if (i5 + 4 > this.f6442f && !m10861b(4)) {
                    throw m10859b("Unterminated escape sequence");
                }
                int i6 = this.f6441e;
                int i7 = i6 + 4;
                char c3 = 0;
                while (i6 < i7) {
                    char c4 = this.f6440d[i6];
                    char c5 = (char) (c3 << 4);
                    if (c4 < '0' || c4 > '9') {
                        if (c4 >= 'a' && c4 <= 'f') {
                            i2 = c4 - 'a';
                        } else {
                            if (c4 < 'A' || c4 > 'F') {
                                throw new NumberFormatException("\\u".concat(new String(this.f6440d, this.f6441e, 4)));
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
                this.f6441e += 4;
                return c3;
            }
            throw m10859b("Invalid escape sequence");
        }
        return c2;
    }

    /* renamed from: b */
    private IOException m10859b(String str) throws IOException {
        throw new C1983d(str + m10871r());
    }

    /* renamed from: x */
    private void m10869x() throws IOException {
        m10855a(true);
        int i2 = this.f6441e - 1;
        this.f6441e = i2;
        if (i2 + 5 <= this.f6442f || m10861b(5)) {
            char[] cArr = this.f6440d;
            if (cArr[i2] == ')' && cArr[i2 + 1] == ']' && cArr[i2 + 2] == '}' && cArr[i2 + 3] == '\'' && cArr[i2 + 4] == '\n') {
                this.f6441e += 5;
            }
        }
    }

    static {
        AbstractC1970f.f6391a = new AbstractC1970f() { // from class: com.bykv.vk.openvk.preload.a.d.a.1
            @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.AbstractC1970f
            /* renamed from: a */
            public final void mo10830a(C1980a c1980a) throws IOException {
                if (c1980a instanceof C1953e) {
                    C1953e c1953e = (C1953e) c1980a;
                    c1953e.m10740a(EnumC1981b.NAME);
                    Map.Entry entry = (Map.Entry) ((Iterator) c1953e.m10747g()).next();
                    c1953e.m10741a(entry.getValue());
                    c1953e.m10741a(new C1995p((String) entry.getKey()));
                    return;
                }
                int i2 = c1980a.f6438b;
                if (i2 == 0) {
                    i2 = c1980a.m10870q();
                }
                if (i2 == 13) {
                    c1980a.f6438b = 9;
                    return;
                }
                if (i2 == 12) {
                    c1980a.f6438b = 8;
                } else {
                    if (i2 == 14) {
                        c1980a.f6438b = 10;
                        return;
                    }
                    throw new IllegalStateException("Expected a name but was " + c1980a.mo10746f() + c1980a.m10871r());
                }
            }
        };
    }
}
