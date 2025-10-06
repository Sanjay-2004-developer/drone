package com.ironsource.sdk.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* renamed from: com.ironsource.sdk.data.b */
/* loaded from: classes3.dex */
public class C7244b implements Parcelable {
    public static final Parcelable.Creator<C7244b> CREATOR = new a();

    /* renamed from: a */
    private String f18295a;

    /* renamed from: b */
    private String f18296b;

    /* renamed from: c */
    private String f18297c;

    /* renamed from: d */
    private boolean f18298d;

    /* renamed from: e */
    private int f18299e;

    /* renamed from: f */
    private ArrayList<String> f18300f;

    /* renamed from: g */
    private ArrayList<String> f18301g;

    /* renamed from: h */
    private ArrayList<String> f18302h;

    /* renamed from: i */
    private ArrayList<String> f18303i;

    /* renamed from: j */
    private String f18304j;

    /* renamed from: k */
    private String f18305k;

    /* renamed from: l */
    private Map<String, String> f18306l;

    /* renamed from: m */
    private boolean f18307m;

    /* renamed from: n */
    private boolean f18308n;

    /* renamed from: o */
    private Map<String, String> f18309o;

    /* renamed from: com.ironsource.sdk.data.b$a */
    class a implements Parcelable.Creator<C7244b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7244b createFromParcel(Parcel parcel) {
            return new C7244b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7244b[] newArray(int i2) {
            return new C7244b[i2];
        }
    }

    public C7244b() {
        m23474k();
    }

    private C7244b(Parcel parcel) {
        m23474k();
        try {
            boolean z = true;
            this.f18298d = parcel.readByte() != 0;
            this.f18299e = parcel.readInt();
            this.f18295a = parcel.readString();
            this.f18296b = parcel.readString();
            this.f18297c = parcel.readString();
            this.f18304j = parcel.readString();
            this.f18305k = parcel.readString();
            this.f18306l = m23473a(parcel.readString());
            this.f18308n = parcel.readByte() != 0;
            if (parcel.readByte() == 0) {
                z = false;
            }
            this.f18307m = z;
            this.f18309o = m23473a(parcel.readString());
        } catch (Throwable unused) {
            m23474k();
        }
    }

    /* synthetic */ C7244b(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    private Map<String, String> m23473a(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return hashMap;
    }

    /* renamed from: k */
    private void m23474k() {
        this.f18298d = false;
        this.f18299e = -1;
        this.f18300f = new ArrayList<>();
        this.f18301g = new ArrayList<>();
        this.f18302h = new ArrayList<>();
        this.f18303i = new ArrayList<>();
        this.f18307m = true;
        this.f18308n = false;
        this.f18305k = "";
        this.f18304j = "";
        this.f18306l = new HashMap();
        this.f18309o = new HashMap();
    }

    /* renamed from: a */
    public void m23475a() {
        this.f18299e = -1;
    }

    /* renamed from: a */
    public void m23476a(int i2) {
        this.f18299e = i2;
    }

    /* renamed from: a */
    public void m23477a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f18301g.remove(str);
        } else if (this.f18301g.indexOf(str) == -1) {
            this.f18301g.add(str);
        }
    }

    /* renamed from: a */
    public void m23478a(Map<String, String> map) {
        this.f18306l = map;
    }

    /* renamed from: a */
    public void m23479a(boolean z) {
        this.f18308n = z;
    }

    /* renamed from: b */
    public String m23480b() {
        return this.f18297c;
    }

    /* renamed from: b */
    public void m23481b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f18303i.remove(str);
        } else if (this.f18303i.indexOf(str) == -1) {
            this.f18303i.add(str);
        }
    }

    /* renamed from: b */
    public void m23482b(Map<String, String> map) {
        this.f18309o = map;
    }

    /* renamed from: b */
    public void m23483b(boolean z) {
        this.f18307m = z;
    }

    /* renamed from: b */
    public boolean m23484b(String str) {
        return !TextUtils.isEmpty(str) && this.f18301g.indexOf(str) > -1;
    }

    /* renamed from: c */
    public int m23485c() {
        return this.f18299e;
    }

    /* renamed from: c */
    public void m23486c(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f18300f.remove(str);
        } else if (this.f18300f.indexOf(str) == -1) {
            this.f18300f.add(str);
        }
    }

    /* renamed from: c */
    public void m23487c(boolean z) {
        this.f18298d = z;
    }

    /* renamed from: c */
    public boolean m23488c(String str) {
        return !TextUtils.isEmpty(str) && this.f18303i.indexOf(str) > -1;
    }

    /* renamed from: d */
    public String m23489d() {
        return this.f18304j;
    }

    /* renamed from: d */
    public void m23490d(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f18302h.remove(str);
        } else if (this.f18302h.indexOf(str) == -1) {
            this.f18302h.add(str);
        }
    }

    /* renamed from: d */
    public boolean m23491d(String str) {
        return !TextUtils.isEmpty(str) && this.f18300f.indexOf(str) > -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public Map<String, String> m23492e() {
        return this.f18306l;
    }

    /* renamed from: e */
    public boolean m23493e(String str) {
        return !TextUtils.isEmpty(str) && this.f18302h.indexOf(str) > -1;
    }

    /* renamed from: f */
    public String m23494f() {
        return this.f18305k;
    }

    /* renamed from: f */
    public void m23495f(String str) {
        this.f18297c = str;
    }

    /* renamed from: g */
    public Map<String, String> m23496g() {
        return this.f18309o;
    }

    /* renamed from: g */
    public void m23497g(String str) {
        this.f18304j = str;
    }

    /* renamed from: h */
    public void m23498h(String str) {
        this.f18305k = str;
    }

    /* renamed from: h */
    public boolean m23499h() {
        return this.f18308n;
    }

    /* renamed from: i */
    public String m23500i() {
        return this.f18295a;
    }

    /* renamed from: i */
    public void m23501i(String str) {
        this.f18295a = str;
    }

    /* renamed from: j */
    public String m23502j() {
        return this.f18296b;
    }

    /* renamed from: j */
    public void m23503j(String str) {
        this.f18296b = str;
    }

    /* renamed from: l */
    public boolean m23504l() {
        return this.f18307m;
    }

    /* renamed from: m */
    public boolean m23505m() {
        return this.f18298d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("shouldRestore:");
            sb.append(this.f18298d);
            sb.append(", ");
            sb.append("displayedProduct:");
            sb.append(this.f18299e);
            sb.append(", ");
            sb.append("ISReportInit:");
            sb.append(this.f18300f);
            sb.append(", ");
            sb.append("ISInitSuccess:");
            sb.append(this.f18301g);
            sb.append(", ");
            sb.append("ISAppKey");
            sb.append(this.f18304j);
            sb.append(", ");
            sb.append("ISUserId");
            sb.append(this.f18305k);
            sb.append(", ");
            sb.append("ISExtraParams");
            sb.append(this.f18306l);
            sb.append(", ");
            sb.append("OWReportInit");
            sb.append(this.f18307m);
            sb.append(", ");
            sb.append("OWInitSuccess");
            sb.append(this.f18308n);
            sb.append(", ");
            sb.append("OWExtraParams");
            sb.append(this.f18309o);
            sb.append(", ");
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        try {
            parcel.writeByte(this.f18298d ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f18299e);
            parcel.writeString(this.f18295a);
            parcel.writeString(this.f18296b);
            parcel.writeString(this.f18297c);
            parcel.writeString(this.f18304j);
            parcel.writeString(this.f18305k);
            parcel.writeString(new JSONObject(this.f18306l).toString());
            parcel.writeByte(this.f18308n ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f18307m ? (byte) 1 : (byte) 0);
            parcel.writeString(new JSONObject(this.f18309o).toString());
        } catch (Throwable unused) {
        }
    }
}
