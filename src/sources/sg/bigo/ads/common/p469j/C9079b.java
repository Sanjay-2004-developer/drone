package sg.bigo.ads.common.p469j;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.InterfaceC9038d;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.j.b */
/* loaded from: classes4.dex */
public final class C9079b implements InterfaceC9038d {

    /* renamed from: a */
    public static final long f26350a = TimeUnit.HOURS.toMillis(1);

    /* renamed from: b */
    public boolean f26351b;

    /* renamed from: c */
    public double f26352c;

    /* renamed from: d */
    public double f26353d;

    /* renamed from: e */
    public String f26354e;

    /* renamed from: f */
    public String f26355f;

    /* renamed from: g */
    public String f26356g;

    /* renamed from: h */
    public long f26357h;

    /* renamed from: i */
    private final Context f26358i;

    /* renamed from: j */
    private final AtomicBoolean f26359j;

    /* renamed from: k */
    private Runnable f26360k;

    public C9079b(Context context) {
        this(context, 0L);
    }

    C9079b(Context context, long j2) {
        this.f26351b = false;
        this.f26359j = new AtomicBoolean(false);
        this.f26360k = new Runnable() { // from class: sg.bigo.ads.common.j.b.1
            @Override // java.lang.Runnable
            public final void run() {
                List<Address> list;
                try {
                    list = new Geocoder(C9079b.this.f26358i, Locale.ENGLISH).getFromLocation(C9079b.this.f26353d, C9079b.this.f26352c, 1);
                } catch (IOException e2) {
                    C9080a.m30532a(0, HttpHeaders.LOCATION, "code io error, longitude=" + C9079b.this.f26352c + ", latitude=" + C9079b.this.f26353d + ", " + e2.getMessage());
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    C9080a.m30532a(0, HttpHeaders.LOCATION, "address is empty, longitude=" + C9079b.this.f26352c + ", latitude=" + C9079b.this.f26353d);
                } else {
                    Address address = list.get(0);
                    if (address != null) {
                        String locality = address.getLocality();
                        if (!TextUtils.isEmpty(locality)) {
                            C9079b.this.f26356g = locality.toLowerCase(Locale.ENGLISH);
                        }
                        String adminArea = address.getAdminArea();
                        if (TextUtils.isEmpty(adminArea)) {
                            adminArea = address.getSubAdminArea();
                        }
                        if (!TextUtils.isEmpty(adminArea)) {
                            C9079b.this.f26355f = adminArea.toLowerCase(Locale.ENGLISH);
                        }
                        String countryCode = address.getCountryCode();
                        if (!TextUtils.isEmpty(countryCode)) {
                            C9079b.this.f26354e = countryCode.toLowerCase(Locale.ENGLISH);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C9079b.this);
                C9080a.m30531a(0, 3, HttpHeaders.LOCATION, sb.toString());
                C9079b.this.f26359j.set(false);
            }
        };
        this.f26358i = context;
        this.f26357h = j2;
    }

    C9079b(Context context, Location location) {
        this.f26351b = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f26359j = atomicBoolean;
        this.f26360k = new Runnable() { // from class: sg.bigo.ads.common.j.b.1
            @Override // java.lang.Runnable
            public final void run() {
                List<Address> list;
                try {
                    list = new Geocoder(C9079b.this.f26358i, Locale.ENGLISH).getFromLocation(C9079b.this.f26353d, C9079b.this.f26352c, 1);
                } catch (IOException e2) {
                    C9080a.m30532a(0, HttpHeaders.LOCATION, "code io error, longitude=" + C9079b.this.f26352c + ", latitude=" + C9079b.this.f26353d + ", " + e2.getMessage());
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    C9080a.m30532a(0, HttpHeaders.LOCATION, "address is empty, longitude=" + C9079b.this.f26352c + ", latitude=" + C9079b.this.f26353d);
                } else {
                    Address address = list.get(0);
                    if (address != null) {
                        String locality = address.getLocality();
                        if (!TextUtils.isEmpty(locality)) {
                            C9079b.this.f26356g = locality.toLowerCase(Locale.ENGLISH);
                        }
                        String adminArea = address.getAdminArea();
                        if (TextUtils.isEmpty(adminArea)) {
                            adminArea = address.getSubAdminArea();
                        }
                        if (!TextUtils.isEmpty(adminArea)) {
                            C9079b.this.f26355f = adminArea.toLowerCase(Locale.ENGLISH);
                        }
                        String countryCode = address.getCountryCode();
                        if (!TextUtils.isEmpty(countryCode)) {
                            C9079b.this.f26354e = countryCode.toLowerCase(Locale.ENGLISH);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C9079b.this);
                C9080a.m30531a(0, 3, HttpHeaders.LOCATION, sb.toString());
                C9079b.this.f26359j.set(false);
            }
        };
        this.f26358i = context.getApplicationContext();
        this.f26357h = System.currentTimeMillis();
        this.f26352c = location.getLongitude();
        this.f26353d = location.getLatitude();
        if (!atomicBoolean.compareAndSet(false, true)) {
            C9060c.m30441a(this.f26360k);
        }
        C9060c.m30439a(1, this.f26360k);
    }

    public C9079b(Context context, Parcel parcel) {
        this.f26351b = false;
        this.f26359j = new AtomicBoolean(false);
        this.f26360k = new Runnable() { // from class: sg.bigo.ads.common.j.b.1
            @Override // java.lang.Runnable
            public final void run() {
                List<Address> list;
                try {
                    list = new Geocoder(C9079b.this.f26358i, Locale.ENGLISH).getFromLocation(C9079b.this.f26353d, C9079b.this.f26352c, 1);
                } catch (IOException e2) {
                    C9080a.m30532a(0, HttpHeaders.LOCATION, "code io error, longitude=" + C9079b.this.f26352c + ", latitude=" + C9079b.this.f26353d + ", " + e2.getMessage());
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    C9080a.m30532a(0, HttpHeaders.LOCATION, "address is empty, longitude=" + C9079b.this.f26352c + ", latitude=" + C9079b.this.f26353d);
                } else {
                    Address address = list.get(0);
                    if (address != null) {
                        String locality = address.getLocality();
                        if (!TextUtils.isEmpty(locality)) {
                            C9079b.this.f26356g = locality.toLowerCase(Locale.ENGLISH);
                        }
                        String adminArea = address.getAdminArea();
                        if (TextUtils.isEmpty(adminArea)) {
                            adminArea = address.getSubAdminArea();
                        }
                        if (!TextUtils.isEmpty(adminArea)) {
                            C9079b.this.f26355f = adminArea.toLowerCase(Locale.ENGLISH);
                        }
                        String countryCode = address.getCountryCode();
                        if (!TextUtils.isEmpty(countryCode)) {
                            C9079b.this.f26354e = countryCode.toLowerCase(Locale.ENGLISH);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C9079b.this);
                C9080a.m30531a(0, 3, HttpHeaders.LOCATION, sb.toString());
                C9079b.this.f26359j.set(false);
            }
        };
        this.f26358i = context;
        mo29442b(parcel);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeDouble(this.f26352c);
        parcel.writeDouble(this.f26353d);
        parcel.writeString(this.f26354e);
        parcel.writeString(this.f26355f);
        parcel.writeString(this.f26356g);
        parcel.writeLong(this.f26357h);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26352c = parcel.readDouble();
        this.f26353d = parcel.readDouble();
        this.f26354e = parcel.readString();
        this.f26355f = parcel.readString();
        this.f26356g = parcel.readString();
        this.f26357h = parcel.readLong();
    }

    public final String toString() {
        return "{longitude=" + this.f26352c + ", latitude=" + this.f26353d + ", countryCode='" + this.f26354e + "', state='" + this.f26355f + "', city='" + this.f26356g + "', updateTime='" + this.f26357h + "'}";
    }
}
