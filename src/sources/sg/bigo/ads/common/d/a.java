package sg.bigo.ads.common.d;

import android.util.Pair;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.f;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f18397a;

    /* renamed from: b, reason: collision with root package name */
    public String f18398b;

    /* renamed from: c, reason: collision with root package name */
    public String f18399c;

    /* renamed from: d, reason: collision with root package name */
    public String f18400d;

    /* renamed from: e, reason: collision with root package name */
    public int f18401e;

    /* renamed from: f, reason: collision with root package name */
    public long f18402f;

    /* renamed from: g, reason: collision with root package name */
    public long f18403g;

    /* renamed from: h, reason: collision with root package name */
    public long f18404h;

    /* renamed from: l, reason: collision with root package name */
    long f18408l;

    /* renamed from: o, reason: collision with root package name */
    public String f18411o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f18412p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f18413q;

    /* renamed from: r, reason: collision with root package name */
    final int f18414r;

    /* renamed from: i, reason: collision with root package name */
    public int f18405i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f18406j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f18407k = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f18409m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f18410n = false;

    /* renamed from: s, reason: collision with root package name */
    private C0341a f18415s = new C0341a();

    /* renamed from: sg.bigo.ads.common.d.a$a, reason: collision with other inner class name */
    public static class C0341a {

        /* renamed from: a, reason: collision with root package name */
        int f18419a = -1;

        /* renamed from: b, reason: collision with root package name */
        public boolean f18420b = false;

        final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("support_pd_flag", Integer.valueOf(this.f18419a));
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }

    public a(String str, String str2, String str3, boolean z, boolean z2, Pair<Boolean, Integer> pair) {
        this.f18398b = str;
        this.f18399c = str2;
        this.f18400d = str3;
        this.f18401e = z ? 1 : 0;
        this.f18412p = z2;
        String a2 = a();
        long a3 = f.a(a2, 1);
        this.f18402f = a3 <= 0 ? f.a(f.d(a2), 1) : a3;
        String valueOf = String.valueOf(str.hashCode());
        this.f18397a = valueOf;
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        this.f18413q = booleanValue;
        this.f18414r = booleanValue ? ((Integer) pair.second).intValue() : 0;
        sg.bigo.ads.common.k.a.a(0, 3, "DownloadInfo", "newInstance mId = " + valueOf + ", savedSize = " + this.f18402f + ", mIsSupportFillTime = " + pair.first);
    }

    public final String a() {
        return this.f18399c + File.separator + this.f18400d;
    }

    public final boolean b() {
        return this.f18405i == 3;
    }

    public final boolean c() {
        if (this.f18398b.endsWith(".mp4") && this.f18415s.f18419a == -1) {
            if (f.a(f.d(a()))) {
                this.f18415s.f18419a = 1;
            } else {
                this.f18415s.f18419a = 0;
            }
        }
        return this.f18415s.f18419a == 1;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != a.class) {
            return false;
        }
        a aVar = (a) obj;
        return this.f18398b.equals(aVar.f18398b) && this.f18400d.equals(aVar.f18400d) && this.f18399c.equals(aVar.f18399c);
    }

    public String toString() {
        return " url = " + this.f18398b + ", fileName = " + this.f18400d + ", filePath = " + this.f18399c + ", downloadCount = " + this.f18406j + ", totalSize = " + this.f18404h + ", loadedSize = " + this.f18402f + ", mState = " + this.f18405i + ", mLastDownloadEndTime = " + this.f18407k + ", mExt = " + this.f18415s.a() + ", contentType = " + this.f18411o + " isSupportFillTime = " + this.f18413q + " adFillTime = " + this.f18414r;
    }
}
