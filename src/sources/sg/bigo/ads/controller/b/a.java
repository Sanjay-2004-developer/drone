package sg.bigo.ads.controller.b;

import android.os.Parcel;

/* loaded from: classes4.dex */
final class a implements sg.bigo.ads.api.a.a {

    /* renamed from: a, reason: collision with root package name */
    long f18909a;

    /* renamed from: b, reason: collision with root package name */
    String f18910b;

    /* renamed from: c, reason: collision with root package name */
    String f18911c;

    /* renamed from: d, reason: collision with root package name */
    String f18912d;

    /* renamed from: e, reason: collision with root package name */
    String f18913e;

    /* renamed from: f, reason: collision with root package name */
    String f18914f;

    /* renamed from: g, reason: collision with root package name */
    String f18915g;

    a() {
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeLong(this.f18909a);
        parcel.writeString(this.f18910b);
        parcel.writeString(this.f18911c);
        parcel.writeString(this.f18912d);
        parcel.writeString(this.f18913e);
        parcel.writeString(this.f18914f);
        parcel.writeString(this.f18915g);
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18909a = parcel.readLong();
        this.f18910b = parcel.readString();
        this.f18911c = parcel.readString();
        this.f18912d = parcel.readString();
        this.f18913e = parcel.readString();
        this.f18914f = parcel.readString();
        this.f18915g = parcel.readString();
    }

    public final String toString() {
        return "{expressId=" + this.f18909a + ", name='" + this.f18910b + "', url='" + this.f18911c + "', md5='" + this.f18912d + "', style='" + this.f18913e + "', adTypes='" + this.f18914f + "', fileId='" + this.f18915g + "'}";
    }
}
