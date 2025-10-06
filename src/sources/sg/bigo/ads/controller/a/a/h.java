package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import sg.bigo.ads.common.i;

/* loaded from: classes4.dex */
public final class h implements sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    public long f18836a;

    /* renamed from: b, reason: collision with root package name */
    public long f18837b;

    /* renamed from: c, reason: collision with root package name */
    public long f18838c;

    /* renamed from: d, reason: collision with root package name */
    public long f18839d;

    /* renamed from: e, reason: collision with root package name */
    public long f18840e;

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.f18836a);
            parcel.writeLong(this.f18837b);
            parcel.writeLong(this.f18838c);
            parcel.writeLong(this.f18839d);
            parcel.writeLong(this.f18840e);
        }
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        synchronized (this) {
            this.f18836a = i.a(parcel, 0L);
            this.f18837b = i.a(parcel, 0L);
            this.f18838c = i.a(parcel, 0L);
            this.f18839d = i.a(parcel, 0L);
            this.f18840e = i.a(parcel, 0L);
        }
    }

    public final String toString() {
        return super.toString();
    }
}
