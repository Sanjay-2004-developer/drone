package sg.bigo.ads.core.a;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public final String f19361b;

    /* renamed from: c, reason: collision with root package name */
    public int f19362c;

    /* renamed from: d, reason: collision with root package name */
    public int f19363d;

    /* renamed from: e, reason: collision with root package name */
    public long f19364e;

    /* renamed from: f, reason: collision with root package name */
    public int f19365f;

    /* renamed from: g, reason: collision with root package name */
    public long f19366g;

    /* renamed from: h, reason: collision with root package name */
    public long f19367h;

    /* renamed from: j, reason: collision with root package name */
    public long f19369j;

    /* renamed from: k, reason: collision with root package name */
    public String f19370k;

    /* renamed from: l, reason: collision with root package name */
    public String f19371l;

    /* renamed from: a, reason: collision with root package name */
    public long f19360a = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f19368i = System.currentTimeMillis();

    public m(String str, int i2, int i3) {
        this.f19361b = str;
        this.f19362c = i2;
        this.f19363d = i3;
    }

    public final boolean a() {
        return this.f19360a >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            m mVar = (m) obj;
            if (TextUtils.equals(this.f19361b, mVar.f19361b) && this.f19362c == mVar.f19362c && this.f19363d == mVar.f19363d && this.f19369j == mVar.f19369j) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "ReportAppInfo{pkgName='" + this.f19361b + "', status=" + this.f19362c + ", source=" + this.f19363d + ", sid=" + this.f19369j + ", result=" + this.f19365f + AbstractJsonLexerKt.END_OBJ;
    }
}
