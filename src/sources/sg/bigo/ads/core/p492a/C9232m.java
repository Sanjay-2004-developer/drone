package sg.bigo.ads.core.p492a;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: sg.bigo.ads.core.a.m */
/* loaded from: classes4.dex */
public final class C9232m {

    /* renamed from: b */
    public final String f27225b;

    /* renamed from: c */
    public int f27226c;

    /* renamed from: d */
    public int f27227d;

    /* renamed from: e */
    public long f27228e;

    /* renamed from: f */
    public int f27229f;

    /* renamed from: g */
    public long f27230g;

    /* renamed from: h */
    public long f27231h;

    /* renamed from: j */
    public long f27233j;

    /* renamed from: k */
    public String f27234k;

    /* renamed from: l */
    public String f27235l;

    /* renamed from: a */
    public long f27224a = -1;

    /* renamed from: i */
    public long f27232i = System.currentTimeMillis();

    public C9232m(String str, int i2, int i3) {
        this.f27225b = str;
        this.f27226c = i2;
        this.f27227d = i3;
    }

    /* renamed from: a */
    public final boolean m31047a() {
        return this.f27224a >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C9232m c9232m = (C9232m) obj;
            if (TextUtils.equals(this.f27225b, c9232m.f27225b) && this.f27226c == c9232m.f27226c && this.f27227d == c9232m.f27227d && this.f27233j == c9232m.f27233j) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "ReportAppInfo{pkgName='" + this.f27225b + "', status=" + this.f27226c + ", source=" + this.f27227d + ", sid=" + this.f27233j + ", result=" + this.f27229f + AbstractJsonLexerKt.END_OBJ;
    }
}
