package sg.bigo.ads.common.p461d;

import android.util.Pair;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9121f;

/* renamed from: sg.bigo.ads.common.d.a */
/* loaded from: classes4.dex */
public class C9039a {

    /* renamed from: a */
    public final String f26169a;

    /* renamed from: b */
    public String f26170b;

    /* renamed from: c */
    public String f26171c;

    /* renamed from: d */
    public String f26172d;

    /* renamed from: e */
    public int f26173e;

    /* renamed from: f */
    public long f26174f;

    /* renamed from: g */
    public long f26175g;

    /* renamed from: h */
    public long f26176h;

    /* renamed from: l */
    long f26180l;

    /* renamed from: o */
    public String f26183o;

    /* renamed from: p */
    public final boolean f26184p;

    /* renamed from: q */
    public final boolean f26185q;

    /* renamed from: r */
    final int f26186r;

    /* renamed from: i */
    public int f26177i = 0;

    /* renamed from: j */
    public int f26178j = 0;

    /* renamed from: k */
    public long f26179k = 0;

    /* renamed from: m */
    public boolean f26181m = false;

    /* renamed from: n */
    public boolean f26182n = false;

    /* renamed from: s */
    private a f26187s = new a();

    /* renamed from: sg.bigo.ads.common.d.a$a */
    public static class a {

        /* renamed from: a */
        int f26191a = -1;

        /* renamed from: b */
        public boolean f26192b = false;

        /* renamed from: a */
        final String m30308a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("support_pd_flag", Integer.valueOf(this.f26191a));
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }

    public C9039a(String str, String str2, String str3, boolean z, boolean z2, Pair<Boolean, Integer> pair) {
        this.f26170b = str;
        this.f26171c = str2;
        this.f26172d = str3;
        this.f26173e = z ? 1 : 0;
        this.f26184p = z2;
        String m30301a = m30301a();
        long m30727a = C9121f.m30727a(m30301a, 1);
        this.f26174f = m30727a <= 0 ? C9121f.m30727a(C9121f.m30737d(m30301a), 1) : m30727a;
        String valueOf = String.valueOf(str.hashCode());
        this.f26169a = valueOf;
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        this.f26185q = booleanValue;
        this.f26186r = booleanValue ? ((Integer) pair.second).intValue() : 0;
        C9080a.m30531a(0, 3, "DownloadInfo", "newInstance mId = " + valueOf + ", savedSize = " + this.f26174f + ", mIsSupportFillTime = " + pair.first);
    }

    /* renamed from: a */
    public final String m30301a() {
        return this.f26171c + File.separator + this.f26172d;
    }

    /* renamed from: b */
    public final boolean m30302b() {
        return this.f26177i == 3;
    }

    /* renamed from: c */
    public final boolean m30303c() {
        if (this.f26170b.endsWith(".mp4") && this.f26187s.f26191a == -1) {
            if (C9121f.m30729a(C9121f.m30737d(m30301a()))) {
                this.f26187s.f26191a = 1;
            } else {
                this.f26187s.f26191a = 0;
            }
        }
        return this.f26187s.f26191a == 1;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != C9039a.class) {
            return false;
        }
        C9039a c9039a = (C9039a) obj;
        return this.f26170b.equals(c9039a.f26170b) && this.f26172d.equals(c9039a.f26172d) && this.f26171c.equals(c9039a.f26171c);
    }

    public String toString() {
        return " url = " + this.f26170b + ", fileName = " + this.f26172d + ", filePath = " + this.f26171c + ", downloadCount = " + this.f26178j + ", totalSize = " + this.f26176h + ", loadedSize = " + this.f26174f + ", mState = " + this.f26177i + ", mLastDownloadEndTime = " + this.f26179k + ", mExt = " + this.f26187s.m30308a() + ", contentType = " + this.f26183o + " isSupportFillTime = " + this.f26185q + " adFillTime = " + this.f26186r;
    }
}
