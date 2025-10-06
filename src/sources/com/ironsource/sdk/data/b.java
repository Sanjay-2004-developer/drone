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
/* loaded from: classes3.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private String f11719a;

    /* renamed from: b, reason: collision with root package name */
    private String f11720b;

    /* renamed from: c, reason: collision with root package name */
    private String f11721c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f11722d;

    /* renamed from: e, reason: collision with root package name */
    private int f11723e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList<String> f11724f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList<String> f11725g;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList<String> f11726h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList<String> f11727i;

    /* renamed from: j, reason: collision with root package name */
    private String f11728j;

    /* renamed from: k, reason: collision with root package name */
    private String f11729k;

    /* renamed from: l, reason: collision with root package name */
    private Map<String, String> f11730l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f11731m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f11732n;

    /* renamed from: o, reason: collision with root package name */
    private Map<String, String> f11733o;

    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i2) {
            return new b[i2];
        }
    }

    public b() {
        k();
    }

    private b(Parcel parcel) {
        k();
        try {
            boolean z = true;
            this.f11722d = parcel.readByte() != 0;
            this.f11723e = parcel.readInt();
            this.f11719a = parcel.readString();
            this.f11720b = parcel.readString();
            this.f11721c = parcel.readString();
            this.f11728j = parcel.readString();
            this.f11729k = parcel.readString();
            this.f11730l = a(parcel.readString());
            this.f11732n = parcel.readByte() != 0;
            if (parcel.readByte() == 0) {
                z = false;
            }
            this.f11731m = z;
            this.f11733o = a(parcel.readString());
        } catch (Throwable unused) {
            k();
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    private Map<String, String> a(String str) {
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

    private void k() {
        this.f11722d = false;
        this.f11723e = -1;
        this.f11724f = new ArrayList<>();
        this.f11725g = new ArrayList<>();
        this.f11726h = new ArrayList<>();
        this.f11727i = new ArrayList<>();
        this.f11731m = true;
        this.f11732n = false;
        this.f11729k = "";
        this.f11728j = "";
        this.f11730l = new HashMap();
        this.f11733o = new HashMap();
    }

    public void a() {
        this.f11723e = -1;
    }

    public void a(int i2) {
        this.f11723e = i2;
    }

    public void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f11725g.remove(str);
        } else if (this.f11725g.indexOf(str) == -1) {
            this.f11725g.add(str);
        }
    }

    public void a(Map<String, String> map) {
        this.f11730l = map;
    }

    public void a(boolean z) {
        this.f11732n = z;
    }

    public String b() {
        return this.f11721c;
    }

    public void b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f11727i.remove(str);
        } else if (this.f11727i.indexOf(str) == -1) {
            this.f11727i.add(str);
        }
    }

    public void b(Map<String, String> map) {
        this.f11733o = map;
    }

    public void b(boolean z) {
        this.f11731m = z;
    }

    public boolean b(String str) {
        return !TextUtils.isEmpty(str) && this.f11725g.indexOf(str) > -1;
    }

    public int c() {
        return this.f11723e;
    }

    public void c(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f11724f.remove(str);
        } else if (this.f11724f.indexOf(str) == -1) {
            this.f11724f.add(str);
        }
    }

    public void c(boolean z) {
        this.f11722d = z;
    }

    public boolean c(String str) {
        return !TextUtils.isEmpty(str) && this.f11727i.indexOf(str) > -1;
    }

    public String d() {
        return this.f11728j;
    }

    public void d(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f11726h.remove(str);
        } else if (this.f11726h.indexOf(str) == -1) {
            this.f11726h.add(str);
        }
    }

    public boolean d(String str) {
        return !TextUtils.isEmpty(str) && this.f11724f.indexOf(str) > -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<String, String> e() {
        return this.f11730l;
    }

    public boolean e(String str) {
        return !TextUtils.isEmpty(str) && this.f11726h.indexOf(str) > -1;
    }

    public String f() {
        return this.f11729k;
    }

    public void f(String str) {
        this.f11721c = str;
    }

    public Map<String, String> g() {
        return this.f11733o;
    }

    public void g(String str) {
        this.f11728j = str;
    }

    public void h(String str) {
        this.f11729k = str;
    }

    public boolean h() {
        return this.f11732n;
    }

    public String i() {
        return this.f11719a;
    }

    public void i(String str) {
        this.f11719a = str;
    }

    public String j() {
        return this.f11720b;
    }

    public void j(String str) {
        this.f11720b = str;
    }

    public boolean l() {
        return this.f11731m;
    }

    public boolean m() {
        return this.f11722d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("shouldRestore:");
            sb.append(this.f11722d);
            sb.append(", ");
            sb.append("displayedProduct:");
            sb.append(this.f11723e);
            sb.append(", ");
            sb.append("ISReportInit:");
            sb.append(this.f11724f);
            sb.append(", ");
            sb.append("ISInitSuccess:");
            sb.append(this.f11725g);
            sb.append(", ");
            sb.append("ISAppKey");
            sb.append(this.f11728j);
            sb.append(", ");
            sb.append("ISUserId");
            sb.append(this.f11729k);
            sb.append(", ");
            sb.append("ISExtraParams");
            sb.append(this.f11730l);
            sb.append(", ");
            sb.append("OWReportInit");
            sb.append(this.f11731m);
            sb.append(", ");
            sb.append("OWInitSuccess");
            sb.append(this.f11732n);
            sb.append(", ");
            sb.append("OWExtraParams");
            sb.append(this.f11733o);
            sb.append(", ");
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        try {
            parcel.writeByte(this.f11722d ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f11723e);
            parcel.writeString(this.f11719a);
            parcel.writeString(this.f11720b);
            parcel.writeString(this.f11721c);
            parcel.writeString(this.f11728j);
            parcel.writeString(this.f11729k);
            parcel.writeString(new JSONObject(this.f11730l).toString());
            parcel.writeByte(this.f11732n ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f11731m ? (byte) 1 : (byte) 0);
            parcel.writeString(new JSONObject(this.f11733o).toString());
        } catch (Throwable unused) {
        }
    }
}
